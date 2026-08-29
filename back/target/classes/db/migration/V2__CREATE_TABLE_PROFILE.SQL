CREATE TABLE profile (
    "name" VARCHAR(255) NOT NULL,
    "tag" VARCHAR(255) NOT NULL,
    "bio" VARCHAR(255) NOT NULL,
    "birthdate" DATE NOT NULL,
    "location" VARCHAR(255) NOT NULL,
    "website" VARCHAR(255) NOT NULL,
    "created_at" LocalDateTime NOT NULL DEFAULT now(),
)