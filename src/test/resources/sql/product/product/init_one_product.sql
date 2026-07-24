insert into categories (id, category_name) values (1, 'shape');

insert into sizes (id, size_name, category_id) values (1, '8.0', 1);

insert into brands (id, brand_name) values (1, 'santa');

insert into colors (id, color_name) values (1, 'black');

insert into products (id, name, price, description, size_id, brand_id, color_id, category_id, created_at)
values ('b2f1a7b0-1234-4d89-9e01-abcdef654321','shape 8.0',300.00,'shape maple',1,1,1,1,'2026-07-24T14:39:00');
