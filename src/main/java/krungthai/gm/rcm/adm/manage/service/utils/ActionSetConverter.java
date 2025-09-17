package krungthai.gm.rcm.adm.manage.service.utils;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import krungthai.gm.rcm.adm.manage.service.common.enums.Action;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

@Converter(autoApply = true)
public class ActionSetConverter implements AttributeConverter<Set<Action>, String> {

    @Override
    public String convertToDatabaseColumn(Set<Action> attribute) {
        if (attribute == null || attribute.isEmpty()) {
            return null;
        }
        return attribute.stream()
                .map(Action::name)
                .collect(Collectors.joining(","));
    }

    @Override
    public Set<Action> convertToEntityAttribute(String dbData) {
        if (dbData == null || dbData.isEmpty()) {
            return new HashSet<>();
        }
        return Arrays.stream(dbData.split(","))
                .map(Action::valueOf)
                .collect(Collectors.toSet());
    }
}
