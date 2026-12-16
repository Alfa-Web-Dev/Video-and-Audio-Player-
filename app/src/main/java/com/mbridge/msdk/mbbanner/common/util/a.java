package com.mbridge.msdk.mbbanner.common.util;

import android.os.Handler;
import android.os.Looper;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.tools.q0;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f54585c = "a";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f54586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f54587b;

    /* JADX INFO: renamed from: com.mbridge.msdk.mbbanner.common.util.a$a, reason: collision with other inner class name */
    class RunnableC0273a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.mbbanner.common.listener.b f54588a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f54589b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ CampaignUnit f54590c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ a f54591d;

        RunnableC0273a(a r3, com.mbridge.msdk.mbbanner.common.listener.b r4, String r5, CampaignUnit r6) {
            this.f54591d = r3;
            this.f54588a = r4;
            this.f54589b = r5;
            this.f54590c = r6;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.mbridge.msdk.mbbanner.common.listener.b r3 = this.f54588a;
            if (r3 == null) goto L6;
            r3.a(this.f54589b, this.f54590c, a.a(this.f54591d));
            return;
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.mbbanner.common.listener.b f54592a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.foundation.error.b f54593b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a f54594c;

        b(a r3, com.mbridge.msdk.mbbanner.common.listener.b r4, com.mbridge.msdk.foundation.error.b r5) {
            this.f54594c = r3;
            this.f54592a = r4;
            this.f54593b = r5;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f54592a == null) goto L6;
            this.f54593b.a(a.a(this.f54594c));
            this.f54592a.a(this.f54593b);
            return;
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.mbbanner.common.listener.b f54595a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f54596b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f54597c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ a f54598d;

        c(a r3, com.mbridge.msdk.mbbanner.common.listener.b r4, String r5, int r6) {
            this.f54598d = r3;
            this.f54595a = r4;
            this.f54596b = r5;
            this.f54597c = r6;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.mbridge.msdk.mbbanner.common.listener.b r3 = this.f54595a;
            if (r3 == null) goto L6;
            r3.a(this.f54596b, this.f54597c, a.a(this.f54598d));
            return;
        }
    }

    class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.mbbanner.common.listener.b f54599a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.foundation.error.b f54600b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a f54601c;

        d(a r3, com.mbridge.msdk.mbbanner.common.listener.b r4, com.mbridge.msdk.foundation.error.b r5) {
            this.f54601c = r3;
            this.f54599a = r4;
            this.f54600b = r5;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f54599a == null) goto L6;
            this.f54600b.a(a.a(this.f54601c));
            this.f54599a.b(this.f54600b);
            return;
        }
    }

    static {
    }

    public a() {
        this.f54586a = new Handler(Looper.getMainLooper());
    }

    static /* synthetic */ boolean a(a r3) {
        return r3.f54587b;
    }

    public void b(com.mbridge.msdk.mbbanner.common.listener.b r4, com.mbridge.msdk.foundation.error.b r5) {
        q0.b(f54585c, "postResourceFail unitId=" + r5);
        this.f54586a.post(new d(this, r4, r5));
    }

    public void a(boolean r3) {
        this.f54587b = r3;
    }

    public void a(com.mbridge.msdk.mbbanner.common.listener.b r4, CampaignUnit r5, String r6) {
        q0.b(f54585c, "postCampaignSuccess unitId=" + r6);
        this.f54586a.post(new RunnableC0273a(this, r4, r6, r5));
    }

    public void a(com.mbridge.msdk.mbbanner.common.listener.b r3, com.mbridge.msdk.foundation.error.b r4) {
        this.f54586a.post(new b(this, r3, r4));
    }

    public void a(com.mbridge.msdk.mbbanner.common.listener.b r4, String r5, int r6) {
        q0.b(f54585c, "postResourceSuccess unitId=" + r5);
        this.f54586a.post(new c(this, r4, r5, r6));
    }
}
