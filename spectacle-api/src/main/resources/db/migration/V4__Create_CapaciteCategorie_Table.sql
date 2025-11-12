CREATE TABLE CapaciteCategorie (
    idConfig INT AUTO_INCREMENT PRIMARY KEY ,
    idSpec INT NOT NULL,
    idCategorie INT NOT NULL,
    quantiteMax INT NOT NULL CHECK (quantiteMax > 0),
    quantiteVendue INT DEFAULT 0,
    FOREIGN KEY (idSpec) REFERENCES Spectacle(idSpec),
    FOREIGN KEY (idCategorie) REFERENCES CategorieBillet(idCategorie),
    UNIQUE (idSpec, idCategorie)
);