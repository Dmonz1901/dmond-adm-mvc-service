package krungthai.gm.rcm.adm.manage.service.utils;


import krungthai.gm.rcm.adm.manage.service.component.ErrorFactory;
import krungthai.gm.rcm.adm.manage.service.dto.SortDTO;
import krungthai.gm.rcm.adm.manage.service.exception.ErrorCode;
import krungthai.gm.rcm.adm.manage.service.exception.ErrorException;

import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static krungthai.gm.rcm.adm.manage.service.common.FieldConstants.ORDER_BY;


public class ValidatorUtils {
    public static void validateSortFields(List<SortDTO> sortList, Class<? extends Enum<?>> enumClass) throws ErrorException {
        Set<String> allowedFields = Arrays.stream(enumClass.getEnumConstants())
                .map(e -> {
                    try {
                        Method method = e.getClass().getMethod("getValue");
                        return (String) method.invoke(e);
                    } catch (Exception ex) {
                        throw new RuntimeException("Enum class must have getValue()", ex);
                    }
                })
                .collect(Collectors.toSet());

        for (SortDTO sort : sortList) {
            if (!allowedFields.contains(sort.orderBy())) {
                throw new ErrorException(ErrorFactory.build(ErrorCode.EC0005
                        , ORDER_BY)
                        , ErrorCode.EC8005);
            }
        }
    }
}
