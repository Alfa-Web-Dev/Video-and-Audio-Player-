package com.google.android.material.internal;

import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class ManufacturerUtils {
    private static final String LGE = "lge";
    private static final String MEIZU = "meizu";
    private static final String SAMSUNG = "samsung";

    private ManufacturerUtils() {
    }

    @NonNull
    private static String getManufacturer() {
        String r3 = Build.MANUFACTURER;
        if (r3 != null) goto L5;
        return "";
    L5:
        return r3.toLowerCase(Locale.ENGLISH);
    }

    public static boolean isDateInputKeyboardMissingSeparatorCharacters() {
        if (isLGEDevice() == false) goto L5;
        return true;
    L5:
        if (isSamsungDevice() == true) goto L11;
        return false;
    L11:
        return true;
    }

    public static boolean isLGEDevice() {
        return getManufacturer().equals(LGE);
    }

    public static boolean isMeizuDevice() {
        return getManufacturer().equals(MEIZU);
    }

    public static boolean isSamsungDevice() {
        return getManufacturer().equals(SAMSUNG);
    }
}
