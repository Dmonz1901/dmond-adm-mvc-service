package krungthai.gm.rcm.adm.manage.service.validation.validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import krungthai.gm.rcm.adm.manage.service.validation.constraints.NumberLong;
import org.hibernate.validator.internal.util.logging.Log;
import org.hibernate.validator.internal.util.logging.LoggerFactory;

import java.lang.invoke.MethodHandles;

public class NumberLongValidator implements ConstraintValidator<NumberLong, Long> {

    private static final Log LOG = LoggerFactory.make(MethodHandles.lookup());

    private long min;
    private long max;

    @Override
    public void initialize(NumberLong parameters) {
        min = parameters.min();
        max = parameters.max();
        validateParameters();
    }

    @Override
    public boolean isValid(
            Long value, ConstraintValidatorContext constraintValidatorContext) {
        if (value == null) {
            return true;
        }
        return value >= min && value <= max;
    }

    private void validateParameters() {
        if (max < min) {
            throw LOG.getLengthCannotBeNegativeException();
        }
    }
}
