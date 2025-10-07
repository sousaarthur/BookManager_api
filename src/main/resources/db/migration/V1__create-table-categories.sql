CREATE TABLE categories( 
  id SERIAL PRIMARY KEY, 
  name VARCHAR(255) NOT NULL UNIQUE 
); 

INSERT INTO categories (name) VALUES ('Tecnologia'), ('Programação'), ('Ficção'), ('Fantasia'), ('Terror'), ('Romance'), ('Mistério'), ('Suspense'), ('História'), ('Ciência'), ('Biografia'), ('Autoajuda'), ('Educação'), ('Negócios'), ('Arte'), ('Filosofia'), ('Psicologia'), ('Religião'), ('Política'), ('Saúde'), ('Esportes'), ('Infantil'), ('Quadrinhos'), ('Poesia'), ('Literatura Clássica');