package ruandev.com.systemspringboot.dto.service;

import ruandev.com.systemspringboot.domain.Servico;

public record ServicoResponseDto(Long id, String name, String shortDescription, String description, Double value, Integer durationInMinutes) {
    public static ServicoResponseDto from(Servico value) {
        return new ServicoResponseDto(value.getId(), value.getName(), value.getShortDescription(), value.getDescription(), value.getValue(), value.getDurationInMinutes());
    }
}
