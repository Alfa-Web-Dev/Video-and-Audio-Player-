package org.slf4j.helpers;

import cz.msebera.android.httpclient.message.TokenParser;
import java.util.Iterator;
import java.util.List;
import org.slf4j.Marker;

/* JADX INFO: loaded from: classes4.dex */
public class BasicMarker implements Marker {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f99696c = "[ ";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f99697d = " ]";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static String f99698e = ", ";
    private static final long serialVersionUID = -2849567615646933777L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f99699a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f99700b;

    static {
    }

    public boolean d() {
        if (this.f99700b.size() <= 0) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean equals(Object r3) {
        if (this != r3) goto L6;
        return true;
    L6:
        if (r3 != null) goto L9;
        return false;
    L9:
        if ((r3 instanceof Marker) == true) goto L12;
        return false;
    L12:
        return this.f99699a.equals(((Marker) r3).getName());
    }

    public Iterator g() {
        return this.f99700b.iterator();
    }

    @Override // org.slf4j.Marker
    public String getName() {
        return this.f99699a;
    }

    public int hashCode() {
        return this.f99699a.hashCode();
    }

    public String toString() {
        if (d() == false) goto L5;
        Iterator r3 = g();
        StringBuilder r4 = new StringBuilder(getName());
        r4.append(TokenParser.SP);
        r4.append(f99696c);
    L8:
        if (r3.hasNext() == false) goto L12;
        r4.append(((Marker) r3.next()).getName());
        if (r3.hasNext() == false) goto L8;
        r4.append(f99698e);
        goto L8
    L12:
        r4.append(f99697d);
        return r4.toString();
    L5:
        return getName();
    }
}
