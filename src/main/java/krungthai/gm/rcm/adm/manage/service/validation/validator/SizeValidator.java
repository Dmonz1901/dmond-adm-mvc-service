package krungthai.gm.rcm.adm.manage.service.validation.validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import krungthai.gm.rcm.adm.manage.service.validation.constraints.Size;
import org.apache.commons.lang3.ObjectUtils;
import org.hibernate.validator.internal.util.logging.Log;
import org.hibernate.validator.internal.util.logging.LoggerFactory;

import java.lang.invoke.MethodHandles;

/**
 * Check that a CharSequence's size is between min and max.
 *
 * @author Hardy Ferentschik
 */
@SuppressWarnings("rawtypes")
// as per the JLS, CharSequence<?> is a subtype of CharSequence, so we need to explicitly reference
// CharSequence here to support having properties defined as CharSequence (see HV-1551)
public class SizeValidator implements ConstraintValidator<Size, CharSequence> {

    private static final Log LOG = LoggerFactory.make(MethodHandles.lookup());

    private int min;
    private int max;

    @Override
    public void initialize(Size parameters) {
        min = parameters.min();
        max = parameters.max();
        validateParameters();
    }

    /**
     * Checks the number of entries in a CharSequence.
     *
     * @param charSequence                 the charSequence to validate
     * @param constraintValidatorContext context in which the constraint is evaluated
     * @return {@code true} if the CharSequence is {@code null} or the number of entries in {@code
     * CharSequence} is between the specified {@code min} and {@code max} values (inclusive), {@code
     * false} otherwise.
     */
    @Override
    public boolean isValid(
            CharSequence charSequence, ConstraintValidatorContext constraintValidatorContext) {
        if (ObjectUtils.isEmpty(charSequence)) {
            return true;
        }
        int length = charSequence.length();
        return length >= min && length <= max;
    }

    private void validateParameters() {
        if (min < 0) {
            throw LOG.getMinCannotBeNegativeException();
        }
        if (max < 0) {
            throw LOG.getMaxCannotBeNegativeException();
        }
        if (max < min) {
            throw LOG.getLengthCannotBeNegativeException();
        }
    }
}
