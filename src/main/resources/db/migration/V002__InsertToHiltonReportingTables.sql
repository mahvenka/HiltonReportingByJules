-- Insert Users
INSERT INTO REPORTING.users (username, email, password_hash, is_active, created_by, created_at, updated_by, updated_at) VALUES
('admin', 'admin@hilton.com', '$2a$10$xP3/TLQVUj.8wX9Ej9Ba7OWvxF4YQz8ZJDQGnqbKxeVBKFgqXN5K6', true, 'SYSTEM', now(), 'SYSTEM', now()),
('manager1', 'manager1@hilton.com', '$2a$10$xP3/TLQVUj.8wX9Ej9Ba7OWvxF4YQz8ZJDQGnqbKxeVBKFgqXN5K6', true, 'SYSTEM', now(), 'SYSTEM', now()),
('analyst1', 'analyst1@hilton.com', '$2a$10$xP3/TLQVUj.8wX9Ej9Ba7OWvxF4YQz8ZJDQGnqbKxeVBKFgqXN5K6', true, 'SYSTEM', now(), 'SYSTEM', now());

-- Insert Hotels
INSERT INTO REPORTING.hotels (hotel_code, hotel_name, address, city, state, country, postal_code, phone, email, is_active, created_by, created_at, updated_by, updated_at) VALUES
('HTL001', 'Hilton Downtown', '123 Main Street', 'New York', 'NY', 'USA', '10001', '+1-212-555-0123', 'downtown@hilton.com', TRUE, 'SYSTEM', now(), 'SYSTEM', now()),
('HTL002', 'Hilton Central', '456 Park Avenue', 'Chicago', 'IL', 'USA', '60601', '+1-312-555-0124', 'central@hilton.com', TRUE, 'SYSTEM', now(), 'SYSTEM', now()),
('HTL003', 'Hilton Beachfront', '789 Ocean Drive', 'Miami', 'FL', 'USA', '33139', '+1-305-555-0125', 'beachfront@hilton.com', TRUE, 'SYSTEM', now(), 'SYSTEM', now());

-- Insert Report Descriptions
INSERT INTO REPORTING.report_descriptions (description_name, description_details, module_name, is_active, created_by, created_at, updated_by, updated_at) VALUES
('Occupancy Rate', 'Monthly hotel occupancy rate analysis', 'Hotel Statistics', true, 'SYSTEM', now(), 'SYSTEM', now()),
('Revenue Analysis', 'Detailed revenue breakdown by department', 'Financial', true, 'SYSTEM', now(), 'SYSTEM', now()),
('Staff Performance', 'Employee performance metrics and ratings', 'Payroll', true, 'SYSTEM', now(), 'SYSTEM', now()),
('Sales Summary', 'Monthly sales summary by category', 'Sales', true, 'SYSTEM', now(), 'SYSTEM', now()),
('Billing Overview', 'Monthly billing and payment summary', 'Billing', true, 'SYSTEM', now(), 'SYSTEM', now());

-- Insert Hotel Statistics Dashboard
INSERT INTO REPORTING.hotel_statistics_dashboard (report_type, report_year, period, hotel_code, report_date, description_id, reference_number, file_path, created_by, created_at, updated_by, updated_at) VALUES
('monthly', 2023, '1,2,3', 'HTL001', '2023-12-01', 1, 'STAT-2023-001', '/reports/statistics/2023/dec/occupancy.pdf', 'SYSTEM', now(), 'SYSTEM', now()),
('quarterly', 2023, '1,2,3', 'HTL002', '2023-12-01', 1, 'STAT-2023-002', '/reports/statistics/2023/dec/revenue.pdf', 'SYSTEM', now(), 'SYSTEM', now()),
('yearly', 2023, '1,2,3,4,5,6', 'HTL003', '2023-12-01', 1, 'STAT-2023-003', '/reports/statistics/2023/dec/yearly.pdf', 'SYSTEM', now(), 'SYSTEM', now());

-- Insert Star Ratings
INSERT INTO REPORTING.star_ratings (hotel_code, rating_date, rating_score, review_count, comments, created_by, created_at, updated_by, updated_at) VALUES
('HTL001', '2023-12-01', 4.5, 150, 'Excellent service and amenities', 'SYSTEM', now(), 'SYSTEM', now()),
('HTL002', '2023-12-01', 4.2, 120, 'Great location and staff', 'SYSTEM', now(), 'SYSTEM', now()),
('HTL003', '2023-12-01', 4.8, 200, 'Outstanding beach views and service', 'SYSTEM', now(), 'SYSTEM', now());

-- Insert Targeted Emails
INSERT INTO REPORTING.targeted_emails (hotel_code, subject, content, recipient_list, sent_date, status, created_by, created_at, updated_by, updated_at) VALUES
('HTL001', 'December Special Offers', 'Special year-end deals for valued guests', 'guest1@email.com,guest2@email.com', '2023-12-01 10:00:00', 'sent', 'SYSTEM', now(), 'SYSTEM', now()),
('HTL002', 'Holiday Package', 'Exclusive holiday packages available', 'guest3@email.com,guest4@email.com', '2023-12-02 11:00:00', 'sent', 'SYSTEM', now(), 'SYSTEM', now());

-- Insert Financial Reports
INSERT INTO REPORTING.financial_reports (hotel_code, report_type, report_date, total_revenue, total_expenses, net_profit, file_path, created_by, created_at, updated_by, updated_at) VALUES
('HTL001', 'monthly', '2023-12-01', 500000.00, 300000.00, 200000.00, '/reports/financial/2023/dec/HTL001.pdf', 'SYSTEM', now(), 'SYSTEM', now()),
('HTL002', 'monthly', '2023-12-01', 450000.00, 280000.00, 170000.00, '/reports/financial/2023/dec/HTL002.pdf', 'SYSTEM', now(), 'SYSTEM', now()),
('HTL003', 'monthly', '2023-12-01', 600000.00, 350000.00, 250000.00, '/reports/financial/2023/dec/HTL003.pdf', 'SYSTEM', now(), 'SYSTEM', now());

-- Insert Invoices
INSERT INTO REPORTING.invoices (hotel_code, invoice_date, due_date, amount, status, description, created_by, created_at, updated_by, updated_at) VALUES
('HTL001', '2023-12-01', '2023-12-31', 25000.00, 'pending', 'December Services', 'SYSTEM', now(), 'SYSTEM', now()),
('HTL002', '2023-12-01', '2023-12-31', 30000.00, 'paid', 'December Services', 'SYSTEM', now(), 'SYSTEM', now()),
('HTL003', '2023-12-01', '2023-12-31', 35000.00, 'pending', 'December Services', 'SYSTEM', now(), 'SYSTEM', now());

-- Insert Employees
INSERT INTO REPORTING.employees (hotel_code, first_name, last_name, email, position, hire_date, salary, created_by, created_at, updated_by, updated_at) VALUES
('HTL001', 'John', 'Doe', 'john.doe@hilton.com', 'Manager', '2020-01-15', 75000.00, 'SYSTEM', now(), 'SYSTEM', now()),
('HTL001', 'Jane', 'Smith', 'jane.smith@hilton.com', 'Front Desk', '2021-03-20', 45000.00, 'SYSTEM', now(), 'SYSTEM', now()),
('HTL002', 'Robert', 'Johnson', 'robert.johnson@hilton.com', 'Manager', '2019-06-10', 78000.00, 'SYSTEM', now(), 'SYSTEM', now()),
('HTL003', 'Mary', 'Williams', 'mary.williams@hilton.com', 'Manager', '2018-09-05', 80000.00, 'SYSTEM', now(), 'SYSTEM', now());

-- Insert Payroll
INSERT INTO REPORTING.payroll (employee_id, pay_period_start, pay_period_end, base_pay, overtime_pay, deductions, net_pay, payment_status, created_by, created_at, updated_by, updated_at) VALUES
(1, '2023-12-01', '2023-12-15', 3125.00, 200.00, 825.00, 2500.00, 'completed', 'SYSTEM', now(), 'SYSTEM', now()),
(2, '2023-12-01', '2023-12-15', 1875.00, 150.00, 525.00, 1500.00, 'completed', 'SYSTEM', now(), 'SYSTEM', now()),
(3, '2023-12-01', '2023-12-15', 3250.00, 0.00, 850.00, 2400.00, 'completed', 'SYSTEM', now(), 'SYSTEM', now()),
(4, '2023-12-01', '2023-12-15', 3333.33, 100.00, 833.33, 2600.00, 'completed', 'SYSTEM', now(), 'SYSTEM', now());

-- Insert Sales
INSERT INTO REPORTING.sales (hotel_code, sale_date, department, amount, transaction_type, description, created_by, created_at, updated_by, updated_at) VALUES
('HTL001', '2023-12-01', 'Room Service', 15000.00, 'credit', 'Daily room service revenue', 'SYSTEM', now(), 'SYSTEM', now()),
('HTL001', '2023-12-01', 'Restaurant', 12000.00, 'credit', 'Restaurant revenue', 'SYSTEM', now(), 'SYSTEM', now()),
('HTL002', '2023-12-01', 'Room Service', 13500.00, 'credit', 'Daily room service revenue', 'SYSTEM', now(), 'SYSTEM', now()),
('HTL003', '2023-12-01', 'Spa', 8500.00, 'credit', 'Spa services revenue', 'SYSTEM', now(), 'SYSTEM', now());

-- Insert Billing Reports
INSERT INTO REPORTING.billing_reports (hotel_code, report_date, billing_period_start, billing_period_end, total_amount, report_type, file_path, created_by, created_at, updated_by, updated_at) VALUES
('HTL001', '2023-12-01', '2023-12-01', '2023-12-31', 45000.00, 'monthly', '/reports/billing/2023/dec/HTL001.pdf', 'SYSTEM', now(), 'SYSTEM', now()),
('HTL002', '2023-12-01', '2023-12-01', '2023-12-31', 42000.00, 'monthly', '/reports/billing/2023/dec/HTL002.pdf', 'SYSTEM', now(), 'SYSTEM', now()),
('HTL003', '2023-12-01', '2023-12-01', '2023-12-31', 48000.00, 'monthly', '/reports/billing/2023/dec/HTL003.pdf', 'SYSTEM', now(), 'SYSTEM', now());
