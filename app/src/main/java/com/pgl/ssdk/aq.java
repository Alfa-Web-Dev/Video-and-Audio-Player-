package com.pgl.ssdk;

import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.bytedance.sdk.component.utils.qam;

/* JADX INFO: loaded from: classes5.dex */
public class aq {
    public static Pair<Integer, String> a(String r3) {
        Pair<Integer, String> r4 = null;
        if (TextUtils.isEmpty(r3) == false) goto L15;
        return null;
    L15:
        r4 = PglCryptUtils.getInstance().cypher4EncryptWithNoWrapBase64(r3);     // Catch: Throwable -> L14
    L5:
        if (r4 == null) goto L12;
        if (((Integer) r4.first).intValue() != 0) goto L12;
        if (TextUtils.isEmpty((CharSequence) r4.second) == true) goto L12;
        return new Pair(4, r4.second);
    L12:
        return new Pair(3, qam.nf(r3));
    }
}
