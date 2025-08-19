-- courses
create index if not exists idx_courses_instructor on courses (instructor_id);
create index if not exists idx_courses_status on courses (status);

-- orders
create index if not exists idx_orders_user on orders (user_id);
create index if not exists idx_orders_course on orders (course_id);
create index if not exists idx_orders_status on orders (status);
create index if not exists idx_orders_created_at on orders (created_at);
-- ya tienes unique en idempotency_key: sirve como índice también

-- enrollments (ya hay unique(user_id,course_id), buenísimo)
create index if not exists idx_enrollments_user on enrollments (user_id);
create index if not exists idx_enrollments_course on enrollments (course_id);

-- payment_events
create index if not exists idx_payment_events_order on payment_events (order_id);
create index if not exists idx_payment_events_created_at on payment_events (created_at);
