#Сборка проекта - 1 стадия -----------------------
#я взял образ официальный ( содержит JDK 17 (Java Development Kit) — компилятор Java
                                     #Maven 3.9 — система сборки
                                     #Полный набор инструментов разработки)
FROM maven:3.9-eclipse-temurin-17 AS builder

WORKDIR /app

#копируем файл pom из проекта в папку контейнера app
COPY pom.xml .

#копируем искодный код в контейнер
COPY src ./src

#собираем приложение в WAR артефакт
RUN mvn clean package -DskipTests

#Запуск приложения - 2 стадия -------------------------------
#----------------------------------------------------------------

#содержит JRE 17 (Java Runtime Environment) — только для запуска программ
#На этой стадии мы только запускаем готовое приложение. Нам не нужны компилятор,
#Maven или другие инструменты сборки.

FROM tomcat:10.1-jdk17

# Меняем порт Tomcat с 8080 на 8082, но у меня это есть в docker-compose, это просто для информации
#RUN sed -i 's/port="8080"/port="8081"/g' /usr/local/tomcat/conf/server.xml


#Расшифровка:
#rm - команда удаления (remove)
#-rf - флаги:
#-r - рекурсивно (удалить всё внутри директории)
#-f - принудительно (force), без подтверждений
#/usr/local/tomcat/webapps/* - путь к удаляемым файлам
#Что именно удаляется:
#В официальном образе Tomcat по умолчанию в директории /usr/local/tomcat/webapps/ уже есть:
#
#ROOT/ - приветственная страница Tomcat (Tomcat's default welcome app)
#docs/ - документация Tomcat
#examples/ - примеры приложений
#host-manager/ - веб-интерфейс управления виртуальными хостами
#manager/ - веб-интерфейс для деплоя/управления приложениями
RUN rm -rf /usr/local/tomcat/webapps/*

# Копируем WAR файл из этапа сборки
COPY --from=builder /app/target/*.war /usr/local/tomcat/webapps/ROOT.war

EXPOSE 8080

CMD ["catalina.sh", "run"]

