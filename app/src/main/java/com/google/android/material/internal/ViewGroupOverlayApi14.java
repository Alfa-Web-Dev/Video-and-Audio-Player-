package com.google.android.material.internal;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
class ViewGroupOverlayApi14 extends ViewOverlayApi14 implements ViewGroupOverlayImpl {
    ViewGroupOverlayApi14(Context r3, ViewGroup r4, View r5) {
        super(r3, r4, r5);
    }

    static ViewGroupOverlayApi14 createFrom(ViewGroup r3) {
        return (ViewGroupOverlayApi14) ViewOverlayApi14.createFrom(r3);
    }

    @Override // com.google.android.material.internal.ViewGroupOverlayImpl
    public void add(@NonNull View r3) {
        this.overlayViewGroup.add(r3);
    }

    @Override // com.google.android.material.internal.ViewGroupOverlayImpl
    public void remove(@NonNull View r3) {
        this.overlayViewGroup.remove(r3);
    }
}
