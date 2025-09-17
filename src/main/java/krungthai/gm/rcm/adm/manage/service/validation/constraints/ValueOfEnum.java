package krungthai.gm.rcm.adm.manage.service.validation.constraints;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import krungthai.gm.rcm.adm.manage.service.exception.ErrorCode;
import krungthai.gm.rcm.adm.manage.service.validation.validator.ValueOfEnumValidator;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.*;
import static java.lang.annotation.RetentionPolicy.RUNTIME;
import static krungthai.gm.rcm.adm.manage.service.exception.ErrorCode.EC9500;

@Target({METHOD, FIELD, ANNOTATION_TYPE, CONSTRUCTOR, PARAMETER, TYPE_USE})
@Retention(RUNTIME)
@Documented
@Constraint(validatedBy = ValueOfEnumValidator.class)
public @interface ValueOfEnum {
    Class<? extends Enum<?>> enumClass();

    String message() default "must be any of enum {enumClass}";

    ErrorCode errorCode() default EC9500;

    String field() default "";

    String description() default "";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
