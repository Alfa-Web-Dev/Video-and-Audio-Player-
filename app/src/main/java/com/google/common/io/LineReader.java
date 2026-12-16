package com.google.common.io;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import com.google.common.base.Preconditions;
import java.io.Reader;
import java.nio.CharBuffer;
import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@J2ktIncompatible
@GwtIncompatible
public final class LineReader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Readable f37647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Reader f37648b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CharBuffer f37649c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final char[] f37650d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Queue f37651e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final LineBuffer f37652f;

    public LineReader(Readable r3) {
        CharBuffer r4 = CharStreams.e();
        this.f37649c = r4;
        this.f37650d = r4.array();
        this.f37651e = new ArrayDeque();
        this.f37652f = new AnonymousClass1(this);
        this.f37647a = (Readable) Preconditions.t(r3);
        if ((r3 instanceof Reader) == false) goto L5;
        Reader r5 = (Reader) r3;
    L6:
        this.f37648b = r5;
        return;
    L5:
        r5 = null;
        goto L6
    }

    static /* synthetic */ Queue a(LineReader r3) {
        return r3.f37651e;
    }

    public String b() {
    L3:
        if (this.f37651e.peek() != null) goto L13;
        Java8Compatibility.a(this.f37649c);
        Reader r3 = this.f37648b;
        if (r3 == null) goto L7;
        char[] r4 = this.f37650d;
        int r5 = r3.read(r4, 0, r4.length);
    L9:
        if (r5 == (-1)) goto L10;
        this.f37652f.a(this.f37650d, 0, r5);
        goto L3
    L10:
        this.f37652f.b();
        goto L13
    L7:
        r5 = this.f37647a.read(this.f37649c);
    L13:
        return (String) this.f37651e.poll();
    }
}
