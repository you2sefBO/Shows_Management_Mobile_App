CREATE TABLE BILLET (
    idBillet INT AUTO_INCREMENT PRIMARY KEY,
    idCategorie INT NOT NULL,
    prixFinal DECIMAL(10,2) NOT NULL CHECK (prixFinal BETWEEN 10 AND 300),
    idSpec INT NOT NULL,
    idFacture INT,
    idReservation INT NOT NULL, 
    statut VARCHAR(20) DEFAULT 'disponible' CHECK (statut IN ('disponible', 'réservé', 'vendu')),
    FOREIGN KEY (idSpec) REFERENCES Spectacle(idSpec),
    FOREIGN KEY (idFacture) REFERENCES Facture(idFacture),
    FOREIGN KEY (idReservation) REFERENCES Reservation(idReservation),
	FOREIGN KEY (idCategorie) REFERENCES CategorieBillet(idCategorie)
);