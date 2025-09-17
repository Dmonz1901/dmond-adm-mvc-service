package krungthai.gm.rcm.adm.manage.service.exception;

import lombok.Getter;
import lombok.Setter;

import java.io.Serial;

@Getter
@Setter
public class GMRException extends RuntimeException {
    /**
     *
     */
    @Serial
    private static final long serialVersionUID = -2774820486184260413L;
    private String code;
    private Error error;

    public GMRException(String message) {
        super(message);
        this.error = new Error();  // Ensure error is initialized
    }

    public GMRException(Error error) {
        super(error.getDesc());
        this.error = new Error();
        this.error.setCode(error.getCode());
        this.error.setDesc(error.getDesc());
    }

    public GMRException(Error error, String message) {
        super(message);
        this.error = new Error();
        this.error.setCode(error.getCode());
        this.error.setDesc(error.getDesc());
    }

    public GMRException(ErrorCode errorCode) {
        this.setCode(errorCode.getCode());
        this.error = new Error();  // Ensure error is initialized
    }

    public GMRException(ErrorCode errorCode, String message) {
        super(message);
        this.setCode(errorCode.getCode());
        this.error = new Error();  // Ensure error is initialized
    }
}
