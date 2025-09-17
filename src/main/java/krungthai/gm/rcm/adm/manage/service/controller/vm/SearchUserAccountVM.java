package krungthai.gm.rcm.adm.manage.service.controller.vm;

import jakarta.validation.Valid;
import krungthai.gm.rcm.adm.manage.service.dto.PageableDTO;
import krungthai.gm.rcm.adm.manage.service.validation.constraints.NotNull;

import static krungthai.gm.rcm.adm.manage.service.common.FieldConstants.CONDITION;
import static krungthai.gm.rcm.adm.manage.service.common.FieldConstants.PAGEABLE;
import static krungthai.gm.rcm.adm.manage.service.exception.ErrorCode.EC0001;

public record SearchUserAccountVM(
        @Valid
        @NotNull(errorCode = EC0001, field = CONDITION)
        ConditionUserAccountVM condition,

        @Valid
        @NotNull(errorCode = EC0001, field = PAGEABLE)
        PageableDTO pageable
) {

}
