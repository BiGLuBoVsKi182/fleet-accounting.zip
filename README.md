# Учёт парка автотранспорта предприятия

Учебное веб-приложение на Java 21, Spring Boot 3.5.9, Maven, Thymeleaf и PostgreSQL.

## Функции
- Реестр автомобилей: добавление, изменение, удаление и просмотр.
- Справочник водителей.
- Учёт поездок с назначением автомобиля и водителя.
- Учёт технического обслуживания и ремонта.
- Учёт заправок, количества и стоимости топлива.
- Главная панель со сводными показателями.

## Требования
JDK 21, Maven 3.9+, Docker Engine и Docker Compose. pgAdmin 4 — по желанию.

## Запуск на EndeavourOS / Linux
1. Распакуйте архив и перейдите в каталог: `cd fleet-accounting`.
2. Создайте настройки: `cp .env.example .env`, затем `nano .env`. Замените `change_me` на свой пароль. `POSTGRES_PASSWORD` и `DB_PASSWORD` должны совпадать.
3. Запустите БД: `docker compose up -d`. Проверка: `docker compose ps`.
4. Передайте переменные окружения приложению и запустите Spring Boot:
   ```bash
   set -a
   source .env
   set +a
   mvn spring-boot:run
   ```
5. Откройте `http://localhost:8081`. Flyway автоматически создаст таблицы при первом запуске.

## Подключение pgAdmin 4
Register -> Server. Name: Fleet Accounting; Host: `localhost`; Port: `5434`; Maintenance database: `postgres`; Username и Password — из `.env`. Рабочая БД: `fleet_accounting`, схема: `public`.

## Страницы
`/` — панель; `/vehicles` — автомобили; `/drivers` — водители; `/trips` — поездки; `/maintenance` — ТО и ремонт; `/fuel` — топливо.

## Остановка
`docker compose down` останавливает контейнер, сохраняя данные. Не используйте `docker compose down -v`, если хотите сохранить базу.

Это учебный проект. Перед промышленным использованием потребуются авторизация, более строгая проверка данных, журналирование и резервное копирование.
