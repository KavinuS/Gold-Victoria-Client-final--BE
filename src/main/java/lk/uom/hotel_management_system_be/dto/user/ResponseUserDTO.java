package lk.uom.hotel_management_system_be.dto.user;

import lk.uom.hotel_management_system_be.common.enums.Role;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

//@AllArgsConstructor
//@NoArgsConstructor
//@Getter
//@Setter
public class ResponseUserDTO {

    private Long id;
    private String username;
    private String email;
    private String contact;
    private String imageUrl;
    private Role role;

    public ResponseUserDTO() {
    }

    public ResponseUserDTO(Long id, String username, String email, String contact, String imageUrl, Role role) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.contact = contact;
        this.imageUrl = imageUrl;
        this.role = role;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }
}
