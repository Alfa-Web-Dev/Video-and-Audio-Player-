package com.malmstein.fenster.gestures;

import android.content.Context;
import android.media.AudioManager;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: loaded from: classes5.dex */
public class GestureControllerCustomView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int f50572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f50573b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected AudioManager f50574c;

    public GestureControllerCustomView(Context r3, AttributeSet r4) {
        super(r3, r4);
        this.f50574c = (AudioManager) getContext().getSystemService("audio");
        this.f50572a = getContext().getResources().getDisplayMetrics().widthPixels;
        this.f50573b = getContext().getResources().getDisplayMetrics().heightPixels;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        setClickable(true);
        setFocusable(true);
    }
}
