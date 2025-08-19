create extension if not exists "uuid-ossp";

create table if not exists users (
  id uuid primary key,
  email varchar(200) unique not null,
  password_hash varchar(200) not null,
  name varchar(200),
  role varchar(16) not null check (role in ('STUDENT','INSTRUCTOR','ADMIN')),
  created_at timestamp default now()
);

create table if not exists courses (
  id uuid primary key,
  title varchar(120) not null,
  price numeric(8,2) not null,
  status varchar(12) not null check (status in ('DRAFT','PUBLISHED')),
  instructor_id uuid references users(id),
  asset_url varchar(2000),
  created_at timestamp default now()
);

create table if not exists orders (
  id uuid primary key,
  user_id uuid references users(id),
  course_id uuid references courses(id),
  amount numeric(8,2) not null,
  status varchar(12) not null check (status in ('PENDING','APPROVED','DECLINED')),
  idempotency_key varchar(64) unique not null,
  created_at timestamp default now()
);

create table if not exists enrollments (
  id uuid primary key,
  user_id uuid references users(id),
  course_id uuid references courses(id),
  enrolled_at timestamp default now(),
  unique (user_id, course_id)
);

create table if not exists payment_events (
  id uuid primary key,
  order_id uuid references orders(id),
  event_type varchar(32) not null,
  payload jsonb,
  created_at timestamp default now()
);
