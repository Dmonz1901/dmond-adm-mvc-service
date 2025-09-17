package krungthai.gm.rcm.adm.manage.service.dto;

import krungthai.gm.rcm.adm.manage.service.common.GMRConstants;
import krungthai.gm.rcm.adm.manage.service.utils.DateTimeUtils;
import lombok.Getter;
import lombok.Setter;
import org.slf4j.MDC;

import static krungthai.gm.rcm.adm.manage.service.common.GMRConstants.GEN_UUID;

@Getter
@Setter
public class BaseDTO {

    private long responseDateTime = DateTimeUtils.getLongDate();

    private String status = GMRConstants.SUCCESS;

    private String responseCode = "200";

    private String responseId = MDC.get(GEN_UUID);

}
