CREATE TABLE Facture (
    idFacture INT AUTO_INCREMENT PRIMARY KEY ,
    numeroFacture VARCHAR(30) UNIQUE NOT NULL,
    idReservation INT NOT NULL,
    datePaiement DATETIME NOT NULL,
    prixTotal DECIMAL(10,2) NOT NULL,
    nomClient VARCHAR(200) NOT NULL,
    spectacle VARCHAR(255) NOT NULL,
    nombre_places INT NOT NULL,
    modePaiement VARCHAR(20) NOT NULL,
    cheminPDF VARCHAR(255),  
    FOREIGN KEY (idReservation) REFERENCES Reservation(idReservation)
);
