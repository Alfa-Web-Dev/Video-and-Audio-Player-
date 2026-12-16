package com.bytedance.adsdk.ugeno.nih.nf;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.appevents.internal.ViewHierarchyConstants;

/* JADX INFO: loaded from: classes2.dex */
public class nf extends com.bytedance.adsdk.ugeno.nf.qam<com.bytedance.adsdk.ugeno.nih.nf.qam> {
    private com.bytedance.adsdk.ugeno.nih.nf.qam zr;

    public static class qam extends com.bytedance.adsdk.ugeno.nf.qam.C0041qam {
        protected int szh;

        public qam(com.bytedance.adsdk.ugeno.nf.qam r3) {
            super(r3);
            this.szh = -1;
        }

        private int nf(String r6) {
            r6.getClass();
            switch(r6.hashCode()) {
                case -1383228885: goto L30;
                case -1364013995: goto L26;
                case -348726240: goto L22;
                case 115029: goto L18;
                case 3317767: goto L14;
                case 108511772: goto L10;
                case 1063616078: goto L6;
                default: goto L4;
            };
        L4:
            byte r7 = -1;
        L33:
            switch(r7) {
                case 0: goto L44;
                case 1: goto L42;
                case 2: goto L40;
                case 3: goto L38;
                case 4: goto L37;
                case 5: goto L36;
                case 6: goto L35;
                default: goto L34;
            };
        L34:
            return -1;
        L35:
            return 1;
        L36:
            return 5;
        L37:
            return 3;
        L38:
            return 48;
        L40:
            return 16;
        L42:
            return 17;
        L44:
            return 80;
        L6:
            if (r6.equals("center_horizontal") == false) goto L46;
            r7 = 6;
            goto L33
        L46:
            r7 = -1;
            goto L33
        L10:
            if (r6.equals("right") == false) goto L47;
            r7 = 5;
            goto L33
        L47:
            r7 = -1;
            goto L33
        L14:
            if (r6.equals("left") == false) goto L48;
            r7 = 4;
            goto L33
        L48:
            r7 = -1;
            goto L33
        L18:
            if (r6.equals(ViewHierarchyConstants.DIMENSION_TOP_KEY) == false) goto L49;
            r7 = 3;
            goto L33
        L49:
            r7 = -1;
            goto L33
        L22:
            if (r6.equals("center_vertical") == false) goto L50;
            r7 = 2;
            goto L33
        L50:
            r7 = -1;
            goto L33
        L26:
            if (r6.equals("center") == false) goto L51;
            r7 = 1;
            goto L33
        L51:
            r7 = -1;
            goto L33
        L30:
            if (r6.equals("bottom") == false) goto L52;
            r7 = 0;
            goto L33
        L52:
            r7 = -1;
            goto L33
        }

        @Override // com.bytedance.adsdk.ugeno.nf.qam.C0041qam
        public /* synthetic */ ViewGroup.LayoutParams qam() {
            return nf();
        }

        public FrameLayout.LayoutParams nf() {
            FrameLayout.LayoutParams r3 = new FrameLayout.LayoutParams((int) this.qam, (int) this.nf);
            r3.leftMargin = (int) this.wc;
            r3.rightMargin = (int) this.no;
            r3.topMargin = (int) this.qgq;
            r3.bottomMargin = (int) this.xi;
            r3.gravity = this.szh;
            return r3;
        }

        @Override // com.bytedance.adsdk.ugeno.nf.qam.C0041qam
        public void qam(Context r3, String r4, String r5) {
            if (TextUtils.isEmpty(r4) == true) goto L10;
            super.qam(r3, r4, r5);
            if (TextUtils.equals(r4, "layoutGravity") == false) goto L9;
            this.szh = qam(r5);
            return;
        L9:
            return;
        }

        private int qam(String r5) {
            if (TextUtils.isEmpty(r5) == false) goto L5;
            return -1;
        L5:
            String[] r6 = r5.split("\\|");
            if (r6 != null) goto L8;
        L14:
            return -1;
        L8:
            if (r6.length <= 0) goto L14;
            int r3 = r6.length;
            int r4 = 0;
            int r7 = 0;
        L11:
            if (r4 >= r3) goto L13;
            r7 = r7 | nf(r6[r4]);
            r4 = r4 + 1;
            goto L11
        L13:
            return r7;
        }
    }

    public nf(Context r3) {
        super(r3);
    }

    public com.bytedance.adsdk.ugeno.nih.nf.qam lej() {
        com.bytedance.adsdk.ugeno.nih.nf.qam r3 = new com.bytedance.adsdk.ugeno.nih.nf.qam(this.nf);
        this.zr = r3;
        r3.qam(this);
        return this.zr;
    }

    @Override // com.bytedance.adsdk.ugeno.nf.qam, com.bytedance.adsdk.ugeno.nf.lej
    public void nf() {
        this.zr.setEventMap(this.zc);
        super.nf();
    }

    @Override // com.bytedance.adsdk.ugeno.nf.qam
    public com.bytedance.adsdk.ugeno.nf.qam.C0041qam nih() {
        return new qam(this);
    }

    @Override // com.bytedance.adsdk.ugeno.nf.lej
    public /* synthetic */ View qam() {
        return lej();
    }
}
