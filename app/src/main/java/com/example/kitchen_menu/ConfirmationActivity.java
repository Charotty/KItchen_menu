package com.example.kitchen_menu;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class ConfirmationActivity extends AppCompatActivity {

    private TextView customerNameTextView;
    private TextView orderDetailsTextView;
    private TextView totalOrderAmountTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_confirmation);
        
        initViews();
        setupOrderData();
    }

    private void initViews() {
        customerNameTextView = findViewById(R.id.customerNameTextView);
        orderDetailsTextView = findViewById(R.id.orderDetailsTextView);
        totalOrderAmountTextView = findViewById(R.id.totalOrderAmountTextView);
    }

    private void setupOrderData() {
        String userName = getIntent().getStringExtra("USER_NAME");
        ArrayList<MenuActivity.Dish> dishList = getIntent().getParcelableArrayListExtra("DISH_LIST");
        ArrayList<Integer> quantities = getIntent().getIntegerArrayListExtra("QUANTITIES");

        customerNameTextView.setText(String.format(getString(R.string.customer_name), userName));

        StringBuilder orderDetails = new StringBuilder();
        int totalAmount = 0;

        for (int i = 0; i < dishList.size(); i++) {
            int quantity = quantities.get(i);
            if (quantity > 0) {
                MenuActivity.Dish dish = dishList.get(i);
                int itemTotal = dish.getPrice() * quantity;
                totalAmount += itemTotal;
                
                orderDetails.append("• ")
                    .append(dish.getName())
                    .append(" - ")
                    .append(quantity)
                    .append(" ")
                    .append(getString(R.string.unit_pieces))
                    .append(" (")
                    .append(itemTotal)
                    .append(" ₽)\n");
            }
        }

        if (orderDetails.length() == 0) {
            orderDetails.append("Нет заказанных блюд");
        }

        orderDetailsTextView.setText(orderDetails.toString());
        totalOrderAmountTextView.setText(String.format(getString(R.string.total_order_amount), totalAmount));
    }
}
