CREATE TABLE Client (
    idClt INT AUTO_INCREMENT PRIMARY KEY  ,        
    nomClt VARCHAR(30) NOT NULL,     
    prenomClt VARCHAR(30) NOT NULL,  
    tel VARCHAR(15) NOT NULL,       
    email VARCHAR(50) NOT NULL UNIQUE,     
    motP VARCHAR(100) NOT NULL       
);