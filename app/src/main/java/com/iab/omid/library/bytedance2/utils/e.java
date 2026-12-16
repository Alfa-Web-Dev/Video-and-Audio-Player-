package com.iab.omid.library.bytedance2.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.annotation.NonNull;
import com.iab.omid.library.bytedance2.adsession.DeviceCategory;
import com.iab.omid.library.bytedance2.adsession.OutputDeviceStatus;

/* JADX INFO: loaded from: classes5.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static OutputDeviceStatus f45564a;

    class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context r3, Intent r4) {
            if (r4.getAction() != "android.media.action.HDMI_AUDIO_PLUG") goto L12;
            int r5 = r4.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", -1);
            if (r5 != 0) goto L10;
            OutputDeviceStatus r6 = OutputDeviceStatus.NOT_DETECTED;
        L7:
            e.a(r6);
            return;
        L10:
            if (r5 != 1) goto L13;
            r6 = OutputDeviceStatus.UNKNOWN;
            goto L7
        L13:
            return;
        }
    }

    static {
        f45564a = OutputDeviceStatus.UNKNOWN;
    }

    public static OutputDeviceStatus a() {
        if (com.iab.omid.library.bytedance2.utils.a.a() == DeviceCategory.CTV) goto L7;
        return OutputDeviceStatus.UNKNOWN;
    L7:
        return f45564a;
    }

    static /* synthetic */ OutputDeviceStatus a(OutputDeviceStatus r3) {
        f45564a = r3;
        return r3;
    }

    public static void a(@NonNull Context r3) {
        IntentFilter r4 = new IntentFilter("android.media.action.HDMI_AUDIO_PLUG");
        r3.registerReceiver(new a(), r4);
    }
}
