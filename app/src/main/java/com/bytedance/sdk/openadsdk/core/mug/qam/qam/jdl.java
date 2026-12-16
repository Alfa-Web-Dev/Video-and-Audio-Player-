package com.bytedance.sdk.openadsdk.core.mug.qam.qam;

import android.content.Context;
import android.text.TextUtils;
import android.util.Xml;
import androidx.media3.muxer.WebmConstants;
import com.bytedance.sdk.openadsdk.core.mug.nih;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes3.dex */
public class jdl extends com.bytedance.sdk.openadsdk.core.mug.qam.nf {
    public static final String qgq = null;

    static class qam {
        final List<com.bytedance.sdk.openadsdk.core.mug.nf.lej> jdl;
        com.bytedance.sdk.openadsdk.core.mug.lej.qam.nf lej;
        com.bytedance.sdk.openadsdk.core.mug.lej.qam.EnumC0100qam nf;
        float no;
        String qam;
        String sh;
        final List<com.bytedance.sdk.openadsdk.core.mug.nf.lej> wc;

        public qam() {
            this.jdl = new ArrayList();
            this.wc = new ArrayList();
            this.no = Float.MIN_VALUE;
        }

        public void nf(String r3) {
            this.wc.add(new com.bytedance.sdk.openadsdk.core.mug.nf.lej.qam(r3).qam());
        }

        public void qam(String r3, com.bytedance.sdk.openadsdk.core.mug.lej.qam.EnumC0100qam r4, com.bytedance.sdk.openadsdk.core.mug.lej.qam.nf r5) {
            this.qam = r3;
            this.nf = r4;
            this.lej = r5;
        }

        public void qam(String r3) {
            this.jdl.add(new com.bytedance.sdk.openadsdk.core.mug.nf.lej.qam(r3).qam());
        }

        public qam(String r3, com.bytedance.sdk.openadsdk.core.mug.lej.qam.EnumC0100qam r4, com.bytedance.sdk.openadsdk.core.mug.lej.qam.nf r5) {
            this.jdl = new ArrayList();
            this.wc = new ArrayList();
            this.no = Float.MIN_VALUE;
            qam(r3, r4, r5);
        }
    }

    static {
    }

    public jdl(Context r3, int r4, int r5) {
        this(r3, r4, r5, true);
    }

    private void lej(String r8) {
        if (TextUtils.isEmpty(r8) == false) goto L5;
        return;
    L5:
        List r3 = Collections.singletonList(new com.bytedance.sdk.openadsdk.core.mug.nf.lej.qam(r8).qam());
        if (this.qam <= 0) goto L9;
        com.bytedance.sdk.openadsdk.core.mug.qam.qam r9 = com.bytedance.sdk.openadsdk.core.mug.qam.qam.sh;
    L10:
        com.bytedance.sdk.openadsdk.core.mug.nf.lej.qam(com.bytedance.sdk.openadsdk.core.mug.nf.lej.qam(null, r3, r9, -1, null, null), null);
        return;
    L9:
        r9 = com.bytedance.sdk.openadsdk.core.mug.qam.qam.no;
        goto L10
    }

    public static int nf(String r5) {
        if (TextUtils.isEmpty(r5) == false) goto L10;
        return Integer.MIN_VALUE;
    L10:
        return Integer.parseInt(r5);
    L7:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CyGF/J5xpJZ0k/CAbUkVw==", "be8+gTuxZfeVRtttjQOzLUk=", "T+EEmxc=", WebmConstants.MkvEbmlElement.BLOCK_ADD_ID);
        return Integer.MIN_VALUE;
    }

    @Override // com.bytedance.sdk.openadsdk.core.mug.qam.nf
    public com.bytedance.sdk.openadsdk.core.mug.qam qam(String r9, File r10, List<com.bytedance.sdk.openadsdk.core.mug.nf.lej> r11) {
        this.jdl = 0;
        InputStream r5 = null;
        if (this.nf != null) goto L7;
        this.jdl = -1;
        return null;
    L7:
        if (TextUtils.isEmpty(r9) == false) goto L54;
        if (r10 != null) goto L54;
        this.jdl = -2;
        return null;
    L54:
    L18:
        e = e;
        InputStream r12 = null;
    L32:
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CyGF/J5xpJZ0k/CAbUkVw==", "be8+gTuxZfeVRtttjQOzLUk=", "S+8/hgauX8aTXu9QgA==", 85);     // Catch: Throwable -> L28
        this.jdl = -3;     // Catch: Throwable -> L28
        qam(null);     // Catch: Throwable -> L28
        if (r12 != null) goto L49;
    L38:
        return null;
    L49:
        r12.close();     // Catch: IOException -> L36
    L36:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CyGF/J5xpJZ0k/CAbUkVw==", "be8+gTuxZfeVRtttjQOzLUk=", "S+8/hgauX8aTXu9QgA==", 92);
    L28:
        th = th;
        r5 = r12;
    L39:
        if (r5 != null) goto L52;
    L44:
        throw th;
    L52:
        r5.close();     // Catch: IOException -> L42
    L42:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CyGF/J5xpJZ0k/CAbUkVw==", "be8+gTuxZfeVRtttjQOzLUk=", "S+8/hgauX8aTXu9QgA==", 92);
    L16:
        th = th;
        goto L39
    L14:
        if (TextUtils.isEmpty(r9) == true) goto L21;
        r12 = new ByteArrayInputStream(r9.getBytes("UTF-8"));     // Catch: Throwable -> L16 Exception -> L18
    L45:
        XmlPullParser r13 = Xml.newPullParser();     // Catch: Throwable -> L28 Exception -> L30
        r13.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", false);     // Catch: Throwable -> L28 Exception -> L30
        r13.setInput(r12, "UTF-8");     // Catch: Throwable -> L28 Exception -> L30
        r13.nextTag();     // Catch: Throwable -> L28 Exception -> L30
        com.bytedance.sdk.openadsdk.core.mug.qam r14 = qam(r13, r11);     // Catch: Throwable -> L28 Exception -> L30
        qam(r14);     // Catch: Throwable -> L28 Exception -> L30
        r12.close();     // Catch: IOException -> L25
        return r14;
    L25:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CyGF/J5xpJZ0k/CAbUkVw==", "be8+gTuxZfeVRtttjQOzLUk=", "S+8/hgauX8aTXu9QgA==", 92);
        return r14;
    L30:
        e = e;
        goto L32
    L21:
        r12 = new FileInputStream(r10);     // Catch: Throwable -> L16 Exception -> L18
        goto L45
    }

    public jdl(Context r3, int r4, int r5, boolean r6) {
        super(r3, r4, r5, r6);
    }

    public static String nf(XmlPullParser r3, String r4) throws IOException, XmlPullParserException {
        String r5 = qgq;
        r3.require(2, r5, r4);
        if (r3.next() != 4) goto L5;
        String r6 = r3.getText().trim();
        r3.nextTag();
    L6:
        r3.require(3, r5, r4);
        return r6;
    L5:
        r6 = "";
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2, types: [com.bytedance.sdk.openadsdk.core.mug.qam] */
    /* JADX WARN: Type inference failed for: r18v0, types: [com.bytedance.sdk.openadsdk.core.mug.qam.nf, com.bytedance.sdk.openadsdk.core.mug.qam.qam.jdl] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r4v2 */
    private com.bytedance.sdk.openadsdk.core.mug.qam nf(XmlPullParser r19, List<com.bytedance.sdk.openadsdk.core.mug.nf.lej> r20) throws XmlPullParserException, IOException {
        ?? r4 = 0;
        if (this.qam < 5) goto L6;
        qam(r19);
        return null;
    L6:
        com.bytedance.sdk.openadsdk.core.mug.sh r3 = new com.bytedance.sdk.openadsdk.core.mug.sh();
        String r6 = null;
        com.bytedance.sdk.openadsdk.core.mug.lej r7 = null;
        Set<nih> r8 = null;
    L8:
        if (r19.getEventType() == 3) goto L10;
    L21:
        r19.next();
        if (r19.getEventType() != 2) goto L76;
        String r9 = r19.getName();
        r9.getClass();
        ?? r16 = r4;
        byte r17 = -1;
        switch(r9.hashCode()) {
            case -587420703: goto L51;
            case 67232232: goto L47;
            case 184043572: goto L43;
            case 611554000: goto L39;
            case 1150879268: goto L35;
            case 2107600959: goto L31;
            case 2114088489: goto L27;
            default: goto L54;
        };
    L54:
        switch(r17) {
            case 0: goto L71;
            case 1: goto L70;
            case 2: goto L62;
            case 3: goto L60;
            case 4: goto L58;
            case 5: goto L57;
            case 6: goto L56;
            default: goto L59;
        };
    L56:
        r3.qam(qam(r19, r9));
        goto L59
    L57:
        r3.no(qam(r19, "ClickTracking"));
        goto L59
    L58:
        r7 = com.bytedance.sdk.openadsdk.core.mug.qam.qam.qam.qam(this.nf, r19);
        goto L59
    L60:
        lej.qam(r19, r3);
        goto L59
    L70:
        r20.add(new com.bytedance.sdk.openadsdk.core.mug.nf.lej.qam(nf(r19, "Error")).qam());
        goto L59
    L71:
        String r5 = qam(nf(r19, "VASTAdTagURI"), r20);
        if (TextUtils.isEmpty(r5) == true) goto L73;
        r6 = r5;
        goto L59
    L73:
        qam(r19, "Wrapper", 3);
        this.jdl = -2;
        return r16;
    L62:
        if (r19.getEventType() == 3) goto L64;
    L65:
        r19.next();
        if (r19.getEventType() != 2) goto L62;
        if ("AdVerifications".equals(r19.getName()) == false) goto L62;
        r8 = sh.qam(r19);
        goto L62
    L64:
        if ("Extensions".equals(r19.getName()) == false) goto L65;
    L59:
        r4 = r16;
        goto L8
    L27:
        if (r9.equals("Impression") == false) goto L54;
        r17 = 6;
        goto L54
    L31:
        if (r9.equals("ClickTracking") == false) goto L54;
        r17 = 5;
        goto L54
    L35:
        if (r9.equals("CompanionAds") == false) goto L54;
        r17 = 4;
        goto L54
    L39:
        if (r9.equals("TrackingEvents") == false) goto L54;
        r17 = 3;
        goto L54
    L43:
        if (r9.equals("Extensions") == false) goto L54;
        r17 = 2;
        goto L54
    L47:
        if (r9.equals("Error") == false) goto L54;
        r17 = 1;
        goto L54
    L51:
        if (r9.equals("VASTAdTagURI") == false) goto L54;
        r17 = 0;
        goto L54
    L76:
        r16 = r4;
        goto L59
    L10:
        if ("Wrapper".equals(r19.getName()) == false) goto L21;
        com.bytedance.sdk.openadsdk.core.mug.qam r10 = qam(r6, r4, r20);
        if (r10 != null) goto L15;
    L20:
        return r10;
    L15:
        if (r10.lej() != null) goto L17;
        r10.qam(r7);
    L17:
        r10.qam().qam(r3);
        if (r8 == null) goto L20;
        r10.qam(r8);
        goto L20
    }

    private void qam(com.bytedance.sdk.openadsdk.core.mug.qam r3) {
        if (this.wc != null) goto L5;
        this.wc = new com.bytedance.sdk.openadsdk.core.mug.qam.nf.qam();
    L5:
        com.bytedance.sdk.openadsdk.core.mug.qam.nf.qam r4 = this.wc;
        r4.qam = this.jdl;
        r4.nf = this.qam;
        if (r3 != null) goto L8;
        return;
    L8:
        if (r3.qam().nf.size() > 0) goto L10;
        boolean r5 = true;
    L11:
        r4.lej = r5;
        return;
    L10:
        r5 = false;
        goto L11
    }

    private com.bytedance.sdk.openadsdk.core.mug.qam qam(XmlPullParser r14, List<com.bytedance.sdk.openadsdk.core.mug.nf.lej> r15) throws IOException, XmlPullParserException {
        r14.require(2, qgq, "VAST");
        boolean r3 = false;
        String r4 = null;
    L4:
        if (r14.next() == 1) goto L43;
        if (r14.getEventType() != 2) goto L4;
        String r5 = r14.getName();
        if ("Error".equals(r5) == true) goto L9;
        if ("Ad".equals(r5) == false) goto L41;
        if (qam(r14.getAttributeValue(qgq, "sequence")) == true) goto L15;
        qam(r14);
        r3 = true;
    L15:
        if (r14.next() != 3) goto L21;
        if ("Ad".equals(r14.getName()) == false) goto L21;
        XmlPullParser r8 = r14;
        List<com.bytedance.sdk.openadsdk.core.mug.nf.lej> r9 = r15;
        r3 = true;
    L42:
        r14 = r8;
        r15 = r9;
    L21:
        if (r14.getEventType() != 2) goto L15;
        String r6 = r14.getName();
        if ("InLine".equals(r6) == false) goto L34;
        XmlPullParser r10 = r14;
        List<com.bytedance.sdk.openadsdk.core.mug.nf.lej> r11 = r15;
        com.bytedance.sdk.openadsdk.core.mug.qam r16 = nf.qam(this.nf, r10, r11, this.lej, this.sh);
        if (r16 != null) goto L27;
    L33:
        r14 = r10;
        r15 = r11;
        goto L15
    L27:
        if (this.no == true) goto L29;
    L32:
        return r16;
    L29:
        if (TextUtils.isEmpty(r16.no()) == false) goto L32;
        this.jdl = -6;
        return null;
    L34:
        r10 = r14;
        r11 = r15;
        if ("Wrapper".equals(r6) == false) goto L39;
        com.bytedance.sdk.openadsdk.core.mug.qam r17 = nf(r10, r11);
        if (r17 == null) goto L33;
        return r17;
    L39:
        qam(r10);
        goto L33
    L41:
        r8 = r14;
        r9 = r15;
        qam(r8);
        goto L42
    L9:
        r4 = nf(r14, r5);
        goto L4
    L43:
        if (r3 == true) goto L46;
        this.jdl = -4;
        lej(r4);
    L46:
        if (this.jdl != 0) goto L48;
        this.jdl = -5;
    L48:
        return null;
    }

    public static List<com.bytedance.sdk.openadsdk.core.mug.nf.lej> qam(XmlPullParser r3, String r4) throws IOException, XmlPullParserException {
        return qam(r3, r4, false);
    }

    public static List<com.bytedance.sdk.openadsdk.core.mug.nf.lej> qam(XmlPullParser r3, String r4, boolean r5) throws IOException, XmlPullParserException {
        return qam(nf(r3, r4), r5);
    }

    public static void qam(XmlPullParser r4) throws XmlPullParserException, IOException {
        if (r4.getEventType() != 2) goto L15;
        int r3 = 1;
    L5:
        if (r3 == 0) goto L13;
        int r5 = r4.next();
        if (r5 != 2) goto L9;
        r3 = r3 + 1;
        goto L5
    L9:
        if (r5 != 3) goto L5;
        r3 = r3 - 1;
        goto L5
    L13:
        return;
    L15:
        throw new IllegalStateException();
    }

    public static void qam(XmlPullParser r3, String r4, int r5) throws XmlPullParserException, IOException {
    L3:
        if (r3.getEventType() == 1) goto L9;
        if (r4.equals(r3.getName()) == false) goto L8;
        if (r3.getEventType() != r5) goto L8;
        return;
    L8:
        r3.next();
        goto L3
    }

    private static List<com.bytedance.sdk.openadsdk.core.mug.nf.lej> qam(String r3, boolean r4) {
        if (TextUtils.isEmpty(r3) == false) goto L7;
        return new ArrayList();
    L7:
        return Collections.singletonList(new com.bytedance.sdk.openadsdk.core.mug.nf.lej.qam(r3).qam(r4).qam());
    }
}
