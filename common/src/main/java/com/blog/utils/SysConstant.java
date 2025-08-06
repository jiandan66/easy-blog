package com.blog.utils;

/**
 * @Description: 系统常量
 * @Author: hwk
 * @Date: 2024-07-04 11:07
 * @Version: 1.0
 **/
public class SysConstant {
    /**
     * 超级管理员类型 0超级管理员 1普通用户
     */
    public static final Integer SUPER_ADMIN = 0;
    public static final Integer USER = 1;
    public static final String DOMAIN = "shortLink";
    public static final String SHORT_LINK_LENGTH = "shortLinkLength";
    /**
     * 默认密码
     */
    public static final String USER_PASSWORD = "123456";
    /**
     * 默认密码字典值key
     */
    public static final String USER_PASSWORD_KEY = "USER_PASSWORD_KEY";
    /**
     * 账户状态0正常1冻结
     */
    public static final Integer USER_STATUS_SUS = 0;
    public static final Integer USER_STATUS_ERR = 1;
    public static final Integer STR_ZERO = 0;
    /**
     * 重推次数
     */
    public static final Integer SUBMIT_NUM = 3;

    public static final String PUBLICKEY = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAuGgaJhpGAMqn/76ziUVLNrwq0/4a6Cumcp3Sd5pBJIcf/6Mn5yZNeFoMD7hnW2jsEDO5NydjVH+HfJVNUBO0s9ndGWvsfB03Flo4lhxms1y/ii4gQZKsps8OPTntxm1xtidzjV8VjICMo+y1k2H1nfGC37A1XIYD1wH6InYI5yQFGm5yI38hFbD4YEaUZdGegeDNRTqDYaHf6rQOD7z7ga1/usKumvUQCyGrg0f5EsccQ/QaEVzrDs4gBJIZptSQKUx5Bk6QOlCfqMuoxq52DNc12OmFyKPcnH56U/uqqUBLjsxgnxNucHxFQJ5qsidlvp9BbmjDI0JSHdYHm6fgCQIDAQAB";
    public static final String PRIVATEKEY = "MIIEvQIBADANBgkqhkiG9w0BAQEFAASCBKcwggSjAgEAAoIBAQC4aBomGkYAyqf/vrOJRUs2vCrT/hroK6ZyndJ3mkEkhx//oyfnJk14WgwPuGdbaOwQM7k3J2NUf4d8lU1QE7Sz2d0Za+x8HTcWWjiWHGazXL+KLiBBkqymzw49Oe3GbXG2J3ONXxWMgIyj7LWTYfWd8YLfsDVchgPXAfoidgjnJAUabnIjfyEVsPhgRpRl0Z6B4M1FOoNhod/qtA4PvPuBrX+6wq6a9RALIauDR/kSxxxD9BoRXOsOziAEkhmm1JApTHkGTpA6UJ+oy6jGrnYM1zXY6YXIo9ycfnpT+6qpQEuOzGCfE25wfEVAnmqyJ2W+n0FuaMMjQlId1gebp+AJAgMBAAECggEAT3EBetKsv6COWT2FSKiia1UKukLowoYzcYMN7Vp1n8/aeB2IjirRCvz33znYxOdhcuVlcB42y2sZKhGDufCTUzuS5WW5/gnz9lwtrnVTxQc6uMOAP995I29lufift3DkoM1EGW4R8XJbpC7QVkrILh+h+s2FX3OYaeK/KGNjGHePXMVi9tbBOlW84TpM3tIaForWnHKPVuOC3mCaLhDqAWlIP57PuZBLZX1WOkFDVF/tzdbRxE6RF0uJqZGZ8vUOJ3fgfl7mSEL6uFSTG8QQpGOTSLYWFQduqjJQmPD6Dua20D9hx7h3TRMSQuw5Iet1lBp7REaAii7Bup/ru1GlUQKBgQDohOLOc/MQVycbT6aCWNcFAQu+VzcK8f9UQ6dr/5s+OGcUCmnHkQjfkIV84NFGm8jT8dVsab95x9/L12AbgkLJ35FhYbN+h7qWtesJpVd205AGom5v92b6xFNCvxcWCTsbBVlH84H5A3LOKzKr4AXnsgPRRxB7zsBa2+q3/9r6VQKBgQDLB2g5eikqqHpUQZsSz676cjK5I/Q4lFBereHEMhtDvmoMsMgvANrjndSOiQHLfC1wwSKuPjQTXgLJBvb34+2JIfhQ2NSWOa3PUpTJdCtC3MngOVxihsourQa7VCMp7he52E6ZjacQ7U9mJVRsbI1qy0anjsdfx1f5uryHbOQq5QKBgD0R8fQhlhybl2Tf9a7UoJzq2mfCxm00hEhggI+oEeE0tTYZShElcbwuXDEhZzXxYrzwDosr9yOIMKp8RfzTqLEW7Ds0iw1XntVIsJPW/nLyPCjR7smvpDeG6wtj3y9le0WskPeJ6IA7vKKTy/pCm6pwIfqMfLLX6cOzcSGkrKIFAoGAJe2NT+d9V0XADItw/9OieZDp3uJTllpGpVlQasl9hGtG/nXr/7PmME1kzvfTSQM6rey2oNxn+BJA7PMLIgYHcu3QqLHJDQNbb/aaawPzrPr4D5ZHpvRNQuj57/bo1sVu0z4QeOkYg7YBdjCVE+g3hvLQkS7AGilwSuvSmm4CNe0CgYEAjvgpx8PAyVvPheyEqEQZOg/xuxHpxrmhR3/iOWShb1fBS/4cbteFqq+7JTZe0/Yh1koJSoVlzjQK84s2a7IIPl/5nr0LSYGZf2DgXOImRui014vA/dJj5UfIBL1zezDf9begIoWolVAZ8O8NmV0QoIX37coEznXYfe7LRiTRNoY=";

    /**
     * 过期时间
     */
    public static final Long EXPIRE_TIME = 60 * 60 * 24 * 7L;
    /**
     * 默认过期时间数据字典key
     */
    public static final String LOGIN_EXPIRE_TIME = "LOGIN_EXPIRE_TIME";
    /**
     * 短信
     */
    public static final String SMS = "sms";
    /**
     * 自动外呼
     */
    public static final String AUTO_OUT = "AUTO_OUT";


    /**
     * 菜单类型
     */
    public enum MenuType {
        /**
         * 目录
         */
        CATALOG(0),
        /**
         * 菜单
         */
        MENU(1),
        /**
         * 按钮
         */
        BUTTON(2);

        private int value;

        MenuType(int value) {
            this.value = value;
        }

        public int getValue() {
            return value;
        }
    }

    /**
     * 外呼工单状态码
     */
    public enum outboundWorkOrderCode {
        /**
         * 待呼出
         */
        PENDING("1"),
        /**
         * 挂单
         */
        PENDING_ORDER("2"),
        /**
         * 进行中
         */
        UNDERWAY("3"),
        /**
         * 已完结
         */
        FINISHED("4");

        private String value;

        outboundWorkOrderCode(String value) {
            this.value = value;
        }

        public String getValue() {
            return value;
        }
    }

    /**
     * 呼出状态
     */
    public enum outgoingCallStatus {
        /**
         * 未呼出
         */
        UNNAMED("1"),
        /**
         * 接通
         */
        CONNECT("2"),
        /**
         * 未接
         */
        MISSED("3"),
        /**
         * 挂断
         */
        HANG_UP("4");

        private String value;

        outgoingCallStatus(String value) {
            this.value = value;
        }

        public String getValue() {
            return value;
        }
    }

    /**
     * 联电状态
     */
    public enum userOldNumState {
        /**
         * 空号
         */
        NULL("0"),
        /**
         * 实号
         */
        REAL_SIGN("1"),
        /**
         * 停机
         */
        HALT("2"),
        /**
         * 库无
         */
        NOT("3"),
        /**
         * 沉默
         */
        SILENCE("4"),
        /**
         * 风险
         */
        RISK("5");

        private String value;

        userOldNumState(String value) {
            this.value = value;
        }

        public String getValue() {
            return value;
        }
    }

    /**
     * 营销策略状态
     */
    public enum saleStrategy {
        /**
         * 失败挽回
         */
        SBWH("1"),
        /**
         * 成功通知
         */
        CGTZ("2"),
        /**
         * 未发转化
         */
        WFZH("3"),
        /**
         * 发货通知
         */
        FHTZ("4"),
        /**
         * 派送-用户
         */
        PSYH("5"),
        /**
         * 派送-小哥
         */
        PSXG("6"),
        /**
         * 拒收回访
         */
        JSHF("7"),
        /**
         * 促进激活
         */
        CJJH("8"),
        /**
         * 促进充值
         */
        CJCZ("9"),
        /**
         * 在网维护
         */
        ZWWH("10"),
        /**
         * 离网挽回
         */
        LWWH("11");

        private String value;

        saleStrategy(String value) {
            this.value = value;
        }

        public String getValue() {
            return value;
        }
    }

    /**
     * 订购状态
     */
    public enum appForState {
        /**
         * 失败
         */
        ERR("-1"),
        /**
         * 失败挽回
         */
        SUS("1"),
        /**
         * 成功通知
         */
        DELIVER_GOODS("2"),
        /**
         * 待配置
         */
        DPZ("3"),
        /**
         * 激活
         */
        ACTIVATE("4"),
        /**
         * 待配置
         */
        DPZTWO("5"),
        /**
         * 充值
         */
        RECHARGE("6"),
        /**
         * 离网
         */
        OFF_NETWORK("7");

        private String value;

        appForState(String value) {
            this.value = value;
        }

        public String getValue() {
            return value;
        }
    }
    /**
     * 出勤状态
     */
    public enum DayStatus {
        /**
         * 早
         */
        normal(0),
        /**
         * 中
         */
        absentee(1),
        /**
         * 晚
         */
        ask_for_leave(2),
        /**
         * 休
         */
        Compensatory_Leave(3),
        /**
         * 补
         */
        festival_and_holiday(4),
        /**
         * 调
         */
        Supplementary_classes(5);

        private Integer value;

        DayStatus(Integer value) {
            this.value = value;
        }

        public Integer getValue() {
            return value;
        }
    }
}
