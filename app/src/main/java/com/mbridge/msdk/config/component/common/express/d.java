package com.mbridge.msdk.config.component.common.express;

import android.text.TextUtils;
import com.mbridge.msdk.config.component.common.express.operator.f;
import com.mbridge.msdk.config.component.common.express.operator.g;
import com.mbridge.msdk.config.component.common.express.operator.h;
import com.mbridge.msdk.config.component.common.express.operator.i;
import com.mbridge.msdk.config.component.common.express.operator.j;
import com.mbridge.msdk.config.component.common.express.operator.k;
import com.mbridge.msdk.config.component.common.express.operator.l;
import com.mbridge.msdk.config.component.common.express.operator.m;
import com.mbridge.msdk.config.component.common.express.operator.n;
import com.mbridge.msdk.config.component.common.express.operator.o;
import com.mbridge.msdk.config.component.common.express.operator.p;
import com.mbridge.msdk.config.component.common.express.operator.q;
import com.mbridge.msdk.config.component.common.express.operator.r;
import com.mbridge.msdk.config.component.common.express.operator.s;
import com.mbridge.msdk.foundation.tools.q0;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.mbridge.msdk.config.component.common.express.operator.parts.c f51838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.mbridge.msdk.config.component.common.express.operator.c f51839b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.mbridge.msdk.config.component.common.express.operator.d f51840c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f f51841d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.mbridge.msdk.config.component.common.express.operator.e f51842e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final q f51843f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final s f51844g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final o f51845h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final m f51846i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final l f51847j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final com.mbridge.msdk.config.component.common.express.operator.a f51848k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final i f51849l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final k f51850m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final com.mbridge.msdk.config.component.common.express.operator.b f51851n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final r f51852o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final j f51853p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final p f51854q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final n f51855r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final h f51856s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final g f51857t;

    public d() {
        com.mbridge.msdk.config.component.common.express.operator.parts.c r3 = new com.mbridge.msdk.config.component.common.express.operator.parts.c();
        this.f51838a = r3;
        this.f51839b = new com.mbridge.msdk.config.component.common.express.operator.c(r3);
        this.f51840c = new com.mbridge.msdk.config.component.common.express.operator.d(r3);
        this.f51841d = new f(r3);
        this.f51842e = new com.mbridge.msdk.config.component.common.express.operator.e(r3);
        this.f51843f = new q(r3);
        this.f51844g = new s(r3);
        this.f51845h = new o(r3);
        this.f51846i = new m(r3);
        this.f51847j = new l(r3);
        this.f51848k = new com.mbridge.msdk.config.component.common.express.operator.a(r3);
        this.f51849l = new i(r3);
        this.f51850m = new k(r3);
        this.f51851n = new com.mbridge.msdk.config.component.common.express.operator.b(r3);
        this.f51852o = new r(r3);
        this.f51853p = new j();
        this.f51854q = new p(r3);
        this.f51855r = new n(r3);
        this.f51856s = new h(r3);
        this.f51857t = new g(r3);
    }

    public Object a(String r4, com.mbridge.msdk.config.dynamic.binddata.wrapper.a r5) {
        if (TextUtils.isEmpty(r4) == false) goto L6;
        return r4;
    L6:
        if (r4.startsWith("\"") == true) goto L8;
    L20:
        Object r6 = new a().a(r4).a(this, e.f51859b, r5);     // Catch: Exception -> L17
        if (r6 != null) goto L16;
        return "";
    L16:
        return r6;
    L17:
        e = move-exception;
        q0.a("ExpressionOperator", "execute-e: " + e.getMessage());
        return "";
    L8:
        if (r4.endsWith("\"") == false) goto L20;
        if (r4.replace("\\\"", "").split("\"").length != 2) goto L20;
        return r4.substring(1, r4.length() - 1);
    }

    public Object a(Object r3, List<Object> r4, String r5, com.mbridge.msdk.config.dynamic.binddata.wrapper.a r6) {
        b r7 = new b();
        r7.a(r3);
        r7.a(r4);
        r7.a(r5);
        return a(r7, r6);
    }

    private Object a(b r4, com.mbridge.msdk.config.dynamic.binddata.wrapper.a r5) {
        String r3 = r4.b();
        Object r6 = r4.a();
        List<Object> r7 = r4.c();
        com.mbridge.msdk.config.component.common.express.operator.parts.a r8 = this.f51855r.b(r3, r6, r7, r5);     // Catch: Exception -> L7
        if (r8.b() == true) goto L6;
        com.mbridge.msdk.config.component.common.express.operator.parts.a r9 = this.f51842e.a(r3, r6, r7);     // Catch: Exception -> L7
        if (r9.b() == true) goto L12;
        com.mbridge.msdk.config.component.common.express.operator.parts.a r10 = this.f51841d.a(r3, r6, r7);     // Catch: Exception -> L7
        if (r10.b() == true) goto L16;
        com.mbridge.msdk.config.component.common.express.operator.parts.a r11 = this.f51840c.a(r3, r6, r7);     // Catch: Exception -> L7
        if (r11.b() == true) goto L20;
        com.mbridge.msdk.config.component.common.express.operator.parts.a r12 = this.f51843f.a(r3, r6, r7);     // Catch: Exception -> L7
        if (r12.b() == true) goto L24;
        com.mbridge.msdk.config.component.common.express.operator.parts.a r13 = this.f51850m.a(r3, r6, r7);     // Catch: Exception -> L7
        if (r13.b() == true) goto L28;
        com.mbridge.msdk.config.component.common.express.operator.parts.a r14 = this.f51846i.a(r3, r6, r7);     // Catch: Exception -> L7
        if (r14.b() == true) goto L32;
        com.mbridge.msdk.config.component.common.express.operator.parts.a r15 = this.f51844g.a(r3, r6, r7);     // Catch: Exception -> L7
        if (r15.b() == true) goto L36;
        com.mbridge.msdk.config.component.common.express.operator.parts.a r16 = this.f51845h.i(r3, r6, r7);     // Catch: Exception -> L7
        if (r16.b() == true) goto L40;
        com.mbridge.msdk.config.component.common.express.operator.parts.a r17 = this.f51847j.b(r3, r6, r7);     // Catch: Exception -> L7
        if (r17.b() == true) goto L44;
        com.mbridge.msdk.config.component.common.express.operator.parts.a r18 = this.f51848k.a(r3, r6, r7);     // Catch: Exception -> L7
        if (r18.b() == true) goto L48;
        com.mbridge.msdk.config.component.common.express.operator.parts.a r19 = this.f51852o.a(r3, r6, r7);     // Catch: Exception -> L7
        if (r19.b() == true) goto L52;
        com.mbridge.msdk.config.component.common.express.operator.parts.a r20 = this.f51854q.a(r3, r6, r7);     // Catch: Exception -> L7
        if (r20.b() == true) goto L56;
        com.mbridge.msdk.config.component.common.express.operator.parts.a r21 = this.f51853p.b(r3, r6, r7);     // Catch: Exception -> L7
        if (r21.b() == true) goto L60;
        com.mbridge.msdk.config.component.common.express.operator.parts.a r22 = this.f51839b.a(r3, r6, r7);     // Catch: Exception -> L7
        if (r22.b() == true) goto L64;
        com.mbridge.msdk.config.component.common.express.operator.parts.a r23 = this.f51856s.a(r3, r6, r7);     // Catch: Exception -> L7
        if (r23.b() == true) goto L68;
        com.mbridge.msdk.config.component.common.express.operator.parts.a r24 = this.f51857t.a(r3, r6, r7);     // Catch: Exception -> L7
        if (r24.b() == true) goto L72;
        return r3;
    L72:
        return r24.a();
    L68:
        return r23.a();
    L64:
        return r22.a();
    L60:
        return r21.a();
    L56:
        return r20.a();
    L52:
        return r19.a();
    L48:
        return r18.a();
    L44:
        return r17.a();
    L40:
        return r16.a();
    L36:
        return r15.a();
    L32:
        return r14.a();
    L28:
        return r13.a();
    L24:
        return r12.a();
    L20:
        return r11.a();
    L16:
        return r10.a();
    L12:
        return r9.a();
    L6:
        return r8.a();
    L7:
        e = move-exception;
        q0.b("ExpressionOperator", e.getMessage(), e);
        return null;
    }
}
