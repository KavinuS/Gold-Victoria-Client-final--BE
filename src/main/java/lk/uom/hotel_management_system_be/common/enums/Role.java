package lk.uom.hotel_management_system_be.common.enums;

import lombok.Getter;

@Getter
public enum Role {
    ADMIN("ADMIN"),
    GUEST("GUEST");

    private final String role;

    Role(String role) {
        this.role = role;
    }
}
