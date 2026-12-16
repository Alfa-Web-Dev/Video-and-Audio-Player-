package com.bumptech.glide.load.model;

import android.text.TextUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class LazyHeaders implements Headers {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f25020c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile Map f25021d;

    public static final class Builder {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final String f25022d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final Map f25023e = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f25024a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map f25025b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f25026c;

        static {
            String r3 = b();
            f25022d = r3;
            HashMap r4 = new HashMap(2);
            if (TextUtils.isEmpty(r3) == true) goto L5;
            r4.put("User-Agent", Collections.singletonList(new StringHeaderFactory(r3)));
        L5:
            f25023e = Collections.unmodifiableMap(r4);
        }

        public Builder() {
            this.f25024a = true;
            this.f25025b = f25023e;
            this.f25026c = true;
        }

        static String b() {
            String r3 = System.getProperty("http.agent");
            if (TextUtils.isEmpty(r3) == false) goto L5;
            return r3;
        L5:
            int r4 = r3.length();
            StringBuilder r5 = new StringBuilder(r3.length());
            int r6 = 0;
        L6:
            if (r6 >= r4) goto L17;
            char r7 = r3.charAt(r6);
            if (r7 > 31) goto L12;
            if (r7 == '\t') goto L12;
        L14:
            r5.append('?');
        L15:
            r6 = r6 + 1;
        L12:
            if (r7 >= 127) goto L14;
            r5.append(r7);
            goto L15
        L17:
            return r5.toString();
        }

        public LazyHeaders a() {
            this.f25024a = true;
            return new LazyHeaders(this.f25025b);
        }
    }

    static final class StringHeaderFactory implements LazyHeaderFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f25027a;

        StringHeaderFactory(String r3) {
            this.f25027a = r3;
        }

        @Override // com.bumptech.glide.load.model.LazyHeaderFactory
        public String a() {
            return this.f25027a;
        }

        public boolean equals(Object r3) {
            if ((r3 instanceof StringHeaderFactory) == true) goto L5;
            return false;
        L5:
            return this.f25027a.equals(((StringHeaderFactory) r3).f25027a);
        }

        public int hashCode() {
            return this.f25027a.hashCode();
        }

        public String toString() {
            return "StringHeaderFactory{value='" + this.f25027a + "'}";
        }
    }

    LazyHeaders(Map r3) {
        this.f25020c = Collections.unmodifiableMap(r3);
    }

    private String b(List r6) {
        StringBuilder r3 = new StringBuilder();
        int r4 = r6.size();
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L11;
        String r7 = ((LazyHeaderFactory) r6.get(r5)).a();
        if (TextUtils.isEmpty(r7) == true) goto L9;
        r3.append(r7);
        if (r5 == (r6.size() - 1)) goto L9;
        r3.append(',');
    L9:
        r5 = r5 + 1;
        goto L3
    L11:
        return r3.toString();
    }

    private Map c() {
        HashMap r3 = new HashMap();
        Iterator r4 = this.f25020c.entrySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L8;
        Map.Entry r5 = (Map.Entry) r4.next();
        String r6 = b((List) r5.getValue());
        if (TextUtils.isEmpty(r6) == true) goto L4;
        r3.put(r5.getKey(), r6);
        goto L4
    L8:
        return r3;
    }

    @Override // com.bumptech.glide.load.model.Headers
    public Map a() {
        if (this.f25021d != null) goto L15;
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L6:
        if (this.f25021d != null) goto L10;
        this.f25021d = Collections.unmodifiableMap(c());     // Catch: Throwable -> L8
    L10:
        monitor-exit(this);     // Catch: Throwable -> L8
    L15:
        return this.f25021d;
    }

    public boolean equals(Object r3) {
        if ((r3 instanceof LazyHeaders) == true) goto L5;
        return false;
    L5:
        return this.f25020c.equals(((LazyHeaders) r3).f25020c);
    }

    public int hashCode() {
        return this.f25020c.hashCode();
    }

    public String toString() {
        return "LazyHeaders{headers=" + this.f25020c + '}';
    }
}
