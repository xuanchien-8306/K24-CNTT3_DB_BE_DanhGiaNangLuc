package vn.rikkei.cinemabox.customer;

import java.time.LocalDateTime;

public class CustomerResponse {
    private String fullName;
    private String email;
    private String phone;
    private String member_Level;

    public CustomerResponse(String fullName, String email, String phone, String member_Level) {
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
        this.member_Level = member_Level;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getMember_Level() {
        return member_Level;
    }

    public void setMember_Level(String member_Level) {
        this.member_Level = member_Level;
    }
}