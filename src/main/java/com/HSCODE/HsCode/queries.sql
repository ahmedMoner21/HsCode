--create the table
Create table HsCode(

id BIGINT not null  auto_increment,
hsCode double not null unique,
name varchar(30) not null,
description text,
primary key(id)

);


--insert
insert into hscode(`hsCode`,`name`,`description`)Values(40109890887, "HsCodeOne", "HsCodeOneDesc"),
(41109890887, "HsCodeThree", "HsCodeTwoDesc"),(42109890887, "HsCodeThree", "HsCodeThreeDesc");