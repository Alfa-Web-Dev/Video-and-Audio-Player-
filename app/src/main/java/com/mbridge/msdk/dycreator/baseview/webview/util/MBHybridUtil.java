package com.mbridge.msdk.dycreator.baseview.webview.util;

import android.net.Uri;
import android.text.TextUtils;
import androidx.media3.common.MimeTypes;
import com.mbridge.msdk.foundation.tools.q0;
import cz.msebera.android.httpclient.message.TokenParser;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import org.jaudiotagger.tag.id3.valuepair.ImageFormats;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class MBHybridUtil {
    public MBHybridUtil() {
    }

    public static String convert2Unicode(String r10) {
        char[] r3 = {'\'', TokenParser.ESCAPE};
        StringBuilder r4 = new StringBuilder(1000);
        r4.setLength(0);
        int r5 = 0;
    L4:
        if (r5 >= r10.length()) goto L23;
        char r6 = r10.charAt(r5);
        if (r6 <= 255) goto L14;
        r4.append("\\u");
        String r7 = Integer.toHexString(r6 >>> '\b').toUpperCase();
        if (r7.length() != 1) goto L10;
        r4.append("0");
    L10:
        r4.append(r7);
        String r8 = Integer.toHexString(r6 & 255).toUpperCase();
        if (r8.length() != 1) goto L13;
        r4.append("0");
    L13:
        r4.append(r8);
    L21:
        r5 = r5 + 1;
        goto L4
    L14:
        int r9 = 0;
    L15:
        if (r9 >= 2) goto L20;
        if (r3[r9] == r6) goto L18;
        r9 = r9 + 1;
        goto L15
    L18:
        r4.append("\\" + r6);
        goto L21
    L20:
        r4.append(r6);
        goto L21
    L23:
        return new String(r4);
    }

    public static String getImageMimeType(String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return "";
    L5:
        String r5 = Uri.parse(r4).getPath();
        byte r3 = 1;
        if (r5 == null) goto L10;
        int r6 = r5.lastIndexOf(".");
        if (r6 == (-1)) goto L10;
        String r7 = r5.substring(r6 + 1);
    L11:
        r7.getClass();
        switch(r7.hashCode()) {
            case 102340: goto L30;
            case 105441: goto L27;
            case 111145: goto L23;
            case 3268712: goto L19;
            case 3645340: goto L15;
            default: goto L13;
        };
    L13:
        r3 = -1;
    L33:
        switch(r3) {
            case 0: goto L41;
            case 1: goto L39;
            case 2: goto L37;
            case 3: goto L39;
            case 4: goto L35;
            default: goto L34;
        };
    L34:
        return "";
    L35:
        return MimeTypes.IMAGE_WEBP;
    L37:
        return "image/png";
    L39:
        return "image/jpeg";
    L41:
        return ImageFormats.MIME_TYPE_GIF;
    L15:
        if (r7.equals("webp") == false) goto L43;
        r3 = 4;
        goto L33
    L43:
        r3 = -1;
        goto L33
    L19:
        if (r7.equals("jpeg") == false) goto L44;
        r3 = 3;
        goto L33
    L44:
        r3 = -1;
        goto L33
    L23:
        if (r7.equals("png") == false) goto L45;
        r3 = 2;
        goto L33
    L45:
        r3 = -1;
        goto L33
    L27:
        if (r7.equals("jpg") == true) goto L33;
        r3 = -1;
        goto L33
    L30:
        if (r7.equals("gif") == false) goto L47;
        r3 = 0;
        goto L33
    L47:
        r3 = -1;
    L10:
        r7 = "";
        goto L11
    }

    public static Set<String> getQueryParameterNames(Uri r5) {
        if (r5 != null) goto L5;
        return null;
    L5:
        String r6 = r5.getEncodedQuery();
        if (r6 == null) goto L8;
        LinkedHashSet r3 = new LinkedHashSet();
        int r4 = 0;
    L10:
        int r7 = r6.indexOf(38, r4);
        if (r7 != (-1)) goto L13;
        r7 = r6.length();
    L13:
        int r8 = r6.indexOf(61, r4);
        if (r8 > r7) goto L16;
        if (r8 == (-1)) goto L16;
    L17:
        r3.add(Uri.decode(r6.substring(r4, r8)));
        r4 = r7 + 1;
        if (r4 < r6.length()) goto L10;
        return Collections.unmodifiableSet(r3);
    L16:
        r8 = r7;
        goto L17
    L8:
        return Collections.EMPTY_SET;
    }

    public static String getQueryParameters(Uri r7) {
        if (r7 != null) goto L5;
        return null;
    L5:
        String r3 = r7.getEncodedQuery();
        if (r3 != null) goto L8;
        return null;
    L8:
        LinkedHashSet r4 = new LinkedHashSet();
        int r5 = 0;
    L9:
        int r6 = r3.indexOf(38, r5);
        if (r6 != (-1)) goto L12;
        r6 = r3.length();
    L12:
        int r8 = r3.indexOf(61, r5);
        if (r8 > r6) goto L15;
        if (r8 == (-1)) goto L15;
    L16:
        r4.add(Uri.decode(r3.substring(r5, r8)));
        r5 = r6 + 1;
        if (r5 < r3.length()) goto L9;
        JSONObject r9 = new JSONObject();     // Catch: Throwable -> L22
        Iterator r10 = r4.iterator();     // Catch: Throwable -> L22
    L20:
        if (r10.hasNext() == false) goto L24;
        String r11 = (String) r10.next();     // Catch: Throwable -> L22
        r9.put(r11, r7.getQueryParameter(r11));     // Catch: Throwable -> L22
        goto L20
    L24:
        return r9.toString();
    L22:
        th = move-exception;
        q0.b("MBHybridUtil", th.getMessage());
        return null;
    L15:
        r8 = r6;
        goto L16
    }
}
