package com.cennavi.core.exception;


import com.cennavi.core.common.ResponseUtils;
import com.cennavi.core.common.ResultObj;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import jakarta.servlet.http.HttpServletRequest;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {
    
    /**
     * 处理静态资源找不到的异常（如 favicon.ico）
     */
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @ExceptionHandler(NoResourceFoundException.class)
    public void handleNoResourceFoundException(NoResourceFoundException e, HttpServletRequest request) {
        // 对于 favicon.ico 等静态资源找不到的情况，直接返回 204 No Content
        if (e.getResourcePath() != null && e.getResourcePath().contains("favicon.ico")) {
            log.debug("favicon.ico 未找到，已忽略请求：{}", e.getResourcePath());
        } else {
            log.warn("静态资源未找到：{} url = {}", e.getResourcePath(), getRequestUrl(request));
        }
    }
    
    @ExceptionHandler(value = Exception.class)
    public ResultObj handler(HttpServletRequest request, Exception e) {
        if (e instanceof AuthException) {
            AuthException authException = (AuthException) e;
            log.error("【认证异常】: err = {} url = {}", e.getMessage(), getRequestUrl(request));
            return ResponseUtils.error(authException.getCode(), e.getMessage());
        } else if (e instanceof GlobalException) {
            GlobalException globalException = (GlobalException) e;
            log.error("【全局自定义异常】: err = {} url = {}", e.getMessage(), getRequestUrl(request));
            return ResponseUtils.error(globalException.getCode(), e.getMessage());
        } else {
            e.printStackTrace();
            log.error("【未捕获异常】: err = {} url = {}", e.getMessage(), getRequestUrl(request));
            return ResponseUtils.error(e.getMessage());
        }
    }

    /**
     * 获取请求完整url
     */
    public static String getRequestUrl(HttpServletRequest request) {
        StringBuffer baseUrlBuffer = request.getRequestURL();
        Map<String, String[]> requestParams = request.getParameterMap();
        if (requestParams.size() > 0) {
            baseUrlBuffer.append("?");
            for (String key : requestParams.keySet()) {
                String[] values = requestParams.get(key);
                for (String value : values) {
                    baseUrlBuffer.append(key);
                    baseUrlBuffer.append("=");
                    baseUrlBuffer.append(value);
                }
                baseUrlBuffer.append("&");
            }
        }
        if (baseUrlBuffer.lastIndexOf("&") > -1) {
            baseUrlBuffer.deleteCharAt(baseUrlBuffer.lastIndexOf("&"));
        }
        return baseUrlBuffer.toString();
    }

    /**
     * 获取请求参数中所有的信息
     *
     * @param request
     * @return
     */
    public static Map<String, String> getAllRequestParam(
            final HttpServletRequest request) {
        Map<String, String> res = new HashMap<String, String>();
        Enumeration<?> temp = request.getParameterNames();
        if (null != temp) {
            while (temp.hasMoreElements()) {
                String en = (String) temp.nextElement();
                String value = request.getParameter(en);
                res.put(en, value);
                // 在报文上送时，如果字段的值为空，则不上送<下面的处理为在获取所有参数数据时，判断若值为空，则删除这个字段>
                if (res.get(en) == null || "".equals(res.get(en))) {
                    // System.out.println("======为空的字段名===="+en);
                    res.remove(en);
                }
            }
        }
        return res;
    }
}
