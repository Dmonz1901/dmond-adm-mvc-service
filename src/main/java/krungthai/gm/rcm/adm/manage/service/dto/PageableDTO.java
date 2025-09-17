package krungthai.gm.rcm.adm.manage.service.dto;

import jakarta.validation.Valid;
import krungthai.gm.rcm.adm.manage.service.validation.constraints.NotNull;
import krungthai.gm.rcm.adm.manage.service.validation.constraints.NumberInteger;

import java.util.List;

import static krungthai.gm.rcm.adm.manage.service.common.FieldConstants.*;
import static krungthai.gm.rcm.adm.manage.service.exception.ErrorCode.EC0001;
import static krungthai.gm.rcm.adm.manage.service.exception.ErrorCode.EC0002;

public record PageableDTO(
        @NotNull(errorCode = EC0001, field = ROW_PER_PAGE)
        @NumberInteger(errorCode = EC0002, max = 100, field = ROW_PER_PAGE)
        int rowPerPage,

        @NotNull(errorCode = EC0001, field = CURRENT_PAGE)
        @NumberInteger(errorCode = EC0002, max = 9999, field = CURRENT_PAGE)
        int currentPage,

        @Valid
        @NotNull(errorCode = EC0001, field = SORT)
        List<SortDTO> sort
) {
}
