package krungthai.gm.rcm.adm.manage.service.controller.vm;

import jakarta.validation.Valid;
import krungthai.gm.rcm.adm.manage.service.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

import static krungthai.gm.rcm.adm.manage.service.common.FieldConstants.PERMISSION;
import static krungthai.gm.rcm.adm.manage.service.common.FieldConstants.ROLE;
import static krungthai.gm.rcm.adm.manage.service.exception.ErrorCode.EC0001;

@Getter
@Setter
public class UpdateRolePermissionVM {

    @Valid
    @NotNull(errorCode = EC0001, field = PERMISSION)
    private List<UpdatePermissionVM> permission;

    @Valid
    @NotNull(errorCode = EC0001, field = ROLE)
    private UpdateRoleVM role;

}
