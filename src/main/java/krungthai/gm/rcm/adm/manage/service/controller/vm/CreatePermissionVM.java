package krungthai.gm.rcm.adm.manage.service.controller.vm;

import krungthai.gm.rcm.adm.manage.service.common.enums.Action;
import krungthai.gm.rcm.adm.manage.service.validation.constraints.NotNull;
import krungthai.gm.rcm.adm.manage.service.validation.constraints.NumberLong;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

import static krungthai.gm.rcm.adm.manage.service.common.FieldConstants.MENU_ID;
import static krungthai.gm.rcm.adm.manage.service.exception.ErrorCode.EC0001;
import static krungthai.gm.rcm.adm.manage.service.exception.ErrorCode.EC0002;

@Getter
@Setter
public class CreatePermissionVM {

    private Set<Action> actionCode;

    @NotNull(errorCode = EC0001, field = MENU_ID)
    @NumberLong(errorCode = EC0002, field = MENU_ID)
    private Long menuId;

    public CreatePermissionVM(Set<Action> actionCode, Long menuId) {
        this.actionCode = actionCode;
        this.menuId = menuId;
    }
}