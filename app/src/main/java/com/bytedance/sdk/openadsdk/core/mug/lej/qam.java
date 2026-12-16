package com.bytedance.sdk.openadsdk.core.mug.lej;

import android.content.Context;
import android.graphics.Point;
import android.view.Display;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.xp;
import com.bytedance.sdk.openadsdk.utils.yfq;
import com.rareprob.adsengine.ListAdTypeShortCode;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public class qam {
    public static Set<String> nf;
    public static final Set<String> qam = null;

    public static final enum nf extends Enum<nf> {
        public static final nf lej = null;
        public static final nf nf = null;
        public static final nf qam = null;
        private static final /* synthetic */ nf[] sh = null;

        static {
            nf r3 = new nf("HTML_RESOURCE", 0);
            qam = r3;
            nf r4 = new nf("STATIC_RESOURCE", 1);
            nf = r4;
            nf r5 = new nf("IFRAME_RESOURCE", 2);
            lej = r5;
            sh = new nf[]{r3, r4, r5};
        }

        private nf(String r3, int r4) {
            super(r3, r4);
        }

        public static nf valueOf(String r3) {
            return (nf) Enum.valueOf(nf.class, r3);
        }

        public static nf[] values() {
            return (nf[]) sh.clone();
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.mug.lej.qam$qam, reason: collision with other inner class name */
    public static final enum EnumC0100qam extends Enum<EnumC0100qam> {
        public static final EnumC0100qam lej = null;
        public static final EnumC0100qam nf = null;
        public static final EnumC0100qam qam = null;
        private static final /* synthetic */ EnumC0100qam[] sh = null;

        static {
            EnumC0100qam r3 = new EnumC0100qam(ListAdTypeShortCode.NONE, 0);
            qam = r3;
            EnumC0100qam r4 = new EnumC0100qam("IMAGE", 1);
            nf = r4;
            EnumC0100qam r5 = new EnumC0100qam("JAVASCRIPT", 2);
            lej = r5;
            sh = new EnumC0100qam[]{r3, r4, r5};
        }

        private EnumC0100qam(String r3, int r4) {
            super(r3, r4);
        }

        public static EnumC0100qam valueOf(String r3) {
            return (EnumC0100qam) Enum.valueOf(EnumC0100qam.class, r3);
        }

        public static EnumC0100qam[] values() {
            return (EnumC0100qam[]) sh.clone();
        }
    }

    static {
        qam = new AnonymousClass1();
        nf = new AnonymousClass2();
    }

    @NonNull
    public static Point qam(Context r6, int r7, int r8, nf r9) {
        if (r6 != null) goto L4;
        r6 = xp.qam();
    L4:
        Point r3 = new Point(r7, r8);
        Display r4 = ((WindowManager) r6.getSystemService("window")).getDefaultDisplay();
        int r5 = r4.getWidth();
        int r10 = r4.getHeight();
        int r11 = yfq.nf(r6, r7);
        int r12 = yfq.nf(r6, r8);
        if (r11 > r5) goto L8;
        if (r12 > r10) goto L8;
    L22:
        return r3;
    L8:
        Point r13 = new Point();
        if (nf.qam != r9) goto L11;
        r13.x = Math.min(r5, r11);
        r13.y = Math.min(r10, r12);
    L15:
        int r14 = r13.x;
        if (r14 < 0) goto L22;
        if (r13.y < 0) goto L22;
        r13.x = yfq.lej(r6, r14);
        r13.y = yfq.lej(r6, r13.y);
        return r13;
    L11:
        float r15 = r11;
        float r16 = r15 / r5;
        float r17 = r12;
        float r18 = r17 / r10;
        if (r16 < r18) goto L14;
        r13.x = r5;
        r13.y = (int) (r17 / r16);
        goto L15
    L14:
        r13.x = (int) (r15 / r18);
        r13.y = r10;
        goto L15
    }
}
