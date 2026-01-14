# Serverless Event Sourcing Platform (AWS + Java/Spring Boot)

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