package com.apm.insight.b;

import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.app.NotificationCompat;
import com.apm.insight.runtime.p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static int f23859r = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f23860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f23861b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile int f23862c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f23863d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f23864e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private f f23865f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f23866g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f23867h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f23868i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f23869j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f23870k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f23871l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private com.apm.insight.b.e f23872m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private volatile boolean f23873n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f23874o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final p f23875p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private volatile boolean f23876q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Runnable f23877s;

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f23886a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f23887b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f23888c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f23889d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f23890e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        StackTraceElement[] f23891f;

        private a() {
        }

        /* synthetic */ a(byte r3) {
            this();
        }
    }

    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        a f23892a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f23893b;

        final void a(a r3) {
            throw null;
        }
    }

    public interface c {
    }

    public static class d {
    }

    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f23894a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f23895b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f23896c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f23897d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f23898e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f23899f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        long f23900g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        String f23901h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public String f23902i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private String f23903j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private d f23904k;

        public e() {
        }

        public final JSONObject a() {
            JSONObject r3 = new JSONObject();
            r3.put(NotificationCompat.CATEGORY_MESSAGE, g.a(this.f23901h));     // Catch: JSONException -> L5
            r3.put("cpuDuration", this.f23900g);     // Catch: JSONException -> L5
            r3.put(TypedValues.TransitionType.S_DURATION, this.f23899f);     // Catch: JSONException -> L5
            r3.put("type", this.f23897d);     // Catch: JSONException -> L5
            r3.put("count", this.f23898e);     // Catch: JSONException -> L5
            r3.put("messageCount", this.f23898e);     // Catch: JSONException -> L5
            r3.put("lastDuration", this.f23895b - this.f23896c);     // Catch: JSONException -> L5
            r3.put("start", this.f23894a);     // Catch: JSONException -> L5
            r3.put("end", this.f23895b);     // Catch: JSONException -> L5
            r3.put("block_uuid", null);     // Catch: JSONException -> L5
            r3.put("sblock_uuid", null);     // Catch: JSONException -> L5
            r3.put("belong_frame", false);     // Catch: JSONException -> L5
            return r3;
        L5:
            e = move-exception;
            e.printStackTrace();
            return r3;
        }

        final void b() {
            this.f23897d = -1;
            this.f23898e = -1;
            this.f23899f = -1;
            this.f23901h = null;
            this.f23903j = null;
            this.f23904k = null;
            this.f23902i = null;
        }
    }

    static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f23905a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f23906b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private e f23907c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private List<e> f23908d;

        f(int r3) {
            this.f23908d = new ArrayList();
            this.f23905a = r3;
        }

        final e a(int r3) {
            e r4 = this.f23907c;
            if (r4 == null) goto L6;
            r4.f23897d = r3;
            this.f23907c = null;
            return r4;
        L6:
            e r5 = new e();
            r5.f23897d = r3;
            return r5;
        }

        final void a(e r3) {
            int r4 = this.f23908d.size();
            int r5 = this.f23905a;
            if (r4 >= r5) goto L6;
            this.f23908d.add(r3);
            this.f23906b = this.f23908d.size();
            return;
        L6:
            int r6 = this.f23906b % r5;
            this.f23906b = r6;
            e r7 = this.f23908d.set(r6, r3);
            r7.b();
            this.f23907c = r7;
            this.f23906b++;
        }

        final List<e> a() {
            ArrayList r3 = new ArrayList();
            int r4 = 0;
            if (this.f23908d.size() != this.f23905a) goto L12;
            int r5 = this.f23906b;
        L6:
            if (r5 >= this.f23908d.size()) goto L9;
            r3.add(this.f23908d.get(r5));
            r5 = r5 + 1;
        L9:
            if (r4 >= (this.f23906b - 1)) goto L14;
            r3.add(this.f23908d.get(r4));
            r4 = r4 + 1;
        L14:
            return r3;
        L12:
            if (r4 >= this.f23908d.size()) goto L14;
            r3.add(this.f23908d.get(r4));
            r4 = r4 + 1;
            goto L12
        }
    }

    static {
    }

    public g() {
        this((byte) 0);
    }

    static /* synthetic */ int a(g r3) {
        return r3.f23862c;
    }

    static /* synthetic */ String b(g r3, String r4) {
        r3.f23870k = r4;
        return r4;
    }

    static /* synthetic */ b c() {
        return null;
    }

    static /* synthetic */ int d() {
        return f23859r;
    }

    static /* synthetic */ p e() {
        return null;
    }

    private g(byte r4) {
        this.f23861b = 0;
        this.f23862c = 0;
        this.f23863d = 100;
        this.f23864e = 200;
        this.f23866g = -1;
        this.f23867h = -1;
        this.f23868i = -1;
        this.f23869j = -1;
        this.f23873n = false;
        this.f23874o = false;
        this.f23876q = false;
        this.f23877s = new AnonymousClass2(this);
        this.f23860a = new AnonymousClass1(this);
        this.f23875p = null;
    }

    static /* synthetic */ String a(g r3, String r4) {
        r3.f23871l = r4;
        return r4;
    }

    static /* synthetic */ boolean b(g r3) {
        return r3.f23876q;
    }

    static /* synthetic */ Runnable c(g r3) {
        return r3.f23877s;
    }

    static /* synthetic */ int d(g r3) {
        int r4 = r3.f23861b;
        r3.f23861b = r4 + 1;
        return r4;
    }

    static /* synthetic */ String e(g r3) {
        return r3.f23871l;
    }

    static /* synthetic */ boolean a(g r3, boolean r4) {
        r3.f23876q = r4;
        return r4;
    }

    public final JSONArray b() {
        JSONArray r3 = new JSONArray();
        Iterator<e> r4 = this.f23865f.a().iterator();     // Catch: Throwable -> L11
        int r5 = 0;
    L5:
        if (r4.hasNext() == false) goto L10;
        e r6 = r4.next();     // Catch: Throwable -> L11
        if (r6 == null) goto L5;
        r5 = r5 + 1;     // Catch: Throwable -> L11
        r3.put(r6.a().put("id", r5));     // Catch: Throwable -> L11
    L10:
        return r3;
    }

    public final void a() {
        if (this.f23873n == false) goto L5;
        return;
    L5:
        this.f23873n = true;
        this.f23863d = 100;
        this.f23864e = 300;
        this.f23865f = new f(100);
        this.f23872m = new AnonymousClass3(this);
        h.a();
        h.a(this.f23872m);
        j.a(j.a());
    }

    private void a(int r7, long r8, String r10) {
        a(r7, r8, r10, true);
    }

    private void a(int r5, long r6, String r8, boolean r9) {
        this.f23874o = true;
        e r7 = this.f23865f.a(r5);
        r7.f23899f = r6 - this.f23866g;
        if (r9 == false) goto L5;
        long r3 = SystemClock.currentThreadTimeMillis();
        r7.f23900g = r3 - this.f23869j;
        this.f23869j = r3;
    L6:
        r7.f23898e = this.f23861b;
        r7.f23901h = r8;
        r7.f23902i = this.f23870k;
        r7.f23894a = this.f23866g;
        r7.f23895b = r6;
        r7.f23896c = this.f23867h;
        this.f23865f.a(r7);
        this.f23861b = 0;
        this.f23866g = r6;
        return;
    L5:
        r7.f23900g = -1;
        goto L6
    }

    public final e a(long r4) {
        e r3 = new e();
        r3.f23901h = this.f23871l;
        r3.f23902i = this.f23870k;
        r3.f23899f = r4 - this.f23867h;
        r3.f23900g = 0 - this.f23869j;
        r3.f23898e = this.f23861b;
        return r3;
    }

    public static String a(String r9) {
        if (TextUtils.isEmpty(r9) == false) goto L42;
        return "unknown message";
    L42:
        String[] r3 = r9.split(":");     // Catch: Throwable -> L39
        if (r3.length != 2) goto L10;
        String r4 = r3[1];     // Catch: Throwable -> L39
    L12:
        if (r9.contains("{") == true) goto L14;
    L18:
        String r5 = r9;
    L20:
        if (r9.contains("@") == false) goto L25;
        String[] r6 = r9.split("@");     // Catch: Throwable -> L17
        if (r6.length <= 1) goto L25;
        r9 = r6[0];     // Catch: Throwable -> L17
    L25:
        if (r9.contains("(") == false) goto L35;
        if (r9.contains(")") == false) goto L35;
        if (r9.endsWith(" null") == true) goto L35;
        String[] r7 = r9.split("\\(");     // Catch: Throwable -> L17
        if (r7.length <= 1) goto L33;
        r9 = r7[1];     // Catch: Throwable -> L17
    L33:
        r9 = r9.replace(")", "");     // Catch: Throwable -> L17
    L35:
        if (r9.startsWith(" ") == false) goto L37;
        r9 = r9.replace(" ", "");     // Catch: Throwable -> L17
    L37:
        return r9 + r4;
    L44:
        return r5;
    L14:
        if (r9.contains("}") == false) goto L18;
        r5 = r9.split("\\{")[0];     // Catch: Throwable -> L39
        r9 = r5 + r9.split("\\}")[1];     // Catch: Throwable -> L17
        goto L20
    L10:
        r4 = "";
    L45:
        return r9;
    }

    static /* synthetic */ void a(g r11, boolean r12, long r13) {
        int r3 = r11.f23862c + 1;
        r11.f23862c = r3;
        r11.f23862c = r3 & 65535;
        r11.f23874o = false;
        if (r11.f23866g >= 0) goto L6;
        r11.f23866g = r13;
    L6:
        if (r11.f23867h >= 0) goto L9;
        r11.f23867h = r13;
    L9:
        if (r11.f23868i >= 0) goto L11;
        r11.f23868i = Process.myTid();
        r11.f23869j = SystemClock.currentThreadTimeMillis();
    L11:
        long r5 = r13 - r11.f23866g;
        int r4 = r11.f23864e;
        if (r5 <= r4) goto L25;
        long r6 = r11.f23867h;
        if ((r13 - r6) <= r4) goto L24;
        if (r12 == false) goto L21;
        if (r11.f23861b != 0) goto L19;
        r11.a(1, r13, "no message running");
        goto L25
    L19:
        r11.a(9, r6, r11.f23870k);
        r11.a(1, r13, "no message running", false);
        goto L25
    L21:
        if (r11.f23861b != 0) goto L23;
        r11.a(8, r13, r11.f23871l, true);
        goto L25
    L23:
        r11.a(9, r6, r11.f23870k, false);
        r11.a(8, r13, r11.f23871l, true);
        goto L25
    L24:
        r11.a(9, r13, r11.f23871l);
    L25:
        r11.f23867h = r13;
    }
}
