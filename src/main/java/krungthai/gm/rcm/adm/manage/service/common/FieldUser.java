package krungthai.gm.rcm.adm.manage.service.common;

import lombok.Getter;

@Getter
public enum FieldUser {
    USER("User"),
    USER_ID("User id"),
    USERNAME("Username"),
    ROLE_ID("Role id"),
    ROLE_CODE("Role code");

    private final String value;

    private FieldUser(String value) {
        this.value = value;
    }

}
