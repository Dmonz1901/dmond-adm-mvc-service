package krungthai.gm.rcm.adm.manage.service.validation.validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import krungthai.gm.rcm.adm.manage.service.common.enums.StringRegexKey;
import krungthai.gm.rcm.adm.manage.service.validation.constraints.StringRegex;
import org.apache.commons.lang3.StringUtils;
import org.hibernate.validator.internal.util.logging.Log;
import org.hibernate.validator.internal.util.logging.LoggerFactory;

import java.lang.invoke.MethodHandles;

public class StringRegexValidator implements ConstraintValidator<StringRegex, String> {

    private static final Log LOG = LoggerFactory.make(MethodHandles.lookup());

    private String regex;

    @Override
    public void initialize(StringRegex parameters) {
        StringRegexKey key = parameters.regexKey();
        switch (key) {
            case StringRegexKey.UNKNOWN -> {
                this.regex = null;
            }
            case StringRegexKey.STANDARD -> {
                this.regex = "^$|^[a-zA-Z0-9ก-๙ .,\\-_/()\\[\\]{}!?:%&*+=#^@]+$";
            }
            case StringRegexKey.STANDARD_NO_SPACE -> {
                this.regex = "^[a-zA-Z0-9ก-๙ .,\\-_/()\\[\\]{}!?:%&*+=#^@]+$";
            }
            case StringRegexKey.CODE_SPEACIAL -> {
                this.regex = "^[a-zA-Z0-9_-]+$";
            }
            case StringRegexKey.NUMBER_ONLY -> {
                this.regex = "^\\d+$";
            }
            case StringRegexKey.ENGLISH_ONLY -> {
                this.regex = "^[a-zA-Z]+$";
            }
            case StringRegexKey.ENGLISH_NUMBER_ONLY -> {
                this.regex = "^[a-zA-Z0-9]+$";
            }
            case StringRegexKey.ENGLISH_NUMBER_SPEACIAL_ONLY -> {
                this.regex = "^[a-zA-Z0-9 .,\\-_/()\\[\\]{}!?:%&*+=#^@]+$";
            }
            case StringRegexKey.THAI_ONLY -> {
                this.regex = "^[\\u0E00-\\u0E7F\\s]+$";
            }
            case StringRegexKey.THAI_NUMBER_ONLY -> {
                this.regex = "^[\\u0E00-\\u0E7F\\d\\s]+$";
            }
            case StringRegexKey.THAI_NUMBER_SPEACIAL_ONLY -> {
                this.regex = "^[0-9ก-๙ .,\\-_/()\\[\\]{}!?:%&*+=#^@]+$";
            }
        }
    }

    @Override
    public boolean isValid(String value, ConstraintValidatorContext constraintValidatorContext) {
        // Null values are considered valid (this is customizable based on your needs)
        if (value == null) {
            return true;
        }
        if (StringUtils.isBlank(regex)) {
            return true;
        }
        return value.matches(regex);
    }
}