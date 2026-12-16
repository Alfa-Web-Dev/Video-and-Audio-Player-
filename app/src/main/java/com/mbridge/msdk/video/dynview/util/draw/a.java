package com.mbridge.msdk.video.dynview.util.draw;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.a0;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.video.dynview.c;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile a f57562d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f57563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Bitmap f57564b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Bitmap f57565c;

    /* JADX INFO: renamed from: com.mbridge.msdk.video.dynview.util.draw.a$a, reason: collision with other inner class name */
    class RunnableC0332a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Bitmap f57566a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f57567b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f57568c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f57569d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ a f57570e;

        /* JADX INFO: renamed from: com.mbridge.msdk.video.dynview.util.draw.a$a$a, reason: collision with other inner class name */
        class RunnableC0333a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ com.mbridge.msdk.video.dynview.shape.a.b f57571a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ RunnableC0332a f57572b;

            RunnableC0333a(RunnableC0332a r3, com.mbridge.msdk.video.dynview.shape.a.b r4) {
                this.f57572b = r3;
                this.f57571a = r4;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (a.a(this.f57572b.f57570e) != null) goto L5;
                return;
            L5:
                if (this.f57571a.build() == null) goto L10;
                a.a(this.f57572b.f57570e).setBackground(this.f57571a.build());
                return;
            }
        }

        RunnableC0332a(a r3, Bitmap r4, int r5, float r6, float r7) {
            this.f57570e = r3;
            this.f57566a = r4;
            this.f57567b = r5;
            this.f57568c = r6;
            this.f57569d = r7;
        }

        @Override // java.lang.Runnable
        public void run() {
            Bitmap r3 = a0.a(this.f57566a, 10);     // Catch: Exception -> L7
            Bitmap r4 = a0.a(this.f57566a, 10);     // Catch: Exception -> L7
            com.mbridge.msdk.video.dynview.shape.a.b r5 = com.mbridge.msdk.video.dynview.shape.a.a();     // Catch: Exception -> L7
            r5.orientation(this.f57567b).b(r3).a(r4);     // Catch: Exception -> L7
            if (this.f57567b != 2) goto L10;
            float r6 = this.f57568c;     // Catch: Exception -> L7
            float r7 = this.f57569d;     // Catch: Exception -> L7
            if (r6 <= r7) goto L9;
            r5.b(r6).a(this.f57569d);     // Catch: Exception -> L7
        L12:
            if (a.a(this.f57570e) == null) goto L19;
            a.a(this.f57570e).post(new RunnableC0333a(this, r5));     // Catch: Exception -> L7
            return;
        L19:
            return;
        L9:
            r5.b(r7).a(this.f57568c);     // Catch: Exception -> L7
            goto L12
        L10:
            r5.b(this.f57568c).a(this.f57569d);     // Catch: Exception -> L7
        L7:
            e = move-exception;
            q0.b("ChoiceOneDrawBitBg", e.getMessage());
        }
    }

    private a() {
    }

    static /* synthetic */ View a(a r3) {
        return r3.f57563a;
    }

    public void b() {
        if (this.f57563a == null) goto L5;
        this.f57563a = null;
    L5:
        Bitmap r3 = this.f57564b;
        if (r3 != null) goto L8;
    L10:
        Bitmap r4 = this.f57565c;
        if (r4 != null) goto L13;
        return;
    L13:
        if (r4.isRecycled() == true) goto L17;
        this.f57565c.recycle();
        this.f57565c = null;
        return;
    L17:
        return;
    L8:
        if (r3.isRecycled() == true) goto L10;
        this.f57564b.recycle();
        this.f57564b = null;
        goto L10
    }

    public static a a() {
        if (f57562d != null) goto L17;
        monitor-enter(a.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (f57562d != null) goto L11;
        f57562d = new a();     // Catch: Throwable -> L9
    L11:
        a r3 = f57562d;     // Catch: Throwable -> L9
        monitor-exit(a.class);     // Catch: Throwable -> L9
        return r3;
    L17:
        return f57562d;
    }

    public void a(Map<String, Bitmap> r9, c r10, View r11) {
        if (r11 == null) goto L50;
        if (r10 == null) goto L51;
        if (r9 != null) goto L6;
        return;
    L6:
        if (r9.size() != 0) goto L8;
        return;
    L8:
        if (r9.size() >= 2) goto L11;
        return;
    L11:
        if (r10.b() != null) goto L13;
        return;
    L13:
        if (r10.b().size() < 2) goto L60;
        this.f57563a = r11;
        int r3 = r10.h();
        float r4 = r10.m();
        float r5 = r10.k();
        List<CampaignEx> r12 = r10.b();     // Catch: Exception -> L20
        String r6 = "";
        if (r12.get(0) == null) goto L22;
        String r13 = SameMD5.getMD5(r12.get(0).getImageUrl());     // Catch: Exception -> L20
    L24:
        if (r12.get(1) == null) goto L26;
        r6 = SameMD5.getMD5(r12.get(1).getImageUrl());     // Catch: Exception -> L20
    L26:
        Bitmap r7 = null;
        if (TextUtils.isEmpty(r13) == false) goto L29;
    L31:
        Bitmap r8 = null;
    L33:
        if (TextUtils.isEmpty(r6) == false) goto L35;
    L37:
        Bitmap r14 = r7;
        if (r8 != null) goto L40;
        return;
    L40:
        if (r8.isRecycled() == true) goto L56;
        if (r14 != null) goto L43;
        return;
    L43:
        if (r14.isRecycled() == true) goto L58;
        a(r3, r4, r5, r8, r14);     // Catch: Exception -> L20
        return;
    L58:
        return;
    L56:
        return;
    L35:
        if (r9.containsKey(r6) == false) goto L37;
        r7 = r9.get(r6);     // Catch: Exception -> L20
        goto L37
    L29:
        if (r9.containsKey(r13) == false) goto L31;
        r8 = r9.get(r13);     // Catch: Exception -> L20
        goto L33
    L22:
        r13 = "";
    L20:
        e = move-exception;
        q0.b("ChoiceOneDrawBitBg", e.getMessage());
        return;
    L60:
        return;
    L51:
        return;
    }

    private synchronized void a(int r7, float r8, float r9, Bitmap r10, Bitmap r11) {
        monitor-enter(this);
    L21:
        RunnableC0332a r3 = new RunnableC0332a(this, r10, r7, r8, r9);     // Catch: Throwable -> L7 Exception -> L9
        com.mbridge.msdk.foundation.same.threadpool.a.a().execute(r3);     // Catch: Throwable -> L7 Exception -> L9
    L16:
        monitor-exit(this);
        return;
    L9:
        e = e;
    L15:
        q0.a("ChoiceOneDrawBitBg", e.getMessage());     // Catch: Throwable -> L7
    L7:
        th = th;
    L8:
        Throwable r12 = th;
        monitor-exit(this);     // Catch: Throwable -> L7
        throw r12;
    L13:
        e = e;
    L11:
        th = th;
        goto L8
    }
}
