package com.bytedance.sdk.openadsdk.core.mug.nf;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.szh;
import com.bytedance.sdk.openadsdk.core.model.as;
import com.bytedance.sdk.openadsdk.core.xp;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class lej {
    private static final AtomicBoolean nf = null;
    private static final Map<String, nf> qam = null;
    private EnumC0101lej jdl;
    private final String lej;
    private final boolean sh;
    private boolean wc;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.mug.nf.lej$lej, reason: collision with other inner class name */
    static final enum EnumC0101lej extends Enum<EnumC0101lej> {
        private static final /* synthetic */ EnumC0101lej[] lej = null;
        public static final EnumC0101lej nf = null;
        public static final EnumC0101lej qam = null;

        static {
            EnumC0101lej r3 = new EnumC0101lej("TRACKING_URL", 0);
            qam = r3;
            EnumC0101lej r4 = new EnumC0101lej("QUARTILE_EVENT", 1);
            nf = r4;
            lej = new EnumC0101lej[]{r3, r4};
        }

        private EnumC0101lej(String r3, int r4) {
            super(r3, r4);
        }

        public static EnumC0101lej valueOf(String r3) {
            return (EnumC0101lej) Enum.valueOf(EnumC0101lej.class, r3);
        }

        public static EnumC0101lej[] values() {
            return (EnumC0101lej[]) lej.clone();
        }
    }

    public static class nf {
        float lej;
        String nf;
        final as qam;

        public nf(String r3, as r4) {
            this(r3, r4, -1.0f);
        }

        public String toString() {
            return super.toString();
        }

        public nf(String r3, as r4, float r5) {
            this.nf = r3;
            this.qam = r4;
            this.lej = r5;
        }
    }

    public static class qam {
        private boolean lej;
        private EnumC0101lej nf;
        private final String qam;

        public qam(String r3) {
            this.nf = EnumC0101lej.qam;
            this.lej = false;
            this.qam = r3;
        }

        public qam qam(boolean r3) {
            this.lej = r3;
            return this;
        }

        public lej qam() {
            return new lej(this.qam, this.nf, Boolean.valueOf(this.lej));
        }
    }

    static {
        qam = new ConcurrentHashMap();
        nf = new AtomicBoolean(false);
        szh.qam(new AnonymousClass1(), xp.qam());
    }

    protected lej(String r3, EnumC0101lej r4, Boolean r5) {
        this.lej = r3;
        this.jdl = r4;
        this.sh = r5.booleanValue();
    }

    static /* synthetic */ Map jdl() {
        return qam;
    }

    public static List<com.bytedance.sdk.openadsdk.core.mug.nf.qam> lej(JSONArray r7) {
        ArrayList r3 = new ArrayList();
        if (r7 == null) goto L11;
        int r4 = 0;
    L6:
        if (r4 >= r7.length()) goto L11;
        JSONObject r5 = r7.optJSONObject(r4);
        if (r5 == null) goto L10;
        r3.add(new com.bytedance.sdk.openadsdk.core.mug.nf.qam.C0102qam(r5.optString(HandleInvocationsFromAdViewer.KEY_PRIVACY_UPDATE_CONTENT), r5.optLong("trackingMilliseconds", 0)).qam());
    L10:
        r4 = r4 + 1;
    L11:
        return r3;
    }

    public static void nf(as r8, @NonNull List<lej> r9, @Nullable com.bytedance.sdk.openadsdk.core.mug.qam.qam r10, @Nullable long r11, @Nullable String r13, String r14) {
        qam(r8, r9, r10, r11, r13, null, r14);
    }

    private static void no() {
        if (nf.compareAndSet(false, true) == false) goto L17;
        Map<String, nf> r3 = qam;
        HashSet r4 = new HashSet(r3.entrySet());
        r3.clear();
        Iterator r5 = r4.iterator();
    L6:
        if (r5.hasNext() == false) goto L10;
        Map.Entry r6 = (Map.Entry) r5.next();
        if (r6 == null) goto L6;
        qam((String) r6.getKey(), (nf) r6.getValue(), true);
        goto L6
    L10:
        nf.set(false);
        return;
    }

    static /* synthetic */ void qam(boolean r3, String r4, String r5, nf r6, String r7, boolean r8) {
        nf(r3, r4, r5, r6, r7, r8);
    }

    static /* synthetic */ void wc() {
        no();
    }

    public void p_() {
        this.wc = true;
    }

    public boolean sh() {
        return this.wc;
    }

    private static void nf(final boolean r10, final String r11, final String r12, final nf r13, final String r14, final boolean r15) {
        if (r13 == null) goto L13;
        as r3 = r13.qam;
        if (r3 == null) goto L14;
        final boolean r5 = r3.dp();
        if (r5 == false) goto L10;
        String r4 = "dsp_track_link_result";
    L9:
        final String r6 = r4;
        com.bytedance.sdk.openadsdk.sh.lej.qam(new AnonymousClass3(r6, r13, r10, r14, r5, r11, r12, r6, r15));
        return;
    L10:
        r4 = "track_link_result";
        goto L9
    L14:
        return;
    }

    public static List<String> qam(as r3, @NonNull List<lej> r4, @Nullable com.bytedance.sdk.openadsdk.core.mug.qam.qam r5, @Nullable long r6, @Nullable String r8, String r9) {
        if (r4 == null) goto L4;
        ArrayList r7 = new ArrayList(r4.size());
        Iterator<lej> r10 = r4.iterator();
    L7:
        if (r10.hasNext() == false) goto L16;
        lej r11 = r10.next();
        if (r11 == null) goto L7;
        if (r11.sh() == false) goto L14;
        if (r11.lej() == false) goto L7;
    L14:
        r7.add(r11.nf());
        r11.p_();
        goto L7
    L16:
        if (r7.isEmpty() == false) goto L19;
        return r7;
    L19:
        return new com.bytedance.sdk.openadsdk.core.mug.lej.lej(r7, r3).qam(r5).qam(r6).nf(r8).qam(r9).qam();
    L4:
        return new ArrayList();
    }

    public static List<com.bytedance.sdk.openadsdk.core.mug.nf.nf> nf(JSONArray r7) {
        ArrayList r3 = new ArrayList();
        if (r7 == null) goto L11;
        int r4 = 0;
    L6:
        if (r4 >= r7.length()) goto L11;
        JSONObject r5 = r7.optJSONObject(r4);
        if (r5 == null) goto L10;
        r3.add(new com.bytedance.sdk.openadsdk.core.mug.nf.nf.qam(r5.optString(HandleInvocationsFromAdViewer.KEY_PRIVACY_UPDATE_CONTENT), (float) r5.optDouble("trackingFraction", 0.0d)).qam());
    L10:
        r4 = r4 + 1;
    L11:
        return r3;
    }

    public boolean lej() {
        return this.sh;
    }

    public String nf() {
        return this.lej;
    }

    public static boolean qam(as r7, @NonNull List<lej> r8, @Nullable com.bytedance.sdk.openadsdk.core.mug.qam.qam r9, @Nullable long r10, @Nullable String r12, nf r13, @Nullable String r14) {
        List<String> r11 = qam(r7, r8, r9, r10, r12, r14);
        qam(r11, r13);
        if (r11.isEmpty() == true) goto L6;
        return true;
    L6:
        return false;
    }

    public static void qam(List<String> r4, nf r5) {
        int r3 = 0;
    L4:
        if (r3 >= r4.size()) goto L9;
        String r6 = r4.get(r3);
        if (TextUtils.isEmpty(r6) == true) goto L8;
        qam(r6, r5, false);
    L8:
        r3 = r3 + 1;
        goto L4
    }

    private static void qam(final String r3, final nf r4, final boolean r5) {
        com.bytedance.sdk.component.qgq.nf.nf r6 = com.bytedance.sdk.openadsdk.vpf.nf.nf().lej().lej();
        if (r6 != null) goto L5;
        return;
    L5:
        r6.qam(true);
        r6.lej(r3);
        r6.nf(new AnonymousClass2(r4, r5, r3));
    }

    public static List<lej> qam(JSONArray r3) {
        return qam(r3, false);
    }

    public static List<lej> qam(JSONArray r4, boolean r5) {
        ArrayList r3 = new ArrayList();
        if (r4 == null) goto L11;
        int r6 = 0;
    L6:
        if (r6 >= r4.length()) goto L11;
        String r7 = r4.optString(r6);
        if (TextUtils.isEmpty(r7) == true) goto L10;
        r3.add(new qam(r7).qam(r5).qam());
    L10:
        r6 = r6 + 1;
    L11:
        return r3;
    }
}
