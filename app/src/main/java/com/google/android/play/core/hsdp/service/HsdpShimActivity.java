package com.google.android.play.core.hsdp.service;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import android.view.Window;
import android.view.WindowManager;
import androidx.activity.n;
import com.google.android.play.core.hsdp.R;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class HsdpShimActivity extends Activity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f34352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f34353b;

    public HsdpShimActivity() {
        this.f34352a = null;
        this.f34353b = false;
    }

    static /* bridge */ /* synthetic */ void a(HsdpShimActivity r3, String r4) {
        r3.f34352a = null;
    }

    static /* bridge */ /* synthetic */ void b(HsdpShimActivity r3, boolean r4) {
        r3.f34353b = r4;
    }

    static /* bridge */ /* synthetic */ boolean c(HsdpShimActivity r3) {
        return r3.f34353b;
    }

    private final void d(boolean r20) {
        if (isFinishing() == false) goto L50;
        Log.w("HsdpShimActivity", "Activity is finishing, ignoring safeShowServiceBasedHsdp.");
        return;
    L50:
        IBinder r8 = getWindow().getDecorView().getWindowToken();     // Catch: Exception -> L9
        if (r8 != null) goto L11;
        Log.e("HsdpShimActivity", "windowToken is null, finishing shim activity.");     // Catch: Exception -> L9
        finish();     // Catch: Exception -> L9
        return;
    L11:
        Intent r3 = getIntent();     // Catch: Exception -> L9
        if (r3 != null) goto L16;
        Log.e("HsdpShimActivity", "Missing required extras in showServiceBasedHsdp, finishing shim activity.");     // Catch: Exception -> L9
        finish();     // Catch: Exception -> L9
        return;
    L16:
        String r6 = r3.getStringExtra("target_package_name");     // Catch: Exception -> L9
        String r7 = r3.getStringExtra("referrer");     // Catch: Exception -> L9
        String r9 = r3.getStringExtra("deeplink_url");     // Catch: Exception -> L9
        if (r6 == null) goto L44;
        if (r7 == null) goto L44;
        if (r9 == null) goto L44;
        zzr r5 = zzs.a(HsdpDeepLinkServiceFactory.createHsdpServiceIntent(), this);     // Catch: Exception -> L9
        if (r20 == false) goto L24;
    L31:
        this.f34352a = r6;     // Catch: Exception -> L9
        this.f34353b = false;     // Catch: Exception -> L9
        boolean r11 = r3.getBooleanExtra("auto_trigger", false);     // Catch: Exception -> L9
        long r13 = r3.getLongExtra("request_timestamp_ms", 0);     // Catch: Exception -> L9
        byte[] r16 = r3.getByteArrayExtra("config_proto_bytes");     // Catch: Exception -> L9
        Bundle r4 = r3.getBundleExtra("extra_query_params_bundle");     // Catch: Exception -> L9
        if (r4 == null) goto L41;
        HashMap r10 = new HashMap();     // Catch: Exception -> L9
        Iterator<String> r12 = r4.keySet().iterator();     // Catch: Exception -> L9
    L35:
        if (r12.hasNext() == false) goto L42;
        String r15 = r12.next();     // Catch: Exception -> L9
        String r17 = r4.getString(r15);     // Catch: Exception -> L9
        if (r17 != null) goto L39;
        String r14 = "";
    L40:
        r10.put(r15, r14);     // Catch: Exception -> L9
        goto L35
    L39:
        r14 = r17;
    L42:
        r5.b(r6, r9, r8, zza.c(this), zza.b(this), r11, r20, r13, new zzbp(this, r6, r7, r10), r16);     // Catch: Exception -> L9
        return;
    L41:
        r10 = null;
        goto L42
    L24:
        if (r6.equals(this.f34352a) == false) goto L31;
        if (r5.zzg(r6) == false) goto L31;
        if (Log.isLoggable("HsdpShimActivity", 4) == false) goto L54;
        Log.i("HsdpShimActivity", "HSDP is already showing for " + r6 + ", ignore.");     // Catch: Exception -> L9
        return;
    L54:
        return;
    L44:
        Log.e("HsdpShimActivity", "Missing required extras in showServiceBasedHsdp, finishing shim activity.");     // Catch: Exception -> L9
        finish();     // Catch: Exception -> L9
        return;
    L9:
        e = move-exception;
        Log.e("HsdpShimActivity", "Failed to show service based HSDP, finishing shim activity.", e);
        this.f34352a = null;
        this.f34353b = false;
        finish();
    }

    private static boolean e(Intent r3) {
        if (r3 != null) goto L4;
        return false;
    L4:
        if (r3.getStringExtra("target_package_name") != null) goto L6;
        return false;
    L6:
        if (r3.getStringExtra("referrer") != null) goto L8;
        return false;
    L8:
        if (r3.getStringExtra("deeplink_url") == null) goto L15;
        return true;
    L15:
        return false;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Log.i("HsdpShimActivity", "shim activity onAttachedToWindow");
        if (isFinishing() == false) goto L6;
        Log.w("HsdpShimActivity", "Activity is finishing, ignoring onAttachedToWindow.");
        return;
    L6:
        d(false);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration r3) {
        super.onConfigurationChanged(r3);
        Log.i("HsdpShimActivity", "shim activity onConfigurationChanged");
        if (isFinishing() == false) goto L6;
        Log.w("HsdpShimActivity", "Activity is finishing, ignoring onConfigurationChanged.");
        return;
    L6:
        d(true);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle r4) {
        super.onCreate(r4);
        if (e(getIntent()) == true) goto L15;
        Log.e("HsdpShimActivity", "Missing required intent extras in onCreate, finishing shim activity.");
        finish();
        return;
    L15:
        setContentView(R.layout.hsdp_shim_activity);     // Catch: Exception -> L10
        Window r5 = getWindow();     // Catch: Exception -> L10
        r5.setLayout(-1, -1);     // Catch: Exception -> L10
        if (Build.VERSION.SDK_INT < 28) goto L12;
        WindowManager.LayoutParams r3 = r5.getAttributes();     // Catch: Exception -> L10
        n.a(r3, 1);     // Catch: Exception -> L10
        r5.setAttributes(r3);     // Catch: Exception -> L10
        return;
    L12:
        return;
    L10:
        e = move-exception;
        Log.e("HsdpShimActivity", "Failed to initialize window in onCreate, finishing shim activity.", e);
        finish();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        Log.i("HsdpShimActivity", "shim activity onDestroy");
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent r3) {
        super.onNewIntent(r3);
        Log.i("HsdpShimActivity", "shim activity onNewIntent");
        if (isFinishing() == false) goto L7;
        Log.w("HsdpShimActivity", "Activity is finishing, ignoring onNewIntent.");
        return;
    L7:
        if (e(r3) == true) goto L10;
        Log.w("HsdpShimActivity", "Received intent without required extras in onNewIntent, finishing shim activity.");
        finish();
        return;
    L10:
        setIntent(r3);
        d(false);
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        Log.i("HsdpShimActivity", "shim activity onPause");
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        Log.i("HsdpShimActivity", "shim activity onResume");
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        Log.i("HsdpShimActivity", "shim activity onStart");
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        Log.i("HsdpShimActivity", "shim activity onStop");
    }
}
