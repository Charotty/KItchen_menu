package com.example.kitchen_menu;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MenuActivity extends AppCompatActivity {

    private ListView menuListView;
    private Button placeOrderButton;
    private MenuAdapter menuAdapter;
    private ArrayList<Dish> dishList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_menu);
        
        initViews();
        setupDishes();
        setupClickListeners();
    }

    private void initViews() {
        menuListView = findViewById(R.id.menuListView);
        placeOrderButton = findViewById(R.id.placeOrderButton);
    }

    private void setupDishes() {
        dishList = new ArrayList<>();
        dishList.add(new Dish(getString(R.string.dish_pelmeni), 250, R.drawable.pelmeni, "Пельмени ручной лепки из отборного мяса с сочной начинкой"));
        dishList.add(new Dish(getString(R.string.dish_morozhenoe), 150, R.drawable.ice_cream, "Натуральное мороженое из сливок и свежих ягод"));
        dishList.add(new Dish(getString(R.string.dish_kartofel), 80, R.drawable.potato, "Отварной картофель с укропом и сливочным маслом"));
        dishList.add(new Dish(getString(R.string.dish_chay), 50, R.drawable.tea, "Ароматный черный чай с лимоном и сахаром"));
        dishList.add(new Dish(getString(R.string.dish_yaytsa), 120, R.drawable.eggs, "Свежие яйца вкрутую с майонезом и зеленью"));
        dishList.add(new Dish(getString(R.string.dish_moloko), 90, R.drawable.milk, "Пастеризованное молоко 3.2% жирности"));
        dishList.add(new Dish(getString(R.string.dish_makarony), 110, R.drawable.pasta, "Макароны из твердых сортов пшеницы с сыром"));
        dishList.add(new Dish(getString(R.string.dish_borshch), 180, R.drawable.borscht, "Традиционный украинский борщ со сметаной"));
        dishList.add(new Dish(getString(R.string.dish_kotlety), 200, R.drawable.cutlets, "Сочные котлеты из говядины с луком и хлебом"));
        dishList.add(new Dish(getString(R.string.dish_salat), 160, R.drawable.salad, "Свежий овощной салат с оливковым маслом"));
        dishList.add(new Dish(getString(R.string.dish_kompot), 70, R.drawable.compote, "Домашний компот из сухофруктов"));
        dishList.add(new Dish(getString(R.string.dish_hleb), 40, R.drawable.bread, "Свежий ржаной хлеб прямо из печи"));

        menuAdapter = new MenuAdapter();
        menuListView.setAdapter(menuAdapter);
        
        // Добавляем обработчик клика на элемент списка
        menuListView.setOnItemClickListener((parent, view, position, id) -> {
            Dish selectedDish = dishList.get(position);
            showDishDetails(selectedDish);
        });
    }

    private void setupClickListeners() {
        placeOrderButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String userName = getIntent().getStringExtra("USER_NAME");
                Intent intent = new Intent(MenuActivity.this, OrderActivity.class);
                intent.putExtra("USER_NAME", userName);
                intent.putParcelableArrayListExtra("DISH_LIST", dishList);
                startActivity(intent);
            }
        });
    }

    private void showDishDetails(Dish dish) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        
        // Создаем кастомный layout для диалога
        View dialogView = LayoutInflater.from(this).inflate(R.layout.dish_details_dialog, null);
        
        ImageView dishImageView = dialogView.findViewById(R.id.dishDetailImageView);
        TextView dishNameTextView = dialogView.findViewById(R.id.dishDetailNameTextView);
        TextView dishDescriptionTextView = dialogView.findViewById(R.id.dishDetailDescriptionTextView);
        TextView dishPriceTextView = dialogView.findViewById(R.id.dishDetailPriceTextView);
        
        dishImageView.setImageResource(dish.getImageResource());
        dishNameTextView.setText(dish.getName());
        dishDescriptionTextView.setText(dish.getDescription());
        dishPriceTextView.setText(dish.getPrice() + " ₽");
        
        builder.setView(dialogView);
        builder.setPositiveButton("OK", null);
        
        AlertDialog dialog = builder.create();
        dialog.show();
    }

    private class MenuAdapter extends BaseAdapter {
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
                convertView = LayoutInflater.from(MenuActivity.this)
                    .inflate(R.layout.menu_item_layout, parent, false);
            }

            Dish currentDish = dishList.get(position);

            ImageView dishImageView = convertView.findViewById(R.id.dishImageView);
            TextView dishNameTextView = convertView.findViewById(R.id.dishNameTextView);
            TextView dishPriceTextView = convertView.findViewById(R.id.dishPriceTextView);

            dishImageView.setImageResource(currentDish.getImageResource());
            dishNameTextView.setText(currentDish.getName());
            dishPriceTextView.setText(currentDish.getPrice() + " ₽");

            return convertView;
        }
    }

    public static class Dish implements Parcelable {
        private String name;
        private int price;
        private int imageResource;
        private String description;

        public Dish(String name, int price, int imageResource, String description) {
            this.name = name;
            this.price = price;
            this.imageResource = imageResource;
            this.description = description;
        }

        protected Dish(Parcel in) {
            name = in.readString();
            price = in.readInt();
            imageResource = in.readInt();
            description = in.readString();
        }

        public static final Creator<Dish> CREATOR = new Creator<Dish>() {
            @Override
            public Dish createFromParcel(Parcel in) {
                return new Dish(in);
            }

            @Override
            public Dish[] newArray(int size) {
                return new Dish[size];
            }
        };

        public String getName() {
            return name;
        }

        public int getPrice() {
            return price;
        }

        public int getImageResource() {
            return imageResource;
        }

        public String getDescription() {
            return description;
        }

        @Override
        public int describeContents() {
            return 0;
        }

        @Override
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(name);
            dest.writeInt(price);
            dest.writeInt(imageResource);
            dest.writeString(description);
        }
    }
}
