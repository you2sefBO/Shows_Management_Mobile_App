CREATE TABLE Reservation (
    idReservation INT AUTO_INCREMENT PRIMARY KEY,
    idClt INT NOT NULL,
    idSpec INT NOT NULL,
    nbPlaces INT NOT NULL,
    statut VARCHAR(20) NOT NULL CHECK (statut IN ('confirmée', 'en attente', 'annulée')),
    dateReservation DATETIME DEFAULT CURRENT_TIMESTAMP,
    modePaiement VARCHAR(20) NOT NULL,
    prixTotal DECIMAL(8,2) NOT NULL,
    FOREIGN KEY (idClt) REFERENCES Client(idClt),
    FOREIGN KEY (idSpec) REFERENCES Spectacle(idSpec)
);
