package com.bytedance.sdk.openadsdk.gow.nf;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.as;
import com.bytedance.sdk.openadsdk.core.model.xg;
import com.bytedance.sdk.openadsdk.utils.wr;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public class jdl {
    private static final Map<Integer, nf> qam = null;

    public static class qam {
        public int nf;
        public int qam;

        public qam(int r3) {
            this.nf = -1;
            this.qam = r3;
        }
    }

    static {
        qam = new ConcurrentHashMap();
    }

    private static boolean lej(as r3) {
        if (r3 != null) goto L5;
        return false;
    L5:
        String r4 = wr.qam(r3);
        if ("open_ad".equals(r4) == true) goto L12;
        if ("fullscreen_interstitial_ad".equals(r4) == true) goto L12;
        if ("rewarded_video".equals(r4) == true) goto L12;
    L21:
        return false;
    L12:
        if (xg.nf(r3) == true) goto L21;
        if (r3.ln() == 5) goto L21;
        if (as.jdl(r3) == false) goto L21;
        if (r3.qw() == null) goto L21;
        return true;
    }

    public static void nf(Integer r3) {
        qam.remove(r3);
    }

    public static void qam(View r3, as r4, qam r5) {
        if (r3 == null) goto L13;
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.ze() == true) goto L15;
        boolean r6 = lej(r4);
        if (xg.nf(r4) == false) goto L11;
        if (r5 == null) goto L11;
        r5.qam = -1;
    L11:
        qam(qam(r3, r4, r6, r5));
        return;
    L15:
        return;
    }

    public static Integer nf(as r3) {
        return Integer.valueOf((r3.frd() + r3.sox()).hashCode());
    }

    private static nf qam(View r3, as r4, boolean r5, qam r6) {
        if (r3 == null) goto L15;
        if (r4 != null) goto L5;
        return null;
    L5:
        if (r4.sox() == null) goto L18;
        Integer r7 = nf(r4);
        Map<Integer, nf> r8 = qam;
        if (r8.containsKey(r7) == false) goto L13;
        nf r9 = r8.get(r7);
        if (r9 == null) goto L12;
        r9.qam(r3);
    L12:
        return r9;
    L13:
        nf r10 = nf.qam(r5, r7, r3, r4, r6);
        r8.put(r7, r10);
        return r10;
    L18:
        return null;
    L15:
        return null;
    }

    private static void qam(nf r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        r3.qam();
    }

    public static void qam(as r3, int r4) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.sox() == null) goto L9;
        Integer r5 = nf(r3);
        qam(qam.get(r5), r4);
        return;
    }

    public static void qam(nf r3, int r4) {
        if (r3 != null) goto L4;
        return;
    L4:
        r3.qam(r4);
    }

    public static void qam(as r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.sox() == null) goto L15;
        Integer r4 = nf(r3);
        Map<Integer, nf> r5 = qam;
        nf r6 = r5.get(r4);
        if (r6 == null) goto L9;
        r6.nih();
    L9:
        nf(r4);
        if (r5.size() > 0) goto L14;
        no.qam();
        return;
    L14:
        return;
    }

    public static nf qam(Integer r3) {
        return qam.get(r3);
    }
}
