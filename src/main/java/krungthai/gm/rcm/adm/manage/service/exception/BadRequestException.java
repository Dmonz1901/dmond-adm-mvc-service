package krungthai.gm.rcm.adm.manage.service.exception;

import lombok.Getter;

@Getter
public class BadRequestException extends RuntimeException {

    private final transient Error error;

    public BadRequestException(Error error) {
        this.error = error;
    }

}
