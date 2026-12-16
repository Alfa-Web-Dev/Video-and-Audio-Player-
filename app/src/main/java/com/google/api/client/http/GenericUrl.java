package com.google.api.client.http;

import com.google.api.client.util.GenericData;
import com.google.api.client.util.Preconditions;
import com.google.api.client.util.escape.CharEscapers;
import com.google.api.client.util.escape.Escaper;
import com.google.api.client.util.escape.PercentEscaper;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class GenericUrl extends GenericData {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Escaper f35177g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f35178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f35179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f35180c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f35181d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List f35182e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f35183f;

    static {
        f35177g = new PercentEscaper("=&-_.!~*'()@:$,;/?:", false);
    }

    public GenericUrl() {
        this.f35181d = -1;
    }

    static void b(Set r4, StringBuilder r5) {
        Iterator r6 = r4.iterator();
        boolean r3 = true;
    L4:
        if (r6.hasNext() == false) goto L14;
        Map.Entry r7 = (Map.Entry) r6.next();
        Object r8 = r7.getValue();
        if (r8 == null) goto L4;
        String r9 = CharEscapers.e((String) r7.getKey());
        if ((r8 instanceof Collection) == true) goto L9;
        r3 = c(r3, r5, r9, r8);
        goto L4
    L9:
        Iterator r10 = ((Collection) r8).iterator();
    L11:
        if (r10.hasNext() == false) goto L4;
        r3 = c(r3, r5, r9, r10.next());
        goto L11
    }

    private static boolean c(boolean r3, StringBuilder r4, String r5, Object r6) {
        if (r3 == false) goto L4;
        r4.append('?');
        r3 = false;
    L5:
        r4.append(r5);
        String r7 = CharEscapers.e(r6.toString());
        if (r7.length() == 0) goto L8;
        r4.append('=');
        r4.append(r7);
    L8:
        return r3;
    L4:
        r4.append('&');
        goto L5
    }

    private void e(StringBuilder r5) {
        int r3 = this.f35182e.size();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L11;
        String r6 = (String) this.f35182e.get(r4);
        if (r4 == 0) goto L8;
        r5.append('/');
    L8:
        if (r6.length() == 0) goto L10;
        r5.append(CharEscapers.c(r6));
    L10:
        r4 = r4 + 1;
        goto L3
    }

    private static URL r(String r3) {
        return new URL(r3);
    L4:
        e = move-exception;
        throw new IllegalArgumentException(e);
    }

    public static List y(String r6) {
        if (r6 != null) goto L4;
        return null;
    L4:
        if (r6.length() == 0) goto L22;
        ArrayList r3 = new ArrayList();
        int r4 = 0;
        boolean r5 = true;
    L7:
        if (r5 == false) goto L16;
        int r7 = r6.indexOf(47, r4);
        if (r7 == (-1)) goto L11;
        boolean r8 = true;
    L12:
        if (r8 == false) goto L14;
        String r9 = r6.substring(r4, r7);
    L15:
        r3.add(CharEscapers.a(r9));
        r4 = r7 + 1;
        r5 = r8;
        goto L7
    L14:
        r9 = r6.substring(r4);
        goto L15
    L11:
        r8 = false;
        goto L12
    L16:
        return r3;
    L22:
        return null;
    }

    public final URL A(String r3) {
        return new URL(z(), r3);
    L4:
        e = move-exception;
        throw new IllegalArgumentException(e);
    }

    @Override // com.google.api.client.util.GenericData, java.util.AbstractMap
    public /* bridge */ /* synthetic */ GenericData clone() {
        return j();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object r3) {
        if (this != r3) goto L6;
        return true;
    L6:
        if (super.equals(r3) == true) goto L8;
        return false;
    L8:
        if ((r3 instanceof GenericUrl) == true) goto L11;
        return false;
    L11:
        return f().equals(((GenericUrl) r3).toString());
    }

    public final String f() {
        String r3 = String.valueOf(g());
        String r4 = String.valueOf(i());
        if (r4.length() == 0) goto L7;
        return r3.concat(r4);
    L7:
        return new String(r3);
    }

    public final String g() {
        StringBuilder r3 = new StringBuilder();
        r3.append((String) Preconditions.d(this.f35178a));
        r3.append("://");
        String r4 = this.f35180c;
        if (r4 == null) goto L5;
        r3.append(CharEscapers.f(r4));
        r3.append('@');
    L5:
        r3.append((String) Preconditions.d(this.f35179b));
        int r5 = this.f35181d;
        if (r5 == (-1)) goto L9;
        r3.append(':');
        r3.append(r5);
    L9:
        return r3.toString();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        return f().hashCode();
    }

    public final String i() {
        StringBuilder r3 = new StringBuilder();
        if (this.f35182e == null) goto L5;
        e(r3);
    L5:
        b(entrySet(), r3);
        String r4 = this.f35183f;
        if (r4 == null) goto L9;
        r3.append('#');
        r3.append(f35177g.a(r4));
    L9:
        return r3.toString();
    }

    public GenericUrl j() {
        GenericUrl r3 = (GenericUrl) super.clone();
        if (this.f35182e == null) goto L5;
        r3.f35182e = new ArrayList(this.f35182e);
    L5:
        return r3;
    }

    public String l() {
        return this.f35183f;
    }

    public String m() {
        return this.f35179b;
    }

    public List n() {
        return this.f35182e;
    }

    public int o() {
        return this.f35181d;
    }

    public final String q() {
        return this.f35178a;
    }

    public GenericUrl s(String r3, Object r4) {
        return (GenericUrl) super.set(r3, r4);
    }

    @Override // com.google.api.client.util.GenericData
    public /* bridge */ /* synthetic */ GenericData set(String r3, Object r4) {
        return s(r3, r4);
    }

    public final void t(String r3) {
        this.f35179b = (String) Preconditions.d(r3);
    }

    @Override // java.util.AbstractMap
    public String toString() {
        return f();
    }

    public void u(List r3) {
        this.f35182e = r3;
    }

    public final void v(int r3) {
        if (r3 < (-1)) goto L5;
        boolean r4 = true;
    L6:
        Preconditions.b(r4, "expected port >= -1");
        this.f35181d = r3;
        return;
    L5:
        r4 = false;
        goto L6
    }

    public void w(String r3) {
        this.f35182e = y(r3);
    }

    public final void x(String r3) {
        this.f35178a = (String) Preconditions.d(r3);
    }

    public final URL z() {
        return r(f());
    }

    @Override // com.google.api.client.util.GenericData, java.util.AbstractMap
    public /* bridge */ /* synthetic */ Object clone() {
        return j();
    }

    public GenericUrl(String r3) {
        this(r(r3));
    }

    public GenericUrl(URL r9) {
        this(r9.getProtocol(), r9.getHost(), r9.getPort(), r9.getPath(), r9.getRef(), r9.getQuery(), r9.getUserInfo());
    }

    private GenericUrl(String r3, String r4, int r5, String r6, String r7, String r8, String r9) {
        this.f35181d = -1;
        this.f35178a = r3.toLowerCase();
        this.f35179b = r4;
        this.f35181d = r5;
        this.f35182e = y(r6);
        String r10 = null;
        if (r7 == null) goto L5;
        String r11 = CharEscapers.a(r7);
    L6:
        this.f35183f = r11;
        if (r8 == null) goto L9;
        UrlEncodedParser.c(r8, this);
    L9:
        if (r9 == null) goto L11;
        r10 = CharEscapers.a(r9);
    L11:
        this.f35180c = r10;
        return;
    L5:
        r11 = null;
        goto L6
    }
}
