package be.kdg.springprojectebike.webapi.dto.response;

public record TestBenchDto(
        String type,
        Integer batteryCapacity,
        Integer maxSupport,
        Integer enginePowerMax,
        Integer enginePowerNominal,
        Integer engineTorque
) {
}
