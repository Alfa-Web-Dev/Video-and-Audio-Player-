package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.appcompat.R;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public final class ViewStubCompat extends View {
    private OnInflateListener mInflateListener;
    private int mInflatedId;
    private WeakReference<View> mInflatedViewRef;
    private LayoutInflater mInflater;
    private int mLayoutResource;

    public interface OnInflateListener {
        void onInflate(ViewStubCompat r3, View r4);
    }

    public ViewStubCompat(@NonNull Context r3, @Nullable AttributeSet r4) {
        this(r3, r4, 0);
    }

    @Override // android.view.View
    protected void dispatchDraw(Canvas r3) {
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public void draw(@NonNull Canvas r3) {
    }

    public int getInflatedId() {
        return this.mInflatedId;
    }

    public LayoutInflater getLayoutInflater() {
        return this.mInflater;
    }

    public int getLayoutResource() {
        return this.mLayoutResource;
    }

    public View inflate() {
        ViewParent r3 = getParent();
        if ((r3 instanceof ViewGroup) == false) goto L24;
        if (this.mLayoutResource == 0) goto L22;
        ViewGroup r4 = (ViewGroup) r3;
        LayoutInflater r5 = this.mInflater;
        if (r5 != null) goto L10;
        r5 = LayoutInflater.from(getContext());
    L10:
        View r6 = r5.inflate(this.mLayoutResource, r4, false);
        int r7 = this.mInflatedId;
        if (r7 == (-1)) goto L13;
        r6.setId(r7);
    L13:
        int r8 = r4.indexOfChild(this);
        r4.removeViewInLayout(this);
        ViewGroup.LayoutParams r9 = getLayoutParams();
        if (r9 == null) goto L16;
        r4.addView(r6, r8, r9);
    L17:
        this.mInflatedViewRef = new WeakReference(r6);
        OnInflateListener r10 = this.mInflateListener;
        if (r10 == null) goto L20;
        r10.onInflate(this, r6);
    L20:
        return r6;
    L16:
        r4.addView(r6, r8);
        goto L17
    L22:
        throw new IllegalArgumentException("ViewStub must have a valid layoutResource");
    L24:
        throw new IllegalStateException("ViewStub must have a non-null ViewGroup viewParent");
    }

    @Override // android.view.View
    protected void onMeasure(int r3, int r4) {
        setMeasuredDimension(0, 0);
    }

    public void setInflatedId(int r3) {
        this.mInflatedId = r3;
    }

    public void setLayoutInflater(LayoutInflater r3) {
        this.mInflater = r3;
    }

    public void setLayoutResource(int r3) {
        this.mLayoutResource = r3;
    }

    public void setOnInflateListener(OnInflateListener r3) {
        this.mInflateListener = r3;
    }

    @Override // android.view.View
    public void setVisibility(int r3) {
        WeakReference<View> r4 = this.mInflatedViewRef;
        if (r4 == null) goto L10;
        View r5 = r4.get();
        if (r5 == null) goto L9;
        r5.setVisibility(r3);
        return;
    L9:
        throw new IllegalStateException("setVisibility called on un-referenced view");
    L10:
        super.setVisibility(r3);
        if (r3 != 0) goto L13;
    L16:
        inflate();
        return;
    L13:
        if (r3 == 4) goto L16;
    }

    public ViewStubCompat(@NonNull Context r3, @Nullable AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.mLayoutResource = 0;
        TypedArray r6 = r3.obtainStyledAttributes(r4, R.styleable.ViewStubCompat, r5, 0);
        this.mInflatedId = r6.getResourceId(R.styleable.ViewStubCompat_android_inflatedId, -1);
        this.mLayoutResource = r6.getResourceId(R.styleable.ViewStubCompat_android_layout, 0);
        setId(r6.getResourceId(R.styleable.ViewStubCompat_android_id, -1));
        r6.recycle();
        setVisibility(8);
        setWillNotDraw(true);
    }
}
