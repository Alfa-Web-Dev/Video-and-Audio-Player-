package ads_mobile_sdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes.dex */
public final class hj2 extends BroadcastReceiver {
    public hj2() {
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context r3, Intent r4) {
        if (r4.getAction() != "android.media.action.HDMI_AUDIO_PLUG") goto L11;
        int r5 = r4.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", -1);
        if (r5 != 0) goto L8;
        ij2.f7094a = 1;
        return;
    L8:
        if (r5 != 1) goto L12;
        ij2.f7094a = 2;
        return;
    L12:
        return;
    }
}
