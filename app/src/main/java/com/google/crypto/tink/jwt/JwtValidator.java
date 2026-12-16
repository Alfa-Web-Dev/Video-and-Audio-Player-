package com.google.crypto.tink.jwt;

import com.google.errorprone.annotations.Immutable;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Optional;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class JwtValidator {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Duration f39399j = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Optional f39400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f39401b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Optional f39402c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f39403d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Optional f39404e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f39405f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f39406g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f39407h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Duration f39408i;

    public static final class Builder {
    }

    static {
        f39399j = q1.a(10);
    }

    public String toString() {
        ArrayList r3 = new ArrayList();
        if (this.f39400a.isPresent() == false) goto L6;
        r3.add("expectedTypeHeader=" + ((String) this.f39400a.get()));
    L6:
        if (this.f39401b == false) goto L9;
        r3.add("ignoreTypeHeader");
    L9:
        if (this.f39402c.isPresent() == false) goto L12;
        r3.add("expectedIssuer=" + ((String) this.f39402c.get()));
    L12:
        if (this.f39403d == false) goto L15;
        r3.add("ignoreIssuer");
    L15:
        if (this.f39404e.isPresent() == false) goto L18;
        r3.add("expectedAudience=" + ((String) this.f39404e.get()));
    L18:
        if (this.f39405f == false) goto L21;
        r3.add("ignoreAudiences");
    L21:
        if (this.f39406g == false) goto L24;
        r3.add("allowMissingExpiration");
    L24:
        if (this.f39407h == false) goto L27;
        r3.add("expectIssuedInThePast");
    L27:
        if (p1.a(this.f39408i) == true) goto L29;
        r3.add("clockSkew=" + String.valueOf(this.f39408i));
    L29:
        StringBuilder r4 = new StringBuilder();
        r4.append("JwtValidator{");
        Iterator r5 = r3.iterator();
        String r6 = "";
    L31:
        if (r5.hasNext() == false) goto L33;
        String r7 = (String) r5.next();
        r4.append(r6);
        r4.append(r7);
        r6 = ",";
        goto L31
    L33:
        r4.append("}");
        return r4.toString();
    }
}
