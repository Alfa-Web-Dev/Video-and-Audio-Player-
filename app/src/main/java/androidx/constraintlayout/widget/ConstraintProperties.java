package androidx.constraintlayout.widget;

import android.view.View;
import android.view.ViewGroup;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.gms.ads.AdError;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintProperties {
    public static final int BASELINE = 5;
    public static final int BOTTOM = 4;
    public static final int END = 7;
    public static final int LEFT = 1;
    public static final int MATCH_CONSTRAINT = 0;
    public static final int MATCH_CONSTRAINT_SPREAD = 0;
    public static final int MATCH_CONSTRAINT_WRAP = 1;
    public static final int PARENT_ID = 0;
    public static final int RIGHT = 2;
    public static final int START = 6;
    public static final int TOP = 3;
    public static final int UNSET = -1;
    public static final int WRAP_CONTENT = -2;
    ConstraintLayout.LayoutParams mParams;
    View mView;

    public ConstraintProperties(View r3) {
        ViewGroup.LayoutParams r4 = r3.getLayoutParams();
        if ((r4 instanceof ConstraintLayout.LayoutParams) == false) goto L7;
        this.mParams = (ConstraintLayout.LayoutParams) r4;
        this.mView = r3;
        return;
    L7:
        throw new RuntimeException("Only children of ConstraintLayout.LayoutParams supported");
    }

    private String sideToString(int r3) {
        switch(r3) {
            case 1: goto L17;
            case 2: goto L15;
            case 3: goto L13;
            case 4: goto L11;
            case 5: goto L9;
            case 6: goto L7;
            case 7: goto L5;
            default: goto L3;
        };
    L3:
        return AdError.UNDEFINED_DOMAIN;
    L5:
        return "end";
    L7:
        return "start";
    L9:
        return "baseline";
    L11:
        return "bottom";
    L13:
        return ViewHierarchyConstants.DIMENSION_TOP_KEY;
    L15:
        return "right";
    L17:
        return "left";
    }

    public ConstraintProperties addToHorizontalChain(int r5, int r6) {
        if (r5 != 0) goto L5;
        int r3 = 1;
    L6:
        connect(1, r5, r3, 0);
        if (r6 != 0) goto L9;
        int r4 = 2;
    L10:
        connect(2, r6, r4, 0);
        if (r5 == 0) goto L13;
        new ConstraintProperties(((ViewGroup) this.mView.getParent()).findViewById(r5)).connect(2, this.mView.getId(), 1, 0);
    L13:
        if (r6 == 0) goto L15;
        new ConstraintProperties(((ViewGroup) this.mView.getParent()).findViewById(r6)).connect(1, this.mView.getId(), 2, 0);
    L15:
        return this;
    L9:
        r4 = 1;
        goto L10
    L5:
        r3 = 2;
        goto L6
    }

    public ConstraintProperties addToHorizontalChainRTL(int r5, int r6) {
        if (r5 != 0) goto L5;
        int r3 = 6;
    L6:
        connect(6, r5, r3, 0);
        if (r6 != 0) goto L9;
        int r4 = 7;
    L10:
        connect(7, r6, r4, 0);
        if (r5 == 0) goto L13;
        new ConstraintProperties(((ViewGroup) this.mView.getParent()).findViewById(r5)).connect(7, this.mView.getId(), 6, 0);
    L13:
        if (r6 == 0) goto L15;
        new ConstraintProperties(((ViewGroup) this.mView.getParent()).findViewById(r6)).connect(6, this.mView.getId(), 7, 0);
    L15:
        return this;
    L9:
        r4 = 6;
        goto L10
    L5:
        r3 = 7;
        goto L6
    }

    public ConstraintProperties addToVerticalChain(int r5, int r6) {
        if (r5 != 0) goto L5;
        int r3 = 3;
    L6:
        connect(3, r5, r3, 0);
        if (r6 != 0) goto L9;
        int r4 = 4;
    L10:
        connect(4, r6, r4, 0);
        if (r5 == 0) goto L13;
        new ConstraintProperties(((ViewGroup) this.mView.getParent()).findViewById(r5)).connect(4, this.mView.getId(), 3, 0);
    L13:
        if (r6 == 0) goto L15;
        new ConstraintProperties(((ViewGroup) this.mView.getParent()).findViewById(r6)).connect(3, this.mView.getId(), 4, 0);
    L15:
        return this;
    L9:
        r4 = 3;
        goto L10
    L5:
        r3 = 4;
        goto L6
    }

    public ConstraintProperties alpha(float r3) {
        this.mView.setAlpha(r3);
        return this;
    }

    public void apply() {
    }

    public ConstraintProperties center(int r3, int r4, int r5, int r6, int r7, int r8, float r9) {
        if (r5 < 0) goto L28;
        if (r8 < 0) goto L26;
        if (r9 <= 0.0f) goto L24;
        if (r9 > 1.0f) goto L24;
        if (r4 == 1) goto L21;
        if (r4 == 2) goto L21;
        if (r4 == 6) goto L19;
        if (r4 == 7) goto L19;
        connect(3, r3, r4, r5);
        connect(4, r6, r7, r8);
        this.mParams.verticalBias = r9;
        return this;
    L19:
        connect(6, r3, r4, r5);
        connect(7, r6, r7, r8);
        this.mParams.horizontalBias = r9;
        return this;
    L21:
        connect(1, r3, r4, r5);
        connect(2, r6, r7, r8);
        this.mParams.horizontalBias = r9;
        return this;
    L24:
        throw new IllegalArgumentException("bias must be between 0 and 1 inclusive");
    L26:
        throw new IllegalArgumentException("margin must be > 0");
    L28:
        throw new IllegalArgumentException("margin must be > 0");
    }

    public ConstraintProperties centerHorizontally(int r3, int r4, int r5, int r6, int r7, int r8, float r9) {
        connect(1, r3, r4, r5);
        connect(2, r6, r7, r8);
        this.mParams.horizontalBias = r9;
        return this;
    }

    public ConstraintProperties centerHorizontallyRtl(int r3, int r4, int r5, int r6, int r7, int r8, float r9) {
        connect(6, r3, r4, r5);
        connect(7, r6, r7, r8);
        this.mParams.horizontalBias = r9;
        return this;
    }

    public ConstraintProperties centerVertically(int r3, int r4, int r5, int r6, int r7, int r8, float r9) {
        connect(3, r3, r4, r5);
        connect(4, r6, r7, r8);
        this.mParams.verticalBias = r9;
        return this;
    }

    public ConstraintProperties connect(int r10, int r11, int r12, int r13) {
        switch(r10) {
            case 1: goto L57;
            case 2: goto L49;
            case 3: goto L41;
            case 4: goto L33;
            case 5: goto L23;
            case 6: goto L14;
            case 7: goto L6;
            default: goto L5;
        };
    L6:
        if (r12 != 7) goto L8;
        ConstraintLayout.LayoutParams r14 = this.mParams;
        r14.endToEnd = r11;
        r14.endToStart = -1;
    L10:
        this.mParams.setMarginEnd(r13);
        return this;
    L8:
        if (r12 != 6) goto L13;
        ConstraintLayout.LayoutParams r15 = this.mParams;
        r15.endToStart = r11;
        r15.endToEnd = -1;
        goto L10
    L13:
        throw new IllegalArgumentException("right to " + sideToString(r12) + " undefined");
    L14:
        if (r12 != 6) goto L16;
        ConstraintLayout.LayoutParams r16 = this.mParams;
        r16.startToStart = r11;
        r16.startToEnd = -1;
    L18:
        this.mParams.setMarginStart(r13);
        return this;
    L16:
        if (r12 != 7) goto L21;
        ConstraintLayout.LayoutParams r17 = this.mParams;
        r17.startToEnd = r11;
        r17.startToStart = -1;
        goto L18
    L21:
        throw new IllegalArgumentException("right to " + sideToString(r12) + " undefined");
    L33:
        if (r12 != 4) goto L35;
        ConstraintLayout.LayoutParams r18 = this.mParams;
        r18.bottomToBottom = r11;
        r18.bottomToTop = -1;
        r18.baselineToBaseline = -1;
        r18.baselineToTop = -1;
        r18.baselineToBottom = -1;
    L37:
        ((ViewGroup.MarginLayoutParams) this.mParams).bottomMargin = r13;
        return this;
    L35:
        if (r12 != 3) goto L40;
        ConstraintLayout.LayoutParams r19 = this.mParams;
        r19.bottomToTop = r11;
        r19.bottomToBottom = -1;
        r19.baselineToBaseline = -1;
        r19.baselineToTop = -1;
        r19.baselineToBottom = -1;
        goto L37
    L40:
        throw new IllegalArgumentException("right to " + sideToString(r12) + " undefined");
    L41:
        if (r12 != 3) goto L43;
        ConstraintLayout.LayoutParams r110 = this.mParams;
        r110.topToTop = r11;
        r110.topToBottom = -1;
        r110.baselineToBaseline = -1;
        r110.baselineToTop = -1;
        r110.baselineToBottom = -1;
    L45:
        ((ViewGroup.MarginLayoutParams) this.mParams).topMargin = r13;
        return this;
    L43:
        if (r12 != 4) goto L48;
        ConstraintLayout.LayoutParams r111 = this.mParams;
        r111.topToBottom = r11;
        r111.topToTop = -1;
        r111.baselineToBaseline = -1;
        r111.baselineToTop = -1;
        r111.baselineToBottom = -1;
        goto L45
    L48:
        throw new IllegalArgumentException("right to " + sideToString(r12) + " undefined");
    L49:
        if (r12 != 1) goto L51;
        ConstraintLayout.LayoutParams r112 = this.mParams;
        r112.rightToLeft = r11;
        r112.rightToRight = -1;
    L53:
        ((ViewGroup.MarginLayoutParams) this.mParams).rightMargin = r13;
        return this;
    L51:
        if (r12 != 2) goto L56;
        ConstraintLayout.LayoutParams r113 = this.mParams;
        r113.rightToRight = r11;
        r113.rightToLeft = -1;
        goto L53
    L56:
        throw new IllegalArgumentException("right to " + sideToString(r12) + " undefined");
    L57:
        if (r12 != 1) goto L59;
        ConstraintLayout.LayoutParams r114 = this.mParams;
        r114.leftToLeft = r11;
        r114.leftToRight = -1;
    L61:
        ((ViewGroup.MarginLayoutParams) this.mParams).leftMargin = r13;
        return this;
    L59:
        if (r12 != 2) goto L64;
        ConstraintLayout.LayoutParams r115 = this.mParams;
        r115.leftToRight = r11;
        r115.leftToLeft = -1;
        goto L61
    L64:
        throw new IllegalArgumentException("Left to " + sideToString(r12) + " undefined");
    L5:
        throw new IllegalArgumentException(sideToString(r10) + " to " + sideToString(r12) + " unknown");
    L23:
        if (r12 != 5) goto L25;
        ConstraintLayout.LayoutParams r116 = this.mParams;
        r116.baselineToBaseline = r11;
        r116.bottomToBottom = -1;
        r116.bottomToTop = -1;
        r116.topToTop = -1;
        r116.topToBottom = -1;
    L29:
        this.mParams.baselineMargin = r13;
        return this;
    L25:
        if (r12 != 3) goto L27;
        ConstraintLayout.LayoutParams r117 = this.mParams;
        r117.baselineToTop = r11;
        r117.bottomToBottom = -1;
        r117.bottomToTop = -1;
        r117.topToTop = -1;
        r117.topToBottom = -1;
        goto L29
    L27:
        if (r12 != 4) goto L32;
        ConstraintLayout.LayoutParams r118 = this.mParams;
        r118.baselineToBottom = r11;
        r118.bottomToBottom = -1;
        r118.bottomToTop = -1;
        r118.topToTop = -1;
        r118.topToBottom = -1;
        goto L29
    L32:
        throw new IllegalArgumentException("right to " + sideToString(r12) + " undefined");
    }

    public ConstraintProperties constrainDefaultHeight(int r3) {
        this.mParams.matchConstraintDefaultHeight = r3;
        return this;
    }

    public ConstraintProperties constrainDefaultWidth(int r3) {
        this.mParams.matchConstraintDefaultWidth = r3;
        return this;
    }

    public ConstraintProperties constrainHeight(int r3) {
        ((ViewGroup.MarginLayoutParams) this.mParams).height = r3;
        return this;
    }

    public ConstraintProperties constrainMaxHeight(int r3) {
        this.mParams.matchConstraintMaxHeight = r3;
        return this;
    }

    public ConstraintProperties constrainMaxWidth(int r3) {
        this.mParams.matchConstraintMaxWidth = r3;
        return this;
    }

    public ConstraintProperties constrainMinHeight(int r3) {
        this.mParams.matchConstraintMinHeight = r3;
        return this;
    }

    public ConstraintProperties constrainMinWidth(int r3) {
        this.mParams.matchConstraintMinWidth = r3;
        return this;
    }

    public ConstraintProperties constrainWidth(int r3) {
        ((ViewGroup.MarginLayoutParams) this.mParams).width = r3;
        return this;
    }

    public ConstraintProperties dimensionRatio(String r3) {
        this.mParams.dimensionRatio = r3;
        return this;
    }

    public ConstraintProperties elevation(float r3) {
        this.mView.setElevation(r3);
        return this;
    }

    public ConstraintProperties goneMargin(int r3, int r4) {
        switch(r3) {
            case 1: goto L17;
            case 2: goto L15;
            case 3: goto L13;
            case 4: goto L11;
            case 5: goto L10;
            case 6: goto L7;
            case 7: goto L5;
            default: goto L4;
        };
    L5:
        this.mParams.goneEndMargin = r4;
        return this;
    L7:
        this.mParams.goneStartMargin = r4;
        return this;
    L11:
        this.mParams.goneBottomMargin = r4;
        return this;
    L13:
        this.mParams.goneTopMargin = r4;
        return this;
    L15:
        this.mParams.goneRightMargin = r4;
        return this;
    L17:
        this.mParams.goneLeftMargin = r4;
        return this;
    L4:
        throw new IllegalArgumentException("unknown constraint");
    L10:
        throw new IllegalArgumentException("baseline does not support margins");
    }

    public ConstraintProperties horizontalBias(float r3) {
        this.mParams.horizontalBias = r3;
        return this;
    }

    public ConstraintProperties horizontalChainStyle(int r3) {
        this.mParams.horizontalChainStyle = r3;
        return this;
    }

    public ConstraintProperties horizontalWeight(float r3) {
        this.mParams.horizontalWeight = r3;
        return this;
    }

    public ConstraintProperties margin(int r3, int r4) {
        switch(r3) {
            case 1: goto L17;
            case 2: goto L15;
            case 3: goto L13;
            case 4: goto L11;
            case 5: goto L10;
            case 6: goto L7;
            case 7: goto L5;
            default: goto L4;
        };
    L5:
        this.mParams.setMarginEnd(r4);
        return this;
    L7:
        this.mParams.setMarginStart(r4);
        return this;
    L11:
        ((ViewGroup.MarginLayoutParams) this.mParams).bottomMargin = r4;
        return this;
    L13:
        ((ViewGroup.MarginLayoutParams) this.mParams).topMargin = r4;
        return this;
    L15:
        ((ViewGroup.MarginLayoutParams) this.mParams).rightMargin = r4;
        return this;
    L17:
        ((ViewGroup.MarginLayoutParams) this.mParams).leftMargin = r4;
        return this;
    L4:
        throw new IllegalArgumentException("unknown constraint");
    L10:
        throw new IllegalArgumentException("baseline does not support margins");
    }

    public ConstraintProperties removeConstraints(int r3) {
        switch(r3) {
            case 1: goto L18;
            case 2: goto L16;
            case 3: goto L14;
            case 4: goto L12;
            case 5: goto L10;
            case 6: goto L8;
            case 7: goto L6;
            default: goto L5;
        };
    L6:
        ConstraintLayout.LayoutParams r4 = this.mParams;
        r4.endToStart = -1;
        r4.endToEnd = -1;
        r4.setMarginEnd(-1);
        this.mParams.goneEndMargin = Integer.MIN_VALUE;
        return this;
    L8:
        ConstraintLayout.LayoutParams r5 = this.mParams;
        r5.startToEnd = -1;
        r5.startToStart = -1;
        r5.setMarginStart(-1);
        this.mParams.goneStartMargin = Integer.MIN_VALUE;
        return this;
    L10:
        this.mParams.baselineToBaseline = -1;
        return this;
    L12:
        ConstraintLayout.LayoutParams r6 = this.mParams;
        r6.bottomToTop = -1;
        r6.bottomToBottom = -1;
        ((ViewGroup.MarginLayoutParams) r6).bottomMargin = -1;
        r6.goneBottomMargin = Integer.MIN_VALUE;
        return this;
    L14:
        ConstraintLayout.LayoutParams r7 = this.mParams;
        r7.topToBottom = -1;
        r7.topToTop = -1;
        ((ViewGroup.MarginLayoutParams) r7).topMargin = -1;
        r7.goneTopMargin = Integer.MIN_VALUE;
        return this;
    L16:
        ConstraintLayout.LayoutParams r8 = this.mParams;
        r8.rightToRight = -1;
        r8.rightToLeft = -1;
        ((ViewGroup.MarginLayoutParams) r8).rightMargin = -1;
        r8.goneRightMargin = Integer.MIN_VALUE;
        return this;
    L18:
        ConstraintLayout.LayoutParams r9 = this.mParams;
        r9.leftToRight = -1;
        r9.leftToLeft = -1;
        ((ViewGroup.MarginLayoutParams) r9).leftMargin = -1;
        r9.goneLeftMargin = Integer.MIN_VALUE;
        return this;
    L5:
        throw new IllegalArgumentException("unknown constraint");
    }

    public ConstraintProperties removeFromHorizontalChain() {
        ConstraintLayout.LayoutParams r3 = this.mParams;
        int r4 = r3.leftToRight;
        int r5 = r3.rightToLeft;
        if (r4 != (-1)) goto L23;
        if (r5 != (-1)) goto L23;
        int r6 = r3.startToEnd;
        int r7 = r3.endToStart;
        if (r6 != (-1)) goto L9;
        if (r7 != (-1)) goto L9;
    L21:
        removeConstraints(6);
        removeConstraints(7);
        return this;
    L9:
        ConstraintProperties r8 = new ConstraintProperties(((ViewGroup) this.mView.getParent()).findViewById(r6));
        ConstraintProperties r9 = new ConstraintProperties(((ViewGroup) this.mView.getParent()).findViewById(r7));
        ConstraintLayout.LayoutParams r10 = this.mParams;
        if (r6 == (-1)) goto L13;
        if (r7 == (-1)) goto L13;
        r8.connect(7, r7, 6, 0);
        r9.connect(6, r4, 7, 0);
    L13:
        if (r4 != (-1)) goto L15;
        if (r7 == (-1)) goto L21;
    L15:
        int r11 = r10.rightToRight;
        if (r11 == (-1)) goto L18;
        r8.connect(7, r11, 7, 0);
        goto L21
    L18:
        int r12 = r10.leftToLeft;
        if (r12 == (-1)) goto L21;
        r9.connect(6, r12, 6, 0);
    L23:
        ConstraintProperties r13 = new ConstraintProperties(((ViewGroup) this.mView.getParent()).findViewById(r4));
        ConstraintProperties r14 = new ConstraintProperties(((ViewGroup) this.mView.getParent()).findViewById(r5));
        ConstraintLayout.LayoutParams r15 = this.mParams;
        if (r4 == (-1)) goto L27;
        if (r5 == (-1)) goto L27;
        r13.connect(2, r5, 1, 0);
        r14.connect(1, r4, 2, 0);
    L35:
        removeConstraints(1);
        removeConstraints(2);
        return this;
    L27:
        if (r4 != (-1)) goto L29;
        if (r5 == (-1)) goto L35;
    L29:
        int r16 = r15.rightToRight;
        if (r16 == (-1)) goto L32;
        r13.connect(2, r16, 2, 0);
        goto L35
    L32:
        int r17 = r15.leftToLeft;
        if (r17 == (-1)) goto L35;
        r14.connect(1, r17, 1, 0);
        goto L35
    }

    public ConstraintProperties removeFromVerticalChain() {
        ConstraintLayout.LayoutParams r3 = this.mParams;
        int r4 = r3.topToBottom;
        int r5 = r3.bottomToTop;
        if (r4 != (-1)) goto L5;
        if (r5 != (-1)) goto L5;
    L17:
        removeConstraints(3);
        removeConstraints(4);
        return this;
    L5:
        ConstraintProperties r6 = new ConstraintProperties(((ViewGroup) this.mView.getParent()).findViewById(r4));
        ConstraintProperties r7 = new ConstraintProperties(((ViewGroup) this.mView.getParent()).findViewById(r5));
        ConstraintLayout.LayoutParams r8 = this.mParams;
        if (r4 == (-1)) goto L9;
        if (r5 == (-1)) goto L9;
        r6.connect(4, r5, 3, 0);
        r7.connect(3, r4, 4, 0);
    L9:
        if (r4 != (-1)) goto L11;
        if (r5 == (-1)) goto L17;
    L11:
        int r9 = r8.bottomToBottom;
        if (r9 == (-1)) goto L14;
        r6.connect(4, r9, 4, 0);
        goto L17
    L14:
        int r10 = r8.topToTop;
        if (r10 == (-1)) goto L17;
        r7.connect(3, r10, 3, 0);
        goto L17
    }

    public ConstraintProperties rotation(float r3) {
        this.mView.setRotation(r3);
        return this;
    }

    public ConstraintProperties rotationX(float r3) {
        this.mView.setRotationX(r3);
        return this;
    }

    public ConstraintProperties rotationY(float r3) {
        this.mView.setRotationY(r3);
        return this;
    }

    public ConstraintProperties scaleX(float r3) {
        this.mView.setScaleY(r3);
        return this;
    }

    public ConstraintProperties scaleY(float r3) {
        return this;
    }

    public ConstraintProperties transformPivot(float r3, float r4) {
        this.mView.setPivotX(r3);
        this.mView.setPivotY(r4);
        return this;
    }

    public ConstraintProperties transformPivotX(float r3) {
        this.mView.setPivotX(r3);
        return this;
    }

    public ConstraintProperties transformPivotY(float r3) {
        this.mView.setPivotY(r3);
        return this;
    }

    public ConstraintProperties translation(float r3, float r4) {
        this.mView.setTranslationX(r3);
        this.mView.setTranslationY(r4);
        return this;
    }

    public ConstraintProperties translationX(float r3) {
        this.mView.setTranslationX(r3);
        return this;
    }

    public ConstraintProperties translationY(float r3) {
        this.mView.setTranslationY(r3);
        return this;
    }

    public ConstraintProperties translationZ(float r3) {
        this.mView.setTranslationZ(r3);
        return this;
    }

    public ConstraintProperties verticalBias(float r3) {
        this.mParams.verticalBias = r3;
        return this;
    }

    public ConstraintProperties verticalChainStyle(int r3) {
        this.mParams.verticalChainStyle = r3;
        return this;
    }

    public ConstraintProperties verticalWeight(float r3) {
        this.mParams.verticalWeight = r3;
        return this;
    }

    public ConstraintProperties visibility(int r3) {
        this.mView.setVisibility(r3);
        return this;
    }

    public ConstraintProperties centerHorizontally(int r17) {
        if (r17 != 0) goto L5;
        center(0, 1, 0, 0, 2, 0, 0.5f);
        return this;
    L5:
        center(r17, 2, 0, r17, 1, 0, 0.5f);
        return this;
    }

    public ConstraintProperties centerHorizontallyRtl(int r17) {
        if (r17 != 0) goto L5;
        center(0, 6, 0, 0, 7, 0, 0.5f);
        return this;
    L5:
        center(r17, 7, 0, r17, 6, 0, 0.5f);
        return this;
    }

    public ConstraintProperties centerVertically(int r17) {
        if (r17 != 0) goto L5;
        center(0, 3, 0, 0, 4, 0, 0.5f);
        return this;
    L5:
        center(r17, 4, 0, r17, 3, 0, 0.5f);
        return this;
    }
}
