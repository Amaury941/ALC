CREATE TABLE users (
    id UUID PRIMARY KEY,
    uname varchar(50) NOT NULL,
    handle varchar(5) CHECK (LENGTH(handle) >= 5),
    umail varchar(255) NOT NULL,
    upass varchar(255) NOT NULL
);