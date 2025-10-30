package com.naxe.common.enums;

import lombok.Getter;

import java.util.Arrays;
import java.util.Objects;

@Getter
public enum StepEnum {

    CONNECT_SFTP("CONNECT_SFTP", "Connect sFTP"),

    DOWNLOAD_FILE("DOWNLOAD_FILE", "Download file"),

    DECRYPT_FILE("DECRYPT_FILE", "Decrypt and verify file"),

    UPLOAD_GCS_STORAGE("UPLOAD_GCS_STORAGE", "Upload gcs storage"),

    SAVING_FILE_INFO("SAVING_FILE_INFO", "Save file info URL"),

    FINISH("FINISH", "Save job finish"),
    ;

    private final String label;

    private final String description;

    StepEnum(String label, String description) {
        this.label = label;
        this.description = description;
    }

    public static StepEnum valueOfLabel(String label) {
        return Objects.nonNull(label) ? Arrays.stream(values()).filter(item -> item.label.equals(label)).findAny().orElse(null) : null;
    }
}