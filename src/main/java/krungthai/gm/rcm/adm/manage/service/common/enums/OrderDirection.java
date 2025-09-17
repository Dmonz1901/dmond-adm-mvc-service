package krungthai.gm.rcm.adm.manage.service.common.enums;

import lombok.Getter;

@Getter
public enum OrderDirection {
    DESC("desc"),
    ASC("asc");

    private final String value;

    OrderDirection(String value) {
        this.value = value;
    }

}
