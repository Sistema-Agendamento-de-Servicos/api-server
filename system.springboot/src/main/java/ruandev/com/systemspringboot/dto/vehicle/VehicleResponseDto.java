package ruandev.com.systemspringboot.dto.vehicle;

import ruandev.com.systemspringboot.domain.Vehicle;

public record VehicleResponseDto(Long id, String model, String year, String name, String km, String brand, String plate) {
    public static VehicleResponseDto from(Vehicle value) {
        return new VehicleResponseDto(value.getId(), value.getModel(), value.getYear(), value.getName(), value.getKm(), value.getBrand(), value.getPlate());
    }
}
