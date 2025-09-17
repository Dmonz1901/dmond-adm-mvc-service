package krungthai.gm.rcm.adm.manage.service.common.enumsOrderby;

import lombok.Getter;

@Getter
public enum UserAccountSearchUserAccountEnums {
    ID("id"),
    USERNAME("username"),
    FIRST_NAME_EN("first_name_en"),
    LAST_NAME_EN("last_name_en"),
    FIRST_NAME_TH("first_name_th"),
    LAST_NAME_TH("last_name_th"),
    ROLE_NAME("role_name"),
    ROLE_CODE("role_code");
    private final String value;

    UserAccountSearchUserAccountEnums(String value) {
        this.value = value;
    }
}
