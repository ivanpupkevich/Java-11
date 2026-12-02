FROM tomcat:11.0-jdk21

# Устанавливаем MySQL сервер
RUN apt-get update && \
    apt-get install -y default-mysql-server && \
    rm -rf /var/lib/apt/lists/*

# Копируем WAR и init.sql
COPY railway_war.war /usr/local/tomcat/webapps/railway.war
COPY init.sql /docker-entrypoint-initdb.d/init.sql

# Создаем скрипт запуска
RUN echo '#!/bin/bash\n\
# 1. Инициализация базы данных (если папка пуста)\n\
if [ ! -d "/var/lib/mysql/mysql" ]; then\n\
    echo "Initializing database..."\n\
    mysqld --initialize-insecure --user=mysql --datadir=/var/lib/mysql\n\
fi\n\
# 2. Запуск MariaDB в фоне\n\
echo "Starting MariaDB..."\n\
mysqld_safe --user=mysql --datadir=/var/lib/mysql --skip-networking=0 &\n\
# 3. Ждем, пока база поднимется (до 30 секунд)\n\
for i in {1..30}; do\n\
    if mysqladmin ping -u root --silent; then\n\
        echo "MySQL is up!"\n\
        break\n\
    fi\n\
    echo "Waiting for MySQL... ($i/30)"\n\
    sleep 1\n\
done\n\
# 4. Создаем базу и накатываем скрипт\n\
mysql -u root -e "CREATE DATABASE IF NOT EXISTS railway_db;"\n\
mysql -u root railway_db < /docker-entrypoint-initdb.d/init.sql\n\
# 5. Запускаем Tomcat\n\
echo "Starting Tomcat..."\n\
exec catalina.sh run\n\
' > /usr/local/bin/start.sh && chmod +x /usr/local/bin/start.sh

EXPOSE 8080

CMD ["/usr/local/bin/start.sh"]