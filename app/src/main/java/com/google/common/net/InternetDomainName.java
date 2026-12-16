package com.google.common.net;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.CharMatcher;
import com.google.common.base.Joiner;
import com.google.common.base.Splitter;
import com.google.errorprone.annotations.Immutable;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class InternetDomainName {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final CharMatcher f37721b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Splitter f37722c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Joiner f37723d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final CharMatcher f37724e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final CharMatcher f37725f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final CharMatcher f37726g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final CharMatcher f37727h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f37728a;

    static {
        f37721b = CharMatcher.d(".。．｡");
        f37722c = Splitter.g('.');
        f37723d = Joiner.f('.');
        CharMatcher r3 = CharMatcher.d("-_");
        f37724e = r3;
        CharMatcher r4 = CharMatcher.h('0', '9');
        f37725f = r4;
        CharMatcher r5 = CharMatcher.h('a', 'z').u(CharMatcher.h('A', 'Z'));
        f37726g = r5;
        f37727h = r4.u(r5).u(r3);
    }

    public boolean equals(Object r3) {
        if (r3 != this) goto L6;
        return true;
    L6:
        if ((r3 instanceof InternetDomainName) == true) goto L8;
        return false;
    L8:
        return this.f37728a.equals(((InternetDomainName) r3).f37728a);
    }

    public int hashCode() {
        return this.f37728a.hashCode();
    }

    public String toString() {
        return this.f37728a;
    }
}
