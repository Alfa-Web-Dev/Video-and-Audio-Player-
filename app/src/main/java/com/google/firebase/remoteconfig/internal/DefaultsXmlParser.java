package com.google.firebase.remoteconfig.internal;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.util.Log;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes4.dex */
public class DefaultsXmlParser {
    public static Map a(Context r7, int r8) {
        HashMap r3 = new HashMap();
        Resources r9 = r7.getResources();     // Catch: IOException -> L7 XmlPullParserException -> L9
        if (r9 != null) goto L11;
        Log.e("FirebaseRemoteConfig", "Could not find the resources of the current context while trying to set defaults from an XML.");     // Catch: IOException -> L7 XmlPullParserException -> L9
        return r3;
    L11:
        XmlResourceParser r10 = r9.getXml(r8);     // Catch: IOException -> L7 XmlPullParserException -> L9
        int r11 = r10.getEventType();     // Catch: IOException -> L7 XmlPullParserException -> L9
        String r4 = null;
        String r5 = null;
        String r6 = null;
    L13:
        if (r11 == 1) goto L44;
        if (r11 != 2) goto L18;
        r4 = r10.getName();     // Catch: IOException -> L7 XmlPullParserException -> L9
    L42:
        r11 = r10.next();     // Catch: IOException -> L7 XmlPullParserException -> L9
        goto L13
    L18:
        if (r11 != 3) goto L28;
        if (r10.getName().equals("entry") == false) goto L26;
        if (r5 == null) goto L24;
        if (r6 == null) goto L24;
        r3.put(r5, r6);     // Catch: IOException -> L7 XmlPullParserException -> L9
    L25:
        r5 = null;
        r6 = null;
    L24:
        Log.w("FirebaseRemoteConfig", "An entry in the defaults XML has an invalid key and/or value tag.");     // Catch: IOException -> L7 XmlPullParserException -> L9
    L26:
        r4 = null;
        goto L42
    L28:
        if (r11 != 4) goto L42;
        if (r4 == null) goto L42;
        int r12 = r4.hashCode();     // Catch: IOException -> L7 XmlPullParserException -> L9
        if (r12 == 106079) goto L39;
        if (r12 == 111972721) goto L36;
    L41:
        Log.w("FirebaseRemoteConfig", "Encountered an unexpected tag while parsing the defaults XML.");     // Catch: IOException -> L7 XmlPullParserException -> L9
        goto L42
    L36:
        if (r4.equals("value") == false) goto L41;
        r6 = r10.getText();     // Catch: IOException -> L7 XmlPullParserException -> L9
        goto L42
    L39:
        if (r4.equals("key") == false) goto L41;
        r5 = r10.getText();     // Catch: IOException -> L7 XmlPullParserException -> L9
        goto L42
    L44:
        return r3;
    L7:
        e = e;
    L45:
        Log.e("FirebaseRemoteConfig", "Encountered an error while parsing the defaults XML file.", e);
        return r3;
    L9:
        e = e;
        goto L45
    }
}
