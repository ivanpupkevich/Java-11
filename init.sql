-- Создаем базу данных
SET NAMES utf8mb4 COLLATE utf8mb4_unicode_ci;
DROP DATABASE IF EXISTS railway_db;
CREATE DATABASE railway_db DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE railway_db;

-- Таблица пользователей
CREATE TABLE IF NOT EXISTS users (
                                     id INT PRIMARY KEY AUTO_INCREMENT,
                                     login VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    full_name VARCHAR(255) NOT NULL,
    role ENUM('admin', 'cashier', 'user') NOT NULL DEFAULT 'user',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
    );

-- Таблица вагонов
CREATE TABLE IF NOT EXISTS wagons (
                                      id INT PRIMARY KEY AUTO_INCREMENT,
                                      number INT UNIQUE NOT NULL,
                                      type ENUM('coupe', 'platskart', 'common') NOT NULL,
    seats INT NOT NULL,
    free_seats INT NOT NULL,
    conductor_name VARCHAR(255) NOT NULL,
    is_non_smoking BOOLEAN DEFAULT TRUE,
    base_price DECIMAL(10,2) NOT NULL,
    total_revenue DECIMAL(15,2) DEFAULT 0,
    CHECK (free_seats >= 0 AND free_seats <= seats)
    );

-- Таблица билетов
CREATE TABLE IF NOT EXISTS tickets (
                                       id INT PRIMARY KEY AUTO_INCREMENT,
                                       wagon_id INT NOT NULL,
                                       seat_number INT NOT NULL,
                                       is_child BOOLEAN DEFAULT FALSE,
                                       includes_luggage BOOLEAN DEFAULT FALSE,
                                       final_price DECIMAL(10,2) NOT NULL,
    passenger_name VARCHAR(255) NOT NULL,
    purchased_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    purchased_by INT,
    FOREIGN KEY (wagon_id) REFERENCES wagons(id) ON DELETE CASCADE,
    FOREIGN KEY (purchased_by) REFERENCES users(id),
    UNIQUE KEY unique_seat (wagon_id, seat_number)
    );

-- Триггеры
DELIMITER //

CREATE TRIGGER update_free_seats_after_insert
    AFTER INSERT ON tickets
    FOR EACH ROW
BEGIN
    UPDATE wagons SET free_seats = free_seats - 1 WHERE id = NEW.wagon_id;
END//

CREATE TRIGGER update_free_seats_after_delete
    AFTER DELETE ON tickets
    FOR EACH ROW
BEGIN
    UPDATE wagons SET free_seats = free_seats + 1 WHERE id = OLD.wagon_id;
END//

CREATE TRIGGER update_revenue_after_insert
    AFTER INSERT ON tickets
    FOR EACH ROW
BEGIN
    UPDATE wagons SET total_revenue = total_revenue + NEW.final_price WHERE id = NEW.wagon_id;
END//

CREATE TRIGGER update_revenue_after_delete
    AFTER DELETE ON tickets
    FOR EACH ROW
BEGIN
    UPDATE wagons SET total_revenue = total_revenue - OLD.final_price WHERE id = OLD.wagon_id;
END//

DELIMITER ;

-- Тестовые данные (пароль: 123 для всех)
INSERT INTO users (login, password, full_name, role) VALUES
                                                         ('admin', '123', 'Администратор', 'admin'),
                                                         ('cashier', '123', 'Кассир Петрова', 'cashier'),
                                                         ('user', '123', 'Иванов Иван', 'user');

-- Вагоны
INSERT INTO wagons (number, type, seats, free_seats, conductor_name, is_non_smoking, base_price) VALUES
                                                                                                     (1, 'coupe', 40, 40, 'Петров А.А.', TRUE, 45.00),
                                                                                                     (2, 'coupe', 40, 36, 'Сидоров Б.Б.', FALSE, 45.00),
                                                                                                     (3, 'platskart', 60, 60, 'Иванов В.В.', TRUE, 30.00),
                                                                                                     (4, 'common', 90, 87, 'Козлов Г.Г.', TRUE, 20.00);

-- Билеты
INSERT INTO tickets (wagon_id, seat_number, is_child, includes_luggage, final_price, passenger_name, purchased_by) VALUES
                                                                                                                       (2, 5, FALSE, TRUE, 54.00, 'Смирнов Д.Д.', 3),
                                                                                                                       (2, 6, TRUE, FALSE, 22.50, 'Смирнова Е.Д.', 3),
                                                                                                                       (4, 10, FALSE, FALSE, 20.00, 'Петров П.П.', 2);

SELECT * FROM users;
SELECT * FROM wagons;
SELECT * FROM tickets;
