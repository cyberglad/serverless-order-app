package com.example.orderapp.handler;

import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.RequestHandler;
import software.amazon.awssdk.services.dynamodb.DynamoDbClient;
import software.amazon.awssdk.services.dynamodb.model.PutItemRequest;
import software.amazon.awssdk.services.dynamodb.model.AttributeValue;
import com.amazonaws.services.lambda.runtime.events.ScheduledEvent; // EventBridge события приходят в похожем формате

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/*public class OrderLambdaHandler implements RequestHandler<Object, String> {
    @Override
    public String handleRequest(Object input, Context context) {
        context.getLogger().log("Lambda triggered! Event data: " + input.toString());
        // Здесь твоя логика: запись в базу, отправка уведомления и т.д.
        return "Success";
    }
}*/

public class OrderLambdaHandler implements RequestHandler<Map<String, Object>, String> {

    private final DynamoDbClient ddb = DynamoDbClient.create();
    private final String TABLE_NAME = "OrderEvents"; // Название таблицы в AWS

    @Override
    public String handleRequest(Map<String, Object> event, Context context) {
        context.getLogger().log("Processing event from EventBridge...");

        // Извлекаем данные из события EventBridge
        Map<String, Object> detail = (Map<String, Object>) event.get("detail");

        // Создаем запись события для DynamoDB (Event Store)
        Map<String, AttributeValue> item = new HashMap<>();
        item.put("EventId", AttributeValue.builder().s(UUID.randomUUID().toString()).build());
        item.put("OrderId", AttributeValue.builder().s(detail.get("orderId").toString()).build());
        item.put("EventType", AttributeValue.builder().s("OrderCreated").build());
        item.put("Timestamp", AttributeValue.builder().n(String.valueOf(System.currentTimeMillis())).build());
        item.put("Data", AttributeValue.builder().s(detail.toString()).build());

        ddb.putItem(PutItemRequest.builder()
                .tableName(TABLE_NAME)
                .item(item)
                .build());

        return "Event Persisted to Event Store";
    }
}