CREATE DATABASE IF NOT EXISTS 'bookstore' DEFAULT CHARACTER SET utf8mb4 COLLATE
utf8mb4_0900_ai_ci;

USE 'bookstore' ;


DROP TABLE IF EXISTS 'category';

CREATE TABLE 'category' (
'id' smallint (6) NOT NULL AUTO_INCREMENT,
'name' varchar (50) NOT NULL,
'root' tinyint (1) DEFAULT NULL,
'parent_id' smallint (6) DEFAULT NULL, 
PRIMARY KEY ('id'),
KEY 'CATEGORY_PARENT_ID' ('parent_id'),
CONSTRAINT 'CATEGORY_PARENT_ID' FOREIGN KEY ('parent_id') REFERENCES 'category' ('id')
)ENGINE=InnoDB;


DROP TABLE IF EXISTS 'books';

CREATE TABLE 'books' (
'id' int (11) NOT NULL AUTO_INCREMENT,
'title' varchar (50) NOT NULL,
'author' varchar (50) NOT NULL,
'publish_date' date NOT NULL,
'price' float (6,2) NOT NULL,
'discount' float (3,2) DEFAULT NULL,
'inventory' int (11) NOT NULL,
'brief' varchar(500) DEFAULT NULL ,
'detail'text,
'category_id'smallint(6) DEFAULT NULL,
'is_new' tinyint(1) DEFAULT NULL,
'is_hot' tinyint(1) DEFAULT NULL,
'is_special_offer' tinyint(1) DEFAULT NULL,
'img' varchar(258) DEFAULT NULL,
'img_big' varchar(250) DEFAULT NULL,
'slogan' varchar(300) DEFAULT NULL,
PRIMARY KEY ('id'),
KEY 'FK_CATEGORY_ID' ('category_id'),
KEY 'INDEX_TITLE' ('title'),
CONSTRAINT 'FK_CATEGORY_ID' FOREIGN KEY ('category_id') REFERENCES 'category' ('id')
)ENGINE=InnoDB;

DROP TABLE IF EXISTS 'users';
CREATE TABLE 'users' (
'id' int(11) NOT NULL AUTO_INCREMENT,
'username' varchar(50) NOT NULL,
'password' varchar(512) NOT NULL,
'mobile' varchar(20) NOT NULL,
'enabled' tinyint(1) not null default '1',
'locked' tinyint(1) not null default '0',
'roles' varchar(500),
PRIMARY KEY ('id'),
UNIQUE KEY 'INDEX_USERNAME' ('username'),
UNIQUE KEY 'INDEX _MOBILE' ('mobile')
)ENGINE=InnoDB;