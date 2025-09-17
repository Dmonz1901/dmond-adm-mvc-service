package krungthai.gm.rcm.adm.manage.service.controller.vm;

import krungthai.gm.rcm.adm.manage.service.common.enums.StringRegexKey;
import krungthai.gm.rcm.adm.manage.service.validation.constraints.NotBlank;
import krungthai.gm.rcm.adm.manage.service.validation.constraints.NotNull;
import krungthai.gm.rcm.adm.manage.service.validation.constraints.Size;
import krungthai.gm.rcm.adm.manage.service.validation.constraints.StringRegex;
import lombok.Getter;
import lombok.Setter;

import static krungthai.gm.rcm.adm.manage.service.common.FieldConstants.USERNAME;
import static krungthai.gm.rcm.adm.manage.service.exception.ErrorCode.*;


@Getter
@Setter
public class UsernameVM {

    @NotNull(errorCode = EC0001, field = USERNAME)
    @NotBlank(errorCode = EC0001, field = USERNAME)
    @Size(max = 50, errorCode = EC0011, field = USERNAME)
    @StringRegex(regexKey = StringRegexKey.STANDARD, errorCode = EC0021, field = USERNAME)
    private String username;

}
