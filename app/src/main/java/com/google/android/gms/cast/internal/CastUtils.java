package com.google.android.gms.cast.internal;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
public final class CastUtils {
    public static final /* synthetic */ int zza = 0;
    private static final Pattern zzb = null;
    private static final Random zzc = null;

    static {
        zzb = Pattern.compile("urn:x-cast:[-A-Za-z0-9_]+(\\.[-A-Za-z0-9_]+)*");
        zzc = new Random(SystemClock.elapsedRealtime());
    }

    private CastUtils() {
    }

    @Nullable
    @KeepForSdk
    public static JSONObject jsonStringToJsonObject(@Nullable String r3) {
        if (r3 != null) goto L8;
        return null;
    L8:
        return new JSONObject(r3);
    L7:
        return null;
    }

    @KeepForSdk
    public static double millisecToSec(long r3) {
        return r3 / 1000.0d;
    }

    @Nullable
    @KeepForSdk
    public static String optStringOrNull(@NonNull JSONObject r3, @NonNull String r4) {
        if (r3 != null) goto L4;
        return null;
    L4:
        if (r3.has(r4) == true) goto L6;
        return null;
    L6:
        return r3.optString(r4);
    }

    @KeepForSdk
    public static long secToMillisec(double r3) {
        return (long) (r3 * 1000.0d);
    }

    @KeepForSdk
    public static void throwIfInvalidNamespace(@NonNull String r3) throws IllegalArgumentException {
        if (TextUtils.isEmpty(r3) == true) goto L18;
        if (r3.length() > 128) goto L16;
        if (r3.startsWith("urn:x-cast:") == false) goto L14;
        if (r3.length() == 11) goto L12;
        return;
    L12:
        throw new IllegalArgumentException("Namespace must begin with the prefix \"urn:x-cast:\" and have non-empty suffix");
    L14:
        throw new IllegalArgumentException("Namespace must begin with the prefix \"urn:x-cast:\"");
    L16:
        throw new IllegalArgumentException("Invalid namespace length");
    L18:
        throw new IllegalArgumentException("Namespace cannot be null or empty");
    }

    @NonNull
    @KeepForSdk
    public static long[] toLongArray(@NonNull Collection<Long> r6) {
        long[] r3 = new long[r6.size()];
        Iterator<Long> r7 = r6.iterator();
        int r4 = 0;
    L4:
        if (r7.hasNext() == false) goto L6;
        r3[r4] = r7.next().longValue();
        r4 = r4 + 1;
        goto L4
    L6:
        return r3;
    }

    @Nullable
    @KeepForSdk
    public static long[] toLongArraySafely(@Nullable JSONArray r3) {
        return zzg(r3);
    L4:
        return null;
    }

    public static long zza() {
        return zzc.nextLong();
    }

    @NonNull
    public static String zzb(@NonNull Locale r4) {
        StringBuilder r3 = new StringBuilder(20);
        r3.append(r4.getLanguage());
        String r5 = r4.getCountry();
        if (TextUtils.isEmpty(r5) == true) goto L5;
        r3.append('-');
        r3.append(r5);
    L5:
        String r6 = r4.getVariant();
        if (TextUtils.isEmpty(r6) == true) goto L9;
        r3.append('-');
        r3.append(r6);
    L9:
        return r3.toString();
    }

    @NonNull
    public static String zzc(@NonNull String r4) {
        if (zzb.matcher(r4).matches() == false) goto L5;
        return r4;
    L5:
        StringBuilder r3 = new StringBuilder(r4.length());
        int r5 = 0;
    L7:
        if (r5 >= r4.length()) goto L33;
        char r6 = r4.charAt(r5);
        if (r6 < 'A') goto L13;
        if (r6 > 'Z') goto L13;
    L30:
        r3.append(r6);
    L31:
        r5 = r5 + 1;
    L13:
        if (r6 < 'a') goto L17;
        if (r6 <= 'z') goto L30;
    L17:
        if (r6 < '0') goto L21;
        if (r6 <= '9') goto L30;
    L21:
        if (r6 == '_') goto L30;
        if (r6 == '-') goto L30;
        if (r6 == '.') goto L30;
        if (r6 == ':') goto L30;
        r3.append(String.format("%%%04x", new Object[]{Integer.valueOf(r6)}));
        goto L31
    L33:
        return r3.toString();
    }

    @NonNull
    public static List zzd(@NonNull int[] r4) {
        ArrayList r3 = new ArrayList();
        int r5 = r4.length;
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L5;
        r3.add(Integer.valueOf(r4[r6]));
        r6 = r6 + 1;
        goto L3
    L5:
        return r3;
    }

    public static boolean zze(@Nullable Object r3, @Nullable Object r4) {
        if (r3 != null) goto L8;
        if (r4 != null) goto L8;
        return true;
    L8:
        if (r3 == null) goto L13;
        if (r4 == null) goto L13;
        if (r3.equals(r4) == false) goto L13;
        return true;
    L13:
        return false;
    }

    @NonNull
    public static int[] zzf(@NonNull Collection r4) {
        int[] r3 = new int[r4.size()];
        Iterator r5 = r4.iterator();
        int r6 = 0;
    L4:
        if (r5.hasNext() == false) goto L6;
        r3[r6] = ((Integer) r5.next()).intValue();
        r6 = r6 + 1;
        goto L4
    L6:
        return r3;
    }

    @Nullable
    public static long[] zzg(@Nullable JSONArray r4) throws JSONException {
        if (r4 != null) goto L5;
        return null;
    L5:
        long[] r3 = new long[r4.length()];
        int r5 = 0;
    L7:
        if (r5 >= r4.length()) goto L9;
        r3[r5] = r4.getLong(r5);
        r5 = r5 + 1;
        goto L7
    L9:
        return r3;
    }

    @KeepForSdk
    public static long secToMillisec(long r3) {
        return r3 * 1000;
    }
}
