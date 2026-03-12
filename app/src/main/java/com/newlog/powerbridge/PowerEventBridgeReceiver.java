
package com.newlog.powerbridge;

import android.content.*;
import android.os.*;
import android.widget.Toast;
import android.util.Log;

public class PowerEventBridgeReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context ctx, Intent intent) {
        if (!Intent.ACTION_BATTERY_CHANGED.equals(intent.getAction())) return;

        int plugged = intent.getIntExtra(BatteryManager.EXTRA_PLUGGED, -1);
        boolean charging = plugged == BatteryManager.BATTERY_PLUGGED_AC ||
                           plugged == BatteryManager.BATTERY_PLUGGED_USB ||
                           plugged == BatteryManager.BATTERY_PLUGGED_WIRELESS;

        String state = charging ? "CHARGING" : "NOT_CHARGING";

        Toast.makeText(ctx, "POWER STATE: " + state, Toast.LENGTH_LONG).show();

        Intent v = new Intent("com.wavelink.intent.action.BARCODE");
        v.addCategory(Intent.CATEGORY_DEFAULT);
        v.putExtra("com.wavelink.extra.symbology_type", "POWER_EVENT");
        v.putExtra("com.wavelink.extra.data_string", state);
        v.setPackage("com.wavelink.velocity");
        ctx.sendBroadcast(v);

        Log.i("PowerBridgeV2", "Sent Velocity intent: " + state + " plugged=" + plugged);
    }
}
