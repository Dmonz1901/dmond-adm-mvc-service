package krungthai.gm.rcm.adm.manage.service.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.Valid;
import krungthai.gm.rcm.adm.manage.service.validation.constraints.NotNull;

import static krungthai.gm.rcm.adm.manage.service.common.FieldConstants.PAGEABLE;
import static krungthai.gm.rcm.adm.manage.service.exception.ErrorCode.EC0001;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record SearchDTO(
        Object list,

        int totalRecords,

        @Valid
        @NotNull(errorCode = EC0001, field = PAGEABLE)
        PageableDTO pageable
) {

}
