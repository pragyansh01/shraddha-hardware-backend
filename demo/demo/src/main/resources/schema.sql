DROP TABLE IF EXISTS products;

CREATE TABLE products (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    buy_price DOUBLE NOT NULL,
    sell_price DOUBLE NOT NULL,
    stock_info VARCHAR(255) NOT NULL,
    image_longblob LONGBLOB
);