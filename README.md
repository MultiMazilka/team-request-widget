# Team Request Embedded Widget

Система embedded-виджетов для приема заявок в малые команды. Один сервер может обслуживать несколько командных виджетов: каждый виджет имеет свой `slug`, страницу размещения, ключ доступа тимлида, настройки формы и список заявок.

## Как работает виджет

- Администратор регистрирует виджет через admin API и получает JS-snippet.
- JS-snippet вставляется на нужную страницу сайта.
- На странице появляется кнопка виджета в правом нижнем углу.
- Кандидат открывает виджет, читает запрос команды и отправляет заявку.
- Тимлид входит в панель по своему ключу, редактирует запрос, настраивает форму и обрабатывает отклики.
- Если статус запроса `Закрыт`, публичный виджет скрывается, но шестеренка входа в панель тимлида остается.

`widget-demo.html` в проекте - только демонстрационная страница для проверки подключения. После ознакомления ее можно удалить или заменить реальной страницей сайта. Для работы виджета достаточно оставить script-snippet на нужной странице и запущенный сервер приложения.

## Требования

- Java 21
- MySQL 8+
- Gradle wrapper из репозитория (`gradlew` / `gradlew.bat`)
- Для Docker-развертывания: Docker и доступная MySQL БД

## Локальный запуск

1. Создайте БД:

```sql
CREATE DATABASE recruitment_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

2. Перед запуском задайте переменные окружения для БД и admin API key.

Пример для Bash:

```bash
export SPRING_DATASOURCE_URL='jdbc:mysql://localhost:3306/recruitment_db?useUnicode=true&characterEncoding=utf8&connectionCollation=utf8mb4_unicode_ci&useSSL=false&serverTimezone=UTC'
export SPRING_DATASOURCE_USERNAME='root'
export SPRING_DATASOURCE_PASSWORD='your-password'
export ADMIN_API_KEY='replace-with-secure-admin-key'
```

Пример для PowerShell:

```powershell
$env:SPRING_DATASOURCE_URL='jdbc:mysql://localhost:3306/recruitment_db?useUnicode=true&characterEncoding=utf8&connectionCollation=utf8mb4_unicode_ci&useSSL=false&serverTimezone=UTC'
$env:SPRING_DATASOURCE_USERNAME='root'
$env:SPRING_DATASOURCE_PASSWORD='your-password'
$env:ADMIN_API_KEY='replace-with-secure-admin-key'
```

3. Запустите приложение:

```bash
./gradlew bootRun
```

Для Windows:

```powershell
.\gradlew.bat bootRun
```

4. Откройте демо-страницу:

```text
http://localhost:8080/pages/widget-demo.html
```

## Docker-развертывание

Этот вариант подходит для сервера, где основной сайт уже работает через Apache на хосте. В Docker запускаются только приложение и MySQL, а Apache проксирует маршруты виджета на `127.0.0.1:8080`.

1. Склонируйте проект на сервер:

```bash
git clone https://github.com/USERNAME/team-request-widget.git /opt/team-request-widget
cd /opt/team-request-widget
```

2. Создайте `.env` из примера и замените секреты:

```bash
cp .env.example .env
nano .env
```

3. Запустите контейнеры:

```bash
docker compose up -d --build
```

4. Проверьте, что приложение отвечает на хосте:

```bash
curl -I http://127.0.0.1:8080/pages/widget-demo.html
docker compose ps
```

5. В существующий Apache `<VirtualHost>` домена добавьте проксирование маршрутов виджета:

```apache
ProxyPreserveHost On

ProxyPass /widgets.embed.js http://127.0.0.1:8080/widgets.embed.js
ProxyPassReverse /widgets.embed.js http://127.0.0.1:8080/widgets.embed.js

ProxyPass /api/widgets/ http://127.0.0.1:8080/api/widgets/
ProxyPassReverse /api/widgets/ http://127.0.0.1:8080/api/widgets/

ProxyPass /api/admin/widgets http://127.0.0.1:8080/api/admin/widgets
ProxyPassReverse /api/admin/widgets http://127.0.0.1:8080/api/admin/widgets

ProxyPass /lead/ http://127.0.0.1:8080/lead/
ProxyPassReverse /lead/ http://127.0.0.1:8080/lead/

ProxyPass /requests/ http://127.0.0.1:8080/requests/
ProxyPassReverse /requests/ http://127.0.0.1:8080/requests/

ProxyPass /pages/ http://127.0.0.1:8080/pages/
ProxyPassReverse /pages/ http://127.0.0.1:8080/pages/

ProxyPass /css/ http://127.0.0.1:8080/css/
ProxyPassReverse /css/ http://127.0.0.1:8080/css/
```

Если модули proxy еще не включены:

```bash
sudo a2enmod proxy proxy_http headers
sudo apache2ctl configtest
sudo systemctl reload apache2
```

6. В HTML-страницу существующего сайта вставьте snippet:

```html
<script src="/widgets.embed.js" data-team-widget="demo-widget"></script>
```

Обновление с git:

```bash
git pull
docker compose up -d --build
```

Данные MySQL хранятся в Docker volume `team-request-widget_mysql-data` и не удаляются при пересборке приложения.

## Развертывание на сервере без Docker

1. Установите Java 21 и MySQL.
2. Создайте БД `recruitment_db` с кодировкой `utf8mb4`.
3. Соберите jar:

```bash
./gradlew bootJar
```

4. Запустите jar:

```bash
java -jar build/libs/team-request-widget-0.0.1-SNAPSHOT.jar
```

5. Для production лучше передавать секреты через переменные окружения или systemd unit, а не хранить пароль БД в репозитории.

Пример переменных окружения:

```bash
export SERVER_PORT=8080
export ADMIN_API_KEY='replace-with-secure-admin-key'
export SPRING_DATASOURCE_URL='jdbc:mysql://127.0.0.1:3306/recruitment_db?useUnicode=true&characterEncoding=utf8&connectionCollation=utf8mb4_unicode_ci&useSSL=false&serverTimezone=UTC'
export SPRING_DATASOURCE_USERNAME='app_user'
export SPRING_DATASOURCE_PASSWORD='replace-with-db-password'
java -jar build/libs/team-request-widget-0.0.1-SNAPSHOT.jar
```

## Регистрация виджета через Admin API

```bash
curl -X POST http://localhost:8080/api/admin/widgets \
  -H "Content-Type: application/json" \
  -H "X-Admin-Api-Key: replace-with-secure-admin-key" \
  -d '{
    "slug": "backend-team",
    "teamName": "Backend Team",
    "leadApiKey": "backend-lead-key",
    "embedPagePath": "/teams/backend.html",
    "productName": "Страница команды",
    "productTagline": "Страница сайта, на которой подключен виджет"
  }'
```

Ответ содержит готовый snippet:

```html
<script src="/widgets.embed.js" data-team-widget="backend-team"></script>
```

Этот snippet вставляется в целевую HTML-страницу. Для другой команды используется другой `data-team-widget`.

## Основные маршруты

- `/widgets.embed.js` - JS для вставки виджета на сайт.
- `/api/widgets/{slug}` - JSON-данные виджета.
- `/lead/requests/{slug}/login` - вход тимлида.
- `/lead/requests/{slug}` - панель тимлида.
- `/requests/{slug}/apply` - отдельная форма заявки.
- `/pages/widget-demo.html` - демонстрационная страница, которую можно удалить после проверки.

## Seed-данные

Seed нужен только для демонстрационного виджета при первом запуске. Реальные команды лучше создавать через admin API.

```properties
app.seed.enabled=true
app.seed.slug=demo-widget
app.seed.team-name=Демо-команда
app.seed.lead-api-key=${DEMO_WIDGET_LEAD_API_KEY:demo-widget-lead-key}
app.seed.embed-page-path=/pages/widget-demo.html
```
