package krungthai.gm.rcm.adm.manage.service.common.enums;

import lombok.Getter;

@Getter
public enum DropDown {
    ROLE("role"),
    USER("user");

    private final String value;

    DropDown(String value) {
        this.value = value;
    }
}
