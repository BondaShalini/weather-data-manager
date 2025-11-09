package com.shabon.weatherdatamanager.model;

import javax.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "sensor_readings", indexes = { @Index(name = "idx_sensor_ts", columnList = "sensor_id, ts"),
		@Index(name = "idx_metric_ts", columnList = "metric, ts") })
public class SensorReading {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "sensor_id", nullable = false)
	private String sensorId;

	@Column(name = "metric", nullable = false)
	private String metric;

	@Column(name = "metric_value", nullable = false)
	private Double metricValue;

	@Column(name = "ts", nullable = false)
	private Instant ts;

	@Column(name = "created_at", nullable = false)
	private Instant createdAt = Instant.now();

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getSensorId() {
		return sensorId;
	}

	public void setSensorId(String sensorId) {
		this.sensorId = sensorId;
	}

	public String getMetric() {
		return metric;
	}

	public void setMetric(String metric) {
		this.metric = metric;
	}

	public Double getMetricValue() {
		return metricValue;
	}

	public void setMetricValue(Double metricValue) {
		this.metricValue = metricValue;
	}

	public Instant getTs() {
		return ts;
	}

	public void setTs(Instant ts) {
		this.ts = ts;
	}

	public Instant getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(Instant createdAt) {
		this.createdAt = createdAt;
	}
}
