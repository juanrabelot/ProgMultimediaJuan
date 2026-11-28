SET NAMES utf8mb4;
CREATE DATABASE IF NOT EXISTS pmdm CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE pmdm;

DROP TABLE IF EXISTS coches;
CREATE TABLE coches (
    id INT AUTO_INCREMENT PRIMARY KEY,
    modelo VARCHAR(100) NOT NULL,
    marca VARCHAR(100) NOT NULL,
    imagen VARCHAR(255) NOT NULL
);

INSERT INTO coches (modelo, marca, imagen) VALUES
('Mustang GT', 'Ford', 'https://thumb.wikimedia.org/wikipedia/commons/thumb/6/6e/Ford_Mustang_GT_BJ_1965_4290435.jpg/960px-Ford_Mustang_GT_BJ_1965_4290435.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail'),
('911 Turbo', 'Porsche', 'https://thumb.wikimedia.org/wikipedia/commons/thumb/0/08/Porsche_911_Turbo_%28Typ_930-3.3%29_ADAC_Deutschland_Klassik_2018_6290583.jpg/960px-Porsche_911_Turbo_%28Typ_930-3.3%29_ADAC_Deutschland_Klassik_2018_6290583.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail'),
('Aventador', 'Lamborghini', 'https://thumb.wikimedia.org/wikipedia/commons/thumb/6/6d/Geneva_International_Motor_Show_2018%2C_Le_Grand-Saconnex_%281X7A1486%29.jpg/960px-Geneva_International_Motor_Show_2018%2C_Le_Grand-Saconnex_%281X7A1486%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail'),
('Chiron', 'Bugatti', 'https://thumb.wikimedia.org/wikipedia/commons/thumb/a/ad/Bugatti_Chiron_110_Ans%2C_GIMS_2019%2C_Le_Grand-Saconnex_%28GIMS9979%29.jpg/960px-Bugatti_Chiron_110_Ans%2C_GIMS_2019%2C_Le_Grand-Saconnex_%28GIMS9979%29.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail'),
('Skyline GT-R R34', 'Nissan', 'https://thumb.wikimedia.org/wikipedia/commons/thumb/9/90/1999_Nissan_Skyline_GT-R.jpg/960px-1999_Nissan_Skyline_GT-R.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail'),
('Supra MK4', 'Toyota', 'https://thumb.wikimedia.org/wikipedia/commons/thumb/e/ee/Toyota_Supra_mk4.jpg/960px-Toyota_Supra_mk4.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail'),
('M3 E46', 'BMW', 'https://thumb.wikimedia.org/wikipedia/commons/thumb/7/70/BMW_M3_coupe_E46.jpg/960px-BMW_M3_coupe_E46.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail'),
('F40', 'Ferrari', 'https://thumb.wikimedia.org/wikipedia/commons/thumb/f/f0/Ferrari_F40_GIMS_2024_1X7A2271.jpg/960px-Ferrari_F40_GIMS_2024_1X7A2271.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail');