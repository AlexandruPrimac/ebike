package be.kdg.springprojectebike.webapi.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.Instant;
import java.util.Map;

/**
 * One time-bucket of aggregated sensor values.
 *
 * <p>Example JSON:</p>
 * <pre>
 * {
 *   "ts": "2025-05-19T14:03:00Z",
 *   "values": {
 *     "batteryVoltage": 51.2,
 *     "motorPower": 260.0,
 *     "speed": 28.4
 *   }
 * }
 * </pre>
 */
public record MeasurementDTO(
        @JsonProperty("ts")     Instant ts,          // bucket start
        @JsonProperty("values") Map<String, Double> values
) {}
