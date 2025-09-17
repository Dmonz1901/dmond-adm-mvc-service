package krungthai.gm.rcm.adm.manage.service.dto;

import krungthai.gm.rcm.adm.manage.service.common.enums.OrderDirection;
import krungthai.gm.rcm.adm.manage.service.common.enums.StringRegexKey;
import krungthai.gm.rcm.adm.manage.service.validation.constraints.*;

import static krungthai.gm.rcm.adm.manage.service.common.FieldConstants.ORDER_BY;
import static krungthai.gm.rcm.adm.manage.service.common.FieldConstants.ORDER_DIRECTION;
import static krungthai.gm.rcm.adm.manage.service.exception.ErrorCode.*;

public record SortDTO(
        @NotNull(errorCode = EC0001, field = ORDER_BY)
        @NotBlank(errorCode = EC0001, field = ORDER_BY)
        @Size(max = 100, errorCode = EC0011, field = ORDER_BY)
        @StringRegex(regexKey = StringRegexKey.CODE_SPEACIAL, errorCode = EC0021, field = ORDER_BY)
        String orderBy,

        @NotNull(errorCode = EC0001, field = ORDER_DIRECTION)
        @NotBlank(errorCode = EC0001, field = ORDER_DIRECTION)
        @ValueOfEnum(enumClass = OrderDirection.class, errorCode = EC0002, field = ORDER_DIRECTION)
        String orderDirection
) {
}
