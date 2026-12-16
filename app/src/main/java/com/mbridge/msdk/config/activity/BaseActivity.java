package com.mbridge.msdk.config.activity;

import android.app.Activity;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.tools.f1;
import com.mbridge.msdk.foundation.tools.q0;

/* JADX INFO: loaded from: classes5.dex */
public class BaseActivity extends Activity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    a f51795a;

    public BaseActivity() {
    }

    private void a() {
    L6:
        e = move-exception;
        q0.b("BaseActivity", e.getMessage());
        return;
    L3:
        if (getIntent().getIntExtra("155", 0) != 1) goto L8;
        f1.a(getWindow());     // Catch: Exception -> L6
        f1.d(getWindow());     // Catch: Exception -> L6
        f1.c(getWindow());     // Catch: Exception -> L6
        return;
    L8:
        f1.b(getWindow());     // Catch: Exception -> L6
        f1.c(getWindow());     // Catch: Exception -> L6
    }

    private void b() {
        if (getIntent().getIntExtra("154", 0) != 1) goto L6;
        getWindow().setBackgroundDrawable(new ColorDrawable(Color.parseColor("#80000000")));
        return;
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        a r3 = this.f51795a;
        if (r3 != null) goto L5;
        return;
    L5:
        r3.a("onBackPressed");
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration r3) {
        super.onConfigurationChanged(r3);
    }

    @Override // android.app.Activity
    protected void onCreate(@Nullable Bundle r3) {
        super.onCreate(r3);
        b();
        a();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        a r3 = this.f51795a;
        if (r3 != null) goto L5;
        return;
    L5:
        r3.a("onDestroy");
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        a r3 = this.f51795a;
        if (r3 != null) goto L5;
        return;
    L5:
        r3.a("onPause");
    }

    @Override // android.app.Activity
    protected void onRestart() {
        super.onRestart();
        a r3 = this.f51795a;
        if (r3 != null) goto L5;
        return;
    L5:
        r3.a("onReStart");
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        a r3 = this.f51795a;
        if (r3 != null) goto L5;
        return;
    L5:
        r3.a("onResume");
        c.n().a(this);
        if (getIntent().getIntExtra("155", 0) != 1) goto L9;
        f1.a(getWindow());
        return;
    L9:
        f1.b(getWindow());
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        a r3 = this.f51795a;
        if (r3 != null) goto L5;
        return;
    L5:
        r3.a("onStart");
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        a r3 = this.f51795a;
        if (r3 != null) goto L5;
        return;
    L5:
        r3.a("onStop");
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean r3) {
        super.onWindowFocusChanged(r3);
        if (getIntent().getIntExtra("155", 0) != 1) goto L6;
        f1.a(getWindow());
        return;
    L6:
        f1.b(getWindow());
    }
}
