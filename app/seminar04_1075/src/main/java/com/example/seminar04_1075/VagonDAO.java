
package com.example.seminar04_1075;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Delete;
import androidx.room.Update;

import java.util.List;

@Dao
public interface VagonDAO {

    @Insert
    long inserare(Vagon vagon);

    @Query("SELECT * FROM vagoane")
    List<Vagon> selectareToate();

    @Query("SELECT * FROM vagoane WHERE tipVagon = :tip LIMIT 1")
    Vagon selectareDupaTip(String tip);

    @Delete
    void stergere(Vagon vagon);

    @Update
    void modificare(Vagon vagon);
}
