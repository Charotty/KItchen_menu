package com.example.kitchen_menu;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class OrderActivity extends AppCompatActivity {

    private ListView orderListView;
    private TextView totalAmountTextView;
    private Button confirmOrderButton;
    private OrderAdapter orderAdapter;
    private ArrayList<MenuActivity.Dish> dishList;
    private ArrayList<Integer> quantities;
    private String userName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_order);
        
        initViews();
        setupData();
        setupClickListeners();
    }

    private void initViews() {
        orderListView = findViewById(R.id.orderListView);
        totalAmountTextView = findViewById(R.id.totalAmountTextView);
        confirmOrderButton = findViewById(R.id.confirmOrderButton);
    }

    private void setupData() {
        userName = getIntent().getStringExtra("USER_NAME");
        dishList = getIntent().getParcelableArrayListExtra("DISH_LIST");
        
        quantities = new ArrayList<>();
        for (int i = 0; i < dishList.size(); i++) {
            quantities.add(0);
        }

        orderAdapter = new OrderAdapter();
        orderListView.setAdapter(orderAdapter);
        
        updateTotalAmount();
    }

    private void setupClickListeners() {
        confirmOrderButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(OrderActivity.this, ConfirmationActivity.class);
                intent.putExtra("USER_NAME", userName);
                intent.putParcelableArrayListExtra("DISH_LIST", dishList);
                intent.putIntegerArrayListExtra("QUANTITIES", quantities);
                startActivity(intent);
            }
        });
    }

    private void updateTotalAmount() {
        int total = 0;
        for (int i = 0; i < dishList.size(); i++) {
            total += dishList.get(i).getPrice() * quantities.get(i);
        }
        totalAmountTextView.setText(String.format(getString(R.string.total_amount), total));
    }

    private class OrderAdapter extends BaseAdapter {
        @Override
        public int getCount() {
            return dishList.size();
        }

        @Override
        public Object getItem(int position) {
            return dishList.get(position);
        }

        @Override
        public long getItemId(int position) {
            return position;
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                convertView = LayoutInflater.from(OrderActivity.this)
                    .inflate(R.layout.order_item_layout, parent, false);
            }

            MenuActivity.Dish currentDish = dishList.get(position);
            int currentQuantity = quantities.get(position);

            TextView orderDishNameTextView = convertView.findViewById(R.id.orderDishNameTextView);
            TextView orderDishPriceTextView = convertView.findViewById(R.id.orderDishPriceTextView);
            TextView quantityTextView = convertView.findViewById(R.id.quantityTextView);
            Button increaseButton = convertView.findViewById(R.id.increaseButton);
            Button decreaseButton = convertView.findViewById(R.id.decreaseButton);

            orderDishNameTextView.setText(currentDish.getName());
            orderDishPriceTextView.setText(currentDish.getPrice() + " ₽ за шт.");
            quantityTextView.setText(currentQuantity + " " + getString(R.string.unit_pieces));

            increaseButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    quantities.set(position, quantities.get(position) + 1);
                    quantityTextView.setText(quantities.get(position) + " " + getString(R.string.unit_pieces));
                    updateTotalAmount();
                }
            });

            decreaseButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (quantities.get(position) > 0) {
                        quantities.set(position, quantities.get(position) - 1);
                        quantityTextView.setText(quantities.get(position) + " " + getString(R.string.unit_pieces));
                        updateTotalAmount();
                    }
                }
            });

            return convertView;
        }
    }
}
