package krungthai.gm.rcm.adm.manage.service.controller.vm;

import krungthai.gm.rcm.adm.manage.service.validation.constraints.NotNull;
import krungthai.gm.rcm.adm.manage.service.validation.constraints.NumberLong;
import lombok.Getter;
import lombok.Setter;

import static krungthai.gm.rcm.adm.manage.service.common.FieldConstants.ROLE_ID;
import static krungthai.gm.rcm.adm.manage.service.exception.ErrorCode.EC0001;
import static krungthai.gm.rcm.adm.manage.service.exception.ErrorCode.EC0002;


@Getter
@Setter
public class UpdateRoleVM extends CreateRoleVM {

    @NotNull(errorCode = EC0001, field = ROLE_ID)
    @NumberLong(errorCode = EC0002, field = ROLE_ID)
    private Long roleId;


}
