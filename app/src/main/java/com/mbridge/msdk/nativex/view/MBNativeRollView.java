package com.mbridge.msdk.nativex.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.mbridge.msdk.foundation.tools.v0;
import com.mbridge.msdk.out.Frame;
import com.mbridge.msdk.out.NativeListener;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class MBNativeRollView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private RollingBCView f55091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f55092b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private NativeListener.FilpListener f55093c;

    public interface a {
    }

    @SuppressLint({"NewApi"})
    public MBNativeRollView(Context r3, AttributeSet r4, int r5) {
        super(r3, r4, r5);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent r3) {
        return this.f55091a.dispatchTouchEvent(r3);
    }

    public void setData(List<Frame> r3, Context r4, String r5, a r6) {
        this.f55091a.setData(r3, r4, r5, r6);
    }

    public void setFilpListening(NativeListener.FilpListener r3) {
        if (r3 == null) goto L5;
        this.f55093c = r3;
        this.f55091a.setFilpListening(r3);
        return;
    }

    public void setFrameWidth(int r3) {
        LinearLayout.LayoutParams r4 = new LinearLayout.LayoutParams(r3, -2);
        this.f55091a.setLayoutParams(r4);
    }

    public MBNativeRollView(Context r5, AttributeSet r6) {
        super(r5, r6);
        this.f55092b = r5;
        RollingBCView r7 = new RollingBCView(r5);
        this.f55091a = r7;
        addView(r7);
        LinearLayout.LayoutParams r8 = new LinearLayout.LayoutParams((int) (((double) v0.j(r5)) * 0.9d), -2);
        this.f55091a.setLayoutParams(r8);
        setClipChildren(false);
    }

    public MBNativeRollView(Context r3) {
        this(r3, null);
    }
}
