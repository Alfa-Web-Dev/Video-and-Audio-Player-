package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class ContentFrameLayout extends FrameLayout {
    private OnAttachListener mAttachListener;
    private final Rect mDecorPadding;
    private TypedValue mFixedHeightMajor;
    private TypedValue mFixedHeightMinor;
    private TypedValue mFixedWidthMajor;
    private TypedValue mFixedWidthMinor;
    private TypedValue mMinWidthMajor;
    private TypedValue mMinWidthMinor;

    public interface OnAttachListener {
        void onAttachedFromWindow();

        void onDetachedFromWindow();
    }

    public ContentFrameLayout(@NonNull Context r3) {
        this(r3, null);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void dispatchFitSystemWindows(Rect r3) {
        fitSystemWindows(r3);
    }

    public TypedValue getFixedHeightMajor() {
        if (this.mFixedHeightMajor != null) goto L6;
        this.mFixedHeightMajor = new TypedValue();
    L6:
        return this.mFixedHeightMajor;
    }

    public TypedValue getFixedHeightMinor() {
        if (this.mFixedHeightMinor != null) goto L6;
        this.mFixedHeightMinor = new TypedValue();
    L6:
        return this.mFixedHeightMinor;
    }

    public TypedValue getFixedWidthMajor() {
        if (this.mFixedWidthMajor != null) goto L6;
        this.mFixedWidthMajor = new TypedValue();
    L6:
        return this.mFixedWidthMajor;
    }

    public TypedValue getFixedWidthMinor() {
        if (this.mFixedWidthMinor != null) goto L6;
        this.mFixedWidthMinor = new TypedValue();
    L6:
        return this.mFixedWidthMinor;
    }

    public TypedValue getMinWidthMajor() {
        if (this.mMinWidthMajor != null) goto L6;
        this.mMinWidthMajor = new TypedValue();
    L6:
        return this.mMinWidthMajor;
    }

    public TypedValue getMinWidthMinor() {
        if (this.mMinWidthMinor != null) goto L6;
        this.mMinWidthMinor = new TypedValue();
    L6:
        return this.mMinWidthMinor;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        OnAttachListener r3 = this.mAttachListener;
        if (r3 == null) goto L6;
        r3.onAttachedFromWindow();
        return;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        OnAttachListener r3 = this.mAttachListener;
        if (r3 == null) goto L6;
        r3.onDetachedFromWindow();
        return;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int r14, int r15) {
        DisplayMetrics r3 = getContext().getResources().getDisplayMetrics();
        boolean r4 = true;
        if (r3.widthPixels >= r3.heightPixels) goto L5;
        boolean r5 = true;
    L6:
        int r6 = View.MeasureSpec.getMode(r14);
        int r7 = View.MeasureSpec.getMode(r15);
        if (r6 != Integer.MIN_VALUE) goto L22;
        if (r5 == false) goto L10;
        TypedValue r10 = this.mFixedWidthMinor;
    L11:
        if (r10 == null) goto L22;
        int r11 = r10.type;
        if (r11 == 0) goto L22;
        if (r11 != 5) goto L17;
        float r12 = r10.getDimension(r3);
    L16:
        int r13 = (int) r12;
    L20:
        if (r13 <= 0) goto L22;
        Rect r16 = this.mDecorPadding;
        r14 = View.MeasureSpec.makeMeasureSpec(Math.min(r13 - (r16.left + r16.right), View.MeasureSpec.getSize(r14)), 1073741824);
        boolean r17 = true;
    L23:
        if (r7 != Integer.MIN_VALUE) goto L38;
        if (r5 == false) goto L26;
        TypedValue r8 = this.mFixedHeightMajor;
    L27:
        if (r8 == null) goto L38;
        int r18 = r8.type;
        if (r18 == 0) goto L38;
        if (r18 != 5) goto L33;
        float r9 = r8.getDimension(r3);
    L32:
        int r19 = (int) r9;
    L36:
        if (r19 <= 0) goto L38;
        Rect r110 = this.mDecorPadding;
        r15 = View.MeasureSpec.makeMeasureSpec(Math.min(r19 - (r110.top + r110.bottom), View.MeasureSpec.getSize(r15)), 1073741824);
        goto L38
    L33:
        if (r18 != 6) goto L35;
        int r111 = r3.heightPixels;
        r9 = r8.getFraction(r111, r111);
        goto L32
    L35:
        r19 = 0;
        goto L36
    L26:
        r8 = this.mFixedHeightMinor;
    L38:
        super.onMeasure(r14, r15);
        int r112 = getMeasuredWidth();
        int r20 = View.MeasureSpec.makeMeasureSpec(r112, 1073741824);
        if (r17 == true) goto L57;
        if (r6 != Integer.MIN_VALUE) goto L57;
        if (r5 == false) goto L43;
        TypedValue r21 = this.mMinWidthMinor;
    L44:
        if (r21 == null) goto L57;
        int r22 = r21.type;
        if (r22 == 0) goto L57;
        if (r22 != 5) goto L50;
        float r23 = r21.getDimension(r3);
    L49:
        int r24 = (int) r23;
    L53:
        if (r24 <= 0) goto L55;
        Rect r25 = this.mDecorPadding;
        r24 = r24 - (r25.left + r25.right);
    L55:
        if (r112 >= r24) goto L57;
        r20 = View.MeasureSpec.makeMeasureSpec(r24, 1073741824);
    L58:
        if (r4 == false) goto L61;
        super.onMeasure(r20, r15);
        return;
    L61:
        return;
    L50:
        if (r22 != 6) goto L52;
        int r26 = r3.widthPixels;
        r23 = r21.getFraction(r26, r26);
        goto L49
    L52:
        r24 = 0;
        goto L53
    L43:
        r21 = this.mMinWidthMajor;
    L57:
        r4 = false;
        goto L58
    L17:
        if (r11 != 6) goto L19;
        int r113 = r3.widthPixels;
        r12 = r10.getFraction(r113, r113);
        goto L16
    L19:
        r13 = 0;
        goto L20
    L10:
        r10 = this.mFixedWidthMajor;
    L22:
        r17 = false;
        goto L23
    L5:
        r5 = false;
        goto L6
    }

    public void setAttachListener(OnAttachListener r3) {
        this.mAttachListener = r3;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void setDecorPadding(int r3, int r4, int r5, int r6) {
        this.mDecorPadding.set(r3, r4, r5, r6);
        if (isLaidOut() == false) goto L6;
        requestLayout();
        return;
    }

    public ContentFrameLayout(@NonNull Context r3, @Nullable AttributeSet r4) {
        this(r3, r4, 0);
    }

    public ContentFrameLayout(@NonNull Context r3, @Nullable AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.mDecorPadding = new Rect();
    }
}
