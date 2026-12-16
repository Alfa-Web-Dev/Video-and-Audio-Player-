package org.chromium.net;

import android.accounts.AccountManagerCallback;
import android.accounts.AccountManagerFuture;
import android.accounts.AuthenticatorException;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import internal.J.N;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
@VisibleForTesting
final class zzl implements AccountManagerCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zzm f98665a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ HttpNegotiateAuthenticator f98666b;

    public zzl(HttpNegotiateAuthenticator r3, zzm r4) {
        Objects.requireNonNull(r3);
        this.f98666b = r3;
        this.f98665a = r4;
    }

    static /* bridge */ /* synthetic */ zzm a(zzl r3) {
        return r3.f98665a;
    }

    @Override // android.accounts.AccountManagerCallback
    public final void run(AccountManagerFuture r4) {
        Bundle r5 = (Bundle) r4.getResult();     // Catch: IOException -> L9 AuthenticatorException -> L11 Throwable -> L13
        if (r5.containsKey("intent") == false) goto L7;
        Context r6 = org.chromium.base.zze.a();
        org.chromium.base.zze.c(r6, new zzk(this, r6), new IntentFilter("android.accounts.LOGIN_ACCOUNTS_CHANGED"));
        return;
    L7:
        HttpNegotiateAuthenticator.m446$$Nest$mprocessResult(this.f98666b, r5, this.f98665a);
        return;
    L13:
        e = move-exception;
        Log.w("cn_net_auth", "ERR_UNEXPECTED: Error while attempting to obtain a token.", e);
        N.M0s8NeYn(this.f98665a.f98667a, -9, null);
    }
}
