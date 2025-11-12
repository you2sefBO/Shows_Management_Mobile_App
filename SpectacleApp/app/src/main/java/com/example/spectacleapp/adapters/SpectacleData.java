package com.example.spectacleapp.adapters;

import com.example.spectacleapp.R;
import com.example.spectacleapp.models.Spectacle;
import com.example.spectacleapp.models.Lieu;

import java.util.ArrayList;
import java.util.List;

public class SpectacleData {

    public static List<Spectacle> getSampleSpectacles() {
        List<Spectacle> spectacles = new ArrayList<>();

        Lieu lieu1 = new Lieu(1L, "CABARET RESTAURANT SHEHERAZADE",
                "Médina Mediterranea - Yasmine-Hammamet - Tunisie", 100);
        lieu1.setLatitude(36.3640);
        lieu1.setLongitude(10.5427);

        Lieu lieu2 = new Lieu(2L, "THÉÂTRE EL HAMRA",
                "28, rue El Jazira - Tunis - Tunisie", 550);
        lieu2.setLatitude(36.8039);
        lieu2.setLongitude(10.1743);

        Lieu lieu3 = new Lieu(3L, "Théâtre Municipal de Tunis",
                "Avenue Bourguiba - Tunis - Tunisie", 1145);
        lieu3.setLatitude(36.8008);
        lieu3.setLongitude(10.1800);

        Lieu lieu4 = new Lieu(4L, "CINÉMA TUNISIA ODYSSÉE",
                "Medina Mediterranea - Yasmine-Hammamet - Tunisie", 1368);
        lieu4.setLatitude(36.3625);
        lieu4.setLongitude(10.5408);

        Lieu lieu5 = new Lieu(5L, "L’ÉTOILE DU NORD",
                "41, avenue Farhat-Hached - Tunis - Tunisie", 1080);
        lieu5.setLatitude(36.7995);
        lieu5.setLongitude(10.1825);

        Spectacle spectacle1 = new Spectacle();
        spectacle1.setIdSpec(1L);
        spectacle1.setTitre("Minecraft : Le Film");
        spectacle1.setDescription("Adaptation cinématographique de l’univers Minecraft pleine d’humour et d’action.");
        spectacle1.setType("Aventure");
        spectacle1.setPrix(15);
        spectacle1.setDateS("2025-05-03");
        spectacle1.setH_debut(14.00);
        spectacle1.setDureeS(2.00);
        spectacle1.setNbrSpectateur(1145);
        spectacle1.setImageUrl(R.drawable.spectacle_1);
        spectacle1.setLieu(lieu3);
        spectacles.add(spectacle1);

        Spectacle spectacle2 = new Spectacle();
        spectacle2.setIdSpec(5L);
        spectacle2.setTitre("EMPEREUR DE PARIS");
        spectacle2.setDescription("Film historique et d’action sur Vidocq, ancien bagnard devenu policier sous Napoléon.");
        spectacle2.setType("Aventure");
        spectacle2.setPrix(15);
        spectacle2.setDateS("2025-05-04");
        spectacle2.setH_debut(17.00);
        spectacle2.setDureeS(2.00);
        spectacle2.setNbrSpectateur(550);
        spectacle2.setImageUrl(R.drawable.spectacle_2);
        spectacle2.setLieu(lieu2);
        spectacles.add(spectacle2);

        Spectacle spectacle3 = new Spectacle();
        spectacle3.setIdSpec(9L);
        spectacle3.setTitre("Nosferatu : Le ciné-concert du centenaire");
        spectacle3.setDescription("Chef-d’œuvre muet de Friedrich W. Murnau (1922), accompagné en direct par l’orchestre de l’Opéra.");
        spectacle3.setType("Ciné-concert");
        spectacle3.setPrix(20);
        spectacle3.setDateS("2025-05-02");
        spectacle3.setH_debut(20.00);
        spectacle3.setDureeS(1.50);
        spectacle3.setNbrSpectateur(100);
        spectacle3.setImageUrl(R.drawable.spectacle_3);
        spectacle3.setLieu(lieu1);
        spectacles.add(spectacle3);

        Spectacle spectacle4 = new Spectacle();
        spectacle4.setIdSpec(10L);
        spectacle4.setTitre("Nosferatu : Le ciné-concert du centenaire");
        spectacle4.setDescription("Chef-d’œuvre muet de Friedrich W. Murnau (1922), accompagné en direct par l’orchestre de l’Opéra.");
        spectacle4.setType("Ciné-concert");
        spectacle4.setPrix(20);
        spectacle4.setDateS("2025-05-02");
        spectacle4.setH_debut(17.30);
        spectacle4.setDureeS(1.50);
        spectacle4.setNbrSpectateur(1080);
        spectacle4.setImageUrl(R.drawable.spectacle_3);
        spectacle4.setLieu(lieu5);
        spectacles.add(spectacle4);

        return spectacles;
    }
}
