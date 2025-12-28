package com.myss.commons.constants;

/**
 * 默认常量
 */
public final class Constants {
    /**
     * 有效载荷
     */
    public static final String PAYLOAD = "payload";

    private Constants() {
        throw new IllegalStateException("Constants Class Illegal");
    }

    /**
     * 正则表达式
     */
    public static final class Regexps {
        /**
         * 电话
         */
        public static final String PHONE = "^[1][3,4,5,6,7,8,9][0-9]{9}$";

        private Regexps() {
            throw new IllegalStateException("Constants Regexps Class Illegal");
        }

    }


    public static final class IndexNames {
        /**
         * 文件索引库
         */
        public static final String FILE = "file";

        private IndexNames() {
            throw new IllegalStateException("Constants IndexNames Class Illegal");
        }

    }

    public static final class Analyzer {
        /**
         * 将文本做最粗粒度的拆分
         */
        public static final String IK_SMART = "ik_smart";
        /**
         * 将文本做最细粒度的拆分
         */
        public static final String IK_MAX_WORD = "ik_max_word";

        private Analyzer() {
            throw new IllegalStateException("Constants Analyzer Class Illegal");
        }

    }

    public static final class User {
        /**
         * 用户 accessToken 的 key
         */
        public static final String USER_ID = "USER_ID:";

        private User() {
            throw new IllegalStateException("Constants User Class Illegal");
        }
    }


    public static final class Auth {
        /**
         * 用户 accessToken 的 key
         */
        public static final String AUTH_INFO_KEY = "AUTH_INFO_KEY:";

        private Auth() {
            throw new IllegalStateException("Constants Auth Class Illegal");
        }
    }
}
