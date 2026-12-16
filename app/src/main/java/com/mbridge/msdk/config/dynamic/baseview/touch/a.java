package com.mbridge.msdk.config.dynamic.baseview.touch;

import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import t0.b;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f52657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f52658b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f52659c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f52660d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f52661e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f52662f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f52663g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f52664h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f52665i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f52666j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f52667k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f52668l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f52669m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f52670n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View f52671o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final List<C0241a> f52672p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f52673q;

    /* JADX INFO: renamed from: com.mbridge.msdk.config.dynamic.baseview.touch.a$a, reason: collision with other inner class name */
    public static class C0241a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f52674a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float f52675b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f52676c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f52677d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f52678e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final float f52679f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f52680g;

        public C0241a(int r3, float r4, float r5, float r6, float r7, float r8, int r9) {
            this.f52674a = r3;
            this.f52675b = r4;
            this.f52676c = r5;
            this.f52677d = r6;
            this.f52678e = r7;
            this.f52679f = r8;
            this.f52680g = r9;
        }
    }

    public a() {
        this.f52672p = new ArrayList();
        this.f52673q = 0;
    }

    private float a(MotionEvent r3) {
        if (Build.VERSION.SDK_INT < 29) goto L7;
        return b.a(r3, r3.getActionIndex());
    L7:
        return r3.getRawX();
    }

    private float b(MotionEvent r3) {
        if (Build.VERSION.SDK_INT < 29) goto L7;
        return t0.a.a(r3, r3.getActionIndex());
    L7:
        return r3.getRawY();
    }

    private void g(MotionEvent r12) {
        this.f52672p.clear();
        int r3 = 0;
        if (Build.VERSION.SDK_INT < 29) goto L9;
        this.f52673q = r12.getPointerCount();
    L6:
        if (r3 >= this.f52673q) goto L8;
        C0241a r4 = new C0241a(r12.getPointerId(r3), b.a(r12, r3), t0.a.a(r12, r3), r12.getPressure(r3), r12.getSize(r3), r12.getOrientation(r3), r12.getToolType(r3));
        this.f52672p.add(r4);
        r3 = r3 + 1;
        goto L6
    L8:
        return;
    L9:
        this.f52673q = 1;
        C0241a r5 = new C0241a(r12.getPointerId(0), r12.getRawX(), r12.getRawY(), r12.getPressure(), r12.getSize(), r12.getOrientation(), r12.getToolType(r12.getActionIndex()));
        this.f52672p.add(r5);
    }

    private void h(MotionEvent r3) {
        this.f52665i = r3.getPressure();
        this.f52666j = r3.getSize();
        this.f52667k = r3.getOrientation();
        this.f52668l = r3.getToolType(r3.getActionIndex());
    }

    public void c(MotionEvent r3) {
        g(r3);
    }

    public void d(MotionEvent r3) {
        this.f52657a = a(r3);
        this.f52658b = b(r3);
        this.f52663g = System.currentTimeMillis();
        h(r3);
        g(r3);
    }

    public void e(MotionEvent r3) {
        this.f52659c = a(r3);
        this.f52660d = b(r3);
        h(r3);
        g(r3);
    }

    public void f(MotionEvent r3) {
        this.f52661e = a(r3);
        this.f52662f = b(r3);
        this.f52664h = System.currentTimeMillis();
        h(r3);
        g(r3);
    }

    public void c(View r3) {
        this.f52671o = r3;
        this.f52669m = r3.getWidth();
        this.f52670n = r3.getHeight();
    }

    private void b(HashMap<String, Object> r7) {
        ArrayList r3 = new ArrayList();
        Iterator<C0241a> r4 = this.f52672p.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        C0241a r5 = r4.next();
        HashMap r6 = new HashMap();
        r6.put("x", String.valueOf(r5.f52675b));
        r6.put("y", String.valueOf(r5.f52676c));
        r6.put("pressure", String.valueOf(r5.f52677d));
        r6.put("size", String.valueOf(r5.f52678e));
        r6.put("id", Integer.valueOf(r5.f52674a));
        r3.add(r6);
        goto L4
    L6:
        r7.put("points", r3);
    }

    public HashMap<String, Object> a() {
        HashMap<String, Object> r3 = new HashMap();
        a(r3);
        b(r3);
        d(r3);
        c(r3);
        return r3;
    }

    private void c(HashMap<String, Object> r3) {
        r3.put("down_x", Float.valueOf(this.f52657a));
        r3.put("down_y", Float.valueOf(this.f52658b));
        r3.put("down_time", Long.valueOf(this.f52663g));
        r3.put("up_x", Float.valueOf(this.f52661e));
        r3.put("up_y", Float.valueOf(this.f52662f));
        r3.put("up_time", Long.valueOf(this.f52664h));
    }

    private void d(HashMap<String, Object> r4) {
        View r3 = this.f52671o;
        if (r3 == null) goto L6;
        r4.put(TTEDPEventConstants.EDP_EVENT_PROPERTY_CLASS_NAME, r3.getClass().getSimpleName());
        String r5 = b(this.f52671o);
        r4.put("resource_id", r5);
        String r6 = a(this.f52671o);
        r4.put("content_desc", r6);
        r4.put("view_format", String.format("%s#%s(%s)", new Object[]{this.f52671o.getClass().getSimpleName(), r5, r6}));
        return;
    }

    private void a(HashMap<String, Object> r3) {
        r3.put("event_name", "touch");
        r3.put("event_time", String.valueOf(System.currentTimeMillis()));
        r3.put("down_time", String.valueOf(this.f52663g));
    }

    public void c() {
        this.f52662f = 0.0f;
        this.f52661e = 0.0f;
        this.f52660d = 0.0f;
        this.f52659c = 0.0f;
        this.f52658b = 0.0f;
        this.f52657a = 0.0f;
        this.f52664h = 0;
        this.f52663g = 0;
        this.f52667k = 0.0f;
        this.f52666j = 0.0f;
        this.f52665i = 0.0f;
        this.f52668l = 0;
        this.f52670n = 0;
        this.f52669m = 0;
        this.f52671o = null;
        this.f52673q = 0;
        this.f52672p.clear();
    }

    private String a(View r3) {
        CharSequence r4 = r3.getContentDescription();
        if (r4 != null) goto L5;
        return "";
    L5:
        return r4.toString();
    }

    private String b(View r3) {
        if (r3.getId() != (-1)) goto L10;
        return "";
    L10:
        return r3.getResources().getResourceEntryName(r3.getId());
    L7:
        return String.valueOf(r3.getId());
    }

    public C0241a b() {
        if (this.f52672p.isEmpty() == false) goto L5;
        return null;
    L5:
        return this.f52672p.get(0);
    }
}
