package top.zyp.api.common.enums;

import lombok.Getter;

/**
 * 状态枚举
 *
 * @author mqxu
 */
@Getter
public enum StatusEnum {
    /**
     * 禁用
     */
    DISABLED(0, "禁用"),

    /**
     * 正常
     */
    NORMAL(1, "正常");

    private final Integer code;
    private final String desc;

    StatusEnum(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }

}