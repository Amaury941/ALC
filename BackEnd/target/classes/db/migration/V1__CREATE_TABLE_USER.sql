CREATE TABLE "user" (
    "tag" varchar(15) CHECK (LENGTH("tag") >= 4) PRIMARY KEY,
    "name" varchar(50) NOT NULL,
    "email" varchar(255) NOT NULL,
    "password" varchar(255) NOT NULL
);