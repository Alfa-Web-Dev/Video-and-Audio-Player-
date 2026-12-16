package org.chromium.net;

import internal.org.jni_zero.CalledByNative;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CodingErrorAction;
import java.text.Normalizer;
import java.util.Locale;

/* JADX INFO: loaded from: classes7.dex */
public class NetStringUtil {
    public NetStringUtil() {
    }

    @CalledByNative
    private static String convertToUnicode(ByteBuffer r3, String r4) {
        return Charset.forName(r4).newDecoder().decode(r3).toString();
    L4:
        return null;
    }

    @CalledByNative
    private static String convertToUnicodeAndNormalize(ByteBuffer r3, String r4) {
        String r5 = convertToUnicode(r3, r4);
        if (r5 != null) goto L7;
        return null;
    L7:
        return Normalizer.normalize(r5, Normalizer.Form.NFC);
    }

    @CalledByNative
    private static String convertToUnicodeWithSubstitutions(ByteBuffer r3, String r4) {
        CharsetDecoder r5 = Charset.forName(r4).newDecoder();     // Catch: Exception -> L4
        CodingErrorAction r6 = CodingErrorAction.REPLACE;     // Catch: Exception -> L4
        r5.onMalformedInput(r6);     // Catch: Exception -> L4
        r5.onUnmappableCharacter(r6);     // Catch: Exception -> L4
        r5.replaceWith("�");     // Catch: Exception -> L4
        return r5.decode(r3).toString();
    L4:
        return null;
    }

    @CalledByNative
    private static String toUpperCase(String r3) {
        return r3.toUpperCase(Locale.getDefault());
    L4:
        return null;
    }
}
