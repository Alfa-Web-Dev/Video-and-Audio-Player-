package com.bytedance.sdk.openadsdk.activity.single;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes3.dex */
public class TTBaseLandingPageActivity extends TTBaseActivity {
    private long nf;
    private long qam;

    public TTBaseLandingPageActivity() {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        long r3 = this.qam;
        if (r3 <= 0) goto L6;
        com.bytedance.sdk.openadsdk.utils.jdl.qam(r3);
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        if (this.nf <= 0) goto L6;
        this.qam += SystemClock.elapsedRealtime() - this.nf;
        this.nf = 0;
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (com.bytedance.sdk.openadsdk.utils.jdl.lej() == false) goto L6;
        this.nf = SystemClock.elapsedRealtime();
        return;
    }
}
