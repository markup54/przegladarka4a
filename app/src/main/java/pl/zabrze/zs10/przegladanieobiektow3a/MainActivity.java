package pl.zabrze.zs10.przegladanieobiektow3a;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private ArrayList<Zdjecie> wszystkieZdjecia;

    private TextView textViewOpis, textViewPobrania;
    private ImageView imageView;
    private RatingBar ratingBarPolub, ratingBarSrednia;
    private Button buttonPobierz, buttonDalej,buttonWstecz;
    private int aktualneZdjecie = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        wszystkieZdjecia = new ArrayList<>();
        wszystkieZdjecia.add(new Zdjecie(R.drawable.rys1,"Ładne zdjęcie"));
        wszystkieZdjecia.add(new Zdjecie(R.drawable.rys2,"Ładniejsze zdjęcie"));
        wszystkieZdjecia.add(new Zdjecie(R.drawable.rys3,"Najładniejsze zdjęcie"));
        textViewOpis = findViewById(R.id.textViewOpisZdjecia);
        textViewPobrania = findViewById(R.id.textViewPobrania);
        imageView = findViewById(R.id.imageView);
        ratingBarPolub = findViewById(R.id.ratingBarKlikany);
        ratingBarSrednia = findViewById(R.id.ratingBar2);
        buttonPobierz = findViewById(R.id.buttonPobierz);
        buttonDalej = findViewById(R.id.buttonDalej);
        buttonWstecz = findViewById(R.id.buttonWstecz);

        wyswietlObraz(0);


        buttonPobierz.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        wszystkieZdjecia.get(aktualneZdjecie).dodajPobranie();
                        wyswietlObraz(aktualneZdjecie);
                    }
                }
        );
        buttonDalej.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        aktualneZdjecie++;
                        if(aktualneZdjecie == wszystkieZdjecia.size()){
                            aktualneZdjecie--;
                        }
                        wyswietlObraz(aktualneZdjecie);
                    }
                }
        );
        buttonWstecz.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        aktualneZdjecie--;
                        if(aktualneZdjecie<0){
                            aktualneZdjecie=0;
                        }
                        wyswietlObraz(aktualneZdjecie);
                    }
                }
        );
        ratingBarPolub.setOnRatingBarChangeListener(
                new RatingBar.OnRatingBarChangeListener() {
                    @Override
                    public void onRatingChanged(RatingBar ratingBar, float v, boolean b) {
                        wszystkieZdjecia.get(aktualneZdjecie).dodajPolubienie((int)v);
                        //wyswietlObraz(aktualneZdjecie);
                        ratingBarSrednia.setRating((float)wszystkieZdjecia.get(aktualneZdjecie).obliczSredniaPolubien());
                    }
                }
        );
    }

    private void wyswietlObraz(int i){
        Zdjecie zdjecie = wszystkieZdjecia.get(i);
        imageView.setImageResource(zdjecie.getIdZdjecia());
        textViewOpis.setText(zdjecie.getOpisZdjecia());
        textViewPobrania.setText(String.valueOf(zdjecie.getPobrania()));
        ratingBarSrednia.setRating((float) zdjecie.obliczSredniaPolubien());
    ratingBarPolub.setRating(0);
    }
}