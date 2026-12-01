package vn.rikkei.cinemabox.customer;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record CustomerRequest(
        @NotBlank(message = "Tên khách hàng không được rỗng hoặc chỉ có khoảng trắng")
        @Size(max = 100)
        String fullName,
        @NotBlank(message = "Email không được rỗng hoặc chỉ có khoảng trắng")
        @Email(message = "Email không đúng định dạng")
        @Size(max = 150)
        String email,
        @Pattern(regexp = "^0\\d{9}$", message = "Số điện thoại phải là số có 10 chữ số bắt đầu bằng 0")
        String phone,
        @Pattern(regexp = "STANDARD|GOLD", message = "Hạng thành viên phải là STANDARD hoặc GOLD")
        String memberLevel) {
}
