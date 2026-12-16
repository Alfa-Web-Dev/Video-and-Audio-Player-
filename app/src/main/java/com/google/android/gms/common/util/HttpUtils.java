package com.google.android.gms.common.util;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.internal.common.zzp;
import com.google.android.gms.internal.common.zzw;
import java.net.URI;
import java.net.URLDecoder;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
public class HttpUtils {
    private static final Pattern zza = null;
    private static final Pattern zzb = null;
    private static final Pattern zzc = null;

    static {
        zza = Pattern.compile("^(25[0-5]|2[0-4]\\d|[0-1]?\\d?\\d)(\\.(25[0-5]|2[0-4]\\d|[0-1]?\\d?\\d)){3}$");
        zzb = Pattern.compile("^(?:[0-9a-fA-F]{1,4}:){7}[0-9a-fA-F]{1,4}$");
        zzc = Pattern.compile("^((?:[0-9A-Fa-f]{1,4}(?::[0-9A-Fa-f]{1,4})*)?)::((?:[0-9A-Fa-f]{1,4}(?::[0-9A-Fa-f]{1,4})*)?)$");
    }

    private HttpUtils() {
    }

    @NonNull
    @KeepForSdk
    public static Map<String, String> parse(@NonNull URI r6, @NonNull String r7) {
        Map<String, String> r3 = Collections.EMPTY_MAP;
        String r8 = r6.getRawQuery();
        if (r8 != null) goto L5;
    L20:
        return r3;
    L5:
        if (r8.length() <= 0) goto L20;
        r3 = new HashMap();
        zzw r4 = zzw.zza(zzp.zzb('='));
        Iterator r9 = zzw.zza(zzp.zzb('&')).zzb().zzc(r8).iterator();
    L8:
        if (r9.hasNext() == false) goto L20;
        List r5 = r4.zzd((String) r9.next());
        if (r5.isEmpty() == true) goto L19;
        if (r5.size() > 2) goto L19;
        String r10 = zza((String) r5.get(0), r7);
        if (r5.size() != 2) goto L16;
        String r11 = zza((String) r5.get(1), r7);
    L17:
        r3.put(r10, r11);
        goto L8
    L16:
        r11 = null;
    L19:
        throw new IllegalArgumentException("bad parameter");
    }

    private static String zza(String r3, String r4) {
        if (r4 != null) goto L9;
        r4 = "ISO-8859-1";
    L9:
        return URLDecoder.decode(r3, r4);
    L6:
        e = move-exception;
        throw new IllegalArgumentException(e);
    }
}
