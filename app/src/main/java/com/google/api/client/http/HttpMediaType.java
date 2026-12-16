package com.google.api.client.http;

import com.google.api.client.util.Preconditions;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public final class HttpMediaType {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Pattern f35197e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Pattern f35198f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Pattern f35199g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Pattern f35200h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f35201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f35202b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SortedMap f35203c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f35204d;

    static {
        f35197e = Pattern.compile("[\\w!#$&.+\\-\\^_]+|[*]");
        f35198f = Pattern.compile("[\\p{ASCII}&&[^\\p{Cntrl} ;/=\\[\\]\\(\\)\\<\\>\\@\\,\\:\\\"\\?\\=]]+");
        StringBuilder r3 = new StringBuilder((("[^\\s/=;\"]+".length() + 14) + "[^\\s/=;\"]+".length()) + ";.*".length());
        r3.append("\\s*(");
        r3.append("[^\\s/=;\"]+");
        r3.append(")/(");
        r3.append("[^\\s/=;\"]+");
        r3.append(")");
        r3.append("\\s*(");
        r3.append(";.*");
        r3.append(")?");
        f35199g = Pattern.compile(r3.toString(), 32);
        StringBuilder r4 = new StringBuilder(("\"([^\"]*)\"".length() + 1) + "[^\\s;\"]*".length());
        r4.append("\"([^\"]*)\"");
        r4.append("|");
        r4.append("[^\\s;\"]*");
        String r5 = String.valueOf(r4.toString());
        StringBuilder r6 = new StringBuilder(("[^\\s/=;\"]+".length() + 12) + r5.length());
        r6.append("\\s*;\\s*(");
        r6.append("[^\\s/=;\"]+");
        r6.append(")");
        r6.append("=(");
        r6.append(r5);
        r6.append(")");
        f35200h = Pattern.compile(r6.toString());
    }

    public HttpMediaType(String r3) {
        this.f35201a = "application";
        this.f35202b = "octet-stream";
        this.f35203c = new TreeMap();
        d(r3);
    }

    public static boolean c(String r3, String r4) {
        if (r3 != null) goto L4;
        if (r4 != null) goto L4;
        return true;
    L4:
        if (r3 == null) goto L10;
        if (r4 != null) goto L7;
        return false;
    L7:
        if (new HttpMediaType(r3).b(new HttpMediaType(r4)) == false) goto L14;
        return true;
    L14:
        return false;
    L10:
        return false;
    }

    private HttpMediaType d(String r6) {
        Matcher r7 = f35199g.matcher(r6);
        Preconditions.b(r7.matches(), "Type must be in the 'maintype/subtype; parameter=value' format");
        o(r7.group(1));
        n(r7.group(2));
        String r8 = r7.group(3);
        if (r8 == null) goto L11;
        Matcher r9 = f35200h.matcher(r8);
    L6:
        if (r9.find() == false) goto L11;
        String r3 = r9.group(1);
        String r4 = r9.group(3);
        if (r4 != null) goto L10;
        r4 = r9.group(2);
    L10:
        m(r3, r4);
    L11:
        return this;
    }

    static boolean i(String r3) {
        return f35198f.matcher(r3).matches();
    }

    private static String j(String r3) {
        String r4 = String.valueOf(r3.replace("\\", "\\\\").replace("\"", "\\\""));
        StringBuilder r5 = new StringBuilder(r4.length() + 2);
        r5.append("\"");
        r5.append(r4);
        r5.append("\"");
        return r5.toString();
    }

    public String a() {
        String r3 = this.f35204d;
        if (r3 == null) goto L5;
        return r3;
    L5:
        StringBuilder r4 = new StringBuilder();
        r4.append(this.f35201a);
        r4.append('/');
        r4.append(this.f35202b);
        SortedMap r5 = this.f35203c;
        if (r5 == null) goto L14;
        Iterator r6 = r5.entrySet().iterator();
    L9:
        if (r6.hasNext() == false) goto L14;
        Map.Entry r7 = (Map.Entry) r6.next();
        String r8 = (String) r7.getValue();
        r4.append("; ");
        r4.append((String) r7.getKey());
        r4.append("=");
        if (i(r8) == true) goto L13;
        r8 = j(r8);
    L13:
        r4.append(r8);
    L14:
        String r9 = r4.toString();
        this.f35204d = r9;
        return r9;
    }

    public boolean b(HttpMediaType r3) {
        if (r3 != null) goto L4;
        return false;
    L4:
        if (h().equalsIgnoreCase(r3.h()) == true) goto L6;
        return false;
    L6:
        if (g().equalsIgnoreCase(r3.g()) == false) goto L12;
        return true;
    L12:
        return false;
    }

    public Charset e() {
        String r3 = f("charset");
        if (r3 != null) goto L7;
        return null;
    L7:
        return Charset.forName(r3);
    }

    public boolean equals(Object r3) {
        if ((r3 instanceof HttpMediaType) == true) goto L5;
        return false;
    L5:
        HttpMediaType r4 = (HttpMediaType) r3;
        if (b(r4) == true) goto L8;
    L11:
        return false;
    L8:
        if (this.f35203c.equals(r4.f35203c) == false) goto L11;
        return true;
    }

    public String f(String r3) {
        return (String) this.f35203c.get(r3.toLowerCase());
    }

    public String g() {
        return this.f35202b;
    }

    public String h() {
        return this.f35201a;
    }

    public int hashCode() {
        return a().hashCode();
    }

    public HttpMediaType k(String r3) {
        this.f35204d = null;
        this.f35203c.remove(r3.toLowerCase());
        return this;
    }

    public HttpMediaType l(Charset r3) {
        if (r3 != null) goto L4;
        String r4 = null;
    L5:
        m("charset", r4);
        return this;
    L4:
        r4 = r3.name();
        goto L5
    }

    public HttpMediaType m(String r3, String r4) {
        if (r4 != null) goto L5;
        k(r3);
        return this;
    L5:
        Preconditions.b(f35198f.matcher(r3).matches(), "Name contains reserved characters");
        this.f35204d = null;
        this.f35203c.put(r3.toLowerCase(), r4);
        return this;
    }

    public HttpMediaType n(String r3) {
        Preconditions.b(f35197e.matcher(r3).matches(), "Subtype contains reserved characters");
        this.f35202b = r3;
        this.f35204d = null;
        return this;
    }

    public HttpMediaType o(String r3) {
        Preconditions.b(f35197e.matcher(r3).matches(), "Type contains reserved characters");
        this.f35201a = r3;
        this.f35204d = null;
        return this;
    }

    public String toString() {
        return a();
    }
}
