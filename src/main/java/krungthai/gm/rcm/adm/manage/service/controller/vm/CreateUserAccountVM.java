package krungthai.gm.rcm.adm.manage.service.controller.vm;

import krungthai.gm.rcm.adm.manage.service.common.enums.StringRegexKey;
import krungthai.gm.rcm.adm.manage.service.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import static krungthai.gm.rcm.adm.manage.service.common.FieldConstants.ROLE_ID;
import static krungthai.gm.rcm.adm.manage.service.common.FieldConstants.USERNAME;
import static krungthai.gm.rcm.adm.manage.service.exception.ErrorCode.*;

@Getter
@Setter
public class CreateUserAccountVM {

    @NotNull(errorCode = EC0001, field = USERNAME)
    @NotBlank(errorCode = EC0001, field = USERNAME)
    @Size(max = 50, errorCode = EC0011, field = USERNAME)
    @StringRegex(regexKey = StringRegexKey.STANDARD, errorCode = EC0021, field = USERNAME)
    private String username;

    private boolean active;

//    @NotNull(errorCode = EC0001, field = ROLE_ID)
    @NumberLong(errorCode = EC0002, field = ROLE_ID)
    private Long roleId;

}
