package androidx.percentlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.core.view.ViewCompat;
import androidx.percentlayout.R;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class PercentLayoutHelper {
    private static final boolean DEBUG = false;
    private static final String TAG = "PercentLayout";
    private static final boolean VERBOSE = false;
    private final ViewGroup mHost;

    @Deprecated
    public static class PercentLayoutInfo {
        public float aspectRatio;
        public float bottomMarginPercent;
        public float endMarginPercent;
        public float heightPercent;
        public float leftMarginPercent;
        final PercentMarginLayoutParams mPreservedParams;
        public float rightMarginPercent;
        public float startMarginPercent;
        public float topMarginPercent;
        public float widthPercent;

        public PercentLayoutInfo() {
            this.widthPercent = -1.0f;
            this.heightPercent = -1.0f;
            this.leftMarginPercent = -1.0f;
            this.topMarginPercent = -1.0f;
            this.rightMarginPercent = -1.0f;
            this.bottomMarginPercent = -1.0f;
            this.startMarginPercent = -1.0f;
            this.endMarginPercent = -1.0f;
            this.mPreservedParams = new PercentMarginLayoutParams(0, 0);
        }

        public void fillLayoutParams(ViewGroup.LayoutParams r8, int r9, int r10) {
            PercentMarginLayoutParams r3 = this.mPreservedParams;
            int r4 = r8.width;
            ((ViewGroup.MarginLayoutParams) r3).width = r4;
            int r5 = r8.height;
            ((ViewGroup.MarginLayoutParams) r3).height = r5;
            boolean r6 = false;
            if (r3.mIsWidthComputedFromAspectRatio == true) goto L6;
            if (r4 == 0) goto L6;
        L8:
            boolean r7 = false;
        L10:
            if (r3.mIsHeightComputedFromAspectRatio == true) goto L13;
            if (r5 == 0) goto L13;
        L15:
            float r11 = this.widthPercent;
            if (r11 < 0.0f) goto L18;
            r8.width = Math.round(r9 * r11);
        L18:
            float r12 = this.heightPercent;
            if (r12 < 0.0f) goto L21;
            r8.height = Math.round(r10 * r12);
        L21:
            float r13 = this.aspectRatio;
            if (r13 < 0.0f) goto L28;
            if (r7 == false) goto L25;
            r8.width = Math.round(r8.height * r13);
            this.mPreservedParams.mIsWidthComputedFromAspectRatio = true;
        L25:
            if (r6 == false) goto L29;
            r8.height = Math.round(r8.width / this.aspectRatio);
            this.mPreservedParams.mIsHeightComputedFromAspectRatio = true;
            return;
        L29:
            return;
        L28:
            return;
        L13:
            if (this.heightPercent >= 0.0f) goto L15;
            r6 = true;
        L6:
            if (this.widthPercent >= 0.0f) goto L8;
            r7 = true;
            goto L10
        }

        @Deprecated
        public void fillMarginLayoutParams(ViewGroup.MarginLayoutParams r3, int r4, int r5) {
            fillMarginLayoutParams(null, r3, r4, r5);
        }

        public void restoreLayoutParams(ViewGroup.LayoutParams r3) {
            PercentMarginLayoutParams r4 = this.mPreservedParams;
            if (r4.mIsWidthComputedFromAspectRatio == true) goto L6;
            r3.width = ((ViewGroup.MarginLayoutParams) r4).width;
        L6:
            if (r4.mIsHeightComputedFromAspectRatio == true) goto L8;
            r3.height = ((ViewGroup.MarginLayoutParams) r4).height;
        L8:
            r4.mIsWidthComputedFromAspectRatio = false;
            r4.mIsHeightComputedFromAspectRatio = false;
        }

        public void restoreMarginLayoutParams(ViewGroup.MarginLayoutParams r3) {
            restoreLayoutParams(r3);
            PercentMarginLayoutParams r4 = this.mPreservedParams;
            r3.leftMargin = ((ViewGroup.MarginLayoutParams) r4).leftMargin;
            r3.topMargin = ((ViewGroup.MarginLayoutParams) r4).topMargin;
            r3.rightMargin = ((ViewGroup.MarginLayoutParams) r4).rightMargin;
            r3.bottomMargin = ((ViewGroup.MarginLayoutParams) r4).bottomMargin;
            MarginLayoutParamsCompat.setMarginStart(r3, MarginLayoutParamsCompat.getMarginStart(r4));
            MarginLayoutParamsCompat.setMarginEnd(r3, MarginLayoutParamsCompat.getMarginEnd(this.mPreservedParams));
        }

        public String toString() {
            return String.format("PercentLayoutInformation width: %f height %f, margins (%f, %f,  %f, %f, %f, %f)", new Object[]{Float.valueOf(this.widthPercent), Float.valueOf(this.heightPercent), Float.valueOf(this.leftMarginPercent), Float.valueOf(this.topMarginPercent), Float.valueOf(this.rightMarginPercent), Float.valueOf(this.bottomMarginPercent), Float.valueOf(this.startMarginPercent), Float.valueOf(this.endMarginPercent)});
        }

        public void fillMarginLayoutParams(View r4, ViewGroup.MarginLayoutParams r5, int r6, int r7) {
            fillLayoutParams(r5, r6, r7);
            PercentMarginLayoutParams r3 = this.mPreservedParams;
            ((ViewGroup.MarginLayoutParams) r3).leftMargin = r5.leftMargin;
            ((ViewGroup.MarginLayoutParams) r3).topMargin = r5.topMargin;
            ((ViewGroup.MarginLayoutParams) r3).rightMargin = r5.rightMargin;
            ((ViewGroup.MarginLayoutParams) r3).bottomMargin = r5.bottomMargin;
            MarginLayoutParamsCompat.setMarginStart(r3, MarginLayoutParamsCompat.getMarginStart(r5));
            MarginLayoutParamsCompat.setMarginEnd(this.mPreservedParams, MarginLayoutParamsCompat.getMarginEnd(r5));
            float r8 = this.leftMarginPercent;
            if (r8 < 0.0f) goto L5;
            r5.leftMargin = Math.round(r6 * r8);
        L5:
            float r9 = this.topMarginPercent;
            if (r9 < 0.0f) goto L8;
            r5.topMargin = Math.round(r7 * r9);
        L8:
            float r10 = this.rightMarginPercent;
            if (r10 < 0.0f) goto L11;
            r5.rightMargin = Math.round(r6 * r10);
        L11:
            float r11 = this.bottomMarginPercent;
            if (r11 < 0.0f) goto L14;
            r5.bottomMargin = Math.round(r7 * r11);
        L14:
            float r12 = this.startMarginPercent;
            boolean r13 = true;
            if (r12 < 0.0f) goto L17;
            MarginLayoutParamsCompat.setMarginStart(r5, Math.round(r6 * r12));
            boolean r14 = true;
        L18:
            float r15 = this.endMarginPercent;
            if (r15 < 0.0f) goto L21;
            MarginLayoutParamsCompat.setMarginEnd(r5, Math.round(r6 * r15));
        L22:
            if (r13 == false) goto L26;
            if (r4 == null) goto L27;
            MarginLayoutParamsCompat.resolveLayoutDirection(r5, ViewCompat.getLayoutDirection(r4));
            return;
        L27:
            return;
        L26:
            return;
        L21:
            r13 = r14;
            goto L22
        L17:
            r14 = false;
            goto L18
        }
    }

    @Deprecated
    public interface PercentLayoutParams {
        PercentLayoutInfo getPercentLayoutInfo();
    }

    static class PercentMarginLayoutParams extends ViewGroup.MarginLayoutParams {
        boolean mIsHeightComputedFromAspectRatio;
        boolean mIsWidthComputedFromAspectRatio;

        public PercentMarginLayoutParams(int r3, int r4) {
            super(r3, r4);
        }
    }

    public PercentLayoutHelper(@NonNull ViewGroup r3) {
        if (r3 == null) goto L7;
        this.mHost = r3;
        return;
    L7:
        throw new IllegalArgumentException("host must be non-null");
    }

    public static void fetchWidthAndHeight(ViewGroup.LayoutParams r3, TypedArray r4, int r5, int r6) {
        r3.width = r4.getLayoutDimension(r5, 0);
        r3.height = r4.getLayoutDimension(r6, 0);
    }

    public static PercentLayoutInfo getPercentLayoutInfo(Context r4, AttributeSet r5) {
        TypedArray r6 = r4.obtainStyledAttributes(r5, R.styleable.PercentLayout_Layout);
        float r7 = r6.getFraction(R.styleable.PercentLayout_Layout_layout_widthPercent, 1, 1, -1.0f);
        if (r7 == (-1.0f)) goto L5;
        PercentLayoutInfo r3 = new PercentLayoutInfo();
        r3.widthPercent = r7;
    L6:
        float r8 = r6.getFraction(R.styleable.PercentLayout_Layout_layout_heightPercent, 1, 1, -1.0f);
        if (r8 == (-1.0f)) goto L12;
        if (r3 != null) goto L11;
        r3 = new PercentLayoutInfo();
    L11:
        r3.heightPercent = r8;
    L12:
        float r9 = r6.getFraction(R.styleable.PercentLayout_Layout_layout_marginPercent, 1, 1, -1.0f);
        if (r9 == (-1.0f)) goto L18;
        if (r3 != null) goto L17;
        r3 = new PercentLayoutInfo();
    L17:
        r3.leftMarginPercent = r9;
        r3.topMarginPercent = r9;
        r3.rightMarginPercent = r9;
        r3.bottomMarginPercent = r9;
    L18:
        float r10 = r6.getFraction(R.styleable.PercentLayout_Layout_layout_marginLeftPercent, 1, 1, -1.0f);
        if (r10 == (-1.0f)) goto L24;
        if (r3 != null) goto L23;
        r3 = new PercentLayoutInfo();
    L23:
        r3.leftMarginPercent = r10;
    L24:
        float r11 = r6.getFraction(R.styleable.PercentLayout_Layout_layout_marginTopPercent, 1, 1, -1.0f);
        if (r11 == (-1.0f)) goto L30;
        if (r3 != null) goto L29;
        r3 = new PercentLayoutInfo();
    L29:
        r3.topMarginPercent = r11;
    L30:
        float r12 = r6.getFraction(R.styleable.PercentLayout_Layout_layout_marginRightPercent, 1, 1, -1.0f);
        if (r12 == (-1.0f)) goto L36;
        if (r3 != null) goto L35;
        r3 = new PercentLayoutInfo();
    L35:
        r3.rightMarginPercent = r12;
    L36:
        float r13 = r6.getFraction(R.styleable.PercentLayout_Layout_layout_marginBottomPercent, 1, 1, -1.0f);
        if (r13 == (-1.0f)) goto L42;
        if (r3 != null) goto L41;
        r3 = new PercentLayoutInfo();
    L41:
        r3.bottomMarginPercent = r13;
    L42:
        float r14 = r6.getFraction(R.styleable.PercentLayout_Layout_layout_marginStartPercent, 1, 1, -1.0f);
        if (r14 == (-1.0f)) goto L48;
        if (r3 != null) goto L47;
        r3 = new PercentLayoutInfo();
    L47:
        r3.startMarginPercent = r14;
    L48:
        float r15 = r6.getFraction(R.styleable.PercentLayout_Layout_layout_marginEndPercent, 1, 1, -1.0f);
        if (r15 == (-1.0f)) goto L54;
        if (r3 != null) goto L53;
        r3 = new PercentLayoutInfo();
    L53:
        r3.endMarginPercent = r15;
    L54:
        float r16 = r6.getFraction(R.styleable.PercentLayout_Layout_layout_aspectRatio, 1, 1, -1.0f);
        if (r16 == (-1.0f)) goto L60;
        if (r3 != null) goto L59;
        r3 = new PercentLayoutInfo();
    L59:
        r3.aspectRatio = r16;
    L60:
        r6.recycle();
        return r3;
    L5:
        r3 = null;
        goto L6
    }

    private static boolean shouldHandleMeasuredHeightTooSmall(View r3, PercentLayoutInfo r4) {
        if ((r3.getMeasuredHeightAndState() & ViewCompat.MEASURED_STATE_MASK) == 16777216) goto L5;
        return false;
    L5:
        if (r4.heightPercent >= 0.0f) goto L7;
        return false;
    L7:
        if (((ViewGroup.MarginLayoutParams) r4.mPreservedParams).height != (-2)) goto L13;
        return true;
    L13:
        return false;
    }

    private static boolean shouldHandleMeasuredWidthTooSmall(View r3, PercentLayoutInfo r4) {
        if ((r3.getMeasuredWidthAndState() & ViewCompat.MEASURED_STATE_MASK) == 16777216) goto L5;
        return false;
    L5:
        if (r4.widthPercent >= 0.0f) goto L7;
        return false;
    L7:
        if (((ViewGroup.MarginLayoutParams) r4.mPreservedParams).width != (-2)) goto L13;
        return true;
    L13:
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void adjustChildren(int r7, int r8) {
        int r9 = (View.MeasureSpec.getSize(r7) - this.mHost.getPaddingLeft()) - this.mHost.getPaddingRight();
        int r10 = (View.MeasureSpec.getSize(r8) - this.mHost.getPaddingTop()) - this.mHost.getPaddingBottom();
        int r3 = this.mHost.getChildCount();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L13;
        View r5 = this.mHost.getChildAt(r4);
        ViewGroup.LayoutParams r6 = r5.getLayoutParams();
        if ((r6 instanceof PercentLayoutParams) == false) goto L12;
        PercentLayoutInfo r11 = ((PercentLayoutParams) r6).getPercentLayoutInfo();
        if (r11 == null) goto L12;
        if ((r6 instanceof ViewGroup.MarginLayoutParams) == false) goto L11;
        r11.fillMarginLayoutParams(r5, (ViewGroup.MarginLayoutParams) r6, r9, r10);
        goto L12
    L11:
        r11.fillLayoutParams(r6, r9, r10);
    L12:
        r4 = r4 + 1;
        goto L3
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean handleMeasuredStateTooSmall() {
        int r3 = this.mHost.getChildCount();
        int r4 = 0;
        boolean r5 = false;
    L3:
        if (r4 >= r3) goto L15;
        View r6 = this.mHost.getChildAt(r4);
        ViewGroup.LayoutParams r7 = r6.getLayoutParams();
        if ((r7 instanceof PercentLayoutParams) == false) goto L14;
        PercentLayoutInfo r8 = ((PercentLayoutParams) r7).getPercentLayoutInfo();
        if (r8 == null) goto L14;
        if (shouldHandleMeasuredWidthTooSmall(r6, r8) == false) goto L12;
        r7.width = -2;
        r5 = true;
    L12:
        if (shouldHandleMeasuredHeightTooSmall(r6, r8) == false) goto L14;
        r7.height = -2;
        r5 = true;
    L14:
        r4 = r4 + 1;
        goto L3
    L15:
        return r5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void restoreOriginalParams() {
        int r3 = this.mHost.getChildCount();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L13;
        ViewGroup.LayoutParams r5 = this.mHost.getChildAt(r4).getLayoutParams();
        if ((r5 instanceof PercentLayoutParams) == false) goto L12;
        PercentLayoutInfo r6 = ((PercentLayoutParams) r5).getPercentLayoutInfo();
        if (r6 == null) goto L12;
        if ((r5 instanceof ViewGroup.MarginLayoutParams) == false) goto L11;
        r6.restoreMarginLayoutParams((ViewGroup.MarginLayoutParams) r5);
        goto L12
    L11:
        r6.restoreLayoutParams(r5);
    L12:
        r4 = r4 + 1;
        goto L3
    }
}
