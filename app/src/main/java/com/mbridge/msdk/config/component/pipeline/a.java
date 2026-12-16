package com.mbridge.msdk.config.component.pipeline;

import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import com.mbridge.msdk.config.component.base.b;
import com.mbridge.msdk.config.component.base.c;
import com.mbridge.msdk.config.component.common.express.d;
import com.mbridge.msdk.config.dynamic.utils.e;
import com.mbridge.msdk.foundation.tools.q0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f52375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f52376b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<String, Object> f52377c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HandlerThread f52378d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Handler f52379e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final HandlerThread f52380f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Handler f52381g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.mbridge.msdk.config.dynamic.binddata.wrapper.a f52382h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private d f52383i;

    public a(String r4, com.mbridge.msdk.config.dynamic.binddata.wrapper.a r5) {
        this.f52375a = "PipMg";
        this.f52378d = new HandlerThread("FilterPipelineThread");
        this.f52380f = new HandlerThread("ComponentThread");
        if (TextUtils.isEmpty(r4) == false) goto L5;
        q0.b("PipMg", "Pipeline can not be null");
    L5:
        this.f52382h = r5;
        this.f52376b = com.mbridge.msdk.config.component.pipeline.util.a.a();
        this.f52383i = new d();
        this.f52377c = new e().a(r4);
        a();
    }

    public static /* synthetic */ void a(a r3, b r4, Map r5, com.mbridge.msdk.config.dynamic.binddata.wrapper.a r6, String r7, String r8) {
        r3.c(r4, r5, r6, r7, r8);
    }

    public static /* synthetic */ void b(a r3, b r4, Map r5, com.mbridge.msdk.config.dynamic.binddata.wrapper.a r6, String r7, String r8) {
        r3.b(r4, r5, r6, r7, r8);
    }

    public static /* synthetic */ void c(a r3, b r4) {
        r3.d(r4);
    }

    private /* synthetic */ void d(b r3) {
        b(r3);
    }

    private /* synthetic */ void c(b r3, Map r4, com.mbridge.msdk.config.dynamic.binddata.wrapper.a r5, String r6, String r7) {
        a(r3, r4, r5, r6, r7);
    }

    public void a(Map<String, Object> r3) {
        if (r3 != null) goto L4;
    L8:
        q0.b("PipMg", "Pipeline can not be null");
        return;
    L4:
        if (r3.isEmpty() == true) goto L8;
        this.f52377c.putAll(r3);
    }

    public void b(b r5) {
        String r3 = r5.a();     // Catch: Throwable -> L17
        String r4 = r5.c();     // Catch: Throwable -> L17
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r4) == false) goto L7;
        return;
    L7:
        if (this.f52377c == null) goto L31;
        String r6 = r5.d();     // Catch: Throwable -> L17
        if (a(r5, r6, r3) == false) goto L19;
        Iterator<Map.Entry<String, Object>> r7 = this.f52377c.entrySet().iterator();     // Catch: Throwable -> L17
    L13:
        if (r7.hasNext() == false) goto L32;
        Map.Entry<String, Object> r8 = r7.next();     // Catch: Throwable -> L17
        Object r9 = r8.getValue();     // Catch: Throwable -> L17
        String r10 = r8.getKey();     // Catch: Throwable -> L17
        if ((r9 instanceof Map) == false) goto L13;
        a(r5, (Map) r9, r10);     // Catch: Throwable -> L17
        goto L13
    L32:
        return;
    L19:
        a(r5, (Map) this.f52377c.get(r6), r6);     // Catch: Throwable -> L17
        return;
    L31:
        return;
    L17:
        th = move-exception;
        q0.b("PipMg", th.getMessage(), th);
    }

    private com.mbridge.msdk.config.dynamic.binddata.wrapper.a c(b r6) {
        com.mbridge.msdk.config.dynamic.binddata.wrapper.a r3 = new com.mbridge.msdk.config.dynamic.binddata.wrapper.a();
        String r4 = com.mbridge.msdk.config.component.common.util.c.b("50");
        if (r6.b().containsKey(com.mbridge.msdk.config.component.common.util.c.b("50")) == false) goto L5;
        Object r5 = r6.b().get(com.mbridge.msdk.config.component.common.util.c.b("50"));
    L6:
        r3.a(r4, r5);
        String r7 = com.mbridge.msdk.config.component.common.util.c.b("51");
        if (r6.b().containsKey(com.mbridge.msdk.config.component.common.util.c.b("51")) == false) goto L9;
        Object r8 = r6.b().get(com.mbridge.msdk.config.component.common.util.c.b("51"));
    L10:
        r3.a(r7, r8);
        r3.a("g0", this.f52382h);
        String r9 = com.mbridge.msdk.config.component.common.util.c.b("52");
        if (r6.b().containsKey(com.mbridge.msdk.config.component.common.util.c.b("52")) == false) goto L13;
        Object r10 = r6.b().get(com.mbridge.msdk.config.component.common.util.c.b("52"));
    L14:
        r3.a(r9, r10);
        String r11 = com.mbridge.msdk.config.component.common.util.c.b("sdk_context");
        if (r6.b().containsKey(com.mbridge.msdk.config.component.common.util.c.b("sdk_context")) == false) goto L17;
        Object r12 = r6.b().get(com.mbridge.msdk.config.component.common.util.c.b("sdk_context"));
    L18:
        r3.a(r11, r12);
        return r3;
    L17:
        r12 = new HashMap();
        goto L18
    L13:
        r10 = new HashMap();
        goto L14
    L9:
        r8 = new com.mbridge.msdk.config.dynamic.binddata.wrapper.a();
        goto L10
    L5:
        r5 = r6.b();
        goto L6
    }

    private void a() {
        this.f52378d.start();
        this.f52379e = new Handler(this.f52378d.getLooper());
        this.f52380f.start();
        this.f52381g = new Handler(this.f52380f.getLooper());
    }

    private boolean a(b r5, String r6, String r7) {
        if (TextUtils.isEmpty(r6) == false) goto L5;
    L28:
        return true;
    L5:
        if (r7.equals("_") == true) goto L28;
    L18:
        th = move-exception;
        q0.b("PipMg", th.getMessage(), th);
    L27:
        return false;
    L9:
        if (r5.b().containsKey(com.mbridge.msdk.config.component.common.util.c.b("50")) == false) goto L27;
        Object r8 = r5.b().get(com.mbridge.msdk.config.component.common.util.c.b("50"));     // Catch: Throwable -> L18
        if ((r8 instanceof Map) == false) goto L27;
        Map r9 = (Map) r8;     // Catch: Throwable -> L18
        if (r9.containsKey(com.mbridge.msdk.config.component.common.util.c.b("18")) == false) goto L27;
        Object r10 = r9.get(com.mbridge.msdk.config.component.common.util.c.b("18"));     // Catch: Throwable -> L18
        if ((r10 instanceof String) == false) goto L21;
        return r10.equals("1");
    L21:
        if ((r10 instanceof Integer) == false) goto L27;
        if (((Integer) r10).intValue() != 1) goto L25;
        return true;
    L25:
        return false;
    }

    private /* synthetic */ void b(b r3, Map r4, com.mbridge.msdk.config.dynamic.binddata.wrapper.a r5, String r6, String r7) {
        a(r3, r4, r5, r6, r7);
    }

    private void a(b r12, Map<String, Object> r13, String r14) {
        Object r15 = r13.get(r12.c());
        if ((r15 instanceof List) == false) goto L5;
        List r16 = (List) r15;
    L6:
        if (r16 == null) goto L43;
        final com.mbridge.msdk.config.dynamic.binddata.wrapper.a r4 = c(r12);
        Iterator r17 = r16.iterator();
        String r3 = "";
    L10:
        if (r17.hasNext() == false) goto L53;
        Map r5 = (Map) r17.next();
        Object r6 = r5.get(com.mbridge.msdk.config.component.common.util.c.b("11"));
        Object r7 = r5.get(com.mbridge.msdk.config.component.common.util.c.b("12"));
        boolean r8 = true;
        if (r6 == null) goto L19;
        r3 = String.valueOf(r6);
        if (TextUtils.isEmpty(r3) == true) goto L19;
        Object r9 = this.f52383i.a(r3, r4);
        if ((r9 instanceof Integer) == false) goto L22;
        if (((Integer) r9).intValue() == 1) goto L19;
        r8 = false;
        goto L19
    L22:
        if ((r9 instanceof String) == false) goto L19;
        r8 = String.valueOf(r9).equals("1");
    L19:
        final String r10 = r3;
        if (r8 == false) goto L42;
        if (r7 == null) goto L42;
        if ((r7 instanceof List) == false) goto L42;
        List r11 = (List) r7;
        if (r11.isEmpty() == true) goto L42;
        Iterator r18 = r11.iterator();
    L35:
        if (r18.hasNext() == false) goto L42;
        Object r19 = r18.next();
        if ((r19 instanceof Map) == false) goto L35;
        final Map<?, ?> r20 = a((Map) r19, r4);
        long r21 = com.mbridge.msdk.config.component.pipeline.util.a.a(String.valueOf(r20.get(com.mbridge.msdk.config.component.common.util.c.b("14"))));
        if (r21 > 0) goto L40;
        final b r22 = r12;
        final String r23 = r14;
        this.f52381g.post(new s0.c(this, r22, r20, r4, r10, r23));
        r12 = r22;
        goto L35
    L40:
        final b r24 = r12;
        final String r25 = r14;
        this.f52381g.postDelayed(new s0.b(this, r24, r20, r4, r10, r25), r21);
    L42:
        r12 = r12;
        r3 = r10;
        r14 = r14;
        goto L10
    L53:
        return;
    L43:
        return;
    L5:
        r16 = null;
        goto L6
    }

    private Map<?, ?> a(Map<?, ?> r3, com.mbridge.msdk.config.dynamic.binddata.wrapper.a r4) {
        if (r3 != null) goto L4;
    L6:
        Map<String, Object> r5 = null;
    L7:
        if (r5 == null) goto L9;
        return r5;
    L9:
        return new LinkedHashMap();
    L4:
        if (r3.isEmpty() == true) goto L6;
        r5 = com.mbridge.msdk.config.component.common.util.c.a(r3, r4);
        goto L7
    }

    private void a(b r3, Map<?, ?> r4, com.mbridge.msdk.config.dynamic.binddata.wrapper.a r5, String r6, String r7) {
        if (r4 == null) goto L17;
    L9:
        th = move-exception;
        q0.b("PipMg", th.getMessage(), th);
        return;
    L5:
        if (r4.isEmpty() == true) goto L18;
        String r8 = String.valueOf(r4.get(com.mbridge.msdk.config.component.common.util.c.b("15")));     // Catch: Throwable -> L9
        String r9 = this.f52376b.concat(".").concat(r8.toLowerCase()).concat(".").concat(r8).concat("Cpt");     // Catch: Throwable -> L9
        com.mbridge.msdk.config.component.base.a r10 = a(r9, r4, r5);     // Catch: Throwable -> L9
        if (r10 != null) goto L11;
        r10 = (com.mbridge.msdk.config.component.base.a) Class.forName(r9).getDeclaredConstructor(null).newInstance(null);     // Catch: Throwable -> L9
        a(r9, r10, r5);     // Catch: Throwable -> L9
    L11:
        r10.a(this);     // Catch: Throwable -> L9
        r10.a(r4, r5, r7);     // Catch: Throwable -> L9
        r10.d();     // Catch: Throwable -> L9
        return;
    L18:
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private com.mbridge.msdk.config.component.base.a a(String r3, Map<?, ?> r4, com.mbridge.msdk.config.dynamic.binddata.wrapper.a r5) {
    L34:
        th = move-exception;
        q0.b("PipMg", th.getMessage(), th);
    L38:
        return null;
    L4:
        if (TextUtils.isEmpty(r3) == true) goto L36;
        if (r4 == null) goto L36;
        if (r4.isEmpty() == true) goto L36;
        Map r6 = (Map) r5.b(com.mbridge.msdk.config.component.common.util.c.b("sdk_context"));     // Catch: Throwable -> L34
        if (r6 == null) goto L36;
        if (r6.isEmpty() == true) goto L36;
        Map r7 = (Map) r6.get(com.mbridge.msdk.config.component.common.util.c.b("component_cache"));     // Catch: Throwable -> L34
        if (r7 == null) goto L36;
        if (r7.isEmpty() == true) goto L36;
        if (r7.containsKey(r3) == false) goto L38;
        List r8 = (List) r7.get(r3);     // Catch: Throwable -> L34
        if (r8 == null) goto L36;
        if (r8.isEmpty() == true) goto L36;
        Iterator r9 = r8.iterator();     // Catch: Throwable -> L34
    L28:
        if (r9.hasNext() == false) goto L38;
        com.mbridge.msdk.config.component.base.a r10 = (com.mbridge.msdk.config.component.base.a) r9.next();     // Catch: Throwable -> L34
        if ((r10 instanceof com.mbridge.msdk.config.component.base.d) == false) goto L28;
        if (((com.mbridge.msdk.config.component.base.d) r10).a(r4) == false) goto L28;
        return r10;
    L36:
        return null;
    }

    private void a(String r3, com.mbridge.msdk.config.component.base.a r4, com.mbridge.msdk.config.dynamic.binddata.wrapper.a r5) {
    L13:
        th = move-exception;
        q0.b("PipMg", th.getMessage(), th);
        return;
    L4:
        if ((r4 instanceof com.mbridge.msdk.config.component.base.d) == false) goto L28;
        Map r6 = (Map) r5.b(com.mbridge.msdk.config.component.common.util.c.b("sdk_context"));     // Catch: Throwable -> L13
        if (r6 != null) goto L8;
        return;
    L8:
        if (r6.isEmpty() == true) goto L30;
        Map r7 = (Map) r6.get(com.mbridge.msdk.config.component.common.util.c.b("component_cache"));     // Catch: Throwable -> L13
        if (r7 != null) goto L16;
        r7 = new HashMap();     // Catch: Throwable -> L13
        r6.put(com.mbridge.msdk.config.component.common.util.c.b("component_cache"), r7);     // Catch: Throwable -> L13
    L16:
        if (r7.containsKey(r3) == false) goto L23;
        List r8 = (List) r7.get(r3);     // Catch: Throwable -> L13
        if (r8 == null) goto L21;
        r8.add(r4);     // Catch: Throwable -> L13
        return;
    L21:
        ArrayList r9 = new ArrayList();     // Catch: Throwable -> L13
        r9.add(r4);     // Catch: Throwable -> L13
        r7.put(r3, r9);     // Catch: Throwable -> L13
        return;
    L23:
        ArrayList r10 = new ArrayList();     // Catch: Throwable -> L13
        r10.add(r4);     // Catch: Throwable -> L13
        r7.put(r3, r10);     // Catch: Throwable -> L13
        return;
    L30:
        return;
    }

    @Override // com.mbridge.msdk.config.component.base.c
    public void a(final b r3) {
        this.f52379e.post(new s0.a(this, r3));
    }
}
