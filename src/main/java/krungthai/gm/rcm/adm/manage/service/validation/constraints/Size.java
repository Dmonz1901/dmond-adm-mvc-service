package krungthai.gm.rcm.adm.manage.service.validation.constraints;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import krungthai.gm.rcm.adm.manage.service.exception.ErrorCode;
import krungthai.gm.rcm.adm.manage.service.validation.validator.SizeValidator;

import java.lang.annotation.Documented;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.*;
import static java.lang.annotation.RetentionPolicy.RUNTIME;
import static krungthai.gm.rcm.adm.manage.service.exception.ErrorCode.EC9500;

/**
 * The annotated element size must be between the specified boundaries (included).
 *
 * <p>Supported types are:
 *
 * <ul>
 *   <li>{@code CharSequence} (length of character sequence is evaluated)
 *   <li>{@code Collection} (collection size is evaluated)
 *   <li>{@code Map} (map size is evaluated)
 *   <li>Array (array length is evaluated)
 * </ul>
 *
 * <p>{@code null} elements are considered valid.
 *
 * @author Emmanuel Bernard
 */
@Target({METHOD, FIELD, ANNOTATION_TYPE, CONSTRUCTOR, PARAMETER, TYPE_USE})
@Retention(RUNTIME)
@Repeatable(Size.List.class)
@Documented
@Constraint(validatedBy = {SizeValidator.class})
public @interface Size {

    String message() default "{krungthai.gm.rcm.common.service.validation.constraints.Size.message}";

    ErrorCode errorCode() default EC9500;

    String field() default "";

    String description() default "";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

    /**
     * @return size the element must be higher or equal to
     */
    int min() default 0;

    /**
     * @return size the element must be lower or equal to
     */
    int max() default Integer.MAX_VALUE;

    /**
     * element.
     */
    @Target({METHOD, FIELD, ANNOTATION_TYPE, CONSTRUCTOR, PARAMETER, TYPE_USE})
    @Retention(RUNTIME)
    @Documented
    @interface List {

        Size[] value();
    }
}
