package com.shabon.weatherdatamanager.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.time.Instant;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.shabon.weatherdatamanager.dto.AverageReading;
import com.shabon.weatherdatamanager.dto.WeatherReading;
import com.shabon.weatherdatamanager.model.SensorReading;
import com.shabon.weatherdatamanager.repository.SensorReadingRepository;

class ReadingServiceTest {

    private SensorReadingRepository sensorReadingRepository;
    private ReadingService readingServiceTest;

    @BeforeEach
    void setUp() {
        sensorReadingRepository = mock(SensorReadingRepository.class);
        readingServiceTest = new ReadingService(sensorReadingRepository);
    }

    @Test
    void testRegisterReading() {
        WeatherReading weatherReading = new WeatherReading();
        weatherReading.setSensorId("S1");
        weatherReading.setMetric("TEMP");
        weatherReading.setValue(50.0);
        weatherReading.setTimestamp(Instant.now());

        SensorReading saved = new SensorReading();
        saved.setId(1L);
        when(sensorReadingRepository.save(any(SensorReading.class))).thenReturn(saved);

        Long id = readingServiceTest.registerReading(weatherReading);

        assertEquals(1L, id);
    }

    

    @Test
    void testGetAverageReadingWithoutSensorId() {
        Instant from = Instant.now().minusSeconds(3600);
        Instant to = Instant.now();

        when(sensorReadingRepository.findAverageForMetric("temperature", from, to)).thenReturn(23.5);
        when(sensorReadingRepository.countForMetric("temperature", from, to)).thenReturn(10L);

        AverageReading result = readingServiceTest.getAverageReading("temperature", null, from, to);

        assertEquals("temperature", result.getMetric());
        assertNull(result.getSensorId());
        assertEquals(23.5, result.getAverage());
        assertEquals(10L, result.getCount());
    }

    @Test
    void testGetAverageReadingWithSensorId() {
        Instant from = Instant.now().minusSeconds(3600);
        Instant to = Instant.now();

        when(sensorReadingRepository.findAverageForSensorAndMetric("S1", "temperature", from, to)).thenReturn(60.0);
        when(sensorReadingRepository.countForSensorAndMetric("S1", "temperature", from, to)).thenReturn(5L);

        AverageReading result = readingServiceTest.getAverageReading("temperature", "S1", from, to);

        assertEquals("temperature", result.getMetric());
        assertEquals("S1", result.getSensorId());
        assertEquals(60.0, result.getAverage());
        assertEquals(5L, result.getCount());
    }
}
