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

UPDATE products
SET size = 'Travel/Mini Size'
WHERE subCategory IN (
    'Foundation',
    'Primer',
    'Setting Spray'
)
AND weight <= 20;

UPDATE products
SET size = 'Standard Size'
WHERE subCategory IN (
    'Foundation',
    'Primer',
    'Setting Spray'
)
AND weight > 20;


-- =========================
-- SKINCARE
-- =========================

UPDATE products
SET size = 'Pocket Pack'
WHERE subCategory = 'Eye Cream';

UPDATE products
SET size = 'Travel/Mini Size'
WHERE subCategory IN (
    'Serum',
    'Face Oil'
)
AND weight <= 20;

UPDATE products
SET size = 'Standard Size'
WHERE subCategory IN (
    'Serum',
    'Face Oil'
)
AND weight > 20;

UPDATE products
SET size = 'Travel/Mini Size'
WHERE subCategory IN (
    'Face Wash',
    'Cleanser'
)
AND weight <= 75;

UPDATE products
SET size = 'Standard Size'
WHERE subCategory IN (
    'Face Wash',
    'Cleanser'
)
AND weight > 75
AND weight <= 200;

UPDATE products
SET size = 'Value/Jumbo Size'
WHERE subCategory IN (
    'Face Wash',
    'Cleanser'
)
AND weight > 200;

UPDATE products
SET size = 'Travel/Mini Size'
WHERE subCategory IN (
    'Day Cream',
    'Night Cream',
    'Moisturizer',
    'Hand Cream'
)
AND weight <= 30;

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

UPDATE products
SET size = 'Value/Jumbo Size'
WHERE subCategory IN (
    'Day Cream',
    'Night Cream',
    'Moisturizer',
    'Hand Cream'
)
AND weight > 100;

UPDATE products
SET size = 'Travel/Mini Size'
WHERE subCategory IN (
    'Toner',
    'Essence'
)
AND weight <= 100;

UPDATE products
SET size = 'Standard Size'
WHERE subCategory IN (
    'Toner',
    'Essence'
)
AND weight > 100
AND weight <= 250;

UPDATE products
SET size = 'Value/Jumbo Size'
WHERE subCategory IN (
    'Toner',
    'Essence'
)
AND weight > 250;

UPDATE products
SET size = 'Travel/Mini Size'
WHERE subCategory = 'Face Mask'
AND weight <= 75;

UPDATE products
SET size = 'Standard Size'
WHERE subCategory = 'Face Mask'
AND weight > 75
AND weight <= 175;

UPDATE products
SET size = 'Value/Jumbo Size'
WHERE subCategory = 'Face Mask'
AND weight > 175;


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

UPDATE products
SET size = 'Standard Size'
WHERE subCategory IN (
    'Hair Serum',
    'Scalp Serum'
)
AND weight > 20;

UPDATE products
SET size = 'Travel/Mini Size'
WHERE subCategory = 'Hair Oil'
AND weight <= 100;

UPDATE products
SET size = 'Standard Size'
WHERE subCategory = 'Hair Oil'
AND weight > 100
AND weight <= 250;

UPDATE products
SET size = 'Value/Jumbo Size'
WHERE subCategory = 'Hair Oil'
AND weight > 250;

UPDATE products
SET size = 'Travel/Mini Size'
WHERE subCategory IN (
    'Shampoo',
    'Conditioner'
)
AND weight <= 100;

UPDATE products
SET size = 'Standard Size'
WHERE subCategory IN (
    'Shampoo',
    'Conditioner'
)
AND weight > 100
AND weight <= 350;

UPDATE products
SET size = 'Value/Jumbo Size'
WHERE subCategory IN (
    'Shampoo',
    'Conditioner'
)
AND weight > 350;

UPDATE products
SET size = 'Standard Size'
WHERE subCategory = 'Hair Mask'
AND weight <= 150;

UPDATE products
SET size = 'Value/Jumbo Size'
WHERE subCategory = 'Hair Mask'
AND weight > 150;


-- =========================
-- BODY CARE
-- =========================

UPDATE products
SET size = 'Travel/Mini Size'
WHERE subCategory = 'Body Lotion'
AND weight <= 100;

UPDATE products
SET size = 'Standard Size'
WHERE subCategory = 'Body Lotion'
AND weight > 100
AND weight <= 300;

UPDATE products
SET size = 'Value/Jumbo Size'
WHERE subCategory = 'Body Lotion'
AND weight > 300;

UPDATE products
SET size = 'Travel/Mini Size'
WHERE subCategory = 'Body Wash'
AND weight <= 100;

UPDATE products
SET size = 'Standard Size'
WHERE subCategory = 'Body Wash'
AND weight > 100
AND weight <= 300;

UPDATE products
SET size = 'Value/Jumbo Size'
WHERE subCategory = 'Body Wash'
AND weight > 300;

UPDATE products
SET size = 'Standard Size'
WHERE subCategory IN (
    'Body Butter',
    'Body Scrub'
)
AND weight <= 150;

UPDATE products
SET size = 'Value/Jumbo Size'
WHERE subCategory IN (
    'Body Butter',
    'Body Scrub'
)
AND weight > 150;


-- =========================
-- MEN'S GROOMING
-- =========================

UPDATE products
SET size = 'Travel/Mini Size'
WHERE subCategory = 'Beard Oil'
AND weight <= 50;

UPDATE products
SET size = 'Standard Size'
WHERE subCategory = 'Beard Oil'
AND weight > 50;


-- =========================
-- FRAGRANCE
-- =========================

UPDATE products
SET size = 'Pocket Pack'
WHERE subCategory = 'Perfume'
AND weight <= 30;

UPDATE products
SET size = 'Travel/Mini Size'
WHERE subCategory = 'Perfume'
AND weight > 30
AND weight <= 60;

UPDATE products
SET size = 'Standard Size'
WHERE subCategory = 'Perfume'
AND weight > 60
AND weight <= 120;

UPDATE products
SET size = 'Value/Jumbo Size'
WHERE subCategory = 'Perfume'
AND weight > 120;

UPDATE products
SET size = 'Travel/Mini Size'
WHERE subCategory = 'Body Mist'
AND weight <= 100;

UPDATE products
SET size = 'Standard Size'
WHERE subCategory = 'Body Mist'
AND weight > 100
AND weight <= 250;

UPDATE products
SET size = 'Value/Jumbo Size'
WHERE subCategory = 'Body Mist'
AND weight > 250;

UPDATE products
SET size = 'Standard Size'
WHERE subCategory = 'Sunscreen'
  AND weight BETWEEN 50 AND 100
  AND weightUnit = 'mL';