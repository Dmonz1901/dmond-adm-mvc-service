package krungthai.gm.rcm.adm.manage.service.controller.vm;

import krungthai.gm.rcm.adm.manage.service.common.enums.StringRegexKey;
import krungthai.gm.rcm.adm.manage.service.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import static krungthai.gm.rcm.adm.manage.service.common.FieldConstants.*;
import static krungthai.gm.rcm.adm.manage.service.exception.ErrorCode.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CreateRoleVM {

    @NotNull(errorCode = EC0001, field = ROLE_CODE)
    @NotBlank(errorCode = EC0001, field = ROLE_CODE)
    @Size(max = 100, errorCode = EC0011, field = ROLE_CODE)
    @StringRegex(regexKey = StringRegexKey.CODE_SPEACIAL, errorCode = EC0021, field = ROLE_CODE)
    private String roleCode;

    @NotNull(errorCode = EC0001, field = ROLE_NAME)
    @NotBlank(errorCode = EC0001, field = ROLE_NAME)
    @Size(max = 150, errorCode = EC0011, field = ROLE_NAME)
    @StringRegex(regexKey = StringRegexKey.STANDARD, errorCode = EC0021, field = ROLE_NAME)
    private String roleName;

    @NotNull(errorCode = EC0001, field = DEFAULT_MENU_ID)
    @NumberLong(errorCode = EC0002, field = DEFAULT_MENU_ID)
    private Long defaultMenuId;

    @NotNull(errorCode = EC0001, field = ACTIVE)
    private Boolean active = true;

}