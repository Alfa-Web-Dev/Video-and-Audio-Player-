package org.junit.runner;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public class Description implements Serializable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Pattern f99437f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Description f99438g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Description f99439h = null;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Collection f99440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f99441b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Serializable f99442c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Annotation[] f99443d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile Class f99444e;

    static {
        f99437f = Pattern.compile("([\\s\\S]*)\\((.*)\\)");
        f99438g = new Description(null, "No Tests", new Annotation[0]);
        f99439h = new Description(null, "Test mechanism", new Annotation[0]);
    }

    private Description(Class r3, String r4, Annotation... r5) {
        this(r3, r4, r4, r5);
    }

    public static Description f(Class r3) {
        return new Description(r3, r3.getName(), r3.getAnnotations());
    }

    public static Description g(Class r3, Annotation... r4) {
        return new Description(r3, r3.getName(), r4);
    }

    public static Description h(String r3, Annotation... r4) {
        return new Description(null, r3, r4);
    }

    public static Description i(Class r3, String r4) {
        return new Description(r3, m(r4, r3.getName()), new Annotation[0]);
    }

    public static Description j(Class r3, String r4, Annotation... r5) {
        return new Description(r3, m(r4, r3.getName()), r5);
    }

    public static Description k(String r3, String r4, Annotation... r5) {
        return new Description(null, m(r4, r3), r5);
    }

    private static String m(String r3, String r4) {
        return String.format("%s(%s)", new Object[]{r3, r4});
    }

    private String w(int r3, String r4) {
        Matcher r5 = f99437f.matcher(toString());
        if (r5.matches() == true) goto L5;
        return r4;
    L5:
        return r5.group(r3);
    }

    public void a(Description r3) {
        this.f99440a.add(r3);
    }

    public Description d() {
        return new Description(this.f99444e, this.f99441b, this.f99443d);
    }

    public boolean equals(Object r3) {
        if ((r3 instanceof Description) == true) goto L7;
        return false;
    L7:
        return this.f99442c.equals(((Description) r3).f99442c);
    }

    public int hashCode() {
        return this.f99442c.hashCode();
    }

    public Annotation n(Class r6) {
        Annotation[] r3 = this.f99443d;
        int r4 = r3.length;
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L9;
        Annotation r7 = r3[r5];
        if (r7.annotationType().equals(r6) == true) goto L7;
        r5 = r5 + 1;
        goto L3
    L7:
        return (Annotation) r6.cast(r7);
    L9:
        return null;
    }

    public ArrayList o() {
        return new ArrayList(this.f99440a);
    }

    public String p() {
        if (this.f99444e == null) goto L7;
        return this.f99444e.getName();
    L7:
        return w(2, toString());
    }

    public String q() {
        return this.f99441b;
    }

    public String r() {
        return w(1, null);
    }

    public Class s() {
        if (this.f99444e != null) goto L5;
        String r3 = p();
        if (r3 != null) goto L12;
        return null;
    L12:
        this.f99444e = Class.forName(r3, false, getClass().getClassLoader());     // Catch: ClassNotFoundException -> L11
        return this.f99444e;
    L11:
        return null;
    L5:
        return this.f99444e;
    }

    public boolean t() {
        return equals(f99438g);
    }

    public String toString() {
        return q();
    }

    public boolean u() {
        return !v();
    }

    public boolean v() {
        return this.f99440a.isEmpty();
    }

    public int x() {
        if (v() == false) goto L6;
        return 1;
    L6:
        Iterator r3 = this.f99440a.iterator();
        int r4 = 0;
    L8:
        if (r3.hasNext() == false) goto L10;
        r4 = r4 + ((Description) r3.next()).x();
        goto L8
    L10:
        return r4;
    }

    private Description(Class r3, String r4, Serializable r5, Annotation... r6) {
        this.f99440a = new ConcurrentLinkedQueue();
        if (r4 == null) goto L12;
        if (r4.length() == 0) goto L12;
        if (r5 == null) goto L10;
        this.f99444e = r3;
        this.f99441b = r4;
        this.f99442c = r5;
        this.f99443d = r6;
        return;
    L10:
        throw new IllegalArgumentException("The unique id must not be null.");
    L12:
        throw new IllegalArgumentException("The display name must not be empty.");
    }
}
