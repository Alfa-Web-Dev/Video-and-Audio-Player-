package org.chromium.net;

import android.accounts.AccountManager;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Process;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import internal.J.N;
import internal.org.jni_zero.CalledByNative;
import java.util.Locale;
import org.chromium.base.ApplicationStatus;
import org.chromium.base.ThreadUtils;

/* JADX INFO: loaded from: classes7.dex */
public class HttpNegotiateAuthenticator {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final String TAG = "net_auth";
    private final String mAccountType;
    private Bundle mSpnegoContext;

    /* JADX INFO: renamed from: -$$Nest$mprocessResult, reason: not valid java name */
    static /* bridge */ /* synthetic */ void m446$$Nest$mprocessResult(HttpNegotiateAuthenticator r3, Bundle r4, zzm r5) {
        r3.processResult(r4, r5);
    }

    static {
    }

    protected HttpNegotiateAuthenticator(String r3) {
        this.mAccountType = r3;
    }

    @CalledByNative
    @VisibleForTesting
    static HttpNegotiateAuthenticator create(String r3) {
        return new HttpNegotiateAuthenticator(r3);
    }

    private void processResult(Bundle r5, zzm r6) {
        this.mSpnegoContext = r5.getBundle(HttpNegotiateConstants.KEY_SPNEGO_CONTEXT);
        int r3 = -9;
        switch(r5.getInt(HttpNegotiateConstants.KEY_SPNEGO_RESULT, 1)) {
            case 0: goto L13;
            case 1: goto L14;
            case 2: goto L12;
            case 3: goto L11;
            case 4: goto L10;
            case 5: goto L9;
            case 6: goto L8;
            case 7: goto L7;
            case 8: goto L6;
            case 9: goto L5;
            default: goto L14;
        };
    L5:
        r3 = NetError.ERR_MALFORMED_IDENTITY;
        goto L14
    L6:
        r3 = NetError.ERR_UNDOCUMENTED_SECURITY_LIBRARY_STATUS;
        goto L14
    L7:
        r3 = NetError.ERR_MISSING_AUTH_CREDENTIALS;
        goto L14
    L8:
        r3 = NetError.ERR_UNSUPPORTED_AUTH_SCHEME;
        goto L14
    L9:
        r3 = NetError.ERR_INVALID_AUTH_CREDENTIALS;
        goto L14
    L10:
        r3 = NetError.ERR_INVALID_RESPONSE;
        goto L14
    L11:
        r3 = NetError.ERR_UNEXPECTED_SECURITY_LIBRARY_STATUS;
        goto L14
    L12:
        r3 = -3;
        goto L14
    L13:
        r3 = 0;
    L14:
        N.M0s8NeYn(r6.f98667a, r3, r5.getString("authtoken"));
    }

    private void requestTokenWithActivity(Context r10, Activity r11, zzm r12, String[] r13) {
        if (lacksPermission(r10, "android.permission.GET_ACCOUNTS", false) == false) goto L6;
        Log.e("cn_net_auth", String.format(Locale.US, "ERR_MISCONFIGURED_AUTH_ENVIRONMENT: %s permission not granted. Aborting authentication", new Object[]{"android.permission.GET_ACCOUNTS"}));
        N.M0s8NeYn(r12.f98667a, NetError.ERR_MISCONFIGURED_AUTH_ENVIRONMENT, null);
        return;
    L6:
        r12.f98668b.getAuthTokenByFeatures(this.mAccountType, r12.f98670d, r13, r11, null, r12.f98669c, new zzl(this, r12), new Handler(ThreadUtils.a().getLooper()));
    }

    private void requestTokenWithoutActivity(Context r4, zzm r5, String[] r6) {
        if (lacksPermission(r4, "android.permission.GET_ACCOUNTS", true) == false) goto L6;
        Log.e("cn_net_auth", "ERR_MISCONFIGURED_AUTH_ENVIRONMENT: GET_ACCOUNTS permission not granted. Aborting authentication.");
        N.M0s8NeYn(r5.f98667a, NetError.ERR_MISCONFIGURED_AUTH_ENVIRONMENT, null);
        return;
    L6:
        r5.f98668b.getAccountsByTypeAndFeatures(this.mAccountType, r6, new zzj(this, r5), new Handler(ThreadUtils.a().getLooper()));
    }

    @CalledByNative
    @VisibleForTesting
    void getNextAuthToken(long r9, String r11, String r12, boolean r13) {
        Context r3 = org.chromium.base.zze.a();
        String[] r4 = {HttpNegotiateConstants.SPNEGO_FEATURE};
        Bundle r6 = new Bundle();
        if (r12 == null) goto L5;
        r6.putString(HttpNegotiateConstants.KEY_INCOMING_AUTH_TOKEN, r12);
    L5:
        Bundle r14 = this.mSpnegoContext;
        if (r14 == null) goto L8;
        r6.putBundle(HttpNegotiateConstants.KEY_SPNEGO_CONTEXT, r14);
    L8:
        r6.putBoolean(HttpNegotiateConstants.KEY_CAN_DELEGATE, r13);
        zzm r5 = new zzm(r9, AccountManager.get(r3), r6, HttpNegotiateConstants.SPNEGO_TOKEN_TYPE_BASE.concat(String.valueOf(r11)));
        int r10 = ApplicationStatus.f97585e;
        requestTokenWithoutActivity(r3, r5, r4);
    }

    @VisibleForTesting
    boolean lacksPermission(Context r3, String r4, boolean r5) {
        if (r5 == false) goto L6;
        return false;
    L6:
        if (r3.checkPermission(r4, Process.myPid(), Process.myUid()) == 0) goto L9;
        return true;
    L9:
        return false;
    }
}
