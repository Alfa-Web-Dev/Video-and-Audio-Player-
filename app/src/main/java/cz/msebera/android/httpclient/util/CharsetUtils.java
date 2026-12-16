package cz.msebera.android.httpclient.util;

import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes6.dex */
public class CharsetUtils {
    public CharsetUtils() {
    }

    public static Charset get(String r3) throws UnsupportedEncodingException {
        if (r3 != null) goto L9;
        return null;
    L9:
        return Charset.forName(r3);
    L8:
        throw new UnsupportedEncodingException(r3);
    }

    public static Charset lookup(String r3) {
        if (r3 != null) goto L8;
        return null;
    L8:
        return Charset.forName(r3);
    L7:
        return null;
    }
}
