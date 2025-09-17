package krungthai.gm.rcm.adm.manage.service.common.enumsOrderby;

import lombok.Getter;

@Getter
public enum RoleSearchRoleEnums {
    ID("id"),
    ROLE_CODE("role_code"),
    ROLE_NAME("role_name");

    private final String value;

    RoleSearchRoleEnums(String value) {
        this.value = value;
    }
}
