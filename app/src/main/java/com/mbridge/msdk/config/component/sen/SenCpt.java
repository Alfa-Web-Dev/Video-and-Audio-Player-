package com.mbridge.msdk.config.component.sen;

import android.text.TextUtils;
import androidx.constraintlayout.motion.widget.Key;
import com.bykv.vk.openvk.preload.falconx.statistic.StatisticData;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class SenCpt extends com.mbridge.msdk.config.component.base.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static b f52384k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static Map<String, a> f52385l;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f52386h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f52387i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f52388j;

    public SenCpt() {
    }

    private String c(String r3) {
        if (com.mbridge.msdk.config.component.common.util.c.b("331").equals(r3) == false) goto L7;
        return "accelerometer";
    L7:
        if (com.mbridge.msdk.config.component.common.util.c.b("332").equals(r3) == false) goto L11;
        return "magnetic";
    L11:
        if (com.mbridge.msdk.config.component.common.util.c.b("333").equals(r3) == false) goto L15;
        return "gyroscope";
    L15:
        if (com.mbridge.msdk.config.component.common.util.c.b("334").equals(r3) == false) goto L18;
        return Key.ROTATION;
    L18:
        return r3;
    }

    public static /* synthetic */ void g(SenCpt r3, com.mbridge.msdk.config.component.base.b r4) {
        r3.b(r4);
    }

    private void h() {
        if (f52384k != null) goto L6;
        f52384k = new b();
    L6:
        if (f52385l != null) goto L8;
        f52385l = new HashMap();
    L8:
        a r3 = new c(this);
        f52385l.put(this.f52387i, r3);
        f52384k.a(r3);
        int r4 = g();
        String r5 = c(this.f52387i);
        f52384k.a(r4, r5, this.f52388j);
    }

    @Override // com.mbridge.msdk.config.component.base.a
    protected void b(Map<String, Object> r5) {
        this.f51808f = "917001";
        Iterator<Map.Entry<String, Object>> r6 = r5.entrySet().iterator();
    L4:
        if (r6.hasNext() == false) goto L19;
        Map.Entry<String, Object> r3 = r6.next();
        String r4 = r3.getKey();
        if (TextUtils.isEmpty(r4) == true) goto L4;
        if (r4.equals(com.mbridge.msdk.config.component.common.util.c.b("149")) == true) goto L10;
        if (r4.equals(com.mbridge.msdk.config.component.common.util.c.b("150")) == true) goto L13;
        if (r4.equals(com.mbridge.msdk.config.component.common.util.c.b(StatisticData.ERROR_CODE_NOT_FOUND)) == false) goto L4;
        this.f52386h = String.valueOf(r3.getValue());
        goto L4
    L13:
        double r7 = Double.parseDouble(String.valueOf(r3.getValue()));
        if (r7 <= 0.0d) goto L4;
        this.f52388j = (int) ((r7 * 1000.0d) * 1000.0d);
        goto L4
    L10:
        this.f52387i = String.valueOf(r3.getValue());
        goto L4
    }

    @Override // com.mbridge.msdk.config.component.base.a
    public void d() {
        super.d();
        if (this.f52386h.equals(com.mbridge.msdk.config.component.common.util.c.b("310")) == false) goto L6;
        h();
    L6:
        if (this.f52386h.equals(com.mbridge.msdk.config.component.common.util.c.b("318")) == true) goto L8;
        return;
    L8:
        if (f52384k == null) goto L16;
        Map<String, a> r3 = f52385l;
        if (r3 == null) goto L17;
        a r4 = r3.get(this.f52387i);
        f52384k.b(r4);
        f52385l.remove(this.f52387i);
        if (f52385l.isEmpty() == false) goto L18;
        f52384k.a();
        f52384k = null;
        return;
    L18:
        return;
    L17:
        return;
    }

    private int g() {
        if (com.mbridge.msdk.config.component.common.util.c.b("331").equals(this.f52387i) == false) goto L7;
        return 1;
    L7:
        if (com.mbridge.msdk.config.component.common.util.c.b("332").equals(this.f52387i) == false) goto L11;
        return 2;
    L11:
        if (com.mbridge.msdk.config.component.common.util.c.b("333").equals(this.f52387i) == false) goto L15;
        return 4;
    L15:
        if (com.mbridge.msdk.config.component.common.util.c.b("334").equals(this.f52387i) == false) goto L18;
        return 11;
    L18:
        return -1;
    }

    private /* synthetic */ void b(com.mbridge.msdk.config.component.base.b r3) {
        a(a(r3.c(), r3.b()));
    }
}
