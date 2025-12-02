using AccountApi.Data;
using AccountApi.Models;
using Microsoft.AspNetCore.Mvc;
using Microsoft.EntityFrameworkCore;

namespace AccountApi.Controllers
{
    [Route("api/[controller]")]
    [ApiController]
    public class AuthController : ControllerBase
    {
        private readonly AppDbContext _db;

        public AuthController(AppDbContext db)
        {
            _db = db;
        }

        public class RegisterRequest
        {
            public string Email { get; set; } = "";
            public string Password { get; set; } = "";
        }

        public class LoginRequest
        {
            public string Email { get; set; } = "";
            public string Password { get; set; } = "";
        }

        public class ApiResponse
        {
            public string Message { get; set; } = "";
        }

        // POST: api/auth/register
        [HttpPost("register")]
        public async Task<IActionResult> Register([FromBody] RegisterRequest req)
        {
            if (string.IsNullOrWhiteSpace(req.Email) || string.IsNullOrWhiteSpace(req.Password))
            {
                return BadRequest(new ApiResponse { Message = "Empty value" });
            }

            var existed = await _db.Users.AnyAsync(u => u.Email == req.Email);
            if (existed)
            {
                return Conflict(new ApiResponse { Message = "Email is existed!" });
            }

            var user = new User
            {
                Email = req.Email.Trim(),
                Password = req.Password  // sau này bạn đổi thành hash
            };

            _db.Users.Add(user);
            await _db.SaveChangesAsync();

            return Ok(new ApiResponse { Message = "Register account successfully!" });
        }

        // POST: api/auth/login
        [HttpPost("login")]
        public async Task<IActionResult> Login([FromBody] LoginRequest req)
        {
            if (string.IsNullOrWhiteSpace(req.Email) || string.IsNullOrWhiteSpace(req.Password))
            {
                return BadRequest(new ApiResponse { Message = "Empty value" });
            }

            var user = await _db.Users.FirstOrDefaultAsync(u => u.Email == req.Email);
            if (user == null)
            {
                return NotFound(new ApiResponse { Message = "Email is not existed!" });
            }

            if (user.Password != req.Password)
            {
                return Unauthorized(new ApiResponse { Message = "Password is not correct!" });
            }

            return Ok(new ApiResponse { Message = "Login account successfully!" });
        }
    }
}
