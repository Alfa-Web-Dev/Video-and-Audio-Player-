package org.chromium.url;

import android.icu.text.IDNA;
import java.net.IDN;
import java.util.Iterator;
import java.util.StringJoiner;

/* JADX INFO: loaded from: classes7.dex */
public final class IDNStringUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final IDNA f98700a = null;

    static {
        IDNA r3 = IDNA.getUTS46Instance(48);
        if (r3 == null) goto L7;
        f98700a = r3;
        return;
    L7:
        throw new IllegalStateException("Failed to create IDNA instance");
    }

    public static String a(String r4) {
        IDNA r3 = f98700a;
        if (r3 == null) goto L5;
        StringBuilder r5 = new StringBuilder();
        IDNA.Info r6 = new IDNA.Info();
        r3.nameToASCII(r4, r5, r6);
        if (r6.hasErrors() == false) goto L14;
        StringJoiner r7 = new StringJoiner(", ");
        Iterator<IDNA.Error> r8 = r6.getErrors().iterator();
    L10:
        if (r8.hasNext() == false) goto L13;
        r7.add(r8.next().toString());
        goto L10
    L13:
        throw new IllegalArgumentException("Failed to convert IDN to ASCII: ".concat(r7.toString()));
    L14:
        String r9 = r5.toString();
        IDN.toASCII(r9, 2);
        return r9;
    L5:
        return IDN.toASCII(r4, 2);
    }
}
