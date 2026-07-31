-- Câteva categorii de bază
INSERT INTO categories (id, name) VALUES
    (nextval('category_sequence'), 'Electronics'),
    (nextval('category_sequence'), 'Books'),
    (nextval('category_sequence'), 'Clothing'),
    (nextval('category_sequence'), 'Home & Garden'),
    (nextval('category_sequence'), 'Sports');

-- 5000 de produse, distribuite pe cele 5 categorii, cu preț/stoc variate
INSERT INTO products (id, name, description, price, stock, category_id)
SELECT
    nextval('product_sequence'),
    'Product ' || i,
    'Auto-generated description for product number ' || i,
    (random() * 990 + 10)::numeric(10,2),          -- preț între 10.00 și 1000.00
    (random() * 500)::int,                           -- stoc între 0 și 500
    (SELECT id FROM categories ORDER BY random() LIMIT 1)  -- categorie aleatorie
FROM generate_series(1, 200000) AS i;