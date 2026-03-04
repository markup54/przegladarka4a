package pl.zabrze.zs10.przegladanieobiektow3a;

import java.util.ArrayList;

public class Zdjecie {
    private int idZdjecia;
    private String opisZdjecia;
    private ArrayList<Integer> polubienia;
    private int pobrania;

    public Zdjecie(int idZdjecia, String opisZdjecia) {
        this.idZdjecia = idZdjecia;
        this.opisZdjecia = opisZdjecia;
        pobrania = 0;
        polubienia = new ArrayList<>();
    }

    public double obliczSredniaPolubien(){
        if(polubienia.size()==0)
        {
            return 0;
        }
        int suma = 0;
        for (int i = 0; i < polubienia.size(); i++) {
            suma += polubienia.get(i);
        }
        double srednia = suma/(double)polubienia.size();
        return srednia;
    }

    public void dodajPolubienie(int polub){
        polubienia.add(polub);
    }

    public void dodajPobranie(){
        pobrania++;
    }

    public int getIdZdjecia() {
        return idZdjecia;
    }

    public void setIdZdjecia(int idZdjecia) {
        this.idZdjecia = idZdjecia;
    }

    public String getOpisZdjecia() {
        return opisZdjecia;
    }

    public void setOpisZdjecia(String opisZdjecia) {
        this.opisZdjecia = opisZdjecia;
    }

    public ArrayList<Integer> getPolubienia() {
        return polubienia;
    }

    public void setPolubienia(ArrayList<Integer> polubienia) {
        this.polubienia = polubienia;
    }

    public int getPobrania() {
        return pobrania;
    }

    public void setPobrania(int pobrania) {
        this.pobrania = pobrania;
    }
}
