package com.google.android.gms.cloudmessaging;

import android.util.Log;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class zzc extends ClassLoader {
    public zzc() {
    }

    @Override // java.lang.ClassLoader
    protected final Class loadClass(String r3, boolean r4) throws ClassNotFoundException {
        if (Objects.equals(r3, "com.google.android.gms.iid.MessengerCompat") == false) goto L11;
        if (Log.isLoggable("CloudMessengerCompat", 3) == false) goto L12;
        Log.d("CloudMessengerCompat", "Using renamed FirebaseIidMessengerCompat class");
        return zzd.class;
    L12:
        return zzd.class;
    L11:
        return super.loadClass(r3, r4);
    }
}
