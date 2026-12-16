package com.pgl.ssdk;

/* JADX INFO: loaded from: classes5.dex */
public class ax {
    public static String a(String r4) {
    L7:
        return null;
    L5:
        return (String) Class.forName("android.os.SystemProperties").getDeclaredMethod("get", new Class[]{String.class}).invoke(null, new Object[]{r4});
    }
}
