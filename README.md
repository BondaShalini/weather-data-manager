# Weather Data Manager Application

## Overview

The Weather Data Manager is a Spring Boot-based application to manage and analyze weather metrics collected by sensors.
It provides APIs for adding weather data and querying average over specified date ranges.

## Introduction
Building a service that receives weather data from various sensors to
report metrics(temperature) and query the application to fetch the metric information.

## Technology and Framework Used

- Programming Language --> Java 8
- Framework --> Spring-boot 2.7.12
- Embedded H2 Database
- Embedded Apache Tomcat

## Exposed API

Create a new weather reading
- POST `/api/v1/weather/readings`

Request body:


      `[
         {
            "sensorId": "string",
            "metric": "string",
            "value":0
            "timestamp": "2025-11-07T23:21:00.197Z"
          }
      ]`


- GET `/api/v1/weather/metrics/average`
  

Response body: 

      `[
         {
            "metric":"string",
            "sensorId": "string",
            "average":0,
            "count":0
         }
      ]`
