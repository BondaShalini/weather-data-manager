package com.shabon.weatherdatamanager.service;

import java.time.Instant;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.shabon.weatherdatamanager.dto.AverageReading;
import com.shabon.weatherdatamanager.dto.WeatherReading;
import com.shabon.weatherdatamanager.model.SensorReading;
import com.shabon.weatherdatamanager.repository.SensorReadingRepository;

@Service
public class ReadingService {
	private final SensorReadingRepository sensorReadingRepository;

	public ReadingService(SensorReadingRepository repo) {
		this.sensorReadingRepository = repo;
	}

	@Transactional
	public Long registerReading(WeatherReading weatherReading) {
		SensorReading sensorReading = new SensorReading();
		sensorReading.setSensorId(weatherReading.getSensorId());
		sensorReading.setMetric(weatherReading.getMetric());
		sensorReading.setMetricValue(weatherReading.getValue());
		sensorReading.setTs(weatherReading.getTimestamp());
		sensorReading = sensorReadingRepository.save(sensorReading);
		return sensorReading.getId();
	}

	@Transactional(readOnly = true)
	public AverageReading getAverageReading(String metric, String sensorId, Instant from, Instant to) {

		Double averageReading;
		Long count = null;
		if (sensorId == null || sensorId.trim().isEmpty()) {
			averageReading = sensorReadingRepository.findAverageForMetric(metric, from, to);
			count = sensorReadingRepository.countForMetric(metric, from, to);
		} else {
			averageReading = sensorReadingRepository.findAverageForSensorAndMetric(sensorId, metric, from, to);
			count = sensorReadingRepository.countForSensorAndMetric(sensorId, metric, from, to);
		}
		return new AverageReading(metric, sensorId, averageReading, count);
	}
}
