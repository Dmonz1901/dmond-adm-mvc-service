package krungthai.gm.rcm.adm.manage.service.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ResponseDTO<T> extends BaseDTO {

    private String topic;

    private String responseMessage;

    private T data;

    public ResponseDTO(T data) {
        this.data = data;
    }

}
