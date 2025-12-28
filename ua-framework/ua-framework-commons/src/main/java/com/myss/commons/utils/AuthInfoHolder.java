package com.myss.commons.utils;


import com.myss.commons.model.bo.AuthInfo;

/**
 * ThreadLocal工具类
 */
public class AuthInfoHolder {

    /**
     * 创建 ThreadLocal
     */
    private static final ThreadLocal<AuthInfo> threadLocal = new ThreadLocal<>();

    private AuthInfoHolder() {
        throw new IllegalStateException("AuthInfoHolder class");
    }

    /**
     * 获取线程中的用户
     *
     * @return {@link AuthInfo}
     */
    public static AuthInfo getAuthInfo() {
        return threadLocal.get();
    }

    /**
     * 设置当前线程中的用户
     *
     * @param authInfo 身份验证信息
     */
    public static void setAuthInfo(AuthInfo authInfo) {
        threadLocal.set(authInfo);
    }

    /**
     * 获取线程中的用户 id
     *
     * @return {@link Long}
     */
    public static Long getUserId() {
        return threadLocal.get()
                .getUid();
    }


    /**
     * 获取线程中的企业 id
     *
     * @return {@link Long}
     */
    public static Long getCompanyId() {
        if (threadLocal.get() != null) {
            return threadLocal.get()
                    .getCompanyId();
        } else {
            return null;
        }
    }

    /**
     * 移除当前线程的用户
     */
    public static void remove() {
        threadLocal.remove();
    }

}
