-- CREATE TABLE raw_material (
--     id BIGSERIAL PRIMARY KEY,
--     code VARCHAR(50) NOT NULL UNIQUE,
--     name VARCHAR(150) NOT NULL,
--     quantity_in_stock NUMERIC(15,3) NOT NULL CHECK (quantity_in_stock >= 0),
--     unit VARCHAR(20) NOT NULL
-- );

-- CREATE TABLE product (
--     id BIGSERIAL PRIMARY KEY,
--     code VARCHAR(50) NOT NULL UNIQUE,
--     name VARCHAR(150) NOT NULL,
--     price NUMERIC(15,2) NOT NULL CHECK (price >= 0)
-- );

-- CREATE TABLE product_composition (
--     id BIGSERIAL PRIMARY KEY,
--     product_id BIGINT NOT NULL,
--     raw_material_id BIGINT NOT NULL,
--     quantity_required NUMERIC(15,3) NOT NULL CHECK (quantity_required > 0),

--     CONSTRAINT fk_product
--         FOREIGN KEY (product_id)
--         REFERENCES product(id)
--         ON DELETE CASCADE,

--     CONSTRAINT fk_raw_material
--         FOREIGN KEY (raw_material_id)
--         REFERENCES raw_material(id)
--         ON DELETE CASCADE,

--     CONSTRAINT unique_product_material
--         UNIQUE (product_id, raw_material_id)
-- );