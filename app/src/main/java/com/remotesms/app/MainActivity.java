
package com.remotesms.app;

import android.app.Activity;
import android.app.AlertDialog;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

public class MainActivity extends Activity {

    int bg = Color.rgb(12, 18, 32);
    int panel = Color.rgb(25, 34, 52);
    int blue = Color.rgb(55, 125, 255);
    int white = Color.WHITE;
    int muted = Color.rgb(155, 170, 190);

    LinearLayout root;
    EditText phoneInput, messageInput;
    TextView deviceStatus;

    GradientDrawable shape(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(radius);
        return d;
    }

    TextView text(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        if (bold) t.setTypeface(null, Typeface.BOLD);
        return t;
    }

    TextView button(String value) {
        TextView b = text(value, 16, white, true);
        b.setGravity(Gravity.CENTER);
        b.setPadding(18, 15, 18, 15);
        b.setBackground(shape(blue, 18));
        return b;
    }

    void space(int height) {
        View v = new View(this);
        root.addView(v, new LinearLayout.LayoutParams(
            1, height
        ));
    }

    void addText(String value, int size, int color, boolean bold) {
        root.addView(text(value, size, color, bold));
    }

    EditText input(String hint, boolean multiline) {
        EditText e = new EditText(this);
        e.setTextColor(white);
        e.setHintTextColor(muted);
        e.setHint(hint);
        e.setTextSize(16);
        e.setPadding(18, 14, 18, 14);
        e.setBackground(shape(panel, 16));

        if (multiline) {
            e.setMinLines(4);
            e.setGravity(Gravity.TOP);
        } else {
            e.setSingleLine(true);
        }

        LinearLayout.LayoutParams p =
            new LinearLayout.LayoutParams(-1, -2);
        p.topMargin = 10;
        root.addView(e, p);
        return e;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setStatusBarColor(bg);
        getWindow().setNavigationBarColor(bg);

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);

        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(22, 28, 22, 30);
        root.setBackgroundColor(bg);

        scroll.addView(root);
        setContentView(scroll);

        addText("REMOTE SMS", 27, white, true);
        space(5);
        addText("Удалённое управление SMS", 14, muted, false);

        space(25);

        LinearLayout statusCard = new LinearLayout(this);
        statusCard.setOrientation(LinearLayout.VERTICAL);
        statusCard.setPadding(18, 18, 18, 18);
        statusCard.setBackground(shape(panel, 20));
        root.addView(statusCard);

        TextView statusTitle = text("МОИ УСТРОЙСТВА", 14, muted, true);
        statusCard.addView(statusTitle);

        deviceStatus = text("●  Нет подключённых телефонов", 16,
            Color.rgb(255, 190, 80), true);
        LinearLayout.LayoutParams sp =
            new LinearLayout.LayoutParams(-1, -2);
        sp.topMargin = 16;
        statusCard.addView(deviceStatus, sp);

        TextView addButton = button("+  Добавить устройство");
        LinearLayout.LayoutParams bp =
            new LinearLayout.LayoutParams(-1, -2);
        bp.topMargin = 18;
        statusCard.addView(addButton, bp);

        addButton.setOnClickListener(v ->
            new AlertDialog.Builder(this)
                .setTitle("Добавить устройство")
                .setMessage("Подключение телефонов через интернет будет добавлено на следующем этапе. Сейчас сервер ещё не подключён.")
                .setPositiveButton("Понятно", null)
                .show()
        );

        space(28);

        addText("НОВОЕ СООБЩЕНИЕ", 18, white, true);
        space(8);
        addText("Номер получателя", 14, muted, false);

        phoneInput = input("+993XXXXXXXX", false);

        space(18);
        addText("Текст SMS", 14, muted, false);

        messageInput = input("Напишите сообщение...", true);

        space(20);

        TextView sendButton = button("➤   Отправить SMS");
        root.addView(sendButton, new LinearLayout.LayoutParams(-1, -2));

        sendButton.setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                .setTitle("Отправка SMS")
                .setMessage("Для отправки необходимо подключить удалённый телефон и сервер. Эта функция пока разрабатывается.")
                .setPositiveButton("Хорошо", null)
                .show();
        });

        space(25);

        LinearLayout history = new LinearLayout(this);
        history.setOrientation(LinearLayout.VERTICAL);
        history.setPadding(18, 18, 18, 18);
        history.setBackground(shape(panel, 20));
        root.addView(history);

        history.addView(text("ИСТОРИЯ СООБЩЕНИЙ", 14, muted, true));

        TextView empty = text("Пока нет отправленных сообщений", 15,
            muted, false);
        LinearLayout.LayoutParams hp =
            new LinearLayout.LayoutParams(-1, -2);
        hp.topMargin = 18;
        history.addView(empty, hp);

        space(25);

        TextView footer = text(
            "REMOTE SMS  •  Версия 1.0",
            12, muted, false
        );
        footer.setGravity(Gravity.CENTER);
        root.addView(footer);
    }
}
