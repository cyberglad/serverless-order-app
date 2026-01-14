# Serverless Event Sourcing Platform (AWS + Java/Spring Boot)

A cloud-native Event Sourcing and CQRS implementation using **Java**, **Spring Boot**, and **AWS Serverless** infrastructure.

## 🏗️ Architecture Overview
This project demonstrates a decoupling of concerns between the **Command Side** (API) and the **Event Handling Side** (Consumers). Instead of storing just the "current state," the system persists every change as an immutable event, providing a 100% audit log and historical traceability.

### Technology Stack
* **Backend:** Java 17, Spring Boot 3
* **Cloud Infrastructure:** AWS (EventBridge, Lambda, DynamoDB)
* **Deployment & CI/CD:** Render.com (Dockerized API), GitHub
* **Data Consistency:** Event-driven architecture with DynamoDB as an Event Store.

---

## 🚀 Deployment Guide

### Phase 1: AWS Setup
1.  **DynamoDB:** Create a table named `OrderEvents` with `EventId` (String) as the Partition Key.
2.  **IAM:** Create a user with `AmazonEventBridgeFullAccess` and `AmazonDynamoDBFullAccess`.
3.  **Lambda:** Create a Java 17 function. Set the handler to:
    `com.example.orderapp.handler.OrderLambdaHandler::handleRequest`

### Phase 2: Render.com (API Side)
1.  Connect your GitHub repository to Render as a **Web Service**.
2.  Select **Docker** as the Runtime.
3.  Add the following **Environment Variables**:
    * `AWS_ACCESS_KEY_ID`
    * `AWS_SECRET_ACCESS_KEY`
    * `AWS_REGION`

### Phase 3: EventBridge Routing
1.  Create a new Rule in **Amazon EventBridge**.
2.  Define the Event Pattern: `{ "source": ["com.mycompany.orders"] }`.
3.  Set the Target to your previously created **AWS Lambda**.

---

## ✅ Future Roadmap (TODO)
- [ ] **Snapshots:** Implement S3-based state snapshots for faster state reconstruction.
- [ ] **CQRS Read Models:** Deploy a separate Lambda to maintain a "Query" table optimized for fast reads.
- [ ] **Saga Pattern:** Implement distributed transactions using AWS Step Functions.
- [ ] **Infrastructure as Code:** Migrate manual setup to Terraform or AWS CDK.

---

# Serverless Event Sourcing Platform (AWS + Java/Spring Boot)
**Developer:** [Yuri Gladkov]
Этот проект представляет собой реализацию паттерна **Event Sourcing** и **CQRS** с использованием современной серверлесс-архитектуры. Система разделена на "Голову" (API на Render.com) и "Руки" (Обработчики на AWS Lambda).



## 🚀 Архитектурный кейс: Система заказов
Вместо хранения текущего состояния, платформа фиксирует каждое действие как неизменяемое событие. Это обеспечивает 100% аудит, возможность "отмотать" историю назад и легкую масштабируемость.

### Технологический стек
* **Backend:** Java 17, Spring Boot 3
* **Infrastructure:** AWS (EventBridge, Lambda, DynamoDB)
* **Deployment:** Render.com (Docker), AWS Management Console
* **Tools:** Maven, Lombok, AWS SDK v2

---

## 🛠 Пошаговая инструкция по деплою

### Шаг 0: Подготовка 
* **Часть 1: Для Render (Web Service)
* **  *Что деплоим: Весь проект через Dockerfile.

* **  *Что делает: Поднимает сервер, который ждет POST запросы на /orders.

* **  *Настройка: В панели Render в разделе Environment Variables укажи AWS_ACCESS_KEY_ID, AWS_SECRET_ACCESS_KEY и AWS_REGION.

* **Часть 2: Для AWS Lambda
* **  *Что деплоим: Тот же проект, но собранный в JAR (команда mvn clean package).
* **  *Как настроить:
* **  *В консоли AWS Lambda загрузи target/order-app-1.0.0.jar.
* **  *В поле Handler укажи: com.example.orderapp.handler.OrderLambdaHandler::handleRequest.
* **  *В EventBridge создай правило, которое будет триггерить эту Лямбду на source: com.mycompany.orders.
### Шаг 1: Подготовка AWS
1. Создайте таблицу **DynamoDB** с именем `OrderEvents` (Partition Key: `EventId` [String]).
2. Создайте **IAM User** с правами доступа к EventBridge и DynamoDB. Сохраните `Access Key` и `Secret Key`.
3. Создайте **AWS Lambda** (Java 17). В настройках Runtime укажите Handler:
   `com.example.orderapp.handler.OrderLambdaHandler::handleRequest`

### Шаг 2: Деплой API на Render.com
1. Создайте новый **Web Service** и подключите ваш GitHub репозиторий.
2. Выберите среду **Docker**.
3. В разделе **Environment Variables** добавьте:
    - `AWS_ACCESS_KEY_ID`
    - `AWS_SECRET_ACCESS_KEY`
    - `AWS_REGION`

### Шаг 3: Связка через EventBridge
1. В консоли **Amazon EventBridge** создайте правило (Rule).
2. Шаблон события (Event Pattern):
   ```json
   { "source": ["com.mycompany.orders"] }