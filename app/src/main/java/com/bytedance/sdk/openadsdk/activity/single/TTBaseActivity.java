package com.bytedance.sdk.openadsdk.activity.single;

import android.app.Activity;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.window.OnBackInvokedCallback;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.j;
import com.bytedance.sdk.component.utils.vpf;
import com.bytedance.sdk.openadsdk.component.reward.qam.bb;
import com.bytedance.sdk.openadsdk.utils.gow;
import com.bytedance.sdk.openadsdk.utils.hvj;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes3.dex */
public class TTBaseActivity extends Activity {
    protected boolean fj;
    private OnBackInvokedCallback lej;
    private int nf;
    protected String ouv;
    private View qam;
    private Boolean sh;

    private static class qam implements OnBackInvokedCallback {
        private final WeakReference<TTBaseActivity> qam;

        qam(TTBaseActivity r3) {
            this.qam = new WeakReference(r3);
        }

        public void onBackInvoked() {
            TTBaseActivity r3 = this.qam.get();
            if (r3 == null) goto L6;
            r3.h_();
            return;
        }
    }

    public TTBaseActivity() {
        this.fj = false;
        this.nf = 0;
        this.sh = null;
    }

    private boolean nf() {
        if (this.sh != null) goto L9;
        boolean r3 = false;
        if (com.bytedance.sdk.openadsdk.sks.jdl.qam("auto_size_opt_enable", 0) != 1) goto L7;
        r3 = true;
    L7:
        this.sh = Boolean.valueOf(r3);
    L9:
        return this.sh.booleanValue();
    }

    private void qam(boolean r3, @Nullable Configuration r4) {
        if (a_() == true) goto L5;
        return;
    L5:
        this.nf = bb.qam(this, this.qam, r4, this.nf, r3);
    }

    protected boolean a_() {
        return false;
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9oPlBC5SMSUQ8FUmAg=", "XecjnBC0", Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE);
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
    L6:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9oPlBC5SMSUQ8FUmAg=", "XOs5pwavZtKSSdJO", 178);
        return super.getResources();
    L3:
        if (nf() == false) goto L5;
        Resources r3 = super.getResources();     // Catch: Throwable -> L6
        if (r3 == null) goto L11;
        qam(r3);     // Catch: Throwable -> L6
    L11:
        return r3;
    L5:
        return super.getResources();
    }

    protected void h_() {
        onBackPressed();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration r3) {
        super.onConfigurationChanged(r3);
        qam(true, r3);
    }

    @Override // android.app.Activity
    protected void onCreate(@Nullable Bundle r3) {
        super.onCreate(r3);
        if (sh() == true) goto L5;
        return;
    L5:
        if (gow.qam() == false) goto L9;
        this.lej = new qam(this);
        j.a(g.a(this), 0, this.lej);
        return;
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        if (gow.qam() == true) goto L5;
        return;
    L5:
        if (this.lej == null) goto L9;
        androidx.appcompat.app.h.a(g.a(this), this.lej);
        this.lej = null;
        return;
    }

    @Override // android.app.Activity
    protected void onPause() {
        if (Build.VERSION.SDK_INT >= 33) goto L17;
        super.onPause();
        return;
    L17:
        super.onPause();     // Catch: IllegalArgumentException -> L6
        return;
    L6:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9oPlBC5SMSUQ8FUmAg=", "VOAdlBavbA==", 151);
        Field r3 = Activity.class.getDeclaredField("mCalled");     // Catch: Exception -> L10
        r3.setAccessible(true);     // Catch: Exception -> L10
        r3.set(this, Boolean.TRUE);     // Catch: Exception -> L10
        return;
    L10:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9oPlBC5SMSUQ8FUmAg=", "VOAdlBavbA==", 158);
    }

    @Override // android.app.Activity
    protected void onResume() {
        if (Build.VERSION.SDK_INT <= 28) goto L17;
        super.onResume();
        return;
    L17:
        super.onResume();     // Catch: IllegalArgumentException -> L6
        return;
    L6:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9oPlBC5SMSUQ8FUmAg=", "VOAfkBCpZMI=", 129);
        vpf.qam("TTBaseActivity", "super.onResume() run fail", e);
        Field r3 = Activity.class.getDeclaredField("mCalled");     // Catch: Exception -> L10
        r3.setAccessible(true);     // Catch: Exception -> L10
        r3.set(this, Boolean.TRUE);     // Catch: Exception -> L10
        return;
    L10:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9oPlBC5SMSUQ8FUmAg=", "VOAfkBCpZMI=", 136);
        vpf.qam("TTBaseActivity", "onResume set mCalled fail", e);
    }

    protected void qz() {
    L8:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9oPlBC5SMSUQ8FUmAg=", "Xec1uCqJQJbSbtZPhzyvLF7i", 245);
        return;
    L3:
        if (hvj.nf() == true) goto L5;
        return;
    L5:
        if (Build.VERSION.SDK_INT < 29) goto L15;
        h.a(getWindow().getDecorView(), false);     // Catch: Throwable -> L8
        return;
    }

    @Override // android.app.Activity
    public void setContentView(View r3) {
        super.setContentView(r3);
        if (a_() == false) goto L6;
        this.qam = r3;
        qam(false, null);
        return;
    }

    protected boolean sh() {
        return false;
    }

    private void qam(Resources r4) {
        if (r4 == null) goto L9;
        DisplayMetrics r3 = Resources.getSystem().getDisplayMetrics();
        DisplayMetrics r5 = r4.getDisplayMetrics();
        if (qam(r5, r3) == true) goto L7;
        return;
    L7:
        r5.density = r3.density;
        r5.scaledDensity = r3.scaledDensity;
        r5.densityDpi = r3.densityDpi;
        Configuration r6 = r4.getConfiguration();
        r6.densityDpi = r3.densityDpi;
        r4.updateConfiguration(r6, r5);
        return;
    }

    private boolean qam(DisplayMetrics r3, DisplayMetrics r4) {
        if (r3 == null) goto L12;
        if (r4 != null) goto L5;
        return false;
    L5:
        if (r3.density == r4.density) goto L7;
        return true;
    L7:
        if (r3.scaledDensity == r4.scaledDensity) goto L9;
        return true;
    L9:
        if (r3.densityDpi == r4.densityDpi) goto L17;
        return true;
    L17:
        return false;
    L12:
        return false;
    }
}
