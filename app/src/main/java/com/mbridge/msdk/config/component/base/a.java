package com.mbridge.msdk.config.component.base;

import android.text.TextUtils;
import android.view.ViewGroup;
import com.mbridge.msdk.foundation.tools.q0;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Map<?, ?> f51803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f51804b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f51805c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.mbridge.msdk.config.dynamic.binddata.wrapper.a f51806d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected boolean f51807e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected String f51808f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f51809g;

    public a() {
        this.f51807e = false;
    }

    private void d(Map<?, ?> r7) {
        if (r7 != null) goto L5;
        return;
    L5:
        if (r7.isEmpty() == false) goto L8;
        return;
    L8:
        if (this.f51803a != null) goto L39;
        this.f51803a = r7;
        return;
    L39:
        HashMap r3 = new HashMap();     // Catch: Throwable -> L17
        r3.putAll(r7);     // Catch: Throwable -> L17
        HashMap r4 = new HashMap();     // Catch: Throwable -> L17
        Map r5 = (Map) r7.get(com.mbridge.msdk.config.component.common.util.c.b("16"));     // Catch: Throwable -> L17
        if ((r5 instanceof Map) == false) goto L20;
        Map r6 = (Map) r5.get(com.mbridge.msdk.config.component.common.util.c.b("13"));     // Catch: Throwable -> L17
        if (r6 == null) goto L20;
        r4.putAll(r6);     // Catch: Throwable -> L17
    L20:
        if ((r7.get(com.mbridge.msdk.config.component.common.util.c.b("13")) instanceof Map) == false) goto L24;
        Map r8 = (Map) r7.get(com.mbridge.msdk.config.component.common.util.c.b("13"));     // Catch: Throwable -> L17
        if (r8 == null) goto L24;
        r4.putAll(r8);     // Catch: Throwable -> L17
    L24:
        HashMap r9 = new HashMap();     // Catch: Throwable -> L17
        Map r10 = (Map) this.f51803a.get(com.mbridge.msdk.config.component.common.util.c.b("16"));     // Catch: Throwable -> L17
        if ((r10 instanceof Map) == false) goto L29;
        Map r11 = (Map) r10.get(com.mbridge.msdk.config.component.common.util.c.b("13"));     // Catch: Throwable -> L17
        if (r11 == null) goto L29;
        r9.putAll(r11);     // Catch: Throwable -> L17
    L29:
        com.mbridge.msdk.config.component.common.util.c.a(r9, r4);     // Catch: Throwable -> L17
        Object r12 = r3.get(com.mbridge.msdk.config.component.common.util.c.b("16"));     // Catch: Throwable -> L17
        if ((r12 instanceof Map) == false) goto L34;
        Map r13 = (Map) r12;     // Catch: Throwable -> L17
        if (r13.isEmpty() == true) goto L35;
        r13.put(com.mbridge.msdk.config.component.common.util.c.b("13"), r9);     // Catch: Throwable -> L17
    L35:
        this.f51803a = r3;     // Catch: Throwable -> L17
        return;
    L34:
        HashMap r14 = new HashMap();     // Catch: Throwable -> L17
        r14.put(com.mbridge.msdk.config.component.common.util.c.b("13"), r9);     // Catch: Throwable -> L17
        r3.put(com.mbridge.msdk.config.component.common.util.c.b("16"), r14);     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        q0.b("BaseComponent", th.getMessage(), th);
    }

    public void a() {
    }

    protected void b(Map<String, Object> r3) {
    }

    protected void c(Map<String, Object> r3) {
    }

    public ViewGroup e() {
        com.mbridge.msdk.config.dynamic.binddata.wrapper.a r3 = this.f51806d;
        if (r3 == null) goto L10;
        Object r4 = r3.b(com.mbridge.msdk.config.component.common.util.c.b("sdk_context"));
        if ((r4 instanceof Map) == false) goto L12;
        Object r5 = ((Map) r4).get(com.mbridge.msdk.config.component.common.util.c.b("rootView"));
        if ((r5 instanceof ViewGroup) == true) goto L9;
        return null;
    L9:
        return (ViewGroup) r5;
    L12:
        return null;
    L10:
        return null;
    }

    protected void f() {
        if (this.f51807e == true) goto L6;
        a(a(this.f51808f, new HashMap()));
        this.f51807e = true;
        return;
    }

    private Map<String, Object> b(String r4) {
        Map<?, ?> r3 = this.f51803a;
        if (r3 != null) goto L5;
    L19:
        return null;
    L5:
        if (r3.isEmpty() == true) goto L19;
        Object r5 = this.f51803a.get(com.mbridge.msdk.config.component.common.util.c.b("16"));
        if ((r5 instanceof Map) == false) goto L19;
        Object r6 = ((Map) r5).get(com.mbridge.msdk.config.component.common.util.c.b("13"));
        if ((r6 instanceof Map) == false) goto L19;
        Object r7 = ((Map) r6).get(r4);
        if ((r7 instanceof Map) == false) goto L19;
        Map<String, Object> r8 = (Map) r7;
        if (r8.isEmpty() == true) goto L19;
        Map<String, Object> r9 = com.mbridge.msdk.config.component.common.util.c.a(r8, this.f51806d);
        if (r9.isEmpty() == true) goto L18;
        return r9;
    L18:
        return r8;
    }

    private void c() {
        Map<?, ?> r3 = this.f51803a;
        if (r3 != null) goto L6;
        q0.b("BaseComponent", "Execute config is null");
        return;
    L6:
        this.f51805c = String.valueOf(r3.get(com.mbridge.msdk.config.component.common.util.c.b("15")));
        Object r4 = this.f51803a.get(com.mbridge.msdk.config.component.common.util.c.b("16"));
        if ((r4 instanceof Map) == false) goto L16;
        Map<String, Object> r5 = (Map) r4;
        b(r5);
        if (r5.containsKey(com.mbridge.msdk.config.component.common.util.c.b("13")) == false) goto L18;
        Object r6 = r5.get(com.mbridge.msdk.config.component.common.util.c.b("13"));
        if ((r6 instanceof Map) == false) goto L14;
        c((Map) r6);
        return;
    L14:
        q0.b("BaseComponent", "Component event is not instance of Map");
        return;
    L18:
        return;
    L16:
        q0.b("BaseComponent", "Component config is not instance of Map");
    }

    public void a(Map<?, ?> r3, com.mbridge.msdk.config.dynamic.binddata.wrapper.a r4, String r5) {
        if (r3 != null) goto L4;
        return;
    L4:
        this.f51809g = r5;
        this.f51806d = r4;
        d(r3);
        b();
        c();
        a();
    }

    public void a(c r3) {
        this.f51804b = r3;
    }

    public void a(b r8) {
        if (r8 != null) goto L6;
        q0.b("BaseComponent", "baseComponentOut cannot be null");
        return;
    L6:
        r8.a(this.f51805c);
        r8.c(this.f51809g);
        String r3 = r8.c();
        if (r3 != null) goto L9;
    L34:
        q0.b("BaseComponent", "eventName cannot be null or empty");
        return;
    L9:
        if (r3.isEmpty() == true) goto L34;
        HashMap r4 = new HashMap();
        HashMap r5 = new HashMap();
        if (r8.b() == null) goto L14;
        r4.putAll(r8.b());
        r5.put("event_gen_data", new HashMap(r8.b()));
    L14:
        Map<String, Object> r6 = b(r3);
        if (r6 != null) goto L17;
    L19:
        r8.b().clear();
        r4.put(com.mbridge.msdk.config.component.common.util.c.b("event_name"), r3);
        r8.b().put(com.mbridge.msdk.config.component.common.util.c.b("50"), r4);
        boolean r7 = a(r6, com.mbridge.msdk.config.component.common.util.c.b("17"));
        boolean r9 = a(r6, com.mbridge.msdk.config.component.common.util.c.b("19"));
        Map<?, ?> r10 = this.f51803a;
        if (r10 == null) goto L25;
        if (r10.isEmpty() == true) goto L25;
        r8.b().put(com.mbridge.msdk.config.component.common.util.c.b("52"), this.f51803a.get(com.mbridge.msdk.config.component.common.util.c.b("16")));
    L25:
        if (this.f51806d == null) goto L27;
        r8.b().put(com.mbridge.msdk.config.component.common.util.c.b("51"), this.f51806d.b(com.mbridge.msdk.config.component.common.util.c.b("51")));
        r8.b().put(com.mbridge.msdk.config.component.common.util.c.b("sdk_context"), this.f51806d.b(com.mbridge.msdk.config.component.common.util.c.b("sdk_context")));
    L27:
        if (r9 == false) goto L29;
        a(r8, r5);
    L29:
        if (r7 == false) goto L36;
        c r11 = this.f51804b;
        if (r11 == null) goto L37;
        r11.a(r8);
        return;
    L37:
        return;
    L36:
        return;
    L17:
        if (r6.isEmpty() == true) goto L19;
        r4.putAll(r6);
        r5.put("event_replace_data", r6);
        goto L19
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void b() {
        if ((this instanceof com.mbridge.msdk.config.component.vc.inter.a) == false) goto L23;
        com.mbridge.msdk.config.dynamic.binddata.wrapper.a r3 = this.f51806d;
        if (r3 == null) goto L24;
        Object r4 = r3.b(com.mbridge.msdk.config.component.common.util.c.b("sdk_context"));     // Catch: Throwable -> L16
        if ((r4 instanceof Map) == false) goto L25;
        Map r5 = (Map) r4;     // Catch: Throwable -> L16
        if (r5.containsKey("lifecycleListeners") == false) goto L18;
        List r6 = (List) r5.get("lifecycleListeners");     // Catch: Throwable -> L16
        if (r6 != null) goto L13;
        return;
    L13:
        if (r6.contains(this) == true) goto L27;
        r6.add((com.mbridge.msdk.config.component.vc.inter.a) this);     // Catch: Throwable -> L16
        return;
    L27:
        return;
    L18:
        ArrayList r7 = new ArrayList();     // Catch: Throwable -> L16
        r7.add((com.mbridge.msdk.config.component.vc.inter.a) this);     // Catch: Throwable -> L16
        r5.put("lifecycleListeners", r7);     // Catch: Throwable -> L16
        return;
    L25:
        return;
    L16:
        th = move-exception;
        q0.b("BaseComponent", "Error in addLifecycleListener", th);
        return;
    L24:
        return;
    }

    public void d() {
        f();
    }

    private boolean a(Map<String, Object> r3, String r4) {
        if (r3 != null) goto L5;
    L14:
        return false;
    L5:
        if (TextUtils.isEmpty(r4) == true) goto L14;
        if (r3.containsKey(r4) == false) goto L14;
        Object r5 = r3.get(r4);
        if (r5 != null) goto L13;
        return false;
    L13:
        return String.valueOf(r5).equals("1");
    }

    public b a(String r3, Map<String, Object> r4) {
        b r5 = new b();
        r5.b(r3);
        if (r4 != null) goto L5;
        r4 = new HashMap();
    L5:
        r5.a(r4);
        return r5;
    }

    private void a(b r3, Map<String, Object> r4) {
        Map<String, Object> r5 = com.mbridge.msdk.config.component.common.metrics.b.a(r3, r4, this.f51806d);     // Catch: Throwable -> L7
        if (r5.isEmpty() == false) goto L5;
        return;
    L5:
        com.mbridge.msdk.config.component.common.metrics.a.a().a(r5);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        q0.b("BaseComponent", th.getMessage());
    }

    public void a(String r3, String r4, String r5) {
        HashMap r6 = new HashMap();
        r6.put(com.mbridge.msdk.config.component.common.util.c.b(TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE), r4);
        r6.put(com.mbridge.msdk.config.component.common.util.c.b("reason"), r5);
        a(a(r3, r6));
    }
}
