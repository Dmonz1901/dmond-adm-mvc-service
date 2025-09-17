package krungthai.gm.rcm.adm.manage.service.validation.constraints;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import krungthai.gm.rcm.adm.manage.service.common.enums.StringRegexKey;
import krungthai.gm.rcm.adm.manage.service.exception.ErrorCode;
import krungthai.gm.rcm.adm.manage.service.validation.validator.StringRegexValidator;

import java.lang.annotation.*;

import static java.lang.annotation.ElementType.*;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

@Target({METHOD, FIELD, ANNOTATION_TYPE, CONSTRUCTOR, PARAMETER, TYPE_USE})
@Retention(RUNTIME)
@Repeatable(StringRegex.List.class)
@Documented
@Constraint(validatedBy = {StringRegexValidator.class})
public @interface StringRegex {

    String message() default "not matches with regex";

    ErrorCode errorCode() default ErrorCode.EC9500;

    String field() default "";

    String description() default "";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

    /**
     * @return regex key for validate
     */
    StringRegexKey regexKey() default StringRegexKey.UNKNOWN;

    @Target({METHOD, FIELD, ANNOTATION_TYPE, CONSTRUCTOR, PARAMETER, TYPE_USE})
    @Retention(RetentionPolicy.RUNTIME)
    @Documented
    @interface List {
        StringRegex[] value();
    }
}
