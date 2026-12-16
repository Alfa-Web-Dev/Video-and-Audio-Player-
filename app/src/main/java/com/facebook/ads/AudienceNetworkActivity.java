package com.facebook.ads;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.view.MotionEvent;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import androidx.appcompat.app.j;
import com.facebook.ads.internal.api.AudienceNetworkActivityApi;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@SuppressLint({"MissingSuperCall"})
public class AudienceNetworkActivity extends Activity {
    private AudienceNetworkActivityApi mAudienceNetworkActivityApi;
    private final AudienceNetworkActivityApi mAudienceNetworkActivityParentApi;

    public AudienceNetworkActivity() {
        this.mAudienceNetworkActivityParentApi = new AnonymousClass1(this);
    }

    static /* synthetic */ void access$001(AudienceNetworkActivity r3, Bundle r4) {
        super.onCreate(r4);
    }

    static /* synthetic */ boolean access$1001(AudienceNetworkActivity r3, MotionEvent r4) {
        return super.onTouchEvent(r4);
    }

    static /* synthetic */ void access$101(AudienceNetworkActivity r3) {
        super.onStart();
    }

    static /* synthetic */ void access$1101(AudienceNetworkActivity r3, int r4, int r5, Intent r6) {
        super.onActivityResult(r4, r5, r6);
    }

    static /* synthetic */ void access$1201(AudienceNetworkActivity r3, String r4, FileDescriptor r5, PrintWriter r6, String[] r7) {
        super.dump(r4, r5, r6, r7);
    }

    static /* synthetic */ void access$201(AudienceNetworkActivity r3) {
        super.onPause();
    }

    static /* synthetic */ void access$301(AudienceNetworkActivity r3) {
        super.onResume();
    }

    static /* synthetic */ void access$401(AudienceNetworkActivity r3) {
        super.onStop();
    }

    static /* synthetic */ void access$501(AudienceNetworkActivity r3, Bundle r4) {
        super.onSaveInstanceState(r4);
    }

    static /* synthetic */ void access$601(AudienceNetworkActivity r3) {
        super.finish();
    }

    static /* synthetic */ void access$701(AudienceNetworkActivity r3) {
        super.onDestroy();
    }

    static /* synthetic */ void access$801(AudienceNetworkActivity r3) {
        super.onBackPressed();
    }

    static /* synthetic */ void access$901(AudienceNetworkActivity r3, Configuration r4) {
        super.onConfigurationChanged(r4);
    }

    @Override // android.app.Activity
    public void dump(String r3, @Nullable FileDescriptor r4, PrintWriter r5, @Nullable String[] r6) {
        this.mAudienceNetworkActivityApi.dump(r3, r4, r5, r6);
    }

    @Override // android.app.Activity
    public void finish() {
        this.mAudienceNetworkActivityApi.finish(0);
    }

    @Override // android.app.Activity
    protected void onActivityResult(int r3, int r4, Intent r5) {
        this.mAudienceNetworkActivityApi.onActivityResult(r3, r4, r5);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        this.mAudienceNetworkActivityApi.onBackPressed();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration r3) {
        this.mAudienceNetworkActivityApi.onConfigurationChanged(r3);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle r3) {
        AudienceNetworkActivityApi r4 = DynamicLoaderFactory.makeLoader(this).createAudienceNetworkActivity(this, this.mAudienceNetworkActivityParentApi);
        this.mAudienceNetworkActivityApi = r4;
        r4.onCreate(r3);
        if (Build.VERSION.SDK_INT > 35) goto L5;
        return;
    L5:
        if (getApplicationInfo().targetSdkVersion <= 35) goto L9;
        j.a(a.a(this), 0, new AnonymousClass2(this));
        return;
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        this.mAudienceNetworkActivityApi.onDestroy();
    }

    @Override // android.app.Activity
    public void onPause() {
        this.mAudienceNetworkActivityApi.onPause();
    }

    @Override // android.app.Activity
    public void onResume() {
        this.mAudienceNetworkActivityApi.onResume();
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle r3) {
        this.mAudienceNetworkActivityApi.onSaveInstanceState(r3);
    }

    @Override // android.app.Activity
    public void onStart() {
        this.mAudienceNetworkActivityApi.onStart();
    }

    @Override // android.app.Activity
    protected void onStop() {
        this.mAudienceNetworkActivityApi.onStop();
    }

    @Override // android.app.Activity
    public boolean onTouchEvent(MotionEvent r3) {
        return this.mAudienceNetworkActivityApi.onTouchEvent(r3);
    }
}
