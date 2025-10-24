package com.example.parcial2;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.parcial2.adaptadores.Character;
import com.example.parcial2.adaptadores.CharacterAdapter;
import java.util.ArrayList;
import java.util.List;

public class inicio extends AppCompatActivity {

    private RecyclerView recyclerView;
    private CharacterAdapter adapter;
    private List<Character> characterList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_inicio);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        characterList = new ArrayList<>();
        loadCharacters();
        adapter = new CharacterAdapter(this, characterList);
        recyclerView.setAdapter(adapter);
    }

    private void loadCharacters() {
        characterList.add(new Character("Rick Sanchez", "Alive", "Human", "https://rickandmortyapi.com/api/character/avatar/1.jpeg"));
        characterList.add(new Character("Morty Smith", "Alive", "Human", "https://rickandmortyapi.com/api/character/avatar/2.jpeg"));
        characterList.add(new Character("Summer Smith", "Alive", "Human", "https://rickandmortyapi.com/api/character/avatar/3.jpeg"));
        characterList.add(new Character("Beth Smith", "Alive", "Human", "https://rickandmortyapi.com/api/character/avatar/4.jpeg"));
        characterList.add(new Character("Jerry Smith", "Alive", "Human", "https://rickandmortyapi.com/api/character/avatar/5.jpeg"));
        characterList.add(new Character("Abadango Cluster Princess", "Alive", "Alien", "https://rickandmortyapi.com/api/character/avatar/6.jpeg"));

        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }
}