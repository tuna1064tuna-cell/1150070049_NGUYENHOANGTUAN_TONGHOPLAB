using System.ComponentModel.DataAnnotations;
using System.ComponentModel.DataAnnotations.Schema;

namespace AccountApi.Models
{
    [Table("users")] // trùng tên bảng trong SQL
    public class User
    {
        [Key]
        [Column("id")]
        public int Id { get; set; }

        [Column("email")]
        [Required, MaxLength(100)]
        public string Email { get; set; } = "";

        [Column("password")]
        [Required, MaxLength(255)]
        public string Password { get; set; } = ""; // tạm thời lưu plain / hash đều được
    }
}
