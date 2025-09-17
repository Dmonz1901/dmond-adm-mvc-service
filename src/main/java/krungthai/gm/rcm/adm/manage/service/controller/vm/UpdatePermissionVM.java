package krungthai.gm.rcm.adm.manage.service.controller.vm;

import krungthai.gm.rcm.adm.manage.service.common.enums.Action;
import krungthai.gm.rcm.adm.manage.service.validation.constraints.NumberLong;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

import static krungthai.gm.rcm.adm.manage.service.common.FieldConstants.ROLE_ID;
import static krungthai.gm.rcm.adm.manage.service.exception.ErrorCode.EC0002;


@Getter
@Setter
public class UpdatePermissionVM extends CreatePermissionVM {

    @NumberLong(errorCode = EC0002, field = ROLE_ID)
    private Long permissionId;

    public UpdatePermissionVM(Set<Action> actionCode, Long menuId) {
        super(actionCode, menuId);
    }
}
