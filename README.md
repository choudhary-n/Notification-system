# Notification-system
Overview

A real-time streaming analytics platform built using Apache Kafka and Spring Boot to process live stock market data, generate analytics, detect anomalies, and provide live dashboards.

This project demonstrates:

Event-driven architecture
Real-time data streaming
Kafka Streams processing
Distributed microservices
High-throughput messaging
Fault-tolerant systems

Stock Price Generator
        |
        v
   Kafka Producer
        |
        v
  Kafka Topics
        |
------------------------------------------------
|              |               |               |
v              v               v               v
Analytics   Alert Engine   Dashboard API   Data Storage
Service        Service

Features
Real-Time Stock Streaming
Generate and publish live stock prices
Handle high-throughput event ingestion
Process thousands of events per second
Kafka Streams Analytics
Moving average calculation
Window-based aggregation
Top gainers and losers
Volume analysis
Anomaly Detection
Detect sudden price spikes
Detect abnormal trading volume
Generate alerts in real time
Dashboard
Live stock market dashboard
Real-time updates using WebSocket
Analytics visualization
Alert monitoring
Reliability Features
Retry handling
Dead Letter Queue (DLQ)
Idempotent producer
Consumer group management
Fault tolerance

Microservices
Service	Responsibility
stock-producer-service	Generate stock events
analytics-service	Stream processing and analytics
alert-service	Detect anomalies
dashboard-service	Expose APIs and live dashboard
notification-service	Send notifications
common-library	Shared DTOs and utilities

Kafka Topics
Topic	Purpose
stock-price-topic	Incoming stock events
stock-analytics-topic	Processed analytics
stock-alert-topic	Fraud and spike alerts
dead-letter-topic	Failed messages

stock-market-platform/
│
├── stock-producer-service
├── analytics-service
├── alert-service
├── dashboard-service
├── notification-service
├── common-library
├── docker-compose.yml
└── README.md
