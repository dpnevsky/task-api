# Task API

REST API для личного списка задач. Можно добавить задачу, посмотреть список, отметить задачу выполненной и удалить её.

Java 21 и Maven. Задачи хранятся в памяти приложения и исчезают после перезапуска.

## Запуск

Нужны JDK 21 и Maven 3.9 или новее.

```sh
mvn clean verify
java -jar target/task-api.jar
```

Сервис слушает порт 8080. Пример работы в Bash на новом экземпляре приложения.

```sh
curl -X POST http://localhost:8080/tasks -H 'Content-Type: application/json' -d '{"title":"Купить хлеб"}'
curl http://localhost:8080/tasks
curl -X PATCH http://localhost:8080/tasks/1/done
curl -X DELETE http://localhost:8080/tasks/1
```

Для изменения и удаления используйте `id` из ответа на POST. Пустое название даёт HTTP 400, неизвестный идентификатор — HTTP 404.
