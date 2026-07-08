package com.example.kolokvijum1b;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

public class MenuClickReceiver extends BroadcastReceiver {

    private static int clickCount = 0;

    @Override
    public void onReceive(Context context, Intent intent) {
        if (!MainActivity.ACTION_MENU_CLICKED.equals(intent.getAction())) return;
        clickCount++;
        Toast.makeText(context, "Ukupno klikova: " + clickCount, Toast.LENGTH_SHORT).show();
    }
}