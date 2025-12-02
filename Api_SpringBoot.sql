create database Api_SpringBoot;

use Api_SpringBoot;

drop table productos;

create table productos(
id int  AUTO_INCREMENT primary key,
nombre varchar(30),
precio double(8,2),
cantidad int(4) 
 );
 
 insert into productos(nombre,precio,cantidad) values("te",200.50,300);
 
 select * from productos;