package krungthai.gm.rcm.adm.manage.service.validation.constraints;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import krungthai.gm.rcm.adm.manage.service.exception.ErrorCode;
import krungthai.gm.rcm.adm.manage.service.validation.validator.NumberLongValidator;

import java.lang.annotation.*;

import static java.lang.annotation.ElementType.*;
import static krungthai.gm.rcm.adm.manage.service.exception.ErrorCode.EC9500;

@Target({METHOD, FIELD, ANNOTATION_TYPE, CONSTRUCTOR, PARAMETER, TYPE_USE})
@Retention(RetentionPolicy.RUNTIME)
@Repeatable(NumberLong.List.class)
@Documented
@Constraint(validatedBy = {NumberLongValidator.class})
public @interface NumberLong {

    long min() default 0;

    long max() default Long.MAX_VALUE;

    String message() default "must contains only digits and length between {min} and {max}";

    ErrorCode errorCode() default EC9500;

    String field() default "";

    String description() default "";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

    @Target({METHOD, FIELD, ANNOTATION_TYPE, CONSTRUCTOR, PARAMETER, TYPE_USE})
    @Retention(RetentionPolicy.RUNTIME)
    @Documented
    @interface List {
        NumberLong[] value();
    }
}
