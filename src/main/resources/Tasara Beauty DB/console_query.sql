USE tasarabeauty;

SHOW TABLES;

SELECT
    DATABASE() AS db,
    USER() AS user;
    
SELECT DISTINCT 
		size, weight, weightUnit, category 
		FROM products;
		
SELECT DISTINCT 
		category
		FROM products;
		
SELECT DISTINCT 
		subCategory
		FROM products;