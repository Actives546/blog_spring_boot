package com.blog.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum BlogStatusEnum {

    DRAFT(0, "草稿"),

    PUBLISHED(1, "已发布");

    private final Integer code;

    private final String desc;

    public static BlogStatusEnum getByCode(Integer code) {
        if (code == null) {
            return null;
        }
        for (BlogStatusEnum status : values()) {
            if (status.getCode().equals(code)) {
                return status;
            }
        }
        return null;
    }
}
