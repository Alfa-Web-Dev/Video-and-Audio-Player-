package com.facebook.ads.redexgen.X;

import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class N7 {
    public static String A00(XmlPullParser r3, String r4) {
        int r5 = r3.getAttributeCount();
        int i3 = 0;
    L3:
        if (i3 >= r5) goto L9;
        if (r3.getAttributeName(i3).equals(r4) == true) goto L7;
        i3 = i3 + 1;
        goto L3
    L7:
        return r3.getAttributeValue(i3);
    L9:
        return null;
    }

    public static boolean A01(XmlPullParser r3) throws XmlPullParserException {
        if (r3.getEventType() != 3) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean A02(XmlPullParser r3) throws XmlPullParserException {
        if (r3.getEventType() != 2) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean A03(XmlPullParser r3, String r4) throws XmlPullParserException {
        if (A01(r3) == true) goto L5;
    L8:
        return false;
    L5:
        if (r3.getName().equals(r4) == false) goto L8;
        return true;
    }

    public static boolean A04(XmlPullParser r3, String r4) throws XmlPullParserException {
        if (A02(r3) == true) goto L5;
    L8:
        return false;
    L5:
        if (r3.getName().equals(r4) == false) goto L8;
        return true;
    }
}
