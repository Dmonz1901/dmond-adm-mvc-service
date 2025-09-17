package krungthai.gm.rcm.adm.manage.service.controller.vm;

import krungthai.gm.rcm.adm.manage.service.validation.constraints.NotNull;
import krungthai.gm.rcm.adm.manage.service.validation.constraints.NumberLong;

import static krungthai.gm.rcm.adm.manage.service.common.FieldConstants.ROLE_ID;
import static krungthai.gm.rcm.adm.manage.service.exception.ErrorCode.EC0001;
import static krungthai.gm.rcm.adm.manage.service.exception.ErrorCode.EC0002;


public record UserAccountParamVM(
        @NotNull(errorCode = EC0001, field = ROLE_ID)
        @NumberLong(errorCode = EC0002, field = ROLE_ID)
        Long userId
) {

}
