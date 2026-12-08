package com.example.seminar04_1075;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.Ignore;

@Entity(tableName = "vagoane")
public class Vagon implements Parcelable {

    @PrimaryKey(autoGenerate = true)
    private int id;

    String tipVagon;
    double greutate;
    float gradConfort;
    boolean esteFunctional;
    double dimensiune;

    public Vagon(String tipVagon, double greutate, float gradConfort,
                 boolean esteFunctional, double dimensiune) {
        this.tipVagon = tipVagon;
        this.greutate = greutate;
        this.gradConfort = gradConfort;
        this.esteFunctional = esteFunctional;
        this.dimensiune = dimensiune;
    }

    @Ignore
    public Vagon() {
        this.tipVagon = "Necunoscut";
        this.greutate = 0.0;
        this.gradConfort = 0.0f;
        this.esteFunctional = false;
        this.dimensiune = 0.0;
    }

    @Ignore
    protected Vagon(Parcel in) {
        id = in.readInt();
        tipVagon = in.readString();
        greutate = in.readDouble();
        gradConfort = in.readFloat();
        esteFunctional = in.readByte() != 0;
        dimensiune = in.readDouble();
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(id);
        dest.writeString(tipVagon);
        dest.writeDouble(greutate);
        dest.writeFloat(gradConfort);
        dest.writeByte((byte) (esteFunctional ? 1 : 0));
        dest.writeDouble(dimensiune);
    }

    @Override
    public int describeContents() {
        return 0;
    }

    public static final Creator<Vagon> CREATOR = new Creator<Vagon>() {
        @Override
        public Vagon createFromParcel(Parcel in) {
            return new Vagon(in);
        }

        @Override
        public Vagon[] newArray(int size) {
            return new Vagon[size];
        }
    };

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTipVagon() {
        return tipVagon;
    }

    public void setTipVagon(String tipVagon) {
        this.tipVagon = tipVagon;
    }

    public double getGreutate() {
        return greutate;
    }

    public void setGreutate(double greutate) {
        this.greutate = greutate;
    }

    public float getGradConfort() {
        return gradConfort;
    }

    public void setGradConfort(float gradConfort) {
        this.gradConfort = gradConfort;
    }

    public boolean isEsteFunctional() {
        return esteFunctional;
    }

    public void setEsteFunctional(boolean esteFunctional) {
        this.esteFunctional = esteFunctional;
    }

    public double getDimensiune() {
        return dimensiune;
    }

    public void setDimensiune(double dimensiune) {
        this.dimensiune = dimensiune;
    }

    @Override
    public String toString() {
        return "Vagon{" +
                "tipVagon='" + tipVagon + '\'' +
                ", greutate=" + greutate +
                ", gradConfort=" + gradConfort +
                ", esteFunctional=" + esteFunctional +
                ", dimensiune=" + dimensiune +
                '}';
    }
}
