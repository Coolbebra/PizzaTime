package com.example.pizzatime;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ToggleButton;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        RadioGroup rg1 = findViewById(R.id.rg1);

        Button BT1 = findViewById(R.id.bt1);
        Button BT2 = findViewById(R.id.bt2);

        BT1.setOnClickListener(x -> Calculate());
        BT2.setOnClickListener(x -> Reset());

    }
    public void Calculate()
    {
        CheckBox cb1 = findViewById(R.id.cb1);
        CheckBox cb2 = findViewById(R.id.cb2);
        CheckBox cb3 = findViewById(R.id.cb3);
        CheckBox cb4 = findViewById(R.id.cb4);
        CheckBox cb5 = findViewById(R.id.cb5);

        RadioGroup rg1 = findViewById(R.id.rg1);
        ToggleButton tg1 = findViewById(R.id.tg1);
        TextView plist = findViewById(R.id.pricelist);
        TextView info1 = findViewById(R.id.info);

        EditText ET1 = findViewById(R.id.et1);

        try
        {
            int price = 300;
            int RadioCheck = 0;
            int Amount = Integer.parseInt(ET1.getText().toString());
            if(Amount > 10 || Amount <= 0)
            {
                Toast.makeText(MainActivity.this, "Уточните нужное кол-во пиццы", Toast.LENGTH_SHORT).show();
                return;
            }

            String infos = "";
            if (rg1.getCheckedRadioButtonId() == -1) {
                Toast.makeText(MainActivity.this, "Выберите размер пиццы", Toast.LENGTH_SHORT).show();
                return;
            }
            if (rg1.getCheckedRadioButtonId() == R.id.rb1)
            {
                infos += "Размер пиццы - 25см (+0руб)\n"; price += 0;
            }
            else if (rg1.getCheckedRadioButtonId() == R.id.rb2)
            {
                infos += "Размер пиццы - 30см (+100руб)\n"; price += 100;
            }
            else if (rg1.getCheckedRadioButtonId() == R.id.rb3)
            {
                infos += "Размер пиццы - 35см (+200руб)\n"; price += 200;
            }

            if(cb1.isChecked())
            {
                RadioCheck++;
                infos += "Добавлен сыр (+50руб)\n";
                price += 50;
            }
            if(cb2.isChecked())
            {
                RadioCheck++;
                infos += "Добавлены пепперони (+80руб)\n";
                price += 80;
            }
            if(cb3.isChecked())
            {
                RadioCheck++;
                infos += "Добавлены оливки (+40руб)\n";
                price += 40;
            }
            if(cb4.isChecked())
            {
                RadioCheck++;
                infos += "Добавлены грибы (+60руб)\n";
                price += 60;
            }
            if(cb5.isChecked())
            {
                RadioCheck++;
                infos += "Добавлен бекон (+90руб)\n";
                price += 80;
            }
            if(RadioCheck > 3)
            {
                Toast.makeText(MainActivity.this,
                        "Нельзя использовать больше 3 добавок к пицце",
                        Toast.LENGTH_SHORT).show();
                return;
            }
            price = price * Amount;

            if(tg1.isChecked())
            {
                infos += "Применен срочный заказ (+150руб)\n";
                price += 150;
            }
            infos += "Всего: " + price + " руб\n";

            if(price > 1500)
            {
                infos += "Применена скидка 10%\n";
                price = price - (price/100 * 10);
            }
            plist.setText("\"Итоговая цена - " + price + "руб");
            info1.setText(infos);
        }
        catch (Exception e)
        {
            Toast.makeText(MainActivity.this,
                    "Какая-то ошибка",
                    Toast.LENGTH_SHORT).show();
            return;
        }
    }

    public void Reset()
    {
        CheckBox cb1 = findViewById(R.id.cb1);
        CheckBox cb2 = findViewById(R.id.cb2);
        CheckBox cb3 = findViewById(R.id.cb3);
        CheckBox cb4 = findViewById(R.id.cb4);
        CheckBox cb5 = findViewById(R.id.cb5);

        RadioGroup rg1 = findViewById(R.id.rg1);
        ToggleButton tg1 = findViewById(R.id.tg1);
        TextView plist = findViewById(R.id.pricelist);
        TextView info1 = findViewById(R.id.info);

        EditText ET1 = findViewById(R.id.et1);

        cb1.setChecked(false);
        cb2.setChecked(false);
        cb3.setChecked(false);
        cb4.setChecked(false);
        cb5.setChecked(false);

        rg1.check(0);

        ET1.setText("1");

        info1.setText("");
        plist.setText("");
    }

}