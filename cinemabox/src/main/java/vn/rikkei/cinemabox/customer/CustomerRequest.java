public class CustomerRequest {
    @NotNull
    @NotBlank(message = "Tên khách hàng không được rỗng hoặc chỉ có khoảng trắng")
    @Size(max = 100)
    private String fullName;

    @NotNull
    @NotBlank(message = "Email không được rỗng hoặc chỉ có khoảng trắng")
    @Email(message = "Email không đúng định dạng")
    @Size(max = 150)
    private String email;

    @Pattern(regexp = "^0\\d{9}$", message = "Số điện thoại phải là số có 10 chữ số bắt đầu bằng 0")
    private String phone;

    @Enumerated(EnumType.STRING)
    private MemberLevel memberLevel;
}
