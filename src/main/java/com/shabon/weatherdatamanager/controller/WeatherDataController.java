package com.shabon.weatherdatamanager.controller;

import java.time.Instant;
import java.util.Collections;

import javax.validation.Valid;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.shabon.weatherdatamanager.dto.AverageReading;
import com.shabon.weatherdatamanager.dto.WeatherReading;
import com.shabon.weatherdatamanager.service.ReadingService;

@RestController
@RequestMapping("/api/v1/weather")
public class WeatherDataController {
	private final ReadingService service;

	public WeatherDataController(ReadingService service) {
		this.service = service;
	}

	/**
	 * API to create weather data reading from various sensors
	 *
	 * @param weatherReading - Weather Reading input
	 * @return - success
	 */
	@PostMapping("/readings")
	public ResponseEntity<?> createSingleReading(@RequestBody @Valid WeatherReading weatherReading) {
		Long id = service.registerReading(weatherReading);
		return ResponseEntity.status(HttpStatus.CREATED).body(Collections.singletonMap("id", id));
	}

	
	/**
	 * API to retrieve average metric value for specific or all sensors in a
	 * specific date range.
	 *
	 * @param metric   Metric e.g. Temperature
	 * @param sensorId - Sensor Id
	 * @param from     - Start Date/Time
	 * @param to       - End Date/Time
	 * @return averageReading - AverageReading -- Metric Average, Metric Name,
	 *         Sensor ID & Count of Readings.
	 */
	@GetMapping("/metrics/average")
	public ResponseEntity<AverageReading> getAverageReading(@RequestParam String metric,
			@RequestParam(required = false) String sensorId,
			@RequestParam("from") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) Instant from,
			@RequestParam("to") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) Instant to) {
		if (from.isAfter(to)) {
			return ResponseEntity.badRequest().build();
		}
		AverageReading averageReading = service.getAverageReading(metric, sensorId, from, to);
		return ResponseEntity.ok(averageReading);
	}
}
