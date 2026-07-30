CREATE SEQUENCE category_sequence START WITH 1 INCREMENT BY 1;

CREATE TABLE categories(
    id BIGINT NOT NULL DEFAULT nextval('category_sequence'),
    name VARCHAR(255) NOT NULL,
    CONSTRAINT pk_categories PRIMARY KEY (id),
    CONSTRAINT uq_categories_name UNIQUE (name)
);
