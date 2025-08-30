create database medibuddy;
use medibuddy;

/*customer accounts */
create table customer_account (
	id int auto_increment,
    username varchar(50) unique not null,
    password varchar(255) not null,
    full_name varchar(50) not null,
    age int not null,
    address varchar(200) not null,
    phone_number decimal(10) not null,
    
    constraint account_id_key primary key(id)
);

set autocommit = off;
commit;

SHOW INDEX FROM customer_account;

ALTER TABLE doctor_account
DROP CONSTRAINT password;

describe customer_account;
select * from customer_account;

ALTER TABLE doctor_account
MODIFY password varchar(50) not null COLLATE utf8mb4_bin;

create table doctor_account (
	doctor_id int auto_increment primary key,
    username varchar(50) unique not null,
    password varchar(50) not null,
    full_name varchar(50) not null
);

alter table doctor_account auto_increment = 1;

/*customer cart*/
create table customer_cart (
	user_id int,
	product_id int not null,
    quantity int not null,
    total_price float not null,
    
    constraint user_product_u unique(user_id, product_id),
    constraint account_cart_fk foreign key (user_id) references customer_account (id),
    constraint product_cart_fk foreign key (product_id) references product (product_id)
);

create table product( 
	product_id int primary key auto_increment,
	product_name varchar(50) not null,
    product_description varchar(255) not null,
    product_type boolean not null,
    product_category varchar(30) not null,
    product_price float not null,
    product_stock int not null default 1000
);
update product set product_stock = -1 where product_id = 1;
alter table product modify product_stock int not null default 1000 check(product_stock >= 0);
/*redeem code*/
create table redeem_code(
	doctor_id int,
	code int not null,
    product_id int not null,
    quantity int not null,
    
    constraint code_product_u unique(code, product_id),
    constraint product_fk foreign key (product_id) references product (product_id)
); 

insert into product (product_name, product_description, product_type, product_category, product_price) values
	/*
    Prescription
    Antibiotics
    */
	("Azithromycin", "For respiratory and skin infections", true, "Antibiotic", 35.00),
	("Amoxicillin", "Treats bacterial infections like ear, nose, throat", true, "Antibiotic", 30.00),
	("Ciprofloxacin", "Used for urinary tract and gastrointestinal infections", true, "Antibiotic", 40.00),
	("Doxycycline", "Treats respiratory infections and acne", true, "Antibiotic", 32.00),
	("Clindamycin", "Effective against skin and soft tissue infections", true, "Antibiotic", 38.00),
    /*
    Antihypertensive
    */
    ("Lisinopril", "Helps lower high blood pressure", true, "Antihypertensive", 20.00),
	("Amlodipine", "Controls blood pressure and prevents heart attacks", true, "Antihypertensive", 25.00),
	("Losartan", "Reduces risk of stroke and protects kidneys", true, "Antihypertensive", 22.00),
	("Hydrochlorothiazide", "Diuretic to lower blood pressure", true, "Antihypertensive", 18.00),
	("Metoprolol", "Beta-blocker for blood pressure and heart issues", true, "Antihypertensive", 24.00),
    /*
    Antidiabetic
    */
    ("Metformin", "Controls blood sugar in type 2 diabetes", true, "Antidiabetic", 25.00),
	("Glipizide", "Helps manage blood sugar levels", true, "Antidiabetic", 22.00),
	("Gliclazide", "Stimulates insulin production", true, "Antidiabetic", 23.00),
	("Sitagliptin", "Helps control blood glucose", true, "Antidiabetic", 35.00),
	("Insulin Glargine", "Long-acting insulin for diabetes", true, "Antidiabetic", 50.00),
    /*
    Gastrointestinal
    */
	("Omeprazole", "Reduces stomach acid for ulcers and reflux", true, "Gastrointestinal", 18.00),
	("Ranitidine", "Treats heartburn and acid reflux", true, "Gastrointestinal", 15.00),
	("Pantoprazole", "Prevents acid-related stomach issues", true, "Gastrointestinal", 20.00),
	("Domperidone", "Relieves nausea and vomiting", true, "Gastrointestinal", 16.00),
	("Lansoprazole", "Treats gastroesophageal reflux disease", true, "Gastrointestinal", 19.00),
    /*
    Cardiovascular
    */
    ("Atorvastatin", "Lowers cholesterol to prevent heart disease", true, "Cardiovascular", 30.00),
	("Warfarin", "Prevents blood clots", true, "Cardiovascular", 28.00),
	("Clopidogrel", "Reduces risk of heart attacks and strokes", true, "Cardiovascular", 32.00),
	("Aspirin Prescription", "Prevents blood clot formation", true, "Cardiovascular", 15.00),
	("Furosemide", "Diuretic to treat fluid retention", true, "Cardiovascular", 22.00),
    /*
    Over-the-Counter
    Pain Relief
    */
    ("Ibuprofen", "Pain reliever and anti-inflammatory", false, "Painkiller", 10.00),
	("Acetaminophen", "Reduces fever and relieves mild pain", false, "PPainkiller", 8.00),
	("Naproxen", "Relieves muscle and joint pain", false, "Painkillerf", 12.00),
	("Aspirin OTC", "Relieves headache, pain, and fever", false, "PPainkiller", 9.00),
	("Diclofenac Gel", "Topical relief for muscle and joint pain", false, "Painkiller", 11.00),
    /*
    Antihistamines
    */
    ("Loratadine", "Relieves allergy symptoms like sneezing and itching", false, "Antihistamine", 12.00),
	("Cetirizine", "Treats hay fever and allergies", false, "Antihistamine", 10.00),
	("Fexofenadine", "Relieves seasonal allergies", false, "Antihistamine", 14.00),
	("Diphenhydramine", "Helps with allergy and sleep issues", false, "Antihistamine", 11.00),
	("Chlorpheniramine", "Reduces runny nose and sneezing", false, "Antihistamine", 9.00),
    /*
    Gastrointestinal
    */
	("Omeprazole OTC", "Reduces occasional heartburn", false, "Gastrointestinal", 15.00),
	("Calcium Carbonate", "Relieves heartburn and indigestion", false, "Gastrointestinal", 9.00),
	("Simethicone", "Reduces bloating and gas", false, "Gastrointestinal", 8.00),
	("Bismuth Subsalicylate", "Relieves upset stomach and diarrhea", false, "Gastrointestinal", 12.00),
	("Lactase Enzyme", "Helps digest lactose in dairy", false, "Gastrointestinal", 10.00),
    /*
    Supplements
    */
    ("Vitamin C", "Supports immune system", false, "Supplement", 8.00),
	("Multivitamin", "Provides essential daily nutrients", false, "Supplement", 15.00),
	("Vitamin D", "Supports bone health", false, "Supplement", 9.00),
	("Fish Oil", "Supports heart and brain health", false, "Supplement", 20.00),
	("Magnesium", "Helps maintain muscle and nerve function", false, "Supplement", 12.00);
    
set autocommit = on;
    
    select * from customer_account where username = "Mark";
    
    describe product;
    
    insert into customer_account (username, password, full_name, age, address, phone_number) values ("UtOk", "utuk", "EL", 20, "mn", 123456789);
    
    update product set product_stock = 1000 where product_stock = 0;

select * from customer_account;

insert into doctor_account (username,password, full_name) values ("--Dr.Buban", "bubanmasterprogrammer", "Dr. Antwone Buban");

delete from redeem_code where doctor_id = 2;
    