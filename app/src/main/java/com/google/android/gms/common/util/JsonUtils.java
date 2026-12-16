package com.google.android.gms.common.util;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
public final class JsonUtils {
    private static final Pattern zza = null;
    private static final Pattern zzb = null;

    static {
        zza = Pattern.compile("\\\\.");
        zzb = Pattern.compile("[\\\\\"/\b\f\n\r\t]");
    }

    private JsonUtils() {
    }

    @KeepForSdk
    public static boolean areJsonValuesEquivalent(@Nullable Object r5, @Nullable Object r6) {
        if (r5 != null) goto L8;
        if (r6 != null) goto L8;
        return true;
    L8:
        if (r5 == null) goto L44;
        if (r6 == null) goto L44;
        if ((r5 instanceof JSONObject) == false) goto L28;
        if ((r6 instanceof JSONObject) == false) goto L28;
        JSONObject r7 = (JSONObject) r5;
        JSONObject r8 = (JSONObject) r6;
        if (r7.length() == r8.length()) goto L18;
        return false;
    L18:
        Iterator<String> r3 = r7.keys();
    L20:
        if (r3.hasNext() == false) goto L26;
        String r4 = r3.next();
        if (r8.has(r4) == false) goto L25;
        Preconditions.checkNotNull(r4);     // Catch: JSONException -> L45
        if (areJsonValuesEquivalent(r7.get(r4), r8.get(r4)) == true) goto L20;
    L25:
        return false;
    L26:
        return true;
    L28:
        if ((r5 instanceof JSONArray) == false) goto L43;
        if ((r6 instanceof JSONArray) == false) goto L43;
        JSONArray r9 = (JSONArray) r5;
        JSONArray r10 = (JSONArray) r6;
        if (r9.length() != r10.length()) goto L41;
        int r11 = 0;
    L35:
        if (r11 >= r9.length()) goto L40;
        if (areJsonValuesEquivalent(r9.get(r11), r10.get(r11)) == false) goto L39;
        r11 = r11 + 1;
    L39:
        return false;
    L40:
        return true;
    L41:
        return false;
    L43:
        return r5.equals(r6);
    L44:
        return false;
    }

    @Nullable
    @KeepForSdk
    public static String escapeString(@Nullable String r4) {
        if (TextUtils.isEmpty(r4) == true) goto L57;
        Matcher r3 = zzb.matcher(r4);
        StringBuffer r5 = null;
    L6:
        if (r3.find() == false) goto L29;
        if (r5 != null) goto L9;
        r5 = new StringBuffer();
    L9:
        char r6 = r3.group().charAt(0);
        if (r6 != '\f') goto L12;
        r3.appendReplacement(r5, "\\\\f");
        goto L6
    L12:
        if (r6 != '\r') goto L14;
        r3.appendReplacement(r5, "\\\\r");
        goto L6
    L14:
        if (r6 != '\"') goto L16;
        r3.appendReplacement(r5, "\\\\\\\"");
        goto L6
    L16:
        if (r6 != '/') goto L18;
        r3.appendReplacement(r5, "\\\\/");
        goto L6
    L18:
        if (r6 != '\\') goto L19;
        r3.appendReplacement(r5, "\\\\\\\\");
        goto L6
    L19:
        switch(r6) {
            case 8: goto L23;
            case 9: goto L22;
            case 10: goto L21;
            default: goto L6;
        };
    L21:
        r3.appendReplacement(r5, "\\\\n");
        goto L6
    L22:
        r3.appendReplacement(r5, "\\\\t");
        goto L6
    L23:
        r3.appendReplacement(r5, "\\\\b");
        goto L6
    L29:
        if (r5 == null) goto L58;
        r3.appendTail(r5);
        return r5.toString();
    L58:
        return r4;
    L57:
        return r4;
    }

    @NonNull
    @KeepForSdk
    public static String unescapeString(@NonNull String r4) {
        if (TextUtils.isEmpty(r4) == true) goto L64;
        String r5 = zzf.zza(r4);
        Matcher r3 = zza.matcher(r5);
        StringBuffer r6 = null;
    L6:
        if (r3.find() == false) goto L35;
        if (r6 != null) goto L9;
        r6 = new StringBuffer();
    L9:
        char r7 = r3.group().charAt(1);
        if (r7 != '\"') goto L12;
        r3.appendReplacement(r6, "\"");
        goto L6
    L12:
        if (r7 != '/') goto L14;
        r3.appendReplacement(r6, "/");
        goto L6
    L14:
        if (r7 != '\\') goto L16;
        r3.appendReplacement(r6, "\\\\");
        goto L6
    L16:
        if (r7 != 'b') goto L18;
        r3.appendReplacement(r6, "\b");
        goto L6
    L18:
        if (r7 != 'f') goto L20;
        r3.appendReplacement(r6, "\f");
        goto L6
    L20:
        if (r7 != 'n') goto L22;
        r3.appendReplacement(r6, "\n");
        goto L6
    L22:
        if (r7 != 'r') goto L24;
        r3.appendReplacement(r6, "\r");
        goto L6
    L24:
        if (r7 != 't') goto L27;
        r3.appendReplacement(r6, "\t");
        goto L6
    L27:
        throw new IllegalStateException("Found an escaped character that should never be.");
    L35:
        if (r6 != null) goto L37;
        return r5;
    L37:
        r3.appendTail(r6);
        return r6.toString();
    L64:
        return r4;
    }
}
