create table users(
	email_id VARCHAR(255) constraint pk_users PRIMARY KEY,
	name VARCHAR(255) NOT NULL,
	password VARCHAR(255) NOT NULL
	DOB DATE NOT NULL
);