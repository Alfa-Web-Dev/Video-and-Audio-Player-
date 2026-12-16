package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
public class ViewUtils {
    private ViewUtils() {
    }

    @Nullable
    @KeepForSdk
    public static String getXmlAttributeString(@NonNull String r4, @NonNull String r5, @NonNull Context r6, @NonNull AttributeSet r7, boolean r8, boolean r9, @NonNull String r10) {
        if (r7 != null) goto L5;
        String r11 = null;
    L6:
        if (r11 != null) goto L8;
    L18:
        if (r9 == false) goto L21;
        if (r11 != null) goto L21;
        StringBuilder r12 = new StringBuilder(String.valueOf(r5).length() + 33);
        r12.append("Required XML attribute \"");
        r12.append(r5);
        r12.append("\" missing");
        Log.w(r10, r12.toString());
    L21:
        return r11;
    L8:
        if (r11.startsWith("@string/") == false) goto L18;
        if (r8 == false) goto L18;
        String r13 = r11.substring(8);
        String r3 = r6.getPackageName();
        TypedValue r14 = new TypedValue();
        Resources r15 = r6.getResources();     // Catch: Resources.NotFoundException -> L13
        StringBuilder r16 = new StringBuilder((String.valueOf(r3).length() + 8) + String.valueOf(r13).length());     // Catch: Resources.NotFoundException -> L13
        r16.append(r3);     // Catch: Resources.NotFoundException -> L13
        r16.append(":string/");     // Catch: Resources.NotFoundException -> L13
        r16.append(r13);     // Catch: Resources.NotFoundException -> L13
        r15.getValue(r16.toString(), r14, true);     // Catch: Resources.NotFoundException -> L13
    L14:
        CharSequence r17 = r14.string;
        if (r17 == null) goto L17;
        r11 = r17.toString();
        goto L18
    L17:
        String r18 = r14.toString();
        StringBuilder r19 = new StringBuilder((String.valueOf(r5).length() + 28) + r18.length());
        r19.append("Resource ");
        r19.append(r5);
        r19.append(" was not a string: ");
        r19.append(r18);
        Log.w(r10, r19.toString());
    L13:
        StringBuilder r20 = new StringBuilder((String.valueOf(r5).length() + 30) + r11.length());
        r20.append("Could not find resource for ");
        r20.append(r5);
        r20.append(": ");
        r20.append(r11);
        Log.w(r10, r20.toString());
        goto L14
    L5:
        r11 = r7.getAttributeValue(r4, r5);
        goto L6
    }
}
