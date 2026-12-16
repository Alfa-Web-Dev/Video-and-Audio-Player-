package com.google.android.gms.cast.internal.media;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.cast.internal.Logger;
import com.google.android.gms.common.images.WebImage;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes3.dex */
public final class zza {
    private static final Logger zza = null;
    private static final String[] zzb = null;
    private static final String zzc = null;

    static {
        zza = new Logger("MetadataUtils");
        String[] r3 = {"Z", "+hh", "+hhmm", "+hh:mm"};
        zzb = r3;
        zzc = "yyyyMMdd'T'HHmmss".concat(String.valueOf(r3[0]));
    }

    @Nullable
    public static String zza(Calendar r3) {
        if (r3 != null) goto L6;
        zza.d("Calendar object cannot be null", new Object[0]);
        return null;
    L6:
        String r4 = zzc;
        if (r3.get(11) == 0) goto L9;
    L13:
        SimpleDateFormat r5 = new SimpleDateFormat(r4);
        r5.setTimeZone(r3.getTimeZone());
        String r6 = r5.format(r3.getTime());
        if (r6.endsWith("+0000") == true) goto L16;
        return r6;
    L16:
        return r6.replace("+0000", zzb[0]);
    L9:
        if (r3.get(12) != 0) goto L13;
        if (r3.get(13) != 0) goto L13;
        r4 = "yyyyMMdd";
        goto L13
    }

    @Nullable
    public static Calendar zzb(String r5) {
        if (TextUtils.isEmpty(r5) == false) goto L6;
        zza.d("Input string is empty or null", new Object[0]);
        return null;
    L6:
        String r3 = zze(r5);
        if (TextUtils.isEmpty(r3) == false) goto L10;
        zza.d("Invalid date format", new Object[0]);
        return null;
    L10:
        String r6 = zzf(r5);
        if (TextUtils.isEmpty(r6) == true) goto L16;
        r3 = r3 + "T" + r6;
        if (r6.length() != 6) goto L15;
        String r7 = "yyyyMMdd'T'HHmmss";
    L17:
        Calendar r4 = Calendar.getInstance();
        r4.setTime(new SimpleDateFormat(r7).parse(r3));
        return r4;
    L21:
        e = move-exception;
        zza.e(e, "Error parsing string", new Object[0]);
        return null;
    L15:
        r7 = zzc;
        goto L17
    L16:
        r7 = "yyyyMMdd";
        goto L17
    }

    @Nullable
    public static JSONArray zzc(List r3) {
        r3.getClass();
        JSONArray r4 = new JSONArray();
        Iterator r5 = r3.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        r4.put(((WebImage) r5.next()).toJson());
        goto L4
    L6:
        return r4;
    }

    public static void zzd(List r3, JSONArray r4) {
        r3.clear();     // Catch: JSONException -> L10
        int r5 = 0;
    L4:
        if (r5 >= r4.length()) goto L16;
        r3.add(new WebImage(r4.getJSONObject(r5)));     // Catch: IllegalArgumentException -> L9 JSONException -> L10
    L7:
        r5 = r5 + 1;
        goto L4
    L16:
        return;
    }

    @Nullable
    private static String zze(String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L12;
        zza.d("Input string is empty or null", new Object[0]);
        return null;
    L12:
        return r4.substring(0, 8);
    L7:
        e = move-exception;
        zza.e(e, "Error extracting the date", new Object[0]);
        return null;
    }

    @Nullable
    private static String zzf(String r5) {
        if (TextUtils.isEmpty(r5) == false) goto L6;
        zza.d("string is empty or null", new Object[0]);
        return null;
    L6:
        int r3 = r5.indexOf(84);
        int r4 = r3 + 1;
        if (r3 == 8) goto L39;
        zza.d("T delimeter is not found", new Object[0]);
        return null;
    L39:
        String r6 = r5.substring(r4);     // Catch: IndexOutOfBoundsException -> L36
        if (r6.length() != 6) goto L14;
        return r6;
    L14:
        char r7 = r6.charAt(6);
        if (r7 != '+') goto L17;
    L26:
        int r8 = r6.length();
        String[] r9 = zzb;
        if (r8 == (r9[1].length() + 6)) goto L35;
        if (r8 == (r9[2].length() + 6)) goto L35;
        if (r8 == (r9[3].length() + 6)) goto L35;
    L33:
        return null;
    L35:
        return r6.replaceAll("([\\+\\-]\\d\\d):(\\d\\d)", "$1$2");
    L17:
        if (r7 == '-') goto L26;
        if (r7 != 'Z') goto L33;
        if (r6.length() == (zzb[0].length() + 6)) goto L24;
        return null;
    L24:
        return String.valueOf(r6.substring(0, r6.length() - 1)).concat("+0000");
    L36:
        e = move-exception;
        zza.e(e, "Error extracting the time substring: %s", new Object[0]);
        return null;
    }
}
