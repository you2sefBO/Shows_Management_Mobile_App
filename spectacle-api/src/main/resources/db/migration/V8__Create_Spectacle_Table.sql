CREATE TABLE Spectacle (
    idSpec INT AUTO_INCREMENT PRIMARY KEY ,
    Titre VARCHAR(50) NOT NULL,
    description VARCHAR(250),
    type VARCHAR(20),
    dateS DATE NOT NULL,
    h_debut TIME NOT NULL,
    dureeS DECIMAL(4,2) NOT NULL CHECK (dureeS BETWEEN 1 AND 4),
    nbrSpectateur INT NOT NULL,
    prix DECIMAL(4,2) NOT NULL,
    imageUrl VARCHAR(255),
    idLieu INT NOT NULL,
    FOREIGN KEY (idLieu) REFERENCES Lieu(idLieu)
); 