package krungthai.gm.rcm.adm.manage.service.common.enumsOrderby;

import lombok.Getter;

@Getter
public enum UserAccountSearchAdByUsernameEnums {
    ID("id"),
    USERNAME("username");

    private final String value;

    UserAccountSearchAdByUsernameEnums(String value) {
        this.value = value;
    }
}
