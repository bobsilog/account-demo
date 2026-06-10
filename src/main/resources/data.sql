INSERT INTO customer_account (id, customer_number, customer_name, customer_mobile, customer_email, address1, address2, account_type, created_at)
VALUES (1, 10000010, 'Bruce Apos', '09991236789', 'bobapos420@gmail.com', 'Pasig', 'Bambang', 'S', CURRENT_TIMESTAMP);

INSERT INTO customer_bank_account (id, account_number, account_type, available_balance, customer_account_id)
VALUES (1, 10000100, 'S', 0, 1);
