package com.example.demo.utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * 类转换
 *
 * @author yaochenguang
 */
public class BeanCopyUtil {

    private static final Logger log = LoggerFactory.getLogger(BeanCopyUtil.class);

    public static <T> T copyProperties(Object a, Class<T> tClass) {
        if (a == null) {
            return null;
        }
        T target = null;
        try {
            target = tClass.getDeclaredConstructor().newInstance();
            BeanUtils.copyProperties(a, target);
        } catch (Exception e) {
            log.error("转换属性异常, ", e);
        }
        return target;
    }

    public static <T> List<T> copyPropertiesList(List<?> a, Class<T> tClass) {
        if (a == null) {
            return List.of();
        }
        return a.stream().map(o -> copyProperties(o, tClass)).filter(Objects::nonNull).collect(Collectors.toList());
    }

    public static void copyProperties(Object a, Object b) {
        BeanUtils.copyProperties(a, b);
    }

}
