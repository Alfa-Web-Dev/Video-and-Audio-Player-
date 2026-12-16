package com.mbridge.msdk.mbnative.cache;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.db.e;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.out.Campaign;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class a extends b<String, List<Campaign>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e f54665a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f54666b;

    /* JADX INFO: renamed from: com.mbridge.msdk.mbnative.cache.a$a, reason: collision with other inner class name */
    class RunnableC0276a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f54667a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f54668b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a f54669c;

        RunnableC0276a(a r3, List r4, String r5) {
            this.f54669c = r3;
            this.f54667a = r4;
            this.f54668b = r5;
        }

        @Override // java.lang.Runnable
        public void run() {
            int r3 = 0;
        L4:
            if (r3 >= this.f54667a.size()) goto L6;
            CampaignEx r4 = (CampaignEx) this.f54667a.get(r3);
            r4.setCacheLevel(1);
            a.a(this.f54669c).a(r4, this.f54668b, 1);
            r3 = r3 + 1;
            goto L4
        }
    }

    public a(int r3) {
        this.f54666b = r3;
        this.f54665a = e.a(g.a(com.mbridge.msdk.foundation.controller.c.n().d()));
    }

    static /* synthetic */ e a(a r3) {
        return r3.f54665a;
    }

    @Override // com.mbridge.msdk.mbnative.cache.b
    public /* bridge */ /* synthetic */ List<Campaign> b(String r3, int r4) {
        return b2(r3, r4);
    }

    @Override // com.mbridge.msdk.mbnative.cache.b
    public /* bridge */ /* synthetic */ void a(String r3, List<Campaign> r4) {
        a2(r3, r4);
    }

    /* JADX INFO: renamed from: b, reason: avoid collision after fix types in other method */
    public List<Campaign> b2(String r4, int r5) {
        List<CampaignEx> r6 = this.f54665a.a(r4, r5, 2, this.f54666b);
        if (r6 != null) goto L6;
        return null;
    L6:
        if (a(r6, 2) == false) goto L9;
        this.f54665a.a(r4, 2, this.f54666b);
        return null;
    L9:
        ArrayList r7 = new ArrayList();
        r7.addAll(r6);
        return r7;
    }

    @Override // com.mbridge.msdk.mbnative.cache.b
    public /* bridge */ /* synthetic */ void a(String r3, List<Campaign> r4, String r5) {
        a2(r3, r4, r5);
    }

    @Override // com.mbridge.msdk.mbnative.cache.b
    public /* bridge */ /* synthetic */ List<Campaign> a(String r3, int r4) {
        return a2(r3, r4);
    }

    public void a(List<CampaignEx> r5, String r6) {
        int r3 = 0;
    L4:
        if (r3 >= r5.size()) goto L6;
        CampaignEx r4 = r5.get(r3);
        r4.setCacheLevel(2);
        this.f54665a.a(r4, r6, 1);
        r3 = r3 + 1;
        goto L4
    }

    public boolean a(List<CampaignEx> r8, int r9) {
        if (r8 != null) goto L5;
    L16:
        return false;
    L5:
        if (r8.size() <= 0) goto L16;
        long r3 = System.currentTimeMillis();
        long r4 = r8.get(0).getTimestamp();
        if (r9 != 1) goto L9;
        long r5 = a();
    L14:
        if ((r3 - r4) <= r5) goto L16;
        return true;
    L9:
        if (r9 == 2) goto L11;
        r5 = 0;
        goto L14
    L11:
        r5 = b();
        goto L14
    }

    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
    public void a2(String r6, List<Campaign> r7) {
        if (TextUtils.isEmpty(r6) == true) goto L11;
        if (r7 != null) goto L6;
        return;
    L6:
        if (r7.size() <= 0) goto L14;
        int r3 = 0;
        this.f54665a.a(r6, 1, this.f54666b, false);
        this.f54665a.a(r6, 2, this.f54666b, false);
    L9:
        if (r3 >= r7.size()) goto L15;
        CampaignEx r4 = (CampaignEx) r7.get(r3);
        r4.setCacheLevel(1);
        this.f54665a.a(r4, r6, 1);
        r3 = r3 + 1;
        goto L9
    L15:
        return;
    L14:
        return;
    }

    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
    public void a2(String r4, List<Campaign> r5, String r6) {
        boolean r7 = !TextUtils.isEmpty(r6);
        if (TextUtils.isEmpty(r4) == true) goto L9;
        if (r5 != null) goto L6;
        return;
    L6:
        if (r5.size() <= 0) goto L11;
        this.f54665a.a(r4, 1, this.f54666b, r7);
        this.f54665a.a(r4, 2, this.f54666b, r7);
        com.mbridge.msdk.foundation.same.threadpool.a.b().execute(new RunnableC0276a(this, r5, r4));
        return;
    L11:
        return;
    }

    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
    public List<Campaign> a2(String r4, int r5) {
        List<CampaignEx> r6 = this.f54665a.a(r4, r5, 1, this.f54666b);
        if (r6 != null) goto L6;
        return null;
    L6:
        if (a(r6, 1) == false) goto L9;
        a(r6, r4);
        return null;
    L9:
        ArrayList r7 = new ArrayList();
        r7.addAll(r6);
        return r7;
    }

    @Override // com.mbridge.msdk.mbnative.cache.b
    public void a(String r8, Campaign r9, String r10) {
        boolean r5 = !TextUtils.isEmpty(r10);
        if (r9 != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r8) == true) goto L16;
        CampaignEx r11 = (CampaignEx) r9;     // Catch: Exception -> L10
        if (this.f54665a.a(r11.getId(), r11.getTab(), r8, r11.getCacheLevel(), r11.getType(), r5) == false) goto L17;
        this.f54665a.a(r11.getId(), r8, r11.getCacheLevel(), this.f54666b, r5);     // Catch: Exception -> L10
        return;
    L17:
        return;
    L10:
        e = move-exception;
        e.printStackTrace();
        return;
    }
}
