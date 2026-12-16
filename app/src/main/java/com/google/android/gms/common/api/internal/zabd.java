package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.Preconditions;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;

/* JADX INFO: loaded from: classes3.dex */
public final class zabd implements zabv, zat {
    final Map zaa;
    final Map zab;

    @Nullable
    final ClientSettings zac;
    final Map zad;

    @Nullable
    final Api.AbstractClientBuilder zae;
    int zaf;
    final zaaz zag;
    final zabu zah;
    private final Lock zai;
    private final Condition zaj;
    private final Context zak;
    private final GoogleApiAvailabilityLight zal;
    private final zabc zam;
    private volatile zaba zan;

    @Nullable
    private ConnectionResult zao;

    public zabd(Context r3, zaaz r4, Lock r5, Looper r6, GoogleApiAvailabilityLight r7, Map r8, @Nullable ClientSettings r9, Map r10, @Nullable Api.AbstractClientBuilder r11, ArrayList r12, zabu r13) {
        this.zab = new HashMap();
        this.zao = null;
        this.zak = r3;
        this.zai = r5;
        this.zal = r7;
        this.zaa = r8;
        this.zac = r9;
        this.zad = r10;
        this.zae = r11;
        this.zag = r4;
        this.zah = r13;
        int r14 = r12.size();
        int r15 = 0;
    L3:
        if (r15 >= r14) goto L5;
        ((zas) r12.get(r15)).zaa(this);
        r15 = r15 + 1;
        goto L3
    L5:
        this.zam = new zabc(this, r6);
        this.zaj = r5.newCondition();
        this.zan = new zaas(this);
    }

    @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
    public final void onConnected(@Nullable Bundle r3) {
        this.zai.lock();
        this.zan.zaf(r3);     // Catch: Throwable -> L6
        this.zai.unlock();
        return;
    L6:
        th = move-exception;
        this.zai.unlock();
        throw th;
    }

    @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
    public final void onConnectionSuspended(int r3) {
        this.zai.lock();
        this.zan.zah(r3);     // Catch: Throwable -> L6
        this.zai.unlock();
        return;
    L6:
        th = move-exception;
        this.zai.unlock();
        throw th;
    }

    @Override // com.google.android.gms.common.api.internal.zat
    public final void zaa(@NonNull ConnectionResult r3, @NonNull Api r4, boolean r5) {
        this.zai.lock();
        this.zan.zag(r3, r4, r5);     // Catch: Throwable -> L6
        this.zai.unlock();
        return;
    L6:
        th = move-exception;
        this.zai.unlock();
        throw th;
    }

    @Override // com.google.android.gms.common.api.internal.zabv
    public final BaseImplementation.ApiMethodImpl zab(@NonNull BaseImplementation.ApiMethodImpl r3) {
        r3.zak();
        this.zan.zab(r3);
        return r3;
    }

    @Override // com.google.android.gms.common.api.internal.zabv
    public final BaseImplementation.ApiMethodImpl zac(@NonNull BaseImplementation.ApiMethodImpl r3) {
        r3.zak();
        return this.zan.zac(r3);
    }

    @Override // com.google.android.gms.common.api.internal.zabv
    @Nullable
    public final ConnectionResult zad(@NonNull Api r3) {
        Map r4 = this.zaa;
        Api.AnyClientKey r5 = r3.zac();
        if (r4.containsKey(r5) == true) goto L5;
        return null;
    L5:
        if (((Api.Client) r4.get(r5)).isConnected() == true) goto L7;
        Map r6 = this.zab;
        if (r6.containsKey(r5) == true) goto L11;
        return null;
    L11:
        return (ConnectionResult) r6.get(r5);
    L7:
        return ConnectionResult.RESULT_SUCCESS;
    }

    @Override // com.google.android.gms.common.api.internal.zabv
    public final void zae() {
        this.zan.zae();
    }

    @Override // com.google.android.gms.common.api.internal.zabv
    public final ConnectionResult zaf() {
        zae();
    L4:
        if ((this.zan instanceof zaar) == false) goto L10;
        this.zaj.await();     // Catch: InterruptedException -> L7
    L7:
        Thread.currentThread().interrupt();
        return new ConnectionResult(15, null);
    L10:
        if ((this.zan instanceof zaag) == true) goto L12;
        ConnectionResult r3 = this.zao;
        if (r3 == null) goto L17;
        return r3;
    L17:
        return new ConnectionResult(13, null);
    L12:
        return ConnectionResult.RESULT_SUCCESS;
    }

    @Override // com.google.android.gms.common.api.internal.zabv
    public final ConnectionResult zag(long r4, TimeUnit r6) {
        zae();
        long r5 = r6.toNanos(r4);
    L4:
        if ((this.zan instanceof zaar) == false) goto L14;
        if (r5 <= 0) goto L7;
        r5 = this.zaj.awaitNanos(r5);     // Catch: InterruptedException -> L11
    L11:
        Thread.currentThread().interrupt();
        return new ConnectionResult(15, null);
    L7:
        zah();     // Catch: InterruptedException -> L11
        return new ConnectionResult(14, null);
    L14:
        if ((this.zan instanceof zaag) == true) goto L16;
        ConnectionResult r7 = this.zao;
        if (r7 == null) goto L21;
        return r7;
    L21:
        return new ConnectionResult(13, null);
    L16:
        return ConnectionResult.RESULT_SUCCESS;
    }

    @Override // com.google.android.gms.common.api.internal.zabv
    public final void zah() {
        if (this.zan.zad() == false) goto L6;
        this.zab.clear();
        return;
    }

    @Override // com.google.android.gms.common.api.internal.zabv
    public final boolean zai() {
        return this.zan instanceof zaag;
    }

    @Override // com.google.android.gms.common.api.internal.zabv
    public final boolean zaj() {
        return this.zan instanceof zaar;
    }

    @Override // com.google.android.gms.common.api.internal.zabv
    public final boolean zak(SignInConnectionListener r3) {
        return false;
    }

    @Override // com.google.android.gms.common.api.internal.zabv
    public final void zal() {
        if ((this.zan instanceof zaag) == false) goto L6;
        ((zaag) this.zan).zai();
        return;
    }

    @Override // com.google.android.gms.common.api.internal.zabv
    public final void zam() {
    }

    @Override // com.google.android.gms.common.api.internal.zabv
    public final void zan(String r6, @Nullable FileDescriptor r7, PrintWriter r8, @Nullable String[] r9) {
        r8.append(r6).append("mState=").println(this.zan);
        Iterator r3 = this.zad.keySet().iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        String r4 = String.valueOf(r6);
        Api r5 = (Api) r3.next();
        r8.append(r6).append(r5.zad()).println(":");
        ((Api.Client) Preconditions.checkNotNull((Api.Client) this.zaa.get(r5.zac()))).dump(r4.concat("  "), r7, r8, r9);
        goto L4
    }

    final void zao() {
        Lock r6 = this.zai;
        r6.lock();
        zabd r3 = this;
        r3.zan = new zaar(r3, this.zac, this.zad, this.zal, this.zae, r6, this.zak);     // Catch: Throwable -> L8
        r3.zan.zaa();     // Catch: Throwable -> L8
        r3.zaj.signalAll();     // Catch: Throwable -> L8
        r3.zai.unlock();
        return;
    L8:
        th = th;
    L12:
        r3.zai.unlock();
        throw th;
    L10:
        th = th;
        r3 = this;
        goto L12
    }

    final void zap() {
        this.zai.lock();
        this.zag.zad();     // Catch: Throwable -> L6
        this.zan = new zaag(this);     // Catch: Throwable -> L6
        this.zan.zaa();     // Catch: Throwable -> L6
        this.zaj.signalAll();     // Catch: Throwable -> L6
        this.zai.unlock();
        return;
    L6:
        th = move-exception;
        this.zai.unlock();
        throw th;
    }

    final void zaq(@Nullable ConnectionResult r3) {
        this.zai.lock();
        this.zao = r3;     // Catch: Throwable -> L6
        this.zan = new zaas(this);     // Catch: Throwable -> L6
        this.zan.zaa();     // Catch: Throwable -> L6
        this.zaj.signalAll();     // Catch: Throwable -> L6
        this.zai.unlock();
        return;
    L6:
        th = move-exception;
        this.zai.unlock();
        throw th;
    }

    final void zar(zabb r3) {
        zabc r4 = this.zam;
        r4.sendMessage(r4.obtainMessage(1, r3));
    }

    final void zas(RuntimeException r3) {
        zabc r4 = this.zam;
        r4.sendMessage(r4.obtainMessage(2, r3));
    }

    final /* synthetic */ Lock zat() {
        return this.zai;
    }

    final /* synthetic */ zaba zau() {
        return this.zan;
    }
}
