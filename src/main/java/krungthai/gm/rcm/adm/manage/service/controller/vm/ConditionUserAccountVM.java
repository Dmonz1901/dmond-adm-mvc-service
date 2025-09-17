package krungthai.gm.rcm.adm.manage.service.controller.vm;

import krungthai.gm.rcm.adm.manage.service.common.enums.StringRegexKey;
import krungthai.gm.rcm.adm.manage.service.validation.constraints.Size;
import krungthai.gm.rcm.adm.manage.service.validation.constraints.StringRegex;

import static krungthai.gm.rcm.adm.manage.service.common.FieldConstants.*;
import static krungthai.gm.rcm.adm.manage.service.exception.ErrorCode.EC0011;
import static krungthai.gm.rcm.adm.manage.service.exception.ErrorCode.EC0021;

public record ConditionUserAccountVM(

        @Size(max = 50, errorCode = EC0011, field = USERNAME)
        @StringRegex(regexKey = StringRegexKey.STANDARD, errorCode = EC0021, field = USERNAME)
        String username,

        @Size(max = 100, errorCode = EC0011, field = FIRST_NAME_EN)
        @StringRegex(regexKey = StringRegexKey.STANDARD, errorCode = EC0021, field = FIRST_NAME_EN)
        String firstNameEn,

        @Size(max = 100, errorCode = EC0011, field = LAST_NAME_EN)
        @StringRegex(regexKey = StringRegexKey.STANDARD, errorCode = EC0021, field = LAST_NAME_EN)
        String lastNameEn,

        @Size(max = 100, errorCode = EC0011, field = FIRST_NAME_TH)
        @StringRegex(regexKey = StringRegexKey.STANDARD, errorCode = EC0021, field = FIRST_NAME_TH)
        String firstNameTh,

        @Size(max = 100, errorCode = EC0011, field = LAST_NAME_TH)
        @StringRegex(regexKey = StringRegexKey.STANDARD, errorCode = EC0021, field = LAST_NAME_TH)
        String lastNameTh,

        @Size(max = 100, errorCode = EC0011, field = ROLE_CODE)
        @StringRegex(regexKey = StringRegexKey.STANDARD, errorCode = EC0021, field = ROLE_CODE)
        String roleCode,

        Boolean active
) {


}
