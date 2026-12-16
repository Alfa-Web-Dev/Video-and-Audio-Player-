package com.bumptech.glide.load.engine;

import android.util.Log;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Key;
import java.io.IOException;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class GlideException extends Exception {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final StackTraceElement[] f24794g = null;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f24795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Key f24796b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DataSource f24797c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Class f24798d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f24799e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Exception f24800f;

    private static final class IndentedAppendable implements Appendable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Appendable f24801a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f24802b;

        IndentedAppendable(Appendable r3) {
            this.f24802b = true;
            this.f24801a = r3;
        }

        private CharSequence a(CharSequence r3) {
            if (r3 != null) goto L5;
            return "";
        L5:
            return r3;
        }

        @Override // java.lang.Appendable
        public Appendable append(char r4) {
            boolean r3 = false;
            if (this.f24802b == false) goto L6;
            this.f24802b = false;
            this.f24801a.append("  ");
        L6:
            if (r4 != '\n') goto L8;
            r3 = true;
        L8:
            this.f24802b = r3;
            this.f24801a.append(r4);
            return this;
        }

        @Override // java.lang.Appendable
        public Appendable append(CharSequence r3) {
            CharSequence r4 = a(r3);
            return append(r4, 0, r4.length());
        }

        @Override // java.lang.Appendable
        public Appendable append(CharSequence r4, int r5, int r6) {
            CharSequence r7 = a(r4);
            boolean r3 = false;
            if (this.f24802b == false) goto L6;
            this.f24802b = false;
            this.f24801a.append("  ");
        L6:
            if (r7.length() > 0) goto L8;
        L10:
            this.f24802b = r3;
            this.f24801a.append(r7, r5, r6);
            return this;
        L8:
            if (r7.charAt(r6 - 1) != '\n') goto L10;
            r3 = true;
            goto L10
        }
    }

    static {
        f24794g = new StackTraceElement[0];
    }

    public GlideException(String r3) {
        this(r3, Collections.EMPTY_LIST);
    }

    private void a(Throwable r3, List r4) {
        if ((r3 instanceof GlideException) == false) goto L9;
        Iterator r5 = ((GlideException) r3).g().iterator();
    L6:
        if (r5.hasNext() == false) goto L8;
        a((Throwable) r5.next(), r4);
        goto L6
    L8:
        return;
    L9:
        r4.add(r3);
    }

    private static void b(List r3, Appendable r4) {
        c(r3, r4);     // Catch: IOException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeException(e);
    }

    private static void c(List r5, Appendable r6) {
        int r3 = r5.size();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L9;
        int r7 = r4 + 1;
        r6.append("Cause (").append(String.valueOf(r7)).append(" of ").append(String.valueOf(r3)).append("): ");
        Throwable r8 = (Throwable) r5.get(r4);
        if ((r8 instanceof GlideException) == false) goto L7;
        ((GlideException) r8).j(r6);
    L8:
        r4 = r7;
        goto L3
    L7:
        d(r8, r6);
        goto L8
    }

    private static void d(Throwable r3, Appendable r4) {
        r4.append(r3.getClass().toString()).append(": ").append(r3.getMessage()).append('\n');     // Catch: IOException -> L4
        return;
    L5:
        throw new RuntimeException(r3);
    }

    private void j(Appendable r3) {
        d(this, r3);
        b(g(), new IndentedAppendable(r3));
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        return this;
    }

    public List g() {
        return this.f24795a;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        StringBuilder r3 = new StringBuilder(71);
        r3.append(this.f24799e);
        String r4 = "";
        if (this.f24798d == null) goto L5;
        String r5 = ", " + this.f24798d;
    L6:
        r3.append(r5);
        if (this.f24797c == null) goto L9;
        String r6 = ", " + this.f24797c;
    L10:
        r3.append(r6);
        if (this.f24796b == null) goto L13;
        r4 = ", " + this.f24796b;
    L13:
        r3.append(r4);
        List r7 = h();
        if (r7.isEmpty() == false) goto L18;
        return r3.toString();
    L18:
        if (r7.size() != 1) goto L20;
        r3.append("\nThere was 1 root cause:");
    L21:
        Iterator r8 = r7.iterator();
    L23:
        if (r8.hasNext() == false) goto L25;
        Throwable r9 = (Throwable) r8.next();
        r3.append('\n');
        r3.append(r9.getClass().getName());
        r3.append('(');
        r3.append(r9.getMessage());
        r3.append(')');
        goto L23
    L25:
        r3.append("\n call GlideException#logRootCauses(String) for more detail");
        return r3.toString();
    L20:
        r3.append("\nThere were ");
        r3.append(r7.size());
        r3.append(" root causes:");
        goto L21
    L9:
        r6 = "";
        goto L10
    L5:
        r5 = "";
        goto L6
    }

    public List h() {
        ArrayList r3 = new ArrayList();
        a(this, r3);
        return r3;
    }

    public void i(String r7) {
        List r3 = h();
        int r4 = r3.size();
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L5;
        StringBuilder r6 = new StringBuilder();
        r6.append("Root cause (");
        int r8 = r5 + 1;
        r6.append(r8);
        r6.append(" of ");
        r6.append(r4);
        r6.append(")");
        Log.i(r7, r6.toString(), (Throwable) r3.get(r5));
        r5 = r8;
        goto L3
    }

    void k(Key r3, DataSource r4) {
        m(r3, r4, null);
    }

    void m(Key r3, DataSource r4, Class r5) {
        this.f24796b = r3;
        this.f24797c = r4;
        this.f24798d = r5;
    }

    public void n(Exception r3) {
        this.f24800f = r3;
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        printStackTrace(System.err);
    }

    public GlideException(String r3, Throwable r4) {
        this(r3, Collections.singletonList(r4));
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream r3) {
        j(r3);
    }

    public GlideException(String r3, List r4) {
        this.f24799e = r3;
        setStackTrace(f24794g);
        this.f24795a = r4;
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter r3) {
        j(r3);
    }
}
