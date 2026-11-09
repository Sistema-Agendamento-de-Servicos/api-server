package ruandev.com.systemspringboot.dto.scheduling;

import jakarta.validation.constraints.Positive;

import jakarta.validation.constraints.NotNull;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import ruandev.com.systemspringboot.util.StatusType;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SchedulingUpdateStatusDto {
    @NotNull
    private StatusType status;
    @NotNull
    @Positive
    private Long idScheduling;
}
