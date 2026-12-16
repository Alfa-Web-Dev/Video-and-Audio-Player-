package com.bykv.vk.openvk.qam.qam.qam.wc;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.SurfaceHolder;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes2.dex */
public class sh extends TextureView implements TextureView.SurfaceTextureListener, nf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private qam f25968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private nf.qam f25969b;

    public sh(Context r3) {
        this(r3, null);
    }

    @Override // com.bykv.vk.openvk.qam.qam.qam.wc.nf
    public void a(qam r3) {
        this.f25968a = r3;
        setSurfaceTextureListener(this);
    }

    @Override // com.bykv.vk.openvk.qam.qam.qam.wc.nf
    public SurfaceHolder getHolder() {
        return null;
    }

    @Override // com.bykv.vk.openvk.qam.qam.qam.wc.nf
    public View getView() {
        return this;
    }

    @Override // android.view.TextureView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOUE7Un1YVE01ieB6ktTA==", "aN0fkA24bNW0T89JmQOlHlLrOg==", "VOAJkBe9as+FTvFPgxyXIVXqIoI=", 69);
    }

    @Override // android.view.TextureView, android.view.View
    protected void onSizeChanged(int r3, int r4, int r5, int r6) {
        super.onSizeChanged(r3, r4, r5, r6);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture r3, int r4, int r5) {
        qam r6 = this.f25968a;
        if (r6 == null) goto L6;
        r6.qam(r3, r4, r5);
        return;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture r3) {
        qam r4 = this.f25968a;
        if (r4 != null) goto L5;
        return false;
    L5:
        return r4.qam(r3);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture r3, int r4, int r5) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture r3) {
        qam r4 = this.f25968a;
        if (r4 == null) goto L6;
        r4.nf(r3);
        return;
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int r5) {
        super.onWindowVisibilityChanged(r5);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOUE7Un1YVE01ieB6ktTA==", "aN0fkA24bNW0T89JmQOlHlLrOg==", "VOAanA24ZtC2Q8RUjhisIU/3Dp0Csm7ChA==", 129);
    }

    @Override // com.bykv.vk.openvk.qam.qam.qam.wc.nf
    public void qam(int r3, int r4) {
        ViewGroup.LayoutParams r5 = getLayoutParams();
        r5.height = r4;
        r5.width = r3;
        setLayoutParams(r5);
    }

    @Override // android.view.View
    public void setBackground(Drawable r3) {
    }

    @Override // android.view.TextureView, android.view.View
    public void setBackgroundDrawable(Drawable r3) {
    }

    public void setWindowVisibilityChangedListener(nf.qam r3) {
        this.f25969b = r3;
    }

    public sh(Context r3, AttributeSet r4) {
        super(r3, r4);
    }
}
