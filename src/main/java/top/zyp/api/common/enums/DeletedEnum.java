package top.zyp.api.common.enums;

import lombok.Getter;

/**
 * 删除标记枚举
 *
 * @author mqxu
 */
@Getter
public enum DeletedEnum {
    /**
     * 未删除
     */
    NOT_DELETED(0),

    /**
     * 已删除
     */
    DELETED(1);

    private final Integer code;

    DeletedEnum(Integer code) {
        this.code = code;
    }

}