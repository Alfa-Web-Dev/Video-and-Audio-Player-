package ads_mobile_sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class j71 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static j71 f7590c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SharedPreferences f7592b;

    public j71(Context r3) {
        this.f7591a = r3.getPackageName();
        this.f7592b = r3.getSharedPreferences("paid_storage_sp", 0);
    }

    public final void a(Object r5, String r6) {
        if ((r5 instanceof String) == false) goto L6;
        boolean r7 = this.f7592b.edit().putString(r6, (String) r5).commit();
    L14:
        if (r7 == false) goto L18;
        return;
    L18:
        throw new IOException("Failed to store " + r6 + " for app " + this.f7591a);
    L6:
        if ((r5 instanceof Long) == false) goto L9;
        r7 = this.f7592b.edit().putLong(r6, ((Long) r5).longValue()).commit();
        goto L14
    L9:
        if ((r5 instanceof Boolean) == false) goto L12;
        r7 = this.f7592b.edit().putBoolean(r6, ((Boolean) r5).booleanValue()).commit();
        goto L14
    L12:
        if ((r5 instanceof Integer) == false) goto L16;
        r7 = this.f7592b.edit().putInt(r6, ((Integer) r5).intValue()).commit();
        goto L14
    L16:
        Log.e("GpidLifecycleSPHandler", "Unexpected object class " + r5.getClass() + " for app " + this.f7591a);
        goto L18
    }

    public final void a(String r3) {
        if (this.f7592b.edit().remove(r3).commit() == false) goto L6;
        return;
    L6:
        throw new IOException("Failed to remove " + r3 + " for app " + this.f7591a);
    }

    public static j71 a(Context r3) {
        if (f7590c != null) goto L6;
        f7590c = new j71(r3);
    L6:
        return f7590c;
    }
}
