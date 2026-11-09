package ruandev.com.systemspringboot.dto.scheduling;

import ruandev.com.systemspringboot.domain.Scheduling;

public record SchedulingResponseDto(Long id, java.time.LocalDate data, java.time.LocalTime time, ruandev.com.systemspringboot.util.StatusType status) {
    public static SchedulingResponseDto from(Scheduling value) {
        return new SchedulingResponseDto(value.getId(), value.getData(), value.getTime(), value.getStatus());
    }
}
