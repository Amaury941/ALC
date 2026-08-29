CREATE TABLE "user" (
    "id" UUID NOT NULL DEFAULT gen_random_uuid() PRIMARY KEY,
    "tag" varchar(255) UNIQUE NOT NULL,
    "email" varchar(255) UNIQUE NOT NULL,
    "password" varchar(255) NOT NULL,
    "created_at" timestamp NOT NULL DEFAULT now()
);