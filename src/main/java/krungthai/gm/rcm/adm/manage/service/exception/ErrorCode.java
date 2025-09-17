package krungthai.gm.rcm.adm.manage.service.exception;

import lombok.Getter;

@Getter
public enum ErrorCode {

    EC0000("EC0000"), // %s
    EC0001("EC0001"), // %s is required.
    EC0002("EC0002"), // %s format invalid.
    EC0003("EC0003"), // %s already exist.
    EC0004("EC0004"), // %s and %s are already exist.
    EC0005("EC0005"), // %s is not found.
    EC0006("EC0006"), // %s object is null
    EC0007("EC0007"), // Username %s not found on system.
    EC0008("EC0008"), // Authentication Fail with username %s.
    EC0009("EC0009"), // Start date is more %.
    EC0010("EC0010"), // %s not active.
    EC0011("EC0011"), // %s exceeds the maximum size of %s.
    EC0012("EC0012"), //
    EC0013("EC0013"), // %s and %s are not found.
    EC0014("EC0014"), // %s invalid format date (%s).
    EC0015("EC0015"), //
    EC0016("EC0016"), // %s must be in the format %s.
    EC0017("EC0017"), // %s must be greater than %s.
    EC0018("EC0018"), // %s have been reservation.
    EC0019("EC0019"), // Invalid format for field %s by transId %s.
    EC0020("EC0020"), // Default menu id %s is invalid: missing menu id or VIEW permission.
    EC0021("EC0021"), // %s doesn't match the specified format.
    EC0022("EC0022"), // %s not found in AD.

    EC8001("EC8001"), // Duplicate Key.
    EC8002("EC8002"), // Duplicate Sort.
    EC8003("EC8003"), // Not Found.
    EC8004("EC8004"), // Invalid Request.
    EC8005("EC8005"), // Invalid Validate.
    EC8006("EC8006"), // Database Access Error.
    EC8007("EC8007"), // Unable to Access External API.
    EC8008("EC8008"), // External server error.
    EC8009("EC8009"), // Reservation.
    EC8010("EC8010"), // Connect Redis Fail.
    EC8011("EC8011"), // Access Denied.
    EC8012("EC8012"), // Authentication Fail.
    EC8013("EC8013"), // No Permission To Access.
    EC8017("EC8017"), // Decrypt Error.

    EC9997("EC9997"), // Error Exception
    EC9998("EC9998"), // Unhandled error

    EC9400("EC9400"), // Bad Request
    EC9401("EC9401"), // Unauthorized
    EC9403("EC9403"), // Forbidden
    EC9404("EC9404"), // Not Found
    EC9408("EC9408"), // Request Timeout
    EC9409("EC9409"), // Conflict
    EC9422("EC9422"), // Unprocessable Entity
    EC9500("EC9500"), // Internal Server Error
    EC9502("EC9502"), // Bad Gateway
    EC9503("EC9503"), // Service Unavailable
    EC9504("EC9504"); // Gateway Timeout

    private final String code;

    ErrorCode(String code) {
        this.code = code;
    }
}
