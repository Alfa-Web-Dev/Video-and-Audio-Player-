package androidx.media3.common.util;

import androidx.annotation.Nullable;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class XmlPullParserUtil {
    private XmlPullParserUtil() {
    }

    @Nullable
    public static String getAttributeValue(XmlPullParser r3, String r4) {
        int r5 = r3.getAttributeCount();
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L9;
        if (r3.getAttributeName(r6).equals(r4) == true) goto L7;
        r6 = r6 + 1;
        goto L3
    L7:
        return r3.getAttributeValue(r6);
    L9:
        return null;
    }

    @Nullable
    public static String getAttributeValueIgnorePrefix(XmlPullParser r3, String r4) {
        int r5 = r3.getAttributeCount();
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L9;
        if (stripPrefix(r3.getAttributeName(r6)).equals(r4) == true) goto L7;
        r6 = r6 + 1;
        goto L3
    L7:
        return r3.getAttributeValue(r6);
    L9:
        return null;
    }

    public static boolean isEndTag(XmlPullParser r3, String r4) throws XmlPullParserException {
        if (isEndTag(r3) == true) goto L5;
        return false;
    L5:
        if (r3.getName().equals(r4) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public static boolean isStartTag(XmlPullParser r3, String r4) throws XmlPullParserException {
        if (isStartTag(r3) == true) goto L5;
        return false;
    L5:
        if (r3.getName().equals(r4) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public static boolean isStartTagIgnorePrefix(XmlPullParser r3, String r4) throws XmlPullParserException {
        if (isStartTag(r3) == true) goto L5;
        return false;
    L5:
        if (stripPrefix(r3.getName()).equals(r4) == false) goto L10;
        return true;
    L10:
        return false;
    }

    private static String stripPrefix(String r3) {
        int r4 = r3.indexOf(58);
        if (r4 != (-1)) goto L6;
        return r3;
    L6:
        return r3.substring(r4 + 1);
    }

    public static boolean isEndTag(XmlPullParser r3) throws XmlPullParserException {
        if (r3.getEventType() != 3) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean isStartTag(XmlPullParser r3) throws XmlPullParserException {
        if (r3.getEventType() != 2) goto L6;
        return true;
    L6:
        return false;
    }
}
