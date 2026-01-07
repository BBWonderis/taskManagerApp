CREATE TABLE "users" (
  "id" integer PRIMARY KEY,
  "username" varchar,
  "password" varchar,
  "email" varchar,
  "role" varchar,
  "created_at" timestamp
);

CREATE TABLE "tasks" (
  "id" integer PRIMARY KEY,
  "created_by" integer NOT NULL,
  "title" varchar,
  "status" varchar,
  "created_at" timestamp,
  "completed_at" timestamp,
  "folder" integer,
  "completed_by" integer
);

CREATE TABLE "folders" (
  "id" integer PRIMARY KEY,
  "parent_folder" integer,
  "created_by" integer NOT NULL,
  "title" varchar
);

CREATE TABLE "task_editors" (
  "task_id" integer NOT NULL,
  "user_id" integer NOT NULL,
  "granted_at" timestamp
);

CREATE UNIQUE INDEX ON "task_editors" ("task_id", "user_id");

COMMENT ON TABLE "task_editors" IS 'Users who are allowed to edit specific tasks';

ALTER TABLE "tasks" ADD FOREIGN KEY ("created_by") REFERENCES "users" ("id");

ALTER TABLE "tasks" ADD FOREIGN KEY ("folder") REFERENCES "folders" ("id");

ALTER TABLE "tasks" ADD FOREIGN KEY ("completed_by") REFERENCES "users" ("id");

ALTER TABLE "folders" ADD FOREIGN KEY ("parent_folder") REFERENCES "folders" ("id");

ALTER TABLE "folders" ADD FOREIGN KEY ("created_by") REFERENCES "users" ("id");

ALTER TABLE "task_editors" ADD FOREIGN KEY ("task_id") REFERENCES "tasks" ("id");

ALTER TABLE "task_editors" ADD FOREIGN KEY ("user_id") REFERENCES "users" ("id");
