package com.bytedance.sdk.openadsdk.core.mug.qam.qam;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.openadsdk.core.mug.nih;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes3.dex */
public class sh {
    public static Set<nih> qam(XmlPullParser r14) throws XmlPullParserException, IOException {
        if (r14 == null) goto L4;
        HashSet r3 = new HashSet();
    L7:
        if (r14.next() == 3) goto L50;
        if (r14.getEventType() != 2) goto L7;
        if ("Verification".equals(r14.getName()) == true) goto L12;
        jdl.qam(r14);
        goto L7
    L12:
        String r4 = r14.getAttributeValue(jdl.qgq, "vendor");
        String r5 = null;
        String r6 = null;
        String r7 = null;
    L14:
        if (r14.getEventType() == 3) goto L16;
    L23:
        r14.next();
        if (r14.getEventType() != 2) goto L14;
        String r8 = r14.getName();
        r8.getClass();
        byte r13 = -1;
        switch(r8.hashCode()) {
            case 1335132887: goto L37;
            case 1561251035: goto L33;
            case 1749252741: goto L29;
            default: goto L40;
        };
    L40:
        switch(r13) {
            case 0: goto L47;
            case 1: goto L44;
            case 2: goto L42;
            default: goto L14;
        };
    L42:
        r6 = jdl.nf(r14, "VerificationParameters");
        goto L14
    L44:
        if (CampaignEx.KEY_OMID.equals(r14.getAttributeValue(jdl.qgq, "apiFramework")) == false) goto L14;
        r5 = jdl.nf(r14, "JavaScriptResource");
        goto L14
    L47:
        if ("verificationNotExecuted".equals(r14.getAttributeValue(jdl.qgq, NotificationCompat.CATEGORY_EVENT)) == false) goto L14;
        r7 = jdl.nf(r14, "Tracking");
        goto L14
    L29:
        if (r8.equals("VerificationParameters") == false) goto L40;
        r13 = 2;
        goto L40
    L33:
        if (r8.equals("JavaScriptResource") == false) goto L40;
        r13 = 1;
        goto L40
    L37:
        if (r8.equals("Tracking") == false) goto L40;
        r13 = 0;
        goto L40
    L16:
        if ("Verification".equals(r14.getName()) == false) goto L23;
        if (TextUtils.isEmpty(r5) == true) goto L7;
        nih r9 = nih.qam(r5, r4, r6, r7);
        if (r9 == null) goto L7;
        r3.add(r9);
        goto L7
    L50:
        return r3;
    L4:
        return new HashSet();
    }
}
