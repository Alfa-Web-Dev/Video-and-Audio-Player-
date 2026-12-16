package com.google.android.gms.common.api.internal;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import androidx.media3.common.C;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;

/* JADX INFO: loaded from: classes3.dex */
final class zax implements zabv {
    private final Context zaa;
    private final zaaz zab;
    private final Looper zac;
    private final zabd zad;
    private final zabd zae;
    private final Map zaf;
    private final Set zag;

    @Nullable
    private final Api.Client zah;

    @Nullable
    private Bundle zai;

    @Nullable
    private ConnectionResult zaj;

    @Nullable
    private ConnectionResult zak;
    private boolean zal;
    private final Lock zam;
    private int zan;

    private zax(Context r15, zaaz r16, Lock r17, Looper r18, GoogleApiAvailabilityLight r19, Map r20, Map r21, ClientSettings r22, Api.AbstractClientBuilder r23, @Nullable Api.Client r24, ArrayList r25, ArrayList r26, Map r27, Map r28) {
        this.zag = Collections.newSetFromMap(new WeakHashMap());
        byte[] r3 = null;
        this.zaj = null;
        this.zak = null;
        this.zal = false;
        this.zan = 0;
        this.zaa = r15;
        this.zab = r16;
        this.zam = r17;
        this.zac = r18;
        this.zah = r24;
        this.zad = new zabd(r15, r16, r17, r18, r19, r21, null, r28, null, r26, new zav(this, r3));
        this.zae = new zabd(r15, r16, r17, r18, r19, r20, r22, r27, r23, r25, new zaw(this, r3));
        ArrayMap r110 = new ArrayMap();
        Iterator r4 = r21.keySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        r110.put((Api.AnyClientKey) r4.next(), this.zad);
        goto L4
    L6:
        Iterator r5 = r20.keySet().iterator();
    L8:
        if (r5.hasNext() == false) goto L10;
        r110.put((Api.AnyClientKey) r5.next(), this.zae);
        goto L8
    L10:
        this.zaf = Collections.unmodifiableMap(r110);
    }

    private final void zaA() {
        Set r3 = this.zag;
        Iterator r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        ((SignInConnectionListener) r4.next()).onComplete();
        goto L4
    L6:
        r3.clear();
    }

    private final boolean zaB() {
        ConnectionResult r3 = this.zak;
        if (r3 != null) goto L5;
        return false;
    L5:
        if (r3.getErrorCode() != 4) goto L10;
        return true;
    L10:
        return false;
    }

    private final boolean zaC(BaseImplementation.ApiMethodImpl r3) {
        zabd r4 = (zabd) this.zaf.get(r3.getClientKey());
        Preconditions.checkNotNull(r4, "GoogleApiClient is not configured to use the API required for this call.");
        return r4.equals(this.zae);
    }

    @Nullable
    private final PendingIntent zaD() {
        Api.Client r3 = this.zah;
        if (r3 != null) goto L7;
        return null;
    L7:
        return com.google.android.gms.internal.base.zak.zaa(this.zaa, System.identityHashCode(this.zab), r3.getSignInIntent(), com.google.android.gms.internal.base.zak.zaa | C.BUFFER_FLAG_FIRST_SAMPLE);
    }

    private static boolean zaE(@Nullable ConnectionResult r3) {
        if (r3 != null) goto L4;
        return false;
    L4:
        if (r3.isSuccess() == false) goto L9;
        return true;
    L9:
        return false;
    }

    public static zax zaa(Context r15, zaaz r16, Lock r17, Looper r18, GoogleApiAvailabilityLight r19, Map r20, ClientSettings r21, Map r22, Api.AbstractClientBuilder r23, ArrayList r24) {
        ArrayMap r6 = new ArrayMap();
        ArrayMap r7 = new ArrayMap();
        Iterator r3 = r20.entrySet().iterator();
        Api.Client r10 = null;
    L4:
        if (r3.hasNext() == false) goto L12;
        Map.Entry r4 = (Map.Entry) r3.next();
        Api.Client r5 = (Api.Client) r4.getValue();
        if (true != r5.providesSignIn()) goto L9;
        r10 = r5;
    L9:
        if (r5.requiresSignIn() == true) goto L10;
        r7.put((Api.AnyClientKey) r4.getKey(), r5);
        goto L4
    L10:
        r6.put((Api.AnyClientKey) r4.getKey(), r5);
        goto L4
    L12:
        Preconditions.checkState(!r6.isEmpty(), "CompositeGoogleApiClient should not be used without any APIs that require sign-in.");
        ArrayMap r13 = new ArrayMap();
        ArrayMap r14 = new ArrayMap();
        Iterator r8 = r22.keySet().iterator();
    L14:
        if (r8.hasNext() == false) goto L23;
        Api r9 = (Api) r8.next();
        Api.AnyClientKey r11 = r9.zac();
        if (r6.containsKey(r11) == true) goto L17;
        if (r7.containsKey(r11) == false) goto L22;
        r14.put(r9, (Boolean) r22.get(r9));
        goto L14
    L22:
        throw new IllegalStateException("Each API in the isOptionalMap must have a corresponding client in the clients map.");
    L17:
        r13.put(r9, (Boolean) r22.get(r9));
        goto L14
    L23:
        ArrayList r12 = new ArrayList();
        ArrayList r110 = new ArrayList();
        int r25 = r24.size();
        int r26 = 0;
    L24:
        if (r26 >= r25) goto L35;
        zas r27 = (zas) r24.get(r26);
        Api r28 = r27.zaa;
        if (r13.containsKey(r28) == false) goto L29;
        r12.add(r27);
    L31:
        r26 = r26 + 1;
        goto L24
    L29:
        if (r14.containsKey(r28) == false) goto L33;
        r110.add(r27);
        goto L31
    L33:
        throw new IllegalStateException("Each ClientCallbacks must have a corresponding API in the isOptionalMap");
    L35:
        return new zax(r15, r16, r17, r18, r19, r6, r7, r21, r23, r10, r12, r110, r13, r14);
    }

    private final void zaz(ConnectionResult r3) {
        int r4 = this.zan;
        if (r4 != 1) goto L5;
    L8:
        zaA();
    L9:
        this.zan = 0;
        return;
    L5:
        if (r4 == 2) goto L7;
        Log.wtf("CompositeGAC", "Attempted to call failure callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new Exception());
        goto L9
    L7:
        this.zab.zab(r3);
        goto L8
    }

    @Override // com.google.android.gms.common.api.internal.zabv
    public final BaseImplementation.ApiMethodImpl zab(@NonNull BaseImplementation.ApiMethodImpl r5) {
        if (zaC(r5) == true) goto L5;
        this.zad.zab(r5);
        return r5;
    L5:
        if (zaB() == false) goto L8;
        r5.setFailedResult(new Status(4, null, zaD()));
        return r5;
    L8:
        this.zae.zab(r5);
        return r5;
    }

    @Override // com.google.android.gms.common.api.internal.zabv
    public final BaseImplementation.ApiMethodImpl zac(@NonNull BaseImplementation.ApiMethodImpl r5) {
        if (zaC(r5) == false) goto L11;
        if (zaB() == false) goto L9;
        r5.setFailedResult(new Status(4, null, zaD()));
        return r5;
    L9:
        return this.zae.zac(r5);
    L11:
        return this.zad.zac(r5);
    }

    @Override // com.google.android.gms.common.api.internal.zabv
    @Nullable
    public final ConnectionResult zad(@NonNull Api r3) {
        Object r4 = this.zaf.get(r3.zac());
        zabd r5 = this.zae;
        if (Objects.equal(r4, r5) == false) goto L11;
        if (zaB() == false) goto L9;
        return new ConnectionResult(4, zaD());
    L9:
        return r5.zad(r3);
    L11:
        return this.zad.zad(r3);
    }

    @Override // com.google.android.gms.common.api.internal.zabv
    public final void zae() {
        this.zan = 2;
        this.zal = false;
        this.zak = null;
        this.zaj = null;
        this.zad.zae();
        this.zae.zae();
    }

    @Override // com.google.android.gms.common.api.internal.zabv
    public final ConnectionResult zaf() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.common.api.internal.zabv
    public final ConnectionResult zag(long r3, @NonNull TimeUnit r4) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.common.api.internal.zabv
    public final void zah() {
        this.zak = null;
        this.zaj = null;
        this.zan = 0;
        this.zad.zah();
        this.zae.zah();
        zaA();
    }

    @Override // com.google.android.gms.common.api.internal.zabv
    public final boolean zai() {
        this.zam.lock();
        boolean r3 = false;
        if (this.zad.zai() == true) goto L6;
    L14:
        this.zam.unlock();
        return r3;
    L6:
        if (this.zae.zai() == false) goto L8;
    L11:
        r3 = true;
        goto L14
    L8:
        if (zaB() == true) goto L11;
        if (this.zan != 1) goto L14;
    L12:
        th = move-exception;
        this.zam.unlock();
        throw th;
    }

    @Override // com.google.android.gms.common.api.internal.zabv
    public final boolean zaj() {
        this.zam.lock();
        if (this.zan != 2) goto L7;
        boolean r3 = true;
    L8:
        this.zam.unlock();
        return r3;
    L7:
        r3 = false;
    L10:
        th = move-exception;
        this.zam.unlock();
        throw th;
    }

    @Override // com.google.android.gms.common.api.internal.zabv
    public final boolean zak(SignInConnectionListener r4) {
        this.zam.lock();
        boolean r3 = false;
        if (zaj() == false) goto L6;
    L10:
        zabd r5 = this.zae;     // Catch: Throwable -> L8
        if (r5.zai() == true) goto L16;
        this.zag.add(r4);     // Catch: Throwable -> L8
        r3 = true;
        if (this.zan != 0) goto L15;
        this.zan = 1;     // Catch: Throwable -> L8
    L15:
        this.zak = null;     // Catch: Throwable -> L8
        r5.zae();     // Catch: Throwable -> L8
    L16:
        this.zam.unlock();
        return r3;
    L6:
        if (zai() == false) goto L16;
    L8:
        th = move-exception;
        this.zam.unlock();
        throw th;
    }

    @Override // com.google.android.gms.common.api.internal.zabv
    public final void zal() {
        this.zad.zal();
        this.zae.zal();
    }

    @Override // com.google.android.gms.common.api.internal.zabv
    public final void zam() {
        this.zam.lock();
        boolean r3 = zaj();     // Catch: Throwable -> L6
        this.zae.zah();     // Catch: Throwable -> L6
        this.zak = new ConnectionResult(4);     // Catch: Throwable -> L6
        if (r3 == false) goto L8;
        new com.google.android.gms.internal.base.zao(this.zac).post(new zau(this));     // Catch: Throwable -> L6
    L9:
        this.zam.unlock();
        return;
    L8:
        zaA();     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        this.zam.unlock();
        throw th;
    }

    @Override // com.google.android.gms.common.api.internal.zabv
    public final void zan(String r5, @Nullable FileDescriptor r6, PrintWriter r7, @Nullable String[] r8) {
        r7.append(r5).append("authClient").println(":");
        String r3 = String.valueOf(r5);
        this.zae.zan(r3.concat("  "), r6, r7, r8);
        r7.append(r5).append("anonClient").println(":");
        String r9 = String.valueOf(r5);
        this.zad.zan(r9.concat("  "), r6, r7, r8);
    }

    final /* synthetic */ void zao() {
        if (zaE(this.zaj) == false) goto L27;
        if (zaE(this.zak) == false) goto L7;
    L17:
        int r3 = this.zan;
        if (r3 != 1) goto L20;
    L23:
        zaA();
    L24:
        this.zan = 0;
        return;
    L20:
        if (r3 == 2) goto L22;
        Log.wtf("CompositeGAC", "Attempted to call success callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new AssertionError());
        goto L24
    L22:
        ((zaaz) Preconditions.checkNotNull(this.zab)).zaa(this.zai);
        goto L23
    L7:
        if (zaB() == true) goto L17;
        ConnectionResult r4 = this.zak;
        if (r4 != null) goto L12;
        return;
    L12:
        if (this.zan != 1) goto L15;
        zaA();
        return;
    L15:
        zaz(r4);
        this.zad.zah();
        return;
    L27:
        if (this.zaj != null) goto L29;
    L33:
        ConnectionResult r5 = this.zaj;
        if (r5 == null) goto L43;
        ConnectionResult r6 = this.zak;
        if (r6 == null) goto L44;
        zabd r7 = this.zae;
        zabd r8 = this.zad;
        if (r7.zaf >= r8.zaf) goto L40;
        r5 = r6;
    L40:
        zaz(r5);
        return;
    L44:
        return;
    L43:
        return;
    L29:
        if (zaE(this.zak) == false) goto L33;
        this.zae.zah();
        zaz((ConnectionResult) Preconditions.checkNotNull(this.zaj));
    }

    final /* synthetic */ void zap(int r3, boolean r4) {
        this.zab.zac(r3, r4);
        this.zak = null;
        this.zaj = null;
    }

    final /* synthetic */ void zaq(Bundle r3) {
        Bundle r4 = this.zai;
        if (r4 != null) goto L6;
        this.zai = r3;
        return;
    L6:
        if (r3 == null) goto L9;
        r4.putAll(r3);
        return;
    }

    final /* synthetic */ zabd zar() {
        return this.zad;
    }

    final /* synthetic */ zabd zas() {
        return this.zae;
    }

    final /* synthetic */ void zat(ConnectionResult r3) {
        this.zaj = r3;
    }

    final /* synthetic */ ConnectionResult zau() {
        return this.zak;
    }

    final /* synthetic */ void zav(ConnectionResult r3) {
        this.zak = r3;
    }

    final /* synthetic */ boolean zaw() {
        return this.zal;
    }

    final /* synthetic */ void zax(boolean r3) {
        this.zal = r3;
    }

    final /* synthetic */ Lock zay() {
        return this.zam;
    }
}
