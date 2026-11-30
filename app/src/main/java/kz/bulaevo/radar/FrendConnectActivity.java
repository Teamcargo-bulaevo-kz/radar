package kz.bulaevo.radar;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

/**
 * Frend Connect — вход для голосового ассистента Frend.
 * Ассистент открывает этот невидимый экран с extra "command": экран открывает нужный раздел приложения и сразу закрывается.
 * Какие команды есть и какими фразами их просить — в AndroidManifest.xml (meta-data com.frend.capabilities).
 */
public class FrendConnectActivity extends Activity {
    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        String command = getIntent() != null ? getIntent().getStringExtra("command") : null;
        Intent target = route(command == null ? "open" : command);
        if (target != null) {
            target.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
            try {
                startActivity(target);
            } catch (RuntimeException ignored) {
                // раздел недоступен на этом телефоне — просто закрываемся
            }
        }
        finish();
    }

    private Intent route(String command) {
        switch (command) {
            case "scan":
                return new Intent(this, MainActivity.class).putExtra("tab", 0).putExtra("start", true);
            case "map":
                return new Intent(this, MainActivity.class).putExtra("tab", 0);
            case "range":
                return new Intent(this, MainActivity.class).putExtra("tab", 1);
            case "walk":
                return new Intent(this, MainActivity.class).putExtra("tab", 2);
            case "motion":
                return new Intent(this, MainActivity.class).putExtra("tab", 3);
            case "spectrum":
                return new Intent(this, MainActivity.class).putExtra("tab", 4);
            case "camera":
                return new Intent(this, MainActivity.class).putExtra("tab", 5);
            default:
                return new Intent(this, MainActivity.class);
        }
    }
}
