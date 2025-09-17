package krungthai.gm.rcm.adm.manage.service.validation;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import krungthai.gm.rcm.adm.manage.service.business.MessageBusiness;
import krungthai.gm.rcm.adm.manage.service.component.ErrorFactory;
import krungthai.gm.rcm.adm.manage.service.exception.Error;
import krungthai.gm.rcm.adm.manage.service.exception.ErrorCode;
import krungthai.gm.rcm.adm.manage.service.validation.constraints.Size;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.format.DateTimeFormatter;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import static java.time.format.DateTimeFormatter.ISO_INSTANT;

@Slf4j
@Component
@RequiredArgsConstructor
public class RequestValidator {

    private final MessageBusiness messageBusiness;

    private final Validator validator;

    public static final DateTimeFormatter REQUEST_DATE_TIME_PARSER = ISO_INSTANT;
    public static final String FIELD_SEPARATOR = ",";

    public Optional<Error> validateRequestBody(Object body, Class<?>... groups) {
        Set<ConstraintViolation<Object>> constraintViolations = validator.validate(body, groups);

        return constraintViolations.stream()
                .map(constraintViolation -> {
                    Map<String, Object> attributes = constraintViolation.getConstraintDescriptor().getAttributes();
                    String field = (String) attributes.get("field");
                    ErrorCode errorCode = (ErrorCode) attributes.get("errorCode");

                    String messageDescription;
                    try {
                        messageDescription = messageBusiness.getMessageDescByCode(errorCode.getCode());
                    } catch (Exception e) {
                        log.warn("Cannot find message for code {}: {}", errorCode.getCode(), e.getMessage());
                        messageDescription = "Validation failed: Message not found for code: " + errorCode.getCode();
                    }

                    String finalMessage;
                    // Custom: ถ้าเป็น Size จะเติม max
                    if (constraintViolation.getConstraintDescriptor().getAnnotation() instanceof Size) {
                        int maxSize = ((Size) constraintViolation.getConstraintDescriptor().getAnnotation()).max();
                        finalMessage = String.format(messageDescription, field, maxSize);
                    } else {
                        String description = (String) attributes.get("description");
                        if (description != null && !description.isEmpty()) {
                            finalMessage = String.format(messageDescription, field, description);
                        } else {
                            finalMessage = String.format(messageDescription, field);
                        }
                    }

                    return ErrorFactory.build(errorCode, field, finalMessage);
                })
                .findAny();
    }
}
