package com.mbridge.msdk.config.component.time;

import android.os.Handler;
import android.text.TextUtils;
import com.bykv.vk.openvk.preload.falconx.statistic.StatisticData;
import com.mbridge.msdk.config.component.base.d;
import com.mbridge.msdk.config.component.common.util.c;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class TimeCpt extends com.mbridge.msdk.config.component.base.a implements d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    Map<String, Object> f52442h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    Map<String, Object> f52443i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    String f52444j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    long f52445k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f52446l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    String f52447m;

    private class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f52448a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f52449b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ TimeCpt f52450c;

        public a(TimeCpt r3, boolean r4) {
            this.f52450c = r3;
            this.f52448a = 0;
            this.f52449b = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            HashMap r3 = new HashMap();
            String r4 = c.b("triggered_count");
            int r5 = this.f52448a;
            this.f52448a = r5 + 1;
            r3.put(r4, Integer.valueOf(r5));
            TimeCpt r6 = this.f52450c;
            r6.a(r6.a("919003", r3));
            if (this.f52449b == false) goto L8;
            TimeCpt r7 = this.f52450c;
            Handler r8 = (Handler) r7.f52442h.get(r7.f52444j);
            if (r8 == null) goto L9;
            r8.postDelayed(this, this.f52450c.f52445k);
            return;
        L9:
            return;
        }
    }

    public TimeCpt() {
        this.f52442h = new HashMap();
        this.f52443i = new HashMap();
    }

    @Override // com.mbridge.msdk.config.component.base.d
    public boolean a(Map<?, ?> r3) {
        if (r3 != null) goto L5;
    L13:
        return false;
    L5:
        if (r3.isEmpty() == true) goto L13;
        Object r4 = r3.get(c.b("16"));
        if ((r4 instanceof Map) == false) goto L13;
        Object r5 = ((Map) r4).get(c.b("110"));
        if ((r5 instanceof String) == false) goto L13;
        String r6 = String.valueOf(r5);
        return this.f52444j.equals(r6);
    }

    @Override // com.mbridge.msdk.config.component.base.a
    protected void b(Map<String, Object> r5) {
        this.f51808f = "919001";
        if (r5 != null) goto L5;
        return;
    L5:
        if (r5.isEmpty() == true) goto L26;
        Object r3 = r5.get(c.b("110"));
        if (r3 == null) goto L10;
        this.f52444j = String.valueOf(r3);
    L10:
        Object r4 = r5.get(c.b("152"));
        if (r4 == null) goto L15;
        String r6 = String.valueOf(r4);
        if (TextUtils.isEmpty(r6) == true) goto L15;
        this.f52445k = ((long) Integer.parseInt(r6)) * 1000;
    L15:
        Object r7 = r5.get(c.b("153"));
        if (r7 == null) goto L20;
        String r8 = String.valueOf(r7);
        if (TextUtils.isEmpty(r8) == true) goto L20;
        this.f52446l = Integer.parseInt(r8);
    L20:
        Object r9 = r5.get(c.b(StatisticData.ERROR_CODE_NOT_FOUND));
        if (r9 == null) goto L25;
        this.f52447m = String.valueOf(r9);
        return;
    L25:
        return;
    }

    @Override // com.mbridge.msdk.config.component.base.a
    protected void c(Map<String, Object> r3) {
        super.c(r3);
    }

    @Override // com.mbridge.msdk.config.component.base.a
    public void d() {
        super.d();
        if (this.f52442h.containsKey(this.f52444j) == false) goto L5;
        Handler r3 = (Handler) this.f52442h.get(this.f52444j);
    L7:
        if (this.f52443i.containsKey(this.f52444j) == false) goto L9;
        Runnable r4 = (Runnable) this.f52443i.get(this.f52444j);
    L14:
        if (r3 == null) goto L31;
        if (r4 != null) goto L17;
        return;
    L17:
        if (c.b("310").equals(this.f52447m) == false) goto L19;
    L29:
        r3.postDelayed(r4, this.f52445k);
        return;
    L19:
        if (c.b("335").equals(this.f52447m) == true) goto L29;
        if (c.b("311").equals(this.f52447m) == false) goto L26;
        r3.removeCallbacks(r4);
        this.f52442h.remove(this.f52444j);
        return;
    L26:
        if (c.b("316").equals(this.f52447m) == false) goto L33;
        r3.removeCallbacks(r4);
        return;
    L33:
        return;
    L31:
        return;
    L9:
        boolean r5 = true;
        if (this.f52446l == 1) goto L13;
        r5 = false;
    L13:
        r4 = new a(this, r5);
        this.f52443i.put(this.f52444j, r4);
        goto L14
    L5:
        r3 = new Handler();
        this.f52442h.put(this.f52444j, r3);
        goto L7
    }
}
