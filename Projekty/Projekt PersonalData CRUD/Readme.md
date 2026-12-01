# Zbudowanie i uruchomienie aplikacji do ćwiczeń:

## Uruchomienie aplikacji REST (PersonalData) w Spring Boot:

W projekcie PersonalDataMicroService (otwórz np. w IntelliJ) uruchom:

mvn clean install -DskipTests

Uruchom projekt w IDE i dodaj kilka wpisów z Postmana na adres http://localhost:8080/personaldata (metoda POST). POST BODY: {"name": "MIKOŁAJ","lastName": "SUPER","hobbies": ["g", "h"]}

Pobierz uuid nowych użytkowników z pgadmina (pgadmin@example.com pgadminpassword) na http://localhost:10101 (connection server: pguser pgpassword personaldata-pg 5432).

## Uruchomienie aplikacji CRUD (PersonalData) w Express i React:

W katalogu personal-data-micro-service-express-docker-compose (po uruchomieniu Docker Desktop) uruchom:

docker compose up -d --build

Dodaj kilka wpisów z Postmana na adres http://localhost:3000/personaldata (metoda POST). POST BODY z "name", "lastName".

W projekcie PersonalDataExpressFrontend (otwórz katalog np. w VS Code) uruchom:

npm install

npm run dev (wejdź pod wskazany adres url i port w przeglądarce internetowej)
