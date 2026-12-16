package com.mbridge.msdk.video.module.listener.impl;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.m0;
import com.mbridge.msdk.foundation.tools.q0;

/* JADX INFO: loaded from: classes5.dex */
public class e implements com.mbridge.msdk.foundation.same.image.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected ImageView f57911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CampaignEx f57912b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f57913c;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f57914a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e f57915b;

        a(e r3, String r4) {
            this.f57915b = r3;
            this.f57914a = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.mbridge.msdk.foundation.db.n r3 = com.mbridge.msdk.foundation.db.n.a(com.mbridge.msdk.foundation.db.g.a(com.mbridge.msdk.foundation.controller.c.n().d()));     // Catch: Exception -> L6
            if (e.a(this.f57915b) != null) goto L8;
            q0.a("ImageLoaderListener", "campaign is null");     // Catch: Exception -> L6
            return;
        L8:
            com.mbridge.msdk.foundation.entity.n r4 = new com.mbridge.msdk.foundation.entity.n();     // Catch: Exception -> L6
            r4.j("2000044");     // Catch: Exception -> L6
            r4.c(m0.s(com.mbridge.msdk.foundation.controller.c.n().d()));     // Catch: Exception -> L6
            r4.b(e.a(this.f57915b).getId());     // Catch: Exception -> L6
            r4.i(e.a(this.f57915b).getImageUrl());     // Catch: Exception -> L6
            r4.n(e.a(this.f57915b).getRequestId());     // Catch: Exception -> L6
            r4.o(e.a(this.f57915b).getRequestIdNotice());     // Catch: Exception -> L6
            r4.u(e.b(this.f57915b));     // Catch: Exception -> L6
            r4.m(this.f57914a);     // Catch: Exception -> L6
            r3.a(r4);     // Catch: Exception -> L6
            return;
        L6:
            e = move-exception;
            e.printStackTrace();
        }
    }

    public e(ImageView r3) {
        this.f57911a = r3;
    }

    static /* synthetic */ CampaignEx a(e r3) {
        return r3.f57912b;
    }

    static /* synthetic */ String b(e r3) {
        return r3.f57913c;
    }

    @Override // com.mbridge.msdk.foundation.same.image.c
    public void onFailedLoad(String r3, String r4) {
        a r5 = new a(this, r3);
        if (com.mbridge.msdk.foundation.controller.d.a().e() == false) goto L5;
        com.mbridge.msdk.foundation.same.threadpool.a.b().execute(r5);
    L6:
        q0.b("ImageLoaderListener", "desc:" + r3);
        return;
    L5:
        r5.run();
        goto L6
    }

    @Override // com.mbridge.msdk.foundation.same.image.c
    public void onSuccessLoad(Bitmap r3, String r4) {
        if (r3 != null) goto L8;
        q0.b("ImageLoaderListener", "bitmap=null");     // Catch: Throwable -> L5
        return;
    L8:
        if (this.f57911a != null) goto L10;
        return;
    L10:
        if (r3.isRecycled() == true) goto L19;
        this.f57911a.setImageBitmap(r3);     // Catch: Throwable -> L5
        this.f57911a.setVisibility(0);     // Catch: Throwable -> L5
        return;
    L19:
        return;
    L5:
        th = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L20;
        th.printStackTrace();
        return;
    }

    public e(ImageView r3, CampaignEx r4, String r5) {
        this.f57911a = r3;
        this.f57912b = r4;
        this.f57913c = r5;
    }
}
