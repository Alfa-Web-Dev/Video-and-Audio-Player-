package com.mbridge.msdk.config.component.common.express.operator;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.q0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes5.dex */
public class j {

    class a implements Comparator<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.config.component.common.express.operator.parts.b f51896a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f51897b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f51898c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ j f51899d;

        a(j r3, com.mbridge.msdk.config.component.common.express.operator.parts.b r4, int r5, boolean r6) {
            this.f51899d = r3;
            this.f51896a = r4;
            this.f51897b = r5;
            this.f51898c = r6;
        }

        @Override // java.util.Comparator
        public int compare(Object r5, Object r6) {
            boolean r3 = false;
            if (r5 == null) goto L75;
            if (r6 == null) goto L75;
            this.f51896a.a(r5);     // Catch: Exception -> L13
            FutureTask r7 = new FutureTask(this.f51896a);     // Catch: Exception -> L13
            new Thread(r7).start();     // Catch: Exception -> L13
            Object r8 = r7.get();     // Catch: Exception -> L13
            this.f51896a.a(r6);     // Catch: Exception -> L13
            FutureTask r9 = new FutureTask(this.f51896a);     // Catch: Exception -> L13
            new Thread(r9).start();     // Catch: Exception -> L13
            Object r10 = r9.get();     // Catch: Exception -> L13
            int r4 = this.f51897b;     // Catch: Exception -> L13
            if (r4 != 0) goto L16;
            if ((r8 instanceof Number) == true) goto L11;
        L68:
            int r11 = 0;
        L70:
            if (this.f51898c == true) goto L77;
            if (r3 == false) goto L74;
            return r11;
        L74:
            return -r11;
        L77:
            return r11;
        L11:
            if ((r10 instanceof Number) == false) goto L68;
            r11 = Double.valueOf(r8.toString()).compareTo(Double.valueOf(r10.toString()));     // Catch: Exception -> L13
            goto L70
        L16:
            if (r4 != 1) goto L23;
            if ((r8 instanceof String) == false) goto L68;
            if ((r10 instanceof String) == false) goto L68;
            r11 = ((String) r8).compareTo((String) r10);     // Catch: Exception -> L13
            goto L70
        L23:
            if (r4 != 2) goto L45;
            if ((r8 instanceof Number) == false) goto L30;
            if ((r10 instanceof String) == false) goto L30;
        L55:
            r11 = -1;
            r3 = true;
        L30:
            if ((r8 instanceof String) == false) goto L35;
            if ((r10 instanceof Number) == false) goto L35;
        L50:
            r11 = 1;
            r3 = true;
        L35:
            if ((r8 instanceof Number) == false) goto L40;
            if ((r10 instanceof Number) == false) goto L40;
            r11 = Double.valueOf(r8.toString()).compareTo(Double.valueOf(r10.toString()));     // Catch: Exception -> L13
        L40:
            if ((r8 instanceof String) == false) goto L68;
            if ((r10 instanceof String) == false) goto L68;
            r11 = ((String) r8).compareTo((String) r10);     // Catch: Exception -> L13
            goto L70
        L45:
            if (r4 != 3) goto L68;
            if ((r8 instanceof Number) == false) goto L52;
            if ((r10 instanceof String) == true) goto L50;
        L52:
            if ((r8 instanceof String) == false) goto L57;
            if ((r10 instanceof Number) == true) goto L55;
        L57:
            if ((r8 instanceof Number) == false) goto L62;
            if ((r10 instanceof Number) == false) goto L62;
            r11 = Double.valueOf(r8.toString()).compareTo(Double.valueOf(r10.toString()));     // Catch: Exception -> L13
        L62:
            if ((r8 instanceof String) == false) goto L68;
            if ((r10 instanceof String) == false) goto L68;
            r11 = ((String) r8).compareTo((String) r10);     // Catch: Exception -> L13
        L13:
            e = move-exception;
            q0.b("SQLOperator", e.getMessage(), e);
        L75:
            return 0;
        }
    }

    public j() {
    }

    private com.mbridge.msdk.config.component.common.express.operator.parts.a a(String r3, Object r4, List<Object> r5) {
        if (TextUtils.isEmpty(r3) == false) goto L25;
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.c();
    L25:
    L11:
        e = move-exception;
        q0.b("SQLOperator", e.getMessage(), e);
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
    L8:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("876")) == false) goto L14;
        return b(r4, r5);
    L14:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("877")) == false) goto L18;
        return a(r4, r5);
    L18:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("878")) == false) goto L22;
        return c(r4, r5);
    L22:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
    }

    private com.mbridge.msdk.config.component.common.express.operator.parts.a c(Object r6, List<Object> r7) {
        if ((r6 instanceof ArrayList) == true) goto L7;
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.c();
    L7:
        if (r7 == null) goto L27;
        if (r7.isEmpty() == true) goto L27;
        int r3 = 0;
        Object r4 = r7.get(0);
        if ((r4 instanceof com.mbridge.msdk.config.component.common.express.operator.parts.b) == false) goto L14;
        boolean r5 = true;
        if (r7.size() <= 1) goto L22;
        if (Integer.parseInt(r7.get(1).toString()) == 1) goto L22;
        r5 = false;
    L22:
        if (r7.size() <= 2) goto L24;
        r3 = Integer.parseInt(r7.get(2).toString());
    L24:
        ArrayList r8 = new ArrayList((ArrayList) r6);
        Collections.sort(r8, new a(this, (com.mbridge.msdk.config.component.common.express.operator.parts.b) r4, r3, r5));
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(r8);
    L14:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
    L27:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
    }

    public com.mbridge.msdk.config.component.common.express.operator.parts.a b(String r3, Object r4, List<Object> r5) {
        if (a(r3) == false) goto L7;
        return a(r3, r4, r5);
    L7:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.c();
    }

    private com.mbridge.msdk.config.component.common.express.operator.parts.a b(Object r7, List<Object> r8) {
        boolean r3 = r7 instanceof ArrayList;
        if (r3 == false) goto L5;
    L10:
        if (r8 == null) goto L46;
        if (r8.isEmpty() == true) goto L46;
        int r4 = 0;
        Object r9 = r8.get(0);
        if ((r9 instanceof com.mbridge.msdk.config.component.common.express.operator.parts.b) == false) goto L17;
        ArrayList r5 = new ArrayList();
        if (r3 == false) goto L32;
        ArrayList r10 = (ArrayList) r7;
        com.mbridge.msdk.config.component.common.express.operator.parts.b r11 = (com.mbridge.msdk.config.component.common.express.operator.parts.b) r9;
    L22:
        if (r4 >= r10.size()) goto L44;
        r11.a(r10.get(r4));
        FutureTask r6 = new FutureTask(r11);
        new Thread(r6).start();
    L28:
        e = move-exception;
        q0.b("SQLOperator", e.getMessage(), e);
    L30:
        r4 = r4 + 1;
        goto L22
    L25:
        if (r6.get() == null) goto L30;
        r5.add(r6.get());     // Catch: Exception -> L28
    L44:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(r5);
    L32:
        if ((r7 instanceof com.mbridge.msdk.config.dynamic.binddata.wrapper.a) == false) goto L44;
        com.mbridge.msdk.config.component.common.express.operator.parts.b r12 = (com.mbridge.msdk.config.component.common.express.operator.parts.b) r9;
        Iterator<Map.Entry<String, Object>> r13 = ((com.mbridge.msdk.config.dynamic.binddata.wrapper.a) r7).a().iterator();
    L35:
        if (r13.hasNext() == false) goto L44;
        Map.Entry<String, Object> r14 = r13.next();
        com.mbridge.msdk.config.dynamic.binddata.wrapper.a r15 = new com.mbridge.msdk.config.dynamic.binddata.wrapper.a();
        r15.a("key", r14.getKey());
        r15.a("value", r14.getValue());
        r12.a(r15);
        FutureTask r16 = new FutureTask(r12);
        new Thread(r16).start();
    L41:
        e = move-exception;
        q0.b("SQLOperator", e.getMessage(), e);
        goto L35
    L38:
        if (r16.get() == null) goto L35;
        r5.add(r16.get());     // Catch: Exception -> L41
        goto L35
    L17:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
    L46:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
    L5:
        if ((r7 instanceof HashMap) == true) goto L10;
        if ((r7 instanceof com.mbridge.msdk.config.dynamic.binddata.wrapper.a) == true) goto L10;
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
    }

    private com.mbridge.msdk.config.component.common.express.operator.parts.a a(Object r11, List<Object> r12) {
        boolean r3 = r11 instanceof ArrayList;
        if (r3 == true) goto L11;
        if ((r11 instanceof HashMap) == true) goto L11;
        if ((r11 instanceof com.mbridge.msdk.config.dynamic.binddata.wrapper.a) == true) goto L11;
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.c();
    L11:
        if (r12 == null) goto L65;
        if (r12.isEmpty() == true) goto L65;
        int r4 = 0;
        Object r13 = r12.get(0);
        if ((r13 instanceof com.mbridge.msdk.config.component.common.express.operator.parts.b) == false) goto L18;
        ArrayList r5 = new ArrayList();
        if (r3 == false) goto L35;
        ArrayList r14 = (ArrayList) r11;
        com.mbridge.msdk.config.component.common.express.operator.parts.b r15 = (com.mbridge.msdk.config.component.common.express.operator.parts.b) r13;
    L23:
        if (r4 >= r14.size()) goto L63;
        Object r6 = r14.get(r4);
        r15.a(r6);
        FutureTask r7 = new FutureTask(r15);
        new Thread(r7).start();
    L31:
        e = move-exception;
        q0.b("SQLOperator", e.getMessage(), e);
    L33:
        r4 = r4 + 1;
        goto L23
    L26:
        if (r7.get() == null) goto L33;
        if (Integer.parseInt(r7.get().toString()) != 1) goto L33;
        r5.add(r6);     // Catch: Exception -> L31
    L63:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(r5);
    L35:
        if ((r11 instanceof HashMap) == false) goto L49;
        HashMap r8 = new HashMap();
        com.mbridge.msdk.config.component.common.express.operator.parts.b r16 = (com.mbridge.msdk.config.component.common.express.operator.parts.b) r13;
        Iterator r17 = ((HashMap) r11).entrySet().iterator();
    L38:
        if (r17.hasNext() == false) goto L47;
        Map.Entry r9 = (Map.Entry) r17.next();
        HashMap r10 = new HashMap();
        r10.put("key", r9.getKey());
        r10.put("value", r9.getValue());
        r16.a(r10);
        FutureTask r18 = new FutureTask(r16);
        new Thread(r18).start();
    L44:
        e = move-exception;
        q0.b("SQLOperator", e.getMessage(), e);
        goto L38
    L41:
        if (Integer.parseInt(r18.get().toString()) != 1) goto L38;
        r5.add(r10);     // Catch: Exception -> L44
        r8.put(r9.getKey(), r9.getValue());     // Catch: Exception -> L44
        goto L38
    L47:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(r8);
    L49:
        if ((r11 instanceof com.mbridge.msdk.config.dynamic.binddata.wrapper.a) == false) goto L63;
        com.mbridge.msdk.config.dynamic.binddata.wrapper.a r19 = new com.mbridge.msdk.config.dynamic.binddata.wrapper.a();
        com.mbridge.msdk.config.component.common.express.operator.parts.b r110 = (com.mbridge.msdk.config.component.common.express.operator.parts.b) r13;
        Iterator<Map.Entry<String, Object>> r111 = ((com.mbridge.msdk.config.dynamic.binddata.wrapper.a) r11).a().iterator();
    L52:
        if (r111.hasNext() == false) goto L61;
        Map.Entry<String, Object> r20 = r111.next();
        HashMap r21 = new HashMap();
        r21.put("key", r20.getKey());
        r21.put("value", r20.getValue());
        r110.a(r21);
        FutureTask r22 = new FutureTask(r110);
        new Thread(r22).start();
    L58:
        e = move-exception;
        q0.b("SQLOperator", e.getMessage(), e);
        goto L52
    L55:
        if (Integer.parseInt(r22.get().toString()) != 1) goto L52;
        r5.add(r21);     // Catch: Exception -> L58
        r19.a(r20.getKey(), r20.getValue());     // Catch: Exception -> L58
        goto L52
    L61:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(r19);
    L18:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
    L65:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
    }

    private boolean a(String r3) {
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("876")) == false) goto L5;
        return true;
    L5:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("877")) == false) goto L7;
        return true;
    L7:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("878")) == true) goto L14;
        return false;
    L14:
        return true;
    }
}
