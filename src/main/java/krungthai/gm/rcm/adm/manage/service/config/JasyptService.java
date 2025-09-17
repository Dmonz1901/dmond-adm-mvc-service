package krungthai.gm.rcm.adm.manage.service.config;

import krungthai.gm.rcm.adm.manage.service.component.ErrorFactory;
import krungthai.gm.rcm.adm.manage.service.exception.ErrorCode;
import krungthai.gm.rcm.adm.manage.service.exception.ErrorException;
import lombok.RequiredArgsConstructor;
import org.jasypt.encryption.StringEncryptor;
import org.jasypt.exceptions.EncryptionOperationNotPossibleException;
import org.springframework.stereotype.Service;

import static krungthai.gm.rcm.adm.manage.service.exception.ErrorCode.EC8017;

@Service
@RequiredArgsConstructor
public class JasyptService {

    private final StringEncryptor stringEncryptor;

    public String encrypt(String plainText) {
        return stringEncryptor.encrypt(plainText);
    }

    public String decrypt(String encryptedText) throws ErrorException {
        try {
            return stringEncryptor.decrypt(encryptedText);
        } catch (EncryptionOperationNotPossibleException e) {
            throw new ErrorException(ErrorFactory.build(ErrorCode.EC0000
                    , "Decryption failed for the provided text => " + e.getMessage()), EC8017);
        }
    }

}
