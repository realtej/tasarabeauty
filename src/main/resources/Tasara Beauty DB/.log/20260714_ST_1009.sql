/* Info: Rows matched: 0  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Standard Size'
WHERE subCategory = 'Body Lotion'
AND weight > 100
AND weight <= 300;
/* Info: Rows matched: 1  Changed: 1  Warnings: 0 */
UPDATE products
SET size = 'Value/Jumbo Size'
WHERE subCategory = 'Body Lotion'
AND weight > 300;
/* Info: Rows matched: 2  Changed: 2  Warnings: 0 */
UPDATE products
SET size = 'Travel/Mini Size'
WHERE subCategory = 'Body Wash'
AND weight <= 100;
/* Info: Rows matched: 0  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Standard Size'
WHERE subCategory = 'Body Wash'
AND weight > 100
AND weight <= 300;
/* Info: Rows matched: 1  Changed: 1  Warnings: 0 */
UPDATE products
SET size = 'Value/Jumbo Size'
WHERE subCategory = 'Body Wash'
AND weight > 300;
/* Info: Rows matched: 2  Changed: 2  Warnings: 0 */
UPDATE products
SET size = 'Standard Size'
WHERE subCategory IN (
    'Body Butter',
    'Body Scrub'
)
AND weight <= 150;
/* Info: Rows matched: 0  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Value/Jumbo Size'
WHERE subCategory IN (
    'Body Butter',
    'Body Scrub'
)
AND weight > 150;
/* Info: Rows matched: 4  Changed: 4  Warnings: 0 */
-- =========================
-- MEN'S GROOMING
-- =========================

UPDATE products
SET size = 'Travel/Mini Size'
WHERE subCategory = 'Beard Oil'
AND weight <= 50;
/* Info: Rows matched: 8  Changed: 8  Warnings: 0 */
UPDATE products
SET size = 'Standard Size'
WHERE subCategory = 'Beard Oil'
AND weight > 50;
/* Info: Rows matched: 0  Changed: 0  Warnings: 0 */
-- =========================
-- FRAGRANCE
-- =========================

UPDATE products
SET size = 'Pocket Pack'
WHERE subCategory = 'Perfume'
AND weight <= 30;
/* Info: Rows matched: 0  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Travel/Mini Size'
WHERE subCategory = 'Perfume'
AND weight > 30
AND weight <= 60;
/* Info: Rows matched: 0  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Standard Size'
WHERE subCategory = 'Perfume'
AND weight > 60
AND weight <= 120;
/* Info: Rows matched: 6  Changed: 6  Warnings: 0 */
UPDATE products
SET size = 'Value/Jumbo Size'
WHERE subCategory = 'Perfume'
AND weight > 120;
/* Info: Rows matched: 0  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Travel/Mini Size'
WHERE subCategory = 'Body Mist'
AND weight <= 100;
/* Info: Rows matched: 0  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Standard Size'
WHERE subCategory = 'Body Mist'
AND weight > 100
AND weight <= 250;
/* Info: Rows matched: 6  Changed: 6  Warnings: 0 */
UPDATE products
SET size = 'Value/Jumbo Size'
WHERE subCategory = 'Body Mist'
AND weight > 250;
/* Info: Rows matched: 0  Changed: 0  Warnings: 0 */
/* Affected rows: 97  Found rows: 0  Warnings: 0  Duration for 46 queries: 0.141 sec. */
USE tasarabeauty;
-- =========================
-- MAKEUP
-- =========================

UPDATE products
SET size = 'Pocket Pack'
WHERE subCategory IN (
    'Lipstick',
    'Lip Balm',
    'Kajal',
    'Eyeliner',
    'Mascara',
    'Concealer',
    'Compact Powder'
);
/* Info: Rows matched: 21  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Travel/Mini Size'
WHERE subCategory IN (
    'Foundation',
    'Primer',
    'Setting Spray'
)
AND weight <= 20;
/* Info: Rows matched: 0  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Standard Size'
WHERE subCategory IN (
    'Foundation',
    'Primer',
    'Setting Spray'
)
AND weight > 20;
/* Info: Rows matched: 4  Changed: 0  Warnings: 0 */
-- =========================
-- SKINCARE
-- =========================

UPDATE products
SET size = 'Pocket Pack'
WHERE subCategory = 'Eye Cream';
/* Info: Rows matched: 2  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Travel/Mini Size'
WHERE subCategory IN (
    'Serum',
    'Face Oil'
)
AND weight <= 20;
/* Info: Rows matched: 0  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Standard Size'
WHERE subCategory IN (
    'Serum',
    'Face Oil'
)
AND weight > 20;
/* Info: Rows matched: 3  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Travel/Mini Size'
WHERE subCategory IN (
    'Face Wash',
    'Cleanser'
)
AND weight <= 75;
/* Info: Rows matched: 0  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Standard Size'
WHERE subCategory IN (
    'Face Wash',
    'Cleanser'
)
AND weight > 75
AND weight <= 200;
/* Info: Rows matched: 5  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Value/Jumbo Size'
WHERE subCategory IN (
    'Face Wash',
    'Cleanser'
)
AND weight > 200;
/* Info: Rows matched: 0  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Travel/Mini Size'
WHERE subCategory IN (
    'Day Cream',
    'Night Cream',
    'Moisturizer',
    'Hand Cream'
)
AND weight <= 30;
/* Info: Rows matched: 0  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Standard Size'
WHERE subCategory IN (
    'Day Cream',
    'Night Cream',
    'Moisturizer',
    'Hand Cream'
)
AND weight > 30
AND weight <= 100;
/* Info: Rows matched: 9  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Value/Jumbo Size'
WHERE subCategory IN (
    'Day Cream',
    'Night Cream',
    'Moisturizer',
    'Hand Cream'
)
AND weight > 100;
/* Info: Rows matched: 0  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Travel/Mini Size'
WHERE subCategory IN (
    'Toner',
    'Essence'
)
AND weight <= 100;
/* Info: Rows matched: 0  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Standard Size'
WHERE subCategory IN (
    'Toner',
    'Essence'
)
AND weight > 100
AND weight <= 250;
/* Info: Rows matched: 4  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Value/Jumbo Size'
WHERE subCategory IN (
    'Toner',
    'Essence'
)
AND weight > 250;
/* Info: Rows matched: 0  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Travel/Mini Size'
WHERE subCategory = 'Face Mask'
AND weight <= 75;
/* Info: Rows matched: 0  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Standard Size'
WHERE subCategory = 'Face Mask'
AND weight > 75
AND weight <= 175;
/* Info: Rows matched: 2  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Value/Jumbo Size'
WHERE subCategory = 'Face Mask'
AND weight > 175;
/* Info: Rows matched: 0  Changed: 0  Warnings: 0 */
-- =========================
-- HAIR CARE
-- =========================

UPDATE products
SET size = 'Travel/Mini Size'
WHERE subCategory IN (
    'Hair Serum',
    'Scalp Serum'
)
AND weight <= 20;
/* Info: Rows matched: 0  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Standard Size'
WHERE subCategory IN (
    'Hair Serum',
    'Scalp Serum'
)
AND weight > 20;
/* Info: Rows matched: 5  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Travel/Mini Size'
WHERE subCategory = 'Hair Oil'
AND weight <= 100;
/* Info: Rows matched: 0  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Standard Size'
WHERE subCategory = 'Hair Oil'
AND weight > 100
AND weight <= 250;
/* Info: Rows matched: 3  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Value/Jumbo Size'
WHERE subCategory = 'Hair Oil'
AND weight > 250;
/* Info: Rows matched: 0  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Travel/Mini Size'
WHERE subCategory IN (
    'Shampoo',
    'Conditioner'
)
AND weight <= 100;
/* Info: Rows matched: 0  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Standard Size'
WHERE subCategory IN (
    'Shampoo',
    'Conditioner'
)
AND weight > 100
AND weight <= 350;
/* Info: Rows matched: 3  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Value/Jumbo Size'
WHERE subCategory IN (
    'Shampoo',
    'Conditioner'
)
AND weight > 350;
/* Info: Rows matched: 4  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Standard Size'
WHERE subCategory = 'Hair Mask'
AND weight <= 150;
/* Info: Rows matched: 0  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Value/Jumbo Size'
WHERE subCategory = 'Hair Mask'
AND weight > 150;
/* Info: Rows matched: 3  Changed: 0  Warnings: 0 */
-- =========================
-- BODY CARE
-- =========================

UPDATE products
SET size = 'Travel/Mini Size'
WHERE subCategory = 'Body Lotion'
AND weight <= 100;
/* Info: Rows matched: 0  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Standard Size'
WHERE subCategory = 'Body Lotion'
AND weight > 100
AND weight <= 300;
/* Info: Rows matched: 1  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Value/Jumbo Size'
WHERE subCategory = 'Body Lotion'
AND weight > 300;
/* Info: Rows matched: 2  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Travel/Mini Size'
WHERE subCategory = 'Body Wash'
AND weight <= 100;
/* Info: Rows matched: 0  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Standard Size'
WHERE subCategory = 'Body Wash'
AND weight > 100
AND weight <= 300;
/* Info: Rows matched: 1  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Value/Jumbo Size'
WHERE subCategory = 'Body Wash'
AND weight > 300;
/* Info: Rows matched: 2  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Standard Size'
WHERE subCategory IN (
    'Body Butter',
    'Body Scrub'
)
AND weight <= 150;
/* Info: Rows matched: 0  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Value/Jumbo Size'
WHERE subCategory IN (
    'Body Butter',
    'Body Scrub'
)
AND weight > 150;
/* Info: Rows matched: 4  Changed: 0  Warnings: 0 */
-- =========================
-- MEN'S GROOMING
-- =========================

UPDATE products
SET size = 'Travel/Mini Size'
WHERE subCategory = 'Beard Oil'
AND weight <= 50;
/* Info: Rows matched: 8  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Standard Size'
WHERE subCategory = 'Beard Oil'
AND weight > 50;
/* Info: Rows matched: 0  Changed: 0  Warnings: 0 */
-- =========================
-- FRAGRANCE
-- =========================

UPDATE products
SET size = 'Pocket Pack'
WHERE subCategory = 'Perfume'
AND weight <= 30;
/* Info: Rows matched: 0  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Travel/Mini Size'
WHERE subCategory = 'Perfume'
AND weight > 30
AND weight <= 60;
/* Info: Rows matched: 0  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Standard Size'
WHERE subCategory = 'Perfume'
AND weight > 60
AND weight <= 120;
/* Info: Rows matched: 6  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Value/Jumbo Size'
WHERE subCategory = 'Perfume'
AND weight > 120;
/* Info: Rows matched: 0  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Travel/Mini Size'
WHERE subCategory = 'Body Mist'
AND weight <= 100;
/* Info: Rows matched: 0  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Standard Size'
WHERE subCategory = 'Body Mist'
AND weight > 100
AND weight <= 250;
/* Info: Rows matched: 6  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Value/Jumbo Size'
WHERE subCategory = 'Body Mist'
AND weight > 250;
/* Info: Rows matched: 0  Changed: 0  Warnings: 0 */
/* Affected rows: 0  Found rows: 0  Warnings: 0  Duration for 46 queries: 0.016 sec. */
SELECT `DEFAULT_COLLATION_NAME` FROM `information_schema`.`SCHEMATA` WHERE `SCHEMA_NAME`='tasarabeauty';
SHOW TABLE STATUS FROM `tasarabeauty`;
SHOW FUNCTION STATUS WHERE LOWER(Db) = LOWER('tasarabeauty');
SHOW PROCEDURE STATUS WHERE LOWER(Db) = LOWER('tasarabeauty');
SHOW TRIGGERS FROM `tasarabeauty`;
SELECT *, EVENT_SCHEMA AS `Db`, EVENT_NAME AS `Name` FROM INFORMATION_SCHEMA.`EVENTS` WHERE EVENT_SCHEMA='tasarabeauty';
SELECT * FROM `information_schema`.`COLUMNS` WHERE TABLE_SCHEMA='tasarabeauty' AND TABLE_NAME='products' ORDER BY ORDINAL_POSITION;
SHOW KEYS FROM `products` FROM `tasarabeauty`;
SELECT * FROM information_schema.REFERENTIAL_CONSTRAINTS WHERE   CONSTRAINT_SCHEMA='tasarabeauty'   AND TABLE_NAME='products'   AND REFERENCED_TABLE_NAME IS NOT NULL;
SELECT * FROM information_schema.KEY_COLUMN_USAGE WHERE   TABLE_SCHEMA='tasarabeauty'   AND TABLE_NAME='products'   AND REFERENCED_TABLE_NAME IS NOT NULL;
SHOW CREATE TABLE `tasarabeauty`.`products`;
SELECT tc.CONSTRAINT_NAME, cc.CHECK_CLAUSE FROM `information_schema`.`CHECK_CONSTRAINTS` AS cc, `information_schema`.`TABLE_CONSTRAINTS` AS tc WHERE tc.CONSTRAINT_SCHEMA='tasarabeauty' AND tc.TABLE_NAME='products' AND tc.CONSTRAINT_TYPE='CHECK' AND tc.CONSTRAINT_SCHEMA=cc.CONSTRAINT_SCHEMA AND tc.CONSTRAINT_NAME=cc.CONSTRAINT_NAME;
/* Entering session "Tasara Beauty DB" */
SELECT  `id`,  `active`,  `averageRating`, LEFT(`benefits`, 256),  `brand`,  `category`,  `color`,  `createdAt`,  `discountPercentage`,  `discountPrice`,  `featured`,  `fragrance`, LEFT(`fullDescription`, 256),  `hairType`, LEFT(`image1`, 256), LEFT(`image2`, 256), LEFT(`image3`, 256),  `inStock`, LEFT(`ingredients`, 256),  `price`,  `productName`,  `reviewCount`,  `shade`, LEFT(`shortDescription`, 256),  `size`,  `skinType`,  `stockQuantity`,  `subCategory`, LEFT(`thumbnailImage`, 256),  `updatedAt`, LEFT(`usageInstructions`, 256),  `volume`,  `weight`,  `weightUnit` FROM `tasarabeauty`.`products` ORDER BY `size` ASC LIMIT 1000;
USE tasarabeauty;
-- =========================
-- MAKEUP
-- =========================

UPDATE products
SET size = 'Pocket Pack'
WHERE subCategory IN (
    'Lipstick',
    'Lip Balm',
    'Kajal',
    'Eyeliner',
    'Mascara',
    'Concealer',
    'Compact Powder'
);
/* Info: Rows matched: 21  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Travel/Mini Size'
WHERE subCategory IN (
    'Foundation',
    'Primer',
    'Setting Spray'
)
AND weight <= 20;
/* Info: Rows matched: 0  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Standard Size'
WHERE subCategory IN (
    'Foundation',
    'Primer',
    'Setting Spray'
)
AND weight > 20;
/* Info: Rows matched: 4  Changed: 0  Warnings: 0 */
-- =========================
-- SKINCARE
-- =========================

UPDATE products
SET size = 'Pocket Pack'
WHERE subCategory = 'Eye Cream';
/* Info: Rows matched: 2  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Travel/Mini Size'
WHERE subCategory IN (
    'Serum',
    'Face Oil'
)
AND weight <= 20;
/* Info: Rows matched: 0  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Standard Size'
WHERE subCategory IN (
    'Serum',
    'Face Oil'
)
AND weight > 20;
/* Info: Rows matched: 3  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Travel/Mini Size'
WHERE subCategory IN (
    'Face Wash',
    'Cleanser'
)
AND weight <= 75;
/* Info: Rows matched: 0  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Standard Size'
WHERE subCategory IN (
    'Face Wash',
    'Cleanser'
)
AND weight > 75
AND weight <= 200;
/* Info: Rows matched: 5  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Value/Jumbo Size'
WHERE subCategory IN (
    'Face Wash',
    'Cleanser'
)
AND weight > 200;
/* Info: Rows matched: 0  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Travel/Mini Size'
WHERE subCategory IN (
    'Day Cream',
    'Night Cream',
    'Moisturizer',
    'Hand Cream'
)
AND weight <= 30;
/* Info: Rows matched: 0  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Standard Size'
WHERE subCategory IN (
    'Day Cream',
    'Night Cream',
    'Moisturizer',
    'Hand Cream'
)
AND weight > 30
AND weight <= 100;
/* Info: Rows matched: 9  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Value/Jumbo Size'
WHERE subCategory IN (
    'Day Cream',
    'Night Cream',
    'Moisturizer',
    'Hand Cream'
)
AND weight > 100;
/* Info: Rows matched: 0  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Travel/Mini Size'
WHERE subCategory IN (
    'Toner',
    'Essence'
)
AND weight <= 100;
/* Info: Rows matched: 0  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Standard Size'
WHERE subCategory IN (
    'Toner',
    'Essence'
)
AND weight > 100
AND weight <= 250;
/* Info: Rows matched: 4  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Value/Jumbo Size'
WHERE subCategory IN (
    'Toner',
    'Essence'
)
AND weight > 250;
/* Info: Rows matched: 0  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Travel/Mini Size'
WHERE subCategory = 'Face Mask'
AND weight <= 75;
/* Info: Rows matched: 0  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Standard Size'
WHERE subCategory = 'Face Mask'
AND weight > 75
AND weight <= 175;
/* Info: Rows matched: 2  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Value/Jumbo Size'
WHERE subCategory = 'Face Mask'
AND weight > 175;
/* Info: Rows matched: 0  Changed: 0  Warnings: 0 */
-- =========================
-- HAIR CARE
-- =========================

UPDATE products
SET size = 'Travel/Mini Size'
WHERE subCategory IN (
    'Hair Serum',
    'Scalp Serum'
)
AND weight <= 20;
/* Info: Rows matched: 0  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Standard Size'
WHERE subCategory IN (
    'Hair Serum',
    'Scalp Serum'
)
AND weight > 20;
/* Info: Rows matched: 5  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Travel/Mini Size'
WHERE subCategory = 'Hair Oil'
AND weight <= 100;
/* Info: Rows matched: 0  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Standard Size'
WHERE subCategory = 'Hair Oil'
AND weight > 100
AND weight <= 250;
/* Info: Rows matched: 3  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Value/Jumbo Size'
WHERE subCategory = 'Hair Oil'
AND weight > 250;
/* Info: Rows matched: 0  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Travel/Mini Size'
WHERE subCategory IN (
    'Shampoo',
    'Conditioner'
)
AND weight <= 100;
/* Info: Rows matched: 0  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Standard Size'
WHERE subCategory IN (
    'Shampoo',
    'Conditioner'
)
AND weight > 100
AND weight <= 350;
/* Info: Rows matched: 3  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Value/Jumbo Size'
WHERE subCategory IN (
    'Shampoo',
    'Conditioner'
)
AND weight > 350;
/* Info: Rows matched: 4  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Standard Size'
WHERE subCategory = 'Hair Mask'
AND weight <= 150;
/* Info: Rows matched: 0  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Value/Jumbo Size'
WHERE subCategory = 'Hair Mask'
AND weight > 150;
/* Info: Rows matched: 3  Changed: 0  Warnings: 0 */
-- =========================
-- BODY CARE
-- =========================

UPDATE products
SET size = 'Travel/Mini Size'
WHERE subCategory = 'Body Lotion'
AND weight <= 100;
/* Info: Rows matched: 0  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Standard Size'
WHERE subCategory = 'Body Lotion'
AND weight > 100
AND weight <= 300;
/* Info: Rows matched: 1  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Value/Jumbo Size'
WHERE subCategory = 'Body Lotion'
AND weight > 300;
/* Info: Rows matched: 2  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Travel/Mini Size'
WHERE subCategory = 'Body Wash'
AND weight <= 100;
/* Info: Rows matched: 0  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Standard Size'
WHERE subCategory = 'Body Wash'
AND weight > 100
AND weight <= 300;
/* Info: Rows matched: 1  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Value/Jumbo Size'
WHERE subCategory = 'Body Wash'
AND weight > 300;
/* Info: Rows matched: 2  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Standard Size'
WHERE subCategory IN (
    'Body Butter',
    'Body Scrub'
)
AND weight <= 150;
/* Info: Rows matched: 0  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Value/Jumbo Size'
WHERE subCategory IN (
    'Body Butter',
    'Body Scrub'
)
AND weight > 150;
/* Info: Rows matched: 4  Changed: 0  Warnings: 0 */
-- =========================
-- MEN'S GROOMING
-- =========================

UPDATE products
SET size = 'Travel/Mini Size'
WHERE subCategory = 'Beard Oil'
AND weight <= 50;
/* Info: Rows matched: 8  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Standard Size'
WHERE subCategory = 'Beard Oil'
AND weight > 50;
/* Info: Rows matched: 0  Changed: 0  Warnings: 0 */
-- =========================
-- FRAGRANCE
-- =========================

UPDATE products
SET size = 'Pocket Pack'
WHERE subCategory = 'Perfume'
AND weight <= 30;
/* Info: Rows matched: 0  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Travel/Mini Size'
WHERE subCategory = 'Perfume'
AND weight > 30
AND weight <= 60;
/* Info: Rows matched: 0  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Standard Size'
WHERE subCategory = 'Perfume'
AND weight > 60
AND weight <= 120;
/* Info: Rows matched: 6  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Value/Jumbo Size'
WHERE subCategory = 'Perfume'
AND weight > 120;
/* Info: Rows matched: 0  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Travel/Mini Size'
WHERE subCategory = 'Body Mist'
AND weight <= 100;
/* Info: Rows matched: 0  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Standard Size'
WHERE subCategory = 'Body Mist'
AND weight > 100
AND weight <= 250;
/* Info: Rows matched: 6  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Value/Jumbo Size'
WHERE subCategory = 'Body Mist'
AND weight > 250;
/* Info: Rows matched: 0  Changed: 0  Warnings: 0 */
UPDATE products
SET size = 'Standard Size'
WHERE subCategory = 'Sunscreen'
  AND weight BETWEEN 50 AND 100
  AND weightUnit = 'mL';
/* Info: Rows matched: 2  Changed: 2  Warnings: 0 */
/* Affected rows: 2  Found rows: 0  Warnings: 0  Duration for 47 queries: 0.080 sec. */
SELECT `DEFAULT_COLLATION_NAME` FROM `information_schema`.`SCHEMATA` WHERE `SCHEMA_NAME`='tasarabeauty';
SHOW TABLE STATUS FROM `tasarabeauty`;
SHOW FUNCTION STATUS WHERE LOWER(Db) = LOWER('tasarabeauty');
SHOW PROCEDURE STATUS WHERE LOWER(Db) = LOWER('tasarabeauty');
SHOW TRIGGERS FROM `tasarabeauty`;
SELECT *, EVENT_SCHEMA AS `Db`, EVENT_NAME AS `Name` FROM INFORMATION_SCHEMA.`EVENTS` WHERE EVENT_SCHEMA='tasarabeauty';
SELECT * FROM `information_schema`.`COLUMNS` WHERE TABLE_SCHEMA='tasarabeauty' AND TABLE_NAME='products' ORDER BY ORDINAL_POSITION;
SHOW KEYS FROM `products` FROM `tasarabeauty`;
SELECT * FROM information_schema.REFERENTIAL_CONSTRAINTS WHERE   CONSTRAINT_SCHEMA='tasarabeauty'   AND TABLE_NAME='products'   AND REFERENCED_TABLE_NAME IS NOT NULL;
SELECT * FROM information_schema.KEY_COLUMN_USAGE WHERE   TABLE_SCHEMA='tasarabeauty'   AND TABLE_NAME='products'   AND REFERENCED_TABLE_NAME IS NOT NULL;
SHOW CREATE TABLE `tasarabeauty`.`products`;
SELECT tc.CONSTRAINT_NAME, cc.CHECK_CLAUSE FROM `information_schema`.`CHECK_CONSTRAINTS` AS cc, `information_schema`.`TABLE_CONSTRAINTS` AS tc WHERE tc.CONSTRAINT_SCHEMA='tasarabeauty' AND tc.TABLE_NAME='products' AND tc.CONSTRAINT_TYPE='CHECK' AND tc.CONSTRAINT_SCHEMA=cc.CONSTRAINT_SCHEMA AND tc.CONSTRAINT_NAME=cc.CONSTRAINT_NAME;
/* Entering session "Tasara Beauty DB" */
SELECT  `id`,  `active`,  `averageRating`, LEFT(`benefits`, 256),  `brand`,  `category`,  `color`,  `createdAt`,  `discountPercentage`,  `discountPrice`,  `featured`,  `fragrance`, LEFT(`fullDescription`, 256),  `hairType`, LEFT(`image1`, 256), LEFT(`image2`, 256), LEFT(`image3`, 256),  `inStock`, LEFT(`ingredients`, 256),  `price`,  `productName`,  `reviewCount`,  `shade`, LEFT(`shortDescription`, 256),  `size`,  `skinType`,  `stockQuantity`,  `subCategory`, LEFT(`thumbnailImage`, 256),  `updatedAt`, LEFT(`usageInstructions`, 256),  `volume`,  `weight`,  `weightUnit` FROM `tasarabeauty`.`products` ORDER BY `size` ASC LIMIT 1000;
/* Loading file "D:\tasarabeauty\src\main\resources\Tasara Beauty DB\Products.sql" (156.9 KiB) into query tab #3 */
SHOW CREATE TABLE `tasarabeauty`.`products`;
SELECT * FROM `information_schema`.`COLUMNS` WHERE TABLE_SCHEMA='tasarabeauty' AND TABLE_NAME='user' ORDER BY ORDINAL_POSITION;
SHOW KEYS FROM `user` FROM `tasarabeauty`;
SELECT * FROM information_schema.REFERENTIAL_CONSTRAINTS WHERE   CONSTRAINT_SCHEMA='tasarabeauty'   AND TABLE_NAME='user'   AND REFERENCED_TABLE_NAME IS NOT NULL;
SELECT * FROM information_schema.KEY_COLUMN_USAGE WHERE   TABLE_SCHEMA='tasarabeauty'   AND TABLE_NAME='user'   AND REFERENCED_TABLE_NAME IS NOT NULL;
SHOW CREATE TABLE `tasarabeauty`.`user`;
SELECT tc.CONSTRAINT_NAME, cc.CHECK_CLAUSE FROM `information_schema`.`CHECK_CONSTRAINTS` AS cc, `information_schema`.`TABLE_CONSTRAINTS` AS tc WHERE tc.CONSTRAINT_SCHEMA='tasarabeauty' AND tc.TABLE_NAME='user' AND tc.CONSTRAINT_TYPE='CHECK' AND tc.CONSTRAINT_SCHEMA=cc.CONSTRAINT_SCHEMA AND tc.CONSTRAINT_NAME=cc.CONSTRAINT_NAME;
ALTER TABLE `user`
	COMMENT='Registered users';
/* Info: Records: 0  Duplicates: 0  Warnings: 0 */
SELECT `DEFAULT_COLLATION_NAME` FROM `information_schema`.`SCHEMATA` WHERE `SCHEMA_NAME`='tasarabeauty';
SHOW TABLE STATUS FROM `tasarabeauty`;
SHOW FUNCTION STATUS WHERE LOWER(Db) = LOWER('tasarabeauty');
SHOW PROCEDURE STATUS WHERE LOWER(Db) = LOWER('tasarabeauty');
SHOW TRIGGERS FROM `tasarabeauty`;
SELECT *, EVENT_SCHEMA AS `Db`, EVENT_NAME AS `Name` FROM INFORMATION_SCHEMA.`EVENTS` WHERE EVENT_SCHEMA='tasarabeauty';
SELECT * FROM `information_schema`.`COLUMNS` WHERE TABLE_SCHEMA='tasarabeauty' AND TABLE_NAME='user' ORDER BY ORDINAL_POSITION;
SHOW KEYS FROM `user` FROM `tasarabeauty`;
SELECT * FROM information_schema.REFERENTIAL_CONSTRAINTS WHERE   CONSTRAINT_SCHEMA='tasarabeauty'   AND TABLE_NAME='user'   AND REFERENCED_TABLE_NAME IS NOT NULL;
SELECT * FROM information_schema.KEY_COLUMN_USAGE WHERE   TABLE_SCHEMA='tasarabeauty'   AND TABLE_NAME='user'   AND REFERENCED_TABLE_NAME IS NOT NULL;
SHOW CREATE TABLE `tasarabeauty`.`user`;
SELECT tc.CONSTRAINT_NAME, cc.CHECK_CLAUSE FROM `information_schema`.`CHECK_CONSTRAINTS` AS cc, `information_schema`.`TABLE_CONSTRAINTS` AS tc WHERE tc.CONSTRAINT_SCHEMA='tasarabeauty' AND tc.TABLE_NAME='user' AND tc.CONSTRAINT_TYPE='CHECK' AND tc.CONSTRAINT_SCHEMA=cc.CONSTRAINT_SCHEMA AND tc.CONSTRAINT_NAME=cc.CONSTRAINT_NAME;
/* Entering session "Tasara Beauty DB" */
SELECT * FROM `information_schema`.`COLUMNS` WHERE TABLE_SCHEMA='tasarabeauty' AND TABLE_NAME='products' ORDER BY ORDINAL_POSITION;
SHOW KEYS FROM `products` FROM `tasarabeauty`;
SELECT * FROM information_schema.REFERENTIAL_CONSTRAINTS WHERE   CONSTRAINT_SCHEMA='tasarabeauty'   AND TABLE_NAME='products'   AND REFERENCED_TABLE_NAME IS NOT NULL;
SELECT * FROM information_schema.KEY_COLUMN_USAGE WHERE   TABLE_SCHEMA='tasarabeauty'   AND TABLE_NAME='products'   AND REFERENCED_TABLE_NAME IS NOT NULL;
SHOW CREATE TABLE `tasarabeauty`.`products`;
SELECT tc.CONSTRAINT_NAME, cc.CHECK_CLAUSE FROM `information_schema`.`CHECK_CONSTRAINTS` AS cc, `information_schema`.`TABLE_CONSTRAINTS` AS tc WHERE tc.CONSTRAINT_SCHEMA='tasarabeauty' AND tc.TABLE_NAME='products' AND tc.CONSTRAINT_TYPE='CHECK' AND tc.CONSTRAINT_SCHEMA=cc.CONSTRAINT_SCHEMA AND tc.CONSTRAINT_NAME=cc.CONSTRAINT_NAME;
ALTER TABLE `products`
	COMMENT='Cosmetic products';
/* Info: Records: 0  Duplicates: 0  Warnings: 0 */
SELECT `DEFAULT_COLLATION_NAME` FROM `information_schema`.`SCHEMATA` WHERE `SCHEMA_NAME`='tasarabeauty';
SHOW TABLE STATUS FROM `tasarabeauty`;
SHOW FUNCTION STATUS WHERE LOWER(Db) = LOWER('tasarabeauty');
SHOW PROCEDURE STATUS WHERE LOWER(Db) = LOWER('tasarabeauty');
SHOW TRIGGERS FROM `tasarabeauty`;
SELECT *, EVENT_SCHEMA AS `Db`, EVENT_NAME AS `Name` FROM INFORMATION_SCHEMA.`EVENTS` WHERE EVENT_SCHEMA='tasarabeauty';
SELECT * FROM `information_schema`.`COLUMNS` WHERE TABLE_SCHEMA='tasarabeauty' AND TABLE_NAME='products' ORDER BY ORDINAL_POSITION;
SHOW KEYS FROM `products` FROM `tasarabeauty`;
SELECT * FROM information_schema.REFERENTIAL_CONSTRAINTS WHERE   CONSTRAINT_SCHEMA='tasarabeauty'   AND TABLE_NAME='products'   AND REFERENCED_TABLE_NAME IS NOT NULL;
SELECT * FROM information_schema.KEY_COLUMN_USAGE WHERE   TABLE_SCHEMA='tasarabeauty'   AND TABLE_NAME='products'   AND REFERENCED_TABLE_NAME IS NOT NULL;
SHOW CREATE TABLE `tasarabeauty`.`products`;
SELECT tc.CONSTRAINT_NAME, cc.CHECK_CLAUSE FROM `information_schema`.`CHECK_CONSTRAINTS` AS cc, `information_schema`.`TABLE_CONSTRAINTS` AS tc WHERE tc.CONSTRAINT_SCHEMA='tasarabeauty' AND tc.TABLE_NAME='products' AND tc.CONSTRAINT_TYPE='CHECK' AND tc.CONSTRAINT_SCHEMA=cc.CONSTRAINT_SCHEMA AND tc.CONSTRAINT_NAME=cc.CONSTRAINT_NAME;
/* Ending session "Tasara Beauty DB" */