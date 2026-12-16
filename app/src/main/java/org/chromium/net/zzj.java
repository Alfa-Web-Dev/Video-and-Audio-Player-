package org.chromium.net;

import android.accounts.Account;
import android.accounts.AccountManagerCallback;
import android.accounts.AccountManagerFuture;
import android.accounts.AuthenticatorException;
import android.os.Handler;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import internal.J.N;
import java.io.IOException;
import java.util.Locale;
import java.util.Objects;
import org.chromium.base.ThreadUtils;

/* JADX INFO: loaded from: classes7.dex */
@VisibleForTesting
final class zzj implements AccountManagerCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zzm f98661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ HttpNegotiateAuthenticator f98662b;

    public zzj(HttpNegotiateAuthenticator r3, zzm r4) {
        Objects.requireNonNull(r3);
        this.f98662b = r3;
        this.f98661a = r4;
    }

    @Override // android.accounts.AccountManagerCallback
    public final void run(AccountManagerFuture r11) {
        Account[] r12 = (Account[]) r11.getResult();     // Catch: IOException -> L18 AuthenticatorException -> L20 Throwable -> L22
        int r3 = r12.length;
        if (r3 != 0) goto L9;
        Log.w("cn_net_auth", "ERR_MISSING_AUTH_CREDENTIALS: No account provided for the kerberos authentication. Please verify the configuration policies and that the CONTACTS runtime permission is granted. ");
        N.M0s8NeYn(this.f98661a.f98667a, NetError.ERR_MISSING_AUTH_CREDENTIALS, null);
        return;
    L9:
        if (r3 <= 1) goto L12;
        Integer r13 = Integer.valueOf(r3);
        Log.w("cn_net_auth", String.format(Locale.US, "ERR_MISSING_AUTH_CREDENTIALS: Found %d accounts eligible for the kerberos authentication. Please fix the configuration by providing a single account.", new Object[]{r13}));
        N.M0s8NeYn(this.f98661a.f98667a, NetError.ERR_MISSING_AUTH_CREDENTIALS, null);
        return;
    L12:
        HttpNegotiateAuthenticator r4 = this.f98662b;
        if (r4.lacksPermission(org.chromium.base.zze.a(), "android.permission.USE_CREDENTIALS", true) == false) goto L16;
        Log.e("cn_net_auth", "ERR_MISCONFIGURED_AUTH_ENVIRONMENT: USE_CREDENTIALS permission not granted. Aborting authentication.");
        N.M0s8NeYn(this.f98661a.f98667a, NetError.ERR_MISCONFIGURED_AUTH_ENVIRONMENT, null);
        return;
    L16:
        zzm r5 = this.f98661a;
        Account r6 = r12[0];
        r5.f98671e = r6;
        r5.f98668b.getAuthToken(r6, r5.f98670d, r5.f98669c, true, new zzl(r4, r5), new Handler(ThreadUtils.a().getLooper()));
        return;
    L22:
        e = move-exception;
        Log.w("cn_net_auth", "ERR_UNEXPECTED: Error while attempting to retrieve accounts.", e);
        N.M0s8NeYn(this.f98661a.f98667a, -9, null);
    }
}
