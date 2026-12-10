-- Исправляет mojibake в демонстрационных строках, не затрагивая введённые пользователями данные.
SET NAMES utf8mb4 COLLATE utf8mb4_unicode_ci;
ALTER DATABASE railway_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
ALTER TABLE users CONVERT TO CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
ALTER TABLE wagons CONVERT TO CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
ALTER TABLE tickets CONVERT TO CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

UPDATE users SET full_name = 'Администратор' WHERE login = 'admin' AND (full_name LIKE 'Ð%' OR full_name LIKE 'Ñ%');
UPDATE users SET full_name = 'Кассир Петрова' WHERE login = 'cashier' AND (full_name LIKE 'Ð%' OR full_name LIKE 'Ñ%');
UPDATE users SET full_name = 'Иванов Иван' WHERE login = 'user' AND (full_name LIKE 'Ð%' OR full_name LIKE 'Ñ%');

UPDATE wagons SET conductor_name = 'Петров А.А.' WHERE number = 1 AND (conductor_name LIKE 'Ð%' OR conductor_name LIKE 'Ñ%');
UPDATE wagons SET conductor_name = 'Сидоров Б.Б.' WHERE number = 2 AND (conductor_name LIKE 'Ð%' OR conductor_name LIKE 'Ñ%');
UPDATE wagons SET conductor_name = 'Иванов В.В.' WHERE number = 3 AND (conductor_name LIKE 'Ð%' OR conductor_name LIKE 'Ñ%');
UPDATE wagons SET conductor_name = 'Козлов Г.Г.' WHERE number = 4 AND (conductor_name LIKE 'Ð%' OR conductor_name LIKE 'Ñ%');

UPDATE tickets t JOIN wagons w ON w.id = t.wagon_id
SET t.passenger_name = 'Смирнов Д.Д.'
WHERE w.number = 2 AND t.seat_number = 5 AND (t.passenger_name LIKE 'Ð%' OR t.passenger_name LIKE 'Ñ%');
UPDATE tickets t JOIN wagons w ON w.id = t.wagon_id
SET t.passenger_name = 'Смирнова Е.Д.'
WHERE w.number = 2 AND t.seat_number = 6 AND (t.passenger_name LIKE 'Ð%' OR t.passenger_name LIKE 'Ñ%');
UPDATE tickets t JOIN wagons w ON w.id = t.wagon_id
SET t.passenger_name = 'Петров П.П.'
WHERE w.number = 4 AND t.seat_number = 10 AND (t.passenger_name LIKE 'Ð%' OR t.passenger_name LIKE 'Ñ%');

-- Демонстрационные тарифы ранее задавались как 45000/30000/20000;
-- в текущем проекте это 45/30/20 белорусских рублей. Деление по порогу
-- позволяет повторно запускать миграцию без повторного изменения сумм.
UPDATE wagons SET base_price = base_price / 1000 WHERE base_price >= 1000;
UPDATE tickets SET final_price = final_price / 1000 WHERE final_price >= 1000;
UPDATE wagons SET total_revenue = total_revenue / 1000 WHERE total_revenue >= 1000;
