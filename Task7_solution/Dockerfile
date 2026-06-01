#Сборка проекта - 1 стадия -----------------------
#я взял образ официальный ( содержит JDK 17 (Java Development Kit) — компилятор Java
                                     #Maven 3.9 — система сборки
                                     #Полный набор инструментов разработки)

FROM maven:3.9-eclipse-temurin-17 AS builder

#создал рабочую директорию внутри контейнера
WORKDIR /app

#копируем файл pom из проекта в папку контейнера app
COPY pom.xml .

#копируем исходный код в контейнер
COPY src ./src

#обираем приложение в WAR артефакт
RUN mvn clean package -DskipTests

#Запуск приложения - 2 стадия -------------------------------

#содержит JRE 17 (Java Runtime Environment) — только для запуска программ
#На этой стадии мы только запускаем готовое приложение. Нам не нужны компилятор,
#Maven или другие инструменты сборки.
FROM tomcat:9-jdk21

# Меняем порт Tomcat с 8080 на 8082, но у меня это есть в docker-compose, это просто для информации
#RUN sed -i 's/port="8080"/port="8082"/g' /usr/local/tomcat/conf/server.xml

RUN rm -rf /usr/local/tomcat/webapps/*

#создал рабочую директорию внутри контейнера
WORKDIR /app

# Копируем WAR файл из этапа сборки
COPY --from=builder /app/target/*.war /usr/local/tomcat/webapps/ROOT.war

EXPOSE 8082

CMD ["catalina.sh", "run"]

