package org.chromium.net;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.ProxyInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.RequiresApi;
import internal.J.N;
import internal.org.chromium.build.annotations.UsedByReflection;
import internal.org.jni_zero.CalledByNative;
import java.util.Locale;
import java.util.Objects;
import org.chromium.base.TraceEvent;

/* JADX INFO: loaded from: classes7.dex */
@UsedByReflection
public class ProxyChangeListener {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final String TAG = "ProxyChangeListener";
    private Delegate mDelegate;
    private final Handler mHandler;
    private final Looper mLooper;
    private long mNativePtr;
    private ProxyReceiver mProxyReceiver;
    private BroadcastReceiver mRealProxyReceiver;

    public interface Delegate {
        void proxySettingsChanged();
    }

    @UsedByReflection
    private class ProxyReceiver extends BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ProxyChangeListener f97697a;

        /* synthetic */ ProxyReceiver(ProxyChangeListener r3, ProxyChangeListenerIA r4) {
            Objects.requireNonNull(r3);
            this.f97697a = r3;
        }

        @Override // android.content.BroadcastReceiver
        @UsedByReflection
        public void onReceive(Context r3, final Intent r4) {
            TraceEvent r5 = TraceEvent.a("ProxyChangeListener.ProxyReceiver#onReceive", null);
            org.chromium.net.internal.zzc.a("Net.ProxyChangeListener.ReflectedCall", false);     // Catch: Throwable -> L7
            if ("android.intent.action.PROXY_CHANGE".equals(r4.getAction()) == false) goto L9;
            ProxyChangeListener.m458$$Nest$mrunOnThread(this.f97697a, new ProxyChangeListener$ProxyReceiver$$ExternalSyntheticLambda0(this, r4));     // Catch: Throwable -> L7
        L9:
            if (r5 == null) goto L22;
            r5.close();
            return;
        L22:
            return;
        L7:
            th = move-exception;
            if (r5 != null) goto L18;
        L17:
            throw th;
        L18:
            r5.close();     // Catch: Throwable -> L15
        L15:
            th = move-exception;
            th.addSuppressed(th);
            goto L17
        }
    }

    public static /* synthetic */ void $r8$lambda$1ajjE_T8oiQtw5JSS_TLvqrydMQ(ProxyChangeListener r3, Intent r4) {
        r3.lambda$updateProxyConfigFromConnectivityManager$0(r4);
    }

    public static /* synthetic */ void $r8$lambda$llQwtSXgBEhkrQBy23QOVgZhfWg(ProxyChangeListener r3, Delegate r4) {
        r3.lambda$setDelegateForTesting$0(r4);
    }

    /* JADX INFO: renamed from: -$$Nest$mproxySettingsChanged, reason: not valid java name */
    static /* bridge */ /* synthetic */ void m457$$Nest$mproxySettingsChanged(ProxyChangeListener r3, zzaa r4) {
        r3.proxySettingsChanged(r4);
    }

    /* JADX INFO: renamed from: -$$Nest$mrunOnThread, reason: not valid java name */
    static /* bridge */ /* synthetic */ void m458$$Nest$mrunOnThread(ProxyChangeListener r3, Runnable r4) {
        r3.runOnThread(r4);
    }

    /* JADX INFO: renamed from: -$$Nest$smextractNewProxy, reason: not valid java name */
    static /* bridge */ /* synthetic */ zzaa m459$$Nest$smextractNewProxy(Intent r3) {
        return extractNewProxy(r3);
    }

    static {
    }

    private ProxyChangeListener() {
        Looper r3 = Looper.myLooper();
        this.mLooper = r3;
        this.mHandler = new Handler(r3);
    }

    private void assertOnThread() {
    }

    @CalledByNative
    public static ProxyChangeListener create() {
        return new ProxyChangeListener();
    }

    private static zzaa extractNewProxy(Intent r3) {
        zzaa r4 = null;
        TraceEvent r5 = TraceEvent.a("ProxyChangeListener#extractNewProxy", null);
        Bundle r6 = r3.getExtras();     // Catch: Throwable -> L10
        if (r6 == null) goto L7;
        r4 = zzaa.a((ProxyInfo) r6.get("android.intent.extra.PROXY_INFO"));     // Catch: Throwable -> L10
    L7:
        if (r5 == null) goto L9;
        r5.close();
    L9:
        return r4;
    L10:
        th = move-exception;
        if (r5 != null) goto L19;
    L16:
        throw th;
    L19:
        r5.close();     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        th.addSuppressed(th);
        goto L16
    }

    @CalledByNative
    public static String getProperty(String r3) {
        return System.getProperty(r3);
    }

    @RequiresApi(23)
    private zzaa getProxyConfig(Intent r8) {
        zzaa r3 = null;
        TraceEvent r4 = TraceEvent.a("ProxyChangeListener#getProxyConfig", null);
        zzaa r5 = zzaa.a(((ConnectivityManager) org.chromium.base.zze.a().getSystemService("connectivity")).getDefaultProxy());     // Catch: Throwable -> L6
        if (r5 != null) goto L9;
        r3 = zzaa.f98641e;     // Catch: Throwable -> L6
    L20:
        if (r4 == null) goto L22;
        r4.close();
    L22:
        return r3;
    L9:
        if (Build.VERSION.SDK_INT >= 29) goto L11;
    L19:
        r3 = r5;
        goto L20
    L11:
        if (r5.f98642a.equals("localhost") == false) goto L19;
        if (r5.f98643b != (-1)) goto L19;
        zzaa r9 = extractNewProxy(r8);     // Catch: Throwable -> L6
        Log.i("cn_ProxyChangeListener", String.format(Locale.US, "configFromConnectivityManager = %s, configFromIntent = %s", new Object[]{r5, r9}));     // Catch: Throwable -> L6
        if (r9 == null) goto L20;
        r3 = new zzaa(r9.f98642a, r9.f98643b, r5.f98644c, r5.f98645d);     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        if (r4 != null) goto L30;
    L28:
        throw th;
    L30:
        r4.close();     // Catch: Throwable -> L26
    L26:
        th = move-exception;
        th.addSuppressed(th);
        goto L28
    }

    private /* synthetic */ void lambda$setDelegateForTesting$0(Delegate r3) {
        this.mDelegate = r3;
    }

    private /* synthetic */ void lambda$updateProxyConfigFromConnectivityManager$0(Intent r3) {
        proxySettingsChanged(getProxyConfig(r3));
    }

    private boolean onThread() {
        if (this.mLooper != Looper.myLooper()) goto L6;
        return true;
    L6:
        return false;
    }

    private void proxySettingsChanged(zzaa r9) {
        TraceEvent r3 = TraceEvent.a("ProxyChangeListener#proxySettingsChanged", null);
        Delegate r4 = this.mDelegate;     // Catch: Throwable -> L6
        if (r4 == null) goto L8;
        r4.proxySettingsChanged();     // Catch: Throwable -> L6
    L8:
        long r5 = this.mNativePtr;     // Catch: Throwable -> L6
        if (r5 == 0) goto L14;
        if (r9 == null) goto L13;
        N.MyoFZt$2(r5, r9.f98642a, r9.f98643b, r9.f98644c, r9.f98645d);     // Catch: Throwable -> L6
        goto L14
    L13:
        N.MCIk73GZ(r5);     // Catch: Throwable -> L6
    L14:
        if (r3 == null) goto L26;
        r3.close();
        return;
    L26:
        return;
    L6:
        th = move-exception;
        if (r3 == null) goto L27;
        r3.close();     // Catch: Throwable -> L20
        throw th;
    L20:
        th = move-exception;
        th.addSuppressed(th);
        throw th;
    L27:
        throw th;
    }

    private void registerBroadcastReceiver() {
        long r3 = SystemClock.elapsedRealtimeNanos();
        IntentFilter r4 = new IntentFilter();
        r4.addAction("android.intent.action.PROXY_CHANGE");
        this.mProxyReceiver = new ProxyReceiver(this, null);
        if (org.chromium.base.zze.f() == true) goto L5;
        org.chromium.base.zze.b(org.chromium.base.zze.a(), this.mProxyReceiver, new IntentFilter());
    L5:
        this.mRealProxyReceiver = new zzz(this);
        org.chromium.base.zze.c(org.chromium.base.zze.a(), this.mRealProxyReceiver, r4);
        org.chromium.net.internal.zzc.b("Net.ProxyChangeListener.RegistrationTime", (SystemClock.elapsedRealtimeNanos() - r3) / 1000, 1, 1000000, 50);
    }

    private void runOnThread(Runnable r3) {
        if (onThread() == false) goto L6;
        r3.run();
        return;
    L6:
        this.mHandler.post(r3);
    }

    private void unregisterBroadcastReceiver() {
        org.chromium.base.zze.a().unregisterReceiver(this.mProxyReceiver);
        BroadcastReceiver r3 = this.mRealProxyReceiver;
        if (r3 == null) goto L5;
        org.chromium.base.zze.a().unregisterReceiver(r3);
    L5:
        this.mProxyReceiver = null;
        this.mRealProxyReceiver = null;
    }

    public void setDelegateForTesting(Delegate r3) {
        this.mDelegate = r3;
    }

    @CalledByNative
    public void start(long r3) {
        TraceEvent r4 = TraceEvent.a("ProxyChangeListener.start", null);
        this.mNativePtr = r3;     // Catch: Throwable -> L7
        registerBroadcastReceiver();     // Catch: Throwable -> L7
        if (r4 == null) goto L18;
        r4.close();
        return;
    L18:
        return;
    L7:
        th = move-exception;
        if (r4 != null) goto L16;
    L13:
        throw th;
    L16:
        r4.close();     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        th.addSuppressed(th);
        goto L13
    }

    @CalledByNative
    public void stop() {
        this.mNativePtr = 0;
        unregisterBroadcastReceiver();
    }

    @RequiresApi(23)
    void updateProxyConfigFromConnectivityManager(final Intent r3) {
        runOnThread(new ProxyChangeListener$$ExternalSyntheticLambda0(this, r3));
    }
}
