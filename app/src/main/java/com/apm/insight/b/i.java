package com.apm.insight.b;

import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.util.Printer;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f23913a = 5;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static b f23914b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f23915c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Printer f23916d;

    public interface a {
    }

    static class b implements Printer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        List<Printer> f23917a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        List<Printer> f23918b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f23919c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private List<Printer> f23920d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f23921e;

        b() {
            this.f23917a = new ArrayList();
            this.f23920d = new ArrayList();
            this.f23918b = new ArrayList();
            this.f23921e = false;
            this.f23919c = false;
        }

        @Override // android.util.Printer
        public final void println(String r5) {
            if (TextUtils.isEmpty(r5) == false) goto L5;
            return;
        L5:
            i.b();
            if (r5.charAt(0) != '>') goto L17;
            if (this.f23919c == false) goto L17;
            Iterator<Printer> r3 = this.f23918b.iterator();
        L11:
            if (r3.hasNext() == false) goto L15;
            Printer r4 = r3.next();
            if (this.f23917a.contains(r4) == true) goto L11;
            this.f23917a.add(r4);
            goto L11
        L15:
            this.f23918b.clear();
            this.f23919c = false;
        L17:
            if (this.f23917a.size() <= i.c()) goto L19;
            Log.e("LooperPrinterUtils", "wrapper contains too many printer,please check if the useless printer have been removed");
        L19:
            Iterator<Printer> r6 = this.f23917a.iterator();
        L21:
            if (r6.hasNext() == false) goto L25;
            Printer r7 = r6.next();
            if (r7 == null) goto L21;
            r7.println(r5);
            goto L21
        L25:
            r5.charAt(0);
            i.b();
        }
    }

    static {
    }

    public static void a() {
        if (f23915c == true) goto L13;
        f23915c = true;
        f23914b = new b();
        Printer r3 = d();
        f23916d = r3;
        if (r3 == null) goto L9;
        f23914b.f23917a.add(r3);
    L9:
        if (com.apm.insight.e.s() == false) goto L12;
        Looper.getMainLooper().setMessageLogging(f23914b);
        return;
    L12:
        return;
    }

    static /* synthetic */ a b() {
        return null;
    }

    static /* synthetic */ int c() {
        return f23913a;
    }

    private static Printer d() {
        Field r3 = Class.forName("android.os.Looper").getDeclaredField("mLogging");     // Catch: Exception -> L4
        r3.setAccessible(true);     // Catch: Exception -> L4
        return (Printer) r3.get(Looper.getMainLooper());
    L4:
        return null;
    }

    public static void a(Printer r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (f23914b.f23918b.contains(r3) == true) goto L8;
        f23914b.f23918b.add(r3);
        f23914b.f23919c = true;
        return;
    }
}
