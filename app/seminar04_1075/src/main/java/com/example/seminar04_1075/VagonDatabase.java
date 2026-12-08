
package com.example.seminar04_1075;

import androidx.room.Database;
import androidx.room.RoomDatabase;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Database(entities = {Vagon.class}, version = 1, exportSchema = false)
public abstract class VagonDatabase extends RoomDatabase {

    public abstract VagonDAO getVagonDAO();

    public static final ExecutorService executor =
            Executors.newSingleThreadExecutor();
}
