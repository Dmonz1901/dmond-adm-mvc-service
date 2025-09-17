package krungthai.gm.rcm.adm.manage.service.handler;

import lombok.extern.slf4j.Slf4j;
import org.springframework.aop.interceptor.AsyncUncaughtExceptionHandler;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;

@Slf4j
@Component
public class CustomAsyncExceptionHandler implements AsyncUncaughtExceptionHandler {

    @Override
    public void handleUncaughtException(Throwable throwable, Method method, Object... params) {
        // Custom logic for handling exceptions
        log.error("Exception occurred in async method: {}", method.getName());
        throwable.printStackTrace();
    }
}
