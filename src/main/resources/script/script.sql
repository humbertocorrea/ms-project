CREATE TABLE "template"(
id SERIAL PRIMARY KEY,
description TEXT
);

CREATE TABLE detail(
id SERIAL PRIMARY KEY,
description TEXT
);

--insert into "template"(description) values ('Humberto');
--update "template" set description = concat( description  , cast (id as text) ) where 1=1
--drop table public."template"

--RELAÇAO DOS COMENTARIOS DAS TABELAS
SELECT obj_description(oid), RELNAME
  FROM pg_class
 WHERE RELNAME in (
  SELECT table_name FROM INFORMATION_SCHEMA.tables
   WHERE table_schema = 'public')
   
--RELAÇAO DOS COMENTARIOS DOS CAMPOS DAS TABELAS
SELECT c.table_schema, c.table_name, c.column_name, pgd.description
  FROM pg_catalog.pg_statio_all_tables as st
inner join pg_catalog.pg_description pgd on (
    pgd.objoid = st.relid )
inner join INFORMATION_SCHEMA.columns c on (
    pgd.objsubid   = c.ordinal_position and
    c.table_schema = st.schemaname and
    c.table_name   = st.relname );