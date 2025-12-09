INSERT INTO accounts (account_id, account_number, account_type, balance, currency, customer_id, customer_name, status)
SELECT 'acc-001', '1000012345', 'SAVINGS', 5000.00, 'USD', 'cust-001', 'John Doe', 'ACTIVE'
    WHERE NOT EXISTS (SELECT 1 FROM accounts WHERE account_id = 'acc-001');

INSERT INTO accounts (account_id, account_number, account_type, balance, currency, customer_id, customer_name, status)
SELECT 'acc-002', '1000012346', 'CHECKING', 2500.50, 'USD', 'cust-002', 'Jane Smith', 'ACTIVE'
    WHERE NOT EXISTS (SELECT 1 FROM accounts WHERE account_id = 'acc-002');

INSERT INTO accounts (account_id, account_number, account_type, balance, currency, customer_id, customer_name, status)
SELECT 'acc-003', '1000012347', 'SAVINGS', 12000.75, 'EUR', 'cust-003', 'Robert Johnson', 'ACTIVE'
    WHERE NOT EXISTS (SELECT 1 FROM accounts WHERE account_id = 'acc-003');

INSERT INTO accounts (account_id, account_number, account_type, balance, currency, customer_id, customer_name, status)
SELECT 'acc-004', '1000012348', 'BUSINESS', 50000.00, 'USD', 'cust-004', 'Alice Brown', 'ACTIVE'
    WHERE NOT EXISTS (SELECT 1 FROM accounts WHERE account_id = 'acc-004');

INSERT INTO accounts (account_id, account_number, account_type, balance, currency, customer_id, customer_name, status)
SELECT 'acc-005', '1000012349', 'SAVINGS', 750.25, 'GBP', 'cust-005', 'Charlie Wilson', 'INACTIVE'
    WHERE NOT EXISTS (SELECT 1 FROM accounts WHERE account_id = 'acc-005');