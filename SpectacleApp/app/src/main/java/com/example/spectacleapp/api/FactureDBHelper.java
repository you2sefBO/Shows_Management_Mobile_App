package com.example.spectacleapp.api;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.spectacleapp.models.Facture;

public class FactureDBHelper extends SQLiteOpenHelper {
    private static final String DB_NAME = "factures.db";
    private static final int DB_VERSION = 1;

    public FactureDBHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE facture (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "numero TEXT, nomClient TEXT, spectacle TEXT, nbPlaces INTEGER, prix REAL, mode TEXT, date TEXT)");
    }

    public void insertFacture(Facture f) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("numero", f.getNumeroFacture());
        values.put("nomClient", f.getNomClient());
        values.put("spectacle", f.getSpectacle());
        values.put("nbPlaces", f.getNombrePlaces());
        values.put("prix", f.getPrixTotal());
        values.put("mode", f.getModePaiement());
        values.put("date", f.getDatePaiement().toString());
        db.insert("facture", null, values);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

    }
}

