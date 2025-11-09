package com.shabon.weatherdatamanager.dto;

public class AverageReading {

	private String metric;
	private String sensorId;
	private Double average;
	private Long count;

	public AverageReading() {
	}

	public AverageReading(String metric, String sensorId, Double average, Long count) {
		this.metric = metric;
		this.sensorId = sensorId;
		this.average = average;
		this.count = count;
	}

	public String getMetric() {
		return metric;
	}

	public void setMetric(String metric) {
		this.metric = metric;
	}

	public String getSensorId() {
		return sensorId;
	}

	public void setSensorId(String sensorId) {
		this.sensorId = sensorId;
	}

	public Double getAverage() {
		return average;
	}

	public void setAverage(Double average) {
		this.average = average;
	}

	public Long getCount() {
		return count;
	}

	public void setCount(Long count) {
		this.count = count;
	}
}
