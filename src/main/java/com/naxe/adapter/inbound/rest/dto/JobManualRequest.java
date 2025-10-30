package com.naxe.adapter.inbound.rest.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;
import lombok.experimental.SuperBuilder;

import java.io.Serial;
import java.time.LocalDate;

import static com.naxe.application.util.DateUtils.ISO_DATE_FORMAT_PATTERN;
import static com.naxe.application.util.DateUtils.TIME_ZONE_VN;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@JsonInclude(JsonInclude.Include.NON_NULL)
@FieldDefaults(level = AccessLevel.PRIVATE)
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public class JobManualRequest extends GeneralRequest {

    @Serial
    private static final long serialVersionUID = -8039807157667126636L;

    @NotNull(message = "4000001")
    @JsonFormat(pattern = ISO_DATE_FORMAT_PATTERN, timezone = TIME_ZONE_VN)
    LocalDate executeDate;
}
