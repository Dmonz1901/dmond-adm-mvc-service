package krungthai.gm.rcm.adm.manage.service.validation.constraints;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import krungthai.gm.rcm.adm.manage.service.exception.ErrorCode;
import krungthai.gm.rcm.adm.manage.service.validation.validator.NotBlankValidator;

import java.lang.annotation.Documented;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.*;
import static java.lang.annotation.RetentionPolicy.RUNTIME;
import static krungthai.gm.rcm.adm.manage.service.exception.ErrorCode.EC9500;

/**
 * The annotated element must not be {@code null} and must contain at least one non-whitespace
 * character. Accepts {@code CharSequence}.
 *
 * @author Hardy Ferentschik
 * @see Character#isWhitespace(char)
 * @since 2.0
 */
@Documented
@Constraint(validatedBy = {NotBlankValidator.class})
@Target({METHOD, FIELD, ANNOTATION_TYPE, CONSTRUCTOR, PARAMETER, TYPE_USE})
@Retention(RUNTIME)
@Repeatable(NotBlank.List.class)
public @interface NotBlank {

    String message() default "{javax.validation.constraints.NotBlank.message}";

    ErrorCode errorCode() default EC9500;

    String field() default "";

    String description() default "";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

    /**
     * Defines several {@code @NotBlank} constraints on the same element.
     */
    @Target({METHOD, FIELD, ANNOTATION_TYPE, CONSTRUCTOR, PARAMETER, TYPE_USE})
    @Retention(RUNTIME)
    @Documented
    @interface List {

        NotBlank[] value();
    }
}
