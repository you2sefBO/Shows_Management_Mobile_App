CREATE TABLE CategorieBillet (
    idCategorie INT AUTO_INCREMENT PRIMARY KEY ,
    nomCategorie VARCHAR(50) NOT NULL,
    description VARCHAR(100),
    coefficientPrix DECIMAL(3,2) DEFAULT 1.0
);