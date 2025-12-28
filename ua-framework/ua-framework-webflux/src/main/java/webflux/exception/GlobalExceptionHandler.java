package webflux.exception;


import com.google.common.base.Joiner;
import com.myss.commons.enums.ResultCode;
import com.myss.commons.model.vo.R;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.BindException;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.support.WebExchangeBindException;
import org.springframework.web.multipart.MaxUploadSizeExceededException;
import org.springframework.web.multipart.MultipartException;
import org.springframework.web.reactive.resource.NoResourceFoundException;

import java.util.List;


/**
 * 全局异常处理器
 */
@RestControllerAdvice
//        (basePackages = {
////        "com.myss.**.controller"
////        "com.myss.video.controller",
////        "com.myss.system.controller",
////        "com.myss.search.controller",
//})
@Slf4j
public class GlobalExceptionHandler {

    /**
     * 参数统一校验异常
     *
     * @param e 异常
     * @return {@link R }<{@link String }>
     */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public R<String> paramExceptionHandler(HttpMessageNotReadableException e) {
        return R.error(ResultCode.PARAMETER_ERROR, e.getMessage());
    }

    /**
     * 最大上传大小超出例外
     *
     * @param exception 例外
     * @return {@link R }<{@link String }>
     */
    @ExceptionHandler(value = MaxUploadSizeExceededException.class)
    public R<String> maxUploadSizeExceededException(MaxUploadSizeExceededException exception) {


        return R.error(ResultCode.FILE_TOO_LARGE, exception.getMessage());
    }

    /**
     * 文件上传异常处理程序
     *
     * @param exception 例外
     * @return {@link R }<{@link String }>
     */
    @ExceptionHandler(value = MultipartException.class)
    public R<String> fileUploadExceptionHandler(MultipartException exception) {

        Throwable rootCause = exception.getRootCause();
        if (rootCause instanceof MaxUploadSizeExceededException) {

            return R.error(ResultCode.FILE_TOO_LARGE, exception.getMessage());
        }
        return R.error(ResultCode.ERROR);
    }

    /**
     * 预期异常
     *
     * @param e 自定义异常
     * @return {@link R }<{@link String }>
     */
    @ExceptionHandler(CustomException.class)
    public R<String> customException(CustomException e) {
        return R.error(e.getResultCode());
    }

    /**
     * 非预期异常
     *
     * @param e 异常
     * @return {@link R }<{@link String }>
     */
    @ExceptionHandler(NoResourceFoundException.class)
    public R<String> noResourceFoundException(NoResourceFoundException e) {
        log.error(e.getMessage());
        return R.error(ResultCode.NO_STATIC_RESOURCE);
    }

    /**
     * WebFlux 自定义验证异常
     *
     * @param e 异常
     * @return {@link R }<{@link String }>
     */
    @ExceptionHandler(WebExchangeBindException.class)
    public R<String> webExchangeBindException(WebExchangeBindException e) {
        log.error(e.getMessage());
        final List<String> list = e.getAllErrors()
                .stream()
                .map(ObjectError::getDefaultMessage)
                .toList();
        final String message = Joiner.on(";")
                .join(list);
        return R.error(ResultCode.DATA_ERROR, message);
    }

    /**
     * Web 自定义验证异常
     *
     * @param e e
     * @return {@link R }<{@link ? }>
     */
    @ExceptionHandler(BindException.class)
    public R<?> handleBindException(final BindException e) {
        log.error(e.getMessage(), e);
        final List<String> list = e.getAllErrors()
                .stream()
                .map(ObjectError::getDefaultMessage)
                .toList();
        final String message = Joiner.on(";")
                .join(list);
        return R.error(ResultCode.DATA_ERROR, message);
    }

    /**
     * 非预期异常
     *
     * @param e 异常
     * @return {@link R }<{@link String }>
     */
    @ExceptionHandler(Exception.class)
    public R<String> exception(Exception e) {
        log.error(e.getMessage());
        return R.error(ResultCode.ERROR,e.getLocalizedMessage());
    }
}
