package com.smartcampus.resource;

import com.smartcampus.data.DataStore;
import com.smartcampus.exception.SensorUnavailableException;
import com.smartcampus.model.Sensor;
import com.smartcampus.model.SensorReading;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.List;
import java.util.Map;

/**
 * Part 4 - Sub-Resource for Sensor Readings
 * Accessed via: /api/v1/sensors/{sensorId}/readings
 *
 * This class is NOT annotated with @Path at class level — it is
 * instantiated and returned by SensorResource's sub-resource locator.
 * JAX-RS then dispatches HTTP method handling to this class.
 */
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class SensorReadingResource {

    private final String sensorId;
    private final DataStore store = DataStore.getInstance();

    public SensorReadingResource(String sensorId) {
        this.sensorId = sensorId;
    }

    /**
     * GET /api/v1/sensors/{sensorId}/readings
     * Returns the full reading history for this sensor.
     */
    @GET
    public Response getReadings() {
        List<SensorReading> readings = store.getSensorReadings().get(sensorId);
        if (readings == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(errorBody("No reading history for sensor '" + sensorId + "'."))
                    .build();
        }
        return Response.ok(readings).build();
    }

    /**
     * POST /api/v1/sensors/{sensorId}/readings
     * Appends a new reading.
     *
     * Side effect: updates the parent Sensor's currentValue field to
     * ensure data consistency across the API.
     *
     * Business rule: sensor must NOT be in MAINTENANCE status.
     */
    @POST
    public Response addReading(SensorReading reading) {
        Sensor sensor = store.getSensors().get(sensorId);
        if (sensor == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(errorBody("Sensor '" + sensorId + "' not found."))
                    .build();
        }

        // Part 5.3 - Block readings for sensors under maintenance
        if ("MAINTENANCE".equalsIgnoreCase(sensor.getStatus())) {
            throw new SensorUnavailableException(
                    "Sensor '" + sensorId + "' is currently under MAINTENANCE and cannot accept new readings.");
        }

        // Assign UUID and timestamp if not provided
        if (reading.getId() == null) {
            reading = new SensorReading(reading.getValue());
        } else {
            if (reading.getTimestamp() == 0) {
                reading.setTimestamp(System.currentTimeMillis());
            }
        }

        // Append to history
        store.getSensorReadings()
                .computeIfAbsent(sensorId, k -> new java.util.ArrayList<>())
                .add(reading);

        // Side effect: update parent sensor's currentValue
        sensor.setCurrentValue(reading.getValue());

        return Response.status(Response.Status.CREATED).entity(reading).build();
    }

    private Map<String, String> errorBody(String message) {
        return Map.of("error", message);
    }
}
