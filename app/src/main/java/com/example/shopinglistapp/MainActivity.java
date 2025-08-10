package com.example.shopinglistapp;

import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import com.example.shopinglistapp.R;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText itemInput;
    Button addButton;
    ListView shoppingListView;
    ArrayList<String> shoppingList;
    ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        itemInput = findViewById(R.id.itemInput);
        addButton = findViewById(R.id.addButton);
        shoppingListView = findViewById(R.id.shoppingListView);

        shoppingList = new ArrayList<>();
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, shoppingList);
        shoppingListView.setAdapter(adapter);

        addButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String item = itemInput.getText().toString().trim();
                if (!item.isEmpty()) {
                    shoppingList.add(item);
                    adapter.notifyDataSetChanged();
                    itemInput.setText("");
                } else {
                    Toast.makeText(MainActivity.this, "Enter a valid item", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Optional: remove item on long click
        shoppingListView.setOnItemLongClickListener((adapterView, view, i, l) -> {
            shoppingList.remove(i);
            adapter.notifyDataSetChanged();
            return true;
        });
    }
}
