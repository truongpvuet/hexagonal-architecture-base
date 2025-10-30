package com.naxe.common.enums;

import lombok.Getter;

import java.util.Arrays;
import java.util.Objects;

@Getter
public enum StatusEnum {

    SUCCESS("SUCCESS", "Thành công"),

    FAILED("FAILED", "Thất bại"),
    ;

    private final String label;

    private final String description;

    StatusEnum(String label, String description) {
        this.label = label;
        this.description = description;
    }

    public static StatusEnum valueOfLabel(String label) {
        return Objects.nonNull(label) ? Arrays.stream(values()).filter(item -> item.label.equals(label)).findAny().orElse(null) : null;
    }
}