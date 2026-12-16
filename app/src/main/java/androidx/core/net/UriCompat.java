package androidx.core.net;

import android.net.Uri;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public final class UriCompat {
    private UriCompat() {
    }

    @NonNull
    public static String toSafeString(@NonNull Uri r7) {
        String r3 = r7.getScheme();
        String r4 = r7.getSchemeSpecificPart();
        if (r3 != null) goto L5;
    L49:
        StringBuilder r8 = new StringBuilder(64);
        if (r3 == null) goto L52;
        r8.append(r3);
        r8.append(':');
    L52:
        if (r4 == null) goto L55;
        r8.append(r4);
    L55:
        return r8.toString();
    L5:
        if (r3.equalsIgnoreCase("tel") == false) goto L7;
    L33:
        StringBuilder r9 = new StringBuilder(64);
        r9.append(r3);
        r9.append(':');
        if (r4 == null) goto L48;
        int r5 = 0;
    L37:
        if (r5 >= r4.length()) goto L48;
        char r6 = r4.charAt(r5);
        if (r6 == '-') goto L45;
        if (r6 == '@') goto L45;
        if (r6 == '.') goto L45;
        r9.append('x');
    L46:
        r5 = r5 + 1;
    L45:
        r9.append(r6);
    L48:
        return r9.toString();
    L7:
        if (r3.equalsIgnoreCase("sip") == true) goto L33;
        if (r3.equalsIgnoreCase("sms") == true) goto L33;
        if (r3.equalsIgnoreCase("smsto") == true) goto L33;
        if (r3.equalsIgnoreCase("mailto") == true) goto L33;
        if (r3.equalsIgnoreCase("nfc") == true) goto L33;
        if (r3.equalsIgnoreCase("http") == false) goto L20;
    L25:
        StringBuilder r10 = new StringBuilder();
        r10.append("//");
        String r11 = "";
        if (r7.getHost() == null) goto L28;
        String r12 = r7.getHost();
    L29:
        r10.append(r12);
        if (r7.getPort() == (-1)) goto L32;
        r11 = ":" + r7.getPort();
    L32:
        r10.append(r11);
        r10.append("/...");
        r4 = r10.toString();
        goto L49
    L28:
        r12 = "";
        goto L29
    L20:
        if (r3.equalsIgnoreCase("https") == true) goto L25;
        if (r3.equalsIgnoreCase("ftp") == true) goto L25;
        if (r3.equalsIgnoreCase("rtsp") == false) goto L49;
        goto L25
    }
}
