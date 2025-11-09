package com.shabon.weatherdatamanager.repository;

import java.time.Instant;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.shabon.weatherdatamanager.model.SensorReading;

public interface SensorReadingRepository extends JpaRepository<SensorReading, Long> {

	@Query(value = "SELECT AVG(metric_value) FROM sensor_readings WHERE metric = :metric AND ts >= :from AND ts < :to", nativeQuery = true)
	Double findAverageForMetric(@Param("metric") String metric, @Param("from") Instant from, @Param("to") Instant to);

	@Query(value = "SELECT AVG(metric_value) FROM sensor_readings WHERE metric = :metric AND sensor_id = :sensorId AND ts >= :from AND ts < :to", nativeQuery = true)
	Double findAverageForSensorAndMetric(@Param("sensorId") String sensorId, @Param("metric") String metric,
			@Param("from") Instant from, @Param("to") Instant to);

	@Query(value = "SELECT COUNT(*) FROM sensor_readings WHERE metric = :metric AND ts >= :from AND ts < :to", nativeQuery = true)
	Long countForMetric(@Param("metric") String metric, @Param("from") Instant from, @Param("to") Instant to);

	@Query(value = "SELECT COUNT(*) FROM sensor_readings WHERE metric = :metric AND sensor_id = :sensorId AND ts >= :from AND ts < :to", nativeQuery = true)
	Long countForSensorAndMetric(@Param("sensorId") String sensorId, @Param("metric") String metric,
			@Param("from") Instant from, @Param("to") Instant to);
}
