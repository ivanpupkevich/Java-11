FROM tomcat:11.0-jdk21

# Устанавливаем MySQL сервер
RUN apt-get update && \
    apt-get install -y default-mysql-server && \
    rm -rf /var/lib/apt/lists/*

# Копируем твой WAR в Tomcat
COPY railway_war.war /usr/local/tomcat/webapps/railway.war

# Копируем server.xml (с настройкой UTF-8)
COPY server.xml /usr/local/tomcat/conf/

# Копируем init.sql
COPY init.sql /docker-entrypoint-initdb.d/init.sql

# Создаем скрипт запуска
RUN echo '#!/bin/bash\n\
service mariadb start\n\
sleep 5\n\
mysql -u root -e "ALTER USER \"root\"@\"localhost\" IDENTIFIED BY \"root\";"\n\
mysql -u root -proot -e "CREATE DATABASE IF NOT EXISTS railway_db;"\n\
mysql -u root -proot railway_db < /docker-entrypoint-initdb.d/init.sql\n\
exec catalina.sh run\n\
' > /usr/local/bin/start.sh && chmod +x /usr/local/bin/start.sh

# Открываем порт
EXPOSE 8080

# Запускаем скрипт
CMD ["/usr/local/bin/start.sh"]