
CREATE DATABASE atmmanagementsystem;
USE atmmanagementsystem;

CREATE TABLE users (
    form_no VARCHAR(10) PRIMARY KEY,
    name VARCHAR(50),
    father_name VARCHAR(50),
    dob DATE,
    gender VARCHAR(10),
    email VARCHAR(50),
    phone VARCHAR(15),
    marital_status VARCHAR(20),
    address VARCHAR(100),
    city VARCHAR(50),
    state VARCHAR(50),
    pincode VARCHAR(10)
);

CREATE TABLE additional_details (
    form_no VARCHAR(10) PRIMARY KEY,
    religion VARCHAR(30),
    category VARCHAR(30),
    income BIGINT,
    qualification VARCHAR(50),
    occupation VARCHAR(50),
    senior_citizen BOOLEAN,
    existing_account BOOLEAN,
    pan_no VARCHAR(20),
    aadhar_no VARCHAR(20),
    FOREIGN KEY (form_no) REFERENCES users(form_no)
);

CREATE TABLE accounts (
    card_number VARCHAR(20) PRIMARY KEY,
    form_no VARCHAR(10),
    account_type VARCHAR(20),
    pin_hash VARCHAR(255) NOT NULL,
    balance BIGINT NOT NULL DEFAULT 0,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (form_no) REFERENCES users(form_no)
);

CREATE TABLE transactions (
    id INT AUTO_INCREMENT PRIMARY KEY,
    card_number VARCHAR(20),
    transaction_type VARCHAR(20),
    amount BIGINT,
    transaction_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (card_number) REFERENCES accounts(card_number)
);


select * from users;
select * from additional_details;
select * from accounts;
select * from transactions;

