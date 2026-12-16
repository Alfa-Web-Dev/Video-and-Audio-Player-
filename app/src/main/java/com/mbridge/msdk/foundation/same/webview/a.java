package com.mbridge.msdk.foundation.same.webview;

import android.webkit.DownloadListener;
import com.mbridge.msdk.foundation.entity.CampaignEx;

/* JADX INFO: loaded from: classes5.dex */
public class a implements DownloadListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f54076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CampaignEx f54077b;

    public a(CampaignEx r3) {
        this.f54077b = r3;
    }

    public void a(String r3) {
        this.f54076a = r3;
    }

    @Override // android.webkit.DownloadListener
    public void onDownloadStart(String r3, String r4, String r5, String r6, long r7) {
    }
}
