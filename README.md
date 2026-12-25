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

## Непрерывная интеграция

При каждом push, при открытии и обновлении pull request и при ручном запуске GitHub Actions выполняет `mvn clean verify`. Ключ кэша Maven зависит от содержимого `pom.xml`. В разделе Artifacts доступны JAR и отчёты JUnit. Если тесты не пройдут, останется отчёт об ошибках.

## Docker

На первом этапе Dockerfile Maven собирает приложение. На втором этапе в образ с Java 21 копируется JAR. Процесс работает без прав root.

Для локальной сборки и запуска выполните команды в корне проекта.

```sh
docker build -t task-api:local .
docker run --rm -p 127.0.0.1:8080:8080 task-api:local
```

При push в `main` и ручном запуске для этой ветки GitHub Actions публикует образ в GitHub Container Registry (GHCR). Тег состоит из `sha-` и первых 12 символов хеша коммита. Для доступа без авторизации откройте настройки пакета в GitHub Packages и выберите Public.

Скопируйте полное имя образа из сводки запуска и вставьте его по запросу PowerShell.

```powershell
$image = Read-Host "Полное имя образа"
docker pull $image
docker run --rm -d --name task-api -p 127.0.0.1:8080:8080 $image
curl.exe -i --retry 20 --retry-all-errors --retry-delay 1 http://127.0.0.1:8080/tasks
docker stop task-api
```

После запуска подождите несколько секунд. Новый экземпляр отвечает на `GET /tasks` пустым списком `[]`.
