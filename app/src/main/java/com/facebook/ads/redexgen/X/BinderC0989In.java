package com.facebook.ads.redexgen.X;

import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.support.customtabs.ICustomTabsCallback;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.In, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class BinderC0989In extends ICustomTabsCallback.Stub {
    public Handler A00;
    public final /* synthetic */ IX A01;
    public final /* synthetic */ AbstractC0990Io A02;

    public BinderC0989In(AbstractC0990Io r3, IX r4) {
        this.A02 = r3;
        this.A01 = r4;
        this.A00 = new Handler(Looper.getMainLooper());
    }

    @Override // android.support.customtabs.ICustomTabsCallback
    public final void extraCallback(String r3, Bundle r4) throws RemoteException {
        if (this.A01 != null) goto L5;
        return;
    L5:
        this.A00.post(new RunnableC0981If(this, r3, r4));
    }

    @Override // android.support.customtabs.ICustomTabsCallback
    public final Bundle extraCallbackWithResult(String r3, Bundle r4) throws RemoteException {
        if (this.A01 != null) goto L7;
        return null;
    L7:
        return this.A01.A00(r3, r4);
    }

    @Override // android.support.customtabs.ICustomTabsCallback
    public final void onActivityLayout(int r10, int r11, int r12, int r13, int r14, Bundle r15) throws RemoteException {
        if (this.A01 != null) goto L5;
        return;
    L5:
        this.A00.post(new RunnableC0987Il(this, r10, r11, r12, r13, r14, r15));
    }

    @Override // android.support.customtabs.ICustomTabsCallback
    public final void onActivityResized(int r3, int r4, Bundle r5) throws RemoteException {
        if (this.A01 != null) goto L5;
        return;
    L5:
        this.A00.post(new RunnableC0985Ij(this, r3, r4, r5));
    }

    @Override // android.support.customtabs.ICustomTabsCallback
    public final void onMessageChannelReady(Bundle r3) throws RemoteException {
        if (this.A01 != null) goto L5;
        return;
    L5:
        this.A00.post(new RunnableC0982Ig(this, r3));
    }

    @Override // android.support.customtabs.ICustomTabsCallback
    public final void onMinimized(Bundle r3) throws RemoteException {
        if (this.A01 != null) goto L5;
        return;
    L5:
        this.A00.post(new RunnableC0988Im(this, r3));
    }

    @Override // android.support.customtabs.ICustomTabsCallback
    public final void onNavigationEvent(int r3, Bundle r4) {
        if (this.A01 != null) goto L5;
        return;
    L5:
        this.A00.post(new RunnableC0980Ie(this, r3, r4));
    }

    @Override // android.support.customtabs.ICustomTabsCallback
    public final void onPostMessage(String r3, Bundle r4) throws RemoteException {
        if (this.A01 != null) goto L5;
        return;
    L5:
        this.A00.post(new RunnableC0983Ih(this, r3, r4));
    }

    @Override // android.support.customtabs.ICustomTabsCallback
    public final void onRelationshipValidationResult(int r8, Uri r9, boolean r10, Bundle r11) throws RemoteException {
        if (this.A01 != null) goto L5;
        return;
    L5:
        this.A00.post(new RunnableC0984Ii(this, r8, r9, r10, r11));
    }

    @Override // android.support.customtabs.ICustomTabsCallback
    public final void onUnminimized(Bundle r3) throws RemoteException {
        if (this.A01 != null) goto L5;
        return;
    L5:
        this.A00.post(new RunnableC0979Id(this, r3));
    }

    @Override // android.support.customtabs.ICustomTabsCallback
    public final void onWarmupCompleted(Bundle r3) throws RemoteException {
        if (this.A01 != null) goto L5;
        return;
    L5:
        this.A00.post(new RunnableC0986Ik(this, r3));
    }
}
