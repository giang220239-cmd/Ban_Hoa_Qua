CREATE TABLE categories
(
    id            CHAR(36)                           NOT NULL,
    created_at    datetime NULL,
    updated_at    datetime NULL,
    name          VARCHAR(100) CHARACTER SET utf8mb4 NOT NULL,
    `description` TEXT NULL,
    is_deleted    BIT(1) NULL,
    CONSTRAINT pk_categories PRIMARY KEY (id)
);

CREATE TABLE contacts
(
    id         CHAR(36)                           NOT NULL,
    created_at datetime NULL,
    updated_at datetime NULL,
    name       VARCHAR(100) CHARACTER SET utf8mb4 NOT NULL,
    email      VARCHAR(100)                       NOT NULL,
    message    TEXT                               NOT NULL,
    CONSTRAINT pk_contacts PRIMARY KEY (id)
);

CREATE TABLE order_details
(
    id         CHAR(36)       NOT NULL,
    created_at datetime NULL,
    updated_at datetime NULL,
    order_id   CHAR(36)       NOT NULL,
    product_id CHAR(36)       NOT NULL,
    quantity   INT            NOT NULL,
    price      DECIMAL(10, 2) NOT NULL,
    total_line DECIMAL(12, 2) NULL,
    CONSTRAINT pk_order_details PRIMARY KEY (id)
);

CREATE TABLE order_histories
(
    id         CHAR(36)                           NOT NULL,
    created_at datetime NULL,
    updated_at datetime NULL,
    order_id   CHAR(36)                           NOT NULL,
    action     VARCHAR(255) CHARACTER SET utf8mb4 NOT NULL,
    actor_id   CHAR(36) NULL,
    timestamp  datetime                           NOT NULL,
    CONSTRAINT pk_order_histories PRIMARY KEY (id)
);

CREATE TABLE orders
(
    id                 CHAR(36)    NOT NULL,
    created_at         datetime NULL,
    updated_at         datetime NULL,
    user_id            CHAR(36)    NOT NULL,
    status             VARCHAR(20) NOT NULL,
    total_amount       DECIMAL(12, 2) NULL,
    note               TEXT NULL,
    billing_first_name VARCHAR(50) CHARACTER SET utf8mb4 NULL,
    billing_last_name  VARCHAR(50) CHARACTER SET utf8mb4 NULL,
    billing_address    VARCHAR(255) CHARACTER SET utf8mb4 NULL,
    billing_city       VARCHAR(100) CHARACTER SET utf8mb4 NULL,
    billing_country    VARCHAR(100) CHARACTER SET utf8mb4 NULL,
    billing_postcode   VARCHAR(20) NULL,
    billing_phone      VARCHAR(15) NULL,
    billing_email      VARCHAR(100) NULL,
    CONSTRAINT pk_orders PRIMARY KEY (id)
);

CREATE TABLE payments
(
    id              CHAR(36)                          NOT NULL,
    created_at      datetime NULL,
    updated_at      datetime NULL,
    order_id        CHAR(36)                          NOT NULL,
    method          VARCHAR(50) CHARACTER SET utf8mb4 NOT NULL,
    transaction_ref VARCHAR(100) NULL,
    amount          DECIMAL(12, 2) NULL,
    status          VARCHAR(20)                       NOT NULL,
    CONSTRAINT pk_payments PRIMARY KEY (id)
);

CREATE TABLE products
(
    id              CHAR(36)                           NOT NULL,
    created_at      datetime NULL,
    updated_at      datetime NULL,
    category_id     CHAR(36)                           NOT NULL,
    name            VARCHAR(200) CHARACTER SET utf8mb4 NOT NULL,
    `description`   TEXT NULL,
    content         LONGTEXT NULL,
    price           DECIMAL(10, 2)                     NOT NULL,
    promotion_price DECIMAL(10, 2) NULL,
    image_url       VARCHAR(255) NULL,
    unit            VARCHAR(20) CHARACTER SET utf8mb4 NULL,
    rating_avg      FLOAT NULL,
    is_new          BIT(1) NULL,
    is_featured     BIT(1) NULL,
    is_deleted      BIT(1) NULL,
    CONSTRAINT pk_products PRIMARY KEY (id)
);

CREATE TABLE testimonials
(
    id          CHAR(36)                           NOT NULL,
    created_at  datetime NULL,
    updated_at  datetime NULL,
    client_name VARCHAR(100) CHARACTER SET utf8mb4 NOT NULL,
    profession  VARCHAR(100) CHARACTER SET utf8mb4 NULL,
    content     TEXT                               NOT NULL,
    image_url   VARCHAR(255) NULL,
    star_rating INT NULL,
    CONSTRAINT pk_testimonials PRIMARY KEY (id)
);

CREATE TABLE users
(
    id           CHAR(36)                          NOT NULL,
    created_at   datetime NULL,
    updated_at   datetime NULL,
    username     VARCHAR(50) CHARACTER SET utf8mb4 NOT NULL,
    password     VARCHAR(255)                      NOT NULL,
    email        VARCHAR(100)                      NOT NULL,
    full_name    VARCHAR(100) CHARACTER SET utf8mb4 NULL,
    phone_number VARCHAR(15) NULL,
    `role`       VARCHAR(20) NULL,
    avatar_url   VARCHAR(255) NULL,
    is_deleted   BIT(1) NULL,
    CONSTRAINT pk_users PRIMARY KEY (id)
);

ALTER TABLE categories
    ADD CONSTRAINT uc_categories_name UNIQUE (name);

ALTER TABLE payments
    ADD CONSTRAINT uc_payments_order UNIQUE (order_id);

ALTER TABLE users
    ADD CONSTRAINT uc_users_email UNIQUE (email);

ALTER TABLE users
    ADD CONSTRAINT uc_users_username UNIQUE (username);

ALTER TABLE orders
    ADD CONSTRAINT FK_ORDERS_ON_USER FOREIGN KEY (user_id) REFERENCES users (id);

ALTER TABLE order_details
    ADD CONSTRAINT FK_ORDER_DETAILS_ON_ORDER FOREIGN KEY (order_id) REFERENCES orders (id);

ALTER TABLE order_details
    ADD CONSTRAINT FK_ORDER_DETAILS_ON_PRODUCT FOREIGN KEY (product_id) REFERENCES products (id);

ALTER TABLE order_histories
    ADD CONSTRAINT FK_ORDER_HISTORIES_ON_ACTOR FOREIGN KEY (actor_id) REFERENCES users (id);

ALTER TABLE order_histories
    ADD CONSTRAINT FK_ORDER_HISTORIES_ON_ORDER FOREIGN KEY (order_id) REFERENCES orders (id);

ALTER TABLE payments
    ADD CONSTRAINT FK_PAYMENTS_ON_ORDER FOREIGN KEY (order_id) REFERENCES orders (id);

ALTER TABLE products
    ADD CONSTRAINT FK_PRODUCTS_ON_CATEGORY FOREIGN KEY (category_id) REFERENCES categories (id);