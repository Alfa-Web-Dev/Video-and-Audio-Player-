package androidx.recyclerview.widget;

import android.view.View;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes2.dex */
class ViewBoundsCheck {
    static final int CVE_PVE_POS = 12;
    static final int CVE_PVS_POS = 8;
    static final int CVS_PVE_POS = 4;
    static final int CVS_PVS_POS = 0;
    static final int EQ = 2;
    static final int FLAG_CVE_EQ_PVE = 8192;
    static final int FLAG_CVE_EQ_PVS = 512;
    static final int FLAG_CVE_GT_PVE = 4096;
    static final int FLAG_CVE_GT_PVS = 256;
    static final int FLAG_CVE_LT_PVE = 16384;
    static final int FLAG_CVE_LT_PVS = 1024;
    static final int FLAG_CVS_EQ_PVE = 32;
    static final int FLAG_CVS_EQ_PVS = 2;
    static final int FLAG_CVS_GT_PVE = 16;
    static final int FLAG_CVS_GT_PVS = 1;
    static final int FLAG_CVS_LT_PVE = 64;
    static final int FLAG_CVS_LT_PVS = 4;
    static final int GT = 1;
    static final int LT = 4;
    static final int MASK = 7;
    BoundFlags mBoundFlags;
    final Callback mCallback;

    static class BoundFlags {
        int mBoundFlags;
        int mChildEnd;
        int mChildStart;
        int mRvEnd;
        int mRvStart;

        BoundFlags() {
            this.mBoundFlags = 0;
        }

        void addFlags(int r3) {
            this.mBoundFlags = r3 | this.mBoundFlags;
        }

        boolean boundsMatch() {
            int r3 = this.mBoundFlags;
            if ((r3 & 7) != 0) goto L5;
        L7:
            int r4 = this.mBoundFlags;
            if ((r4 & Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE) != 0) goto L10;
        L12:
            int r5 = this.mBoundFlags;
            if ((r5 & 1792) != 0) goto L15;
        L17:
            int r6 = this.mBoundFlags;
            if ((r6 & 28672) != 0) goto L20;
            return true;
        L20:
            if ((r6 & (compare(this.mChildEnd, this.mRvEnd) << 12)) != 0) goto L24;
            return false;
        L24:
            return true;
        L15:
            if ((r5 & (compare(this.mChildEnd, this.mRvStart) << 8)) != 0) goto L17;
            return false;
        L10:
            if ((r4 & (compare(this.mChildStart, this.mRvEnd) << 4)) != 0) goto L12;
            return false;
        L5:
            if ((r3 & compare(this.mChildStart, this.mRvStart)) != 0) goto L7;
            return false;
        }

        int compare(int r3, int r4) {
            if (r3 <= r4) goto L5;
            return 1;
        L5:
            if (r3 != r4) goto L8;
            return 2;
        L8:
            return 4;
        }

        void resetFlags() {
            this.mBoundFlags = 0;
        }

        void setBounds(int r3, int r4, int r5, int r6) {
            this.mRvStart = r3;
            this.mRvEnd = r4;
            this.mChildStart = r5;
            this.mChildEnd = r6;
        }
    }

    interface Callback {
        View getChildAt(int r3);

        int getChildEnd(View r3);

        int getChildStart(View r3);

        int getParentEnd();

        int getParentStart();
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ViewBounds {
    }

    ViewBoundsCheck(Callback r3) {
        this.mCallback = r3;
        this.mBoundFlags = new BoundFlags();
    }

    View findOneViewWithinBoundFlags(int r9, int r10, int r11, int r12) {
        int r3 = this.mCallback.getParentStart();
        int r4 = this.mCallback.getParentEnd();
        if (r10 <= r9) goto L5;
        int r5 = 1;
    L6:
        View r6 = null;
    L7:
        if (r9 == r10) goto L18;
        View r7 = this.mCallback.getChildAt(r9);
        int r8 = this.mCallback.getChildStart(r7);
        int r13 = this.mCallback.getChildEnd(r7);
        this.mBoundFlags.setBounds(r3, r4, r8, r13);
        if (r11 == 0) goto L13;
        this.mBoundFlags.resetFlags();
        this.mBoundFlags.addFlags(r11);
        if (this.mBoundFlags.boundsMatch() == false) goto L13;
        return r7;
    L13:
        if (r12 == 0) goto L17;
        this.mBoundFlags.resetFlags();
        this.mBoundFlags.addFlags(r12);
        if (this.mBoundFlags.boundsMatch() == false) goto L17;
        r6 = r7;
    L17:
        r9 = r9 + r5;
        goto L7
    L18:
        return r6;
    L5:
        r5 = -1;
        goto L6
    }

    boolean isViewWithinBoundFlags(View r6, int r7) {
        this.mBoundFlags.setBounds(this.mCallback.getParentStart(), this.mCallback.getParentEnd(), this.mCallback.getChildStart(r6), this.mCallback.getChildEnd(r6));
        if (r7 == 0) goto L6;
        this.mBoundFlags.resetFlags();
        this.mBoundFlags.addFlags(r7);
        return this.mBoundFlags.boundsMatch();
    L6:
        return false;
    }
}
