-- Create database and Schema
CREATE DATABASE IF NOT EXISTS booksApi
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

-- Create Table
create table IF NOT EXISTS book_data
(
    id             bigint auto_increment
    primary key,
    title          varchar(255) not null,
    author         varchar(255) not null,
    create_date    datetime     null,
    published_date date         not null,
    constraint uq_title_author_date
    unique (author, published_date, title)
)COLLATE=utf8mb4_unicode_ci;

-- Create Index
create index book_data_author_index
    on book_data (author);


