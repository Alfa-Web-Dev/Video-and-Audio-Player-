package com.google.crypto.tink.internal;

import com.google.crypto.tink.util.Bytes;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class PrefixMap<P> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Bytes f39153d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long[] f39154a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List[] f39155b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f39156c;

    public static class Builder<P> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map f39157a;

        public Builder() {
            this.f39157a = new HashMap();
        }

        public static /* synthetic */ List a(Bytes r3) {
            return new ArrayList();
        }

        public static /* synthetic */ int b(PrefixEntry r3, PrefixEntry r4) {
            return Long.compare(r3.f39158a, r4.f39158a);
        }

        public PrefixMap c() {
            List r3 = (List) this.f39157a.get(PrefixMap.a());
            if (r3 == null) goto L5;
            List r4 = Collections.unmodifiableList(new ArrayList(r3));
        L6:
            ArrayList r5 = new ArrayList();
            Iterator r6 = this.f39157a.entrySet().iterator();
        L8:
            if (r6.hasNext() == false) goto L12;
            Map.Entry r7 = (Map.Entry) r6.next();
            if (((Bytes) r7.getKey()).c() != 5) goto L8;
            long r8 = PrefixMap.b(((Bytes) r7.getKey()).d());
            ArrayList r9 = new ArrayList(((List) r7.getValue()).size() + r4.size());
            r9.addAll((Collection) r7.getValue());
            r9.addAll(r4);
            r5.add(new PrefixEntry(r8, Collections.unmodifiableList(r9)));
            goto L8
        L12:
            r5.sort(new p());
            long[] r10 = new long[r5.size()];
            List[] r11 = new List[r5.size()];
            int r12 = 0;
        L14:
            if (r12 >= r5.size()) goto L17;
            r10[r12] = ((PrefixEntry) r5.get(r12)).f39158a;
            r11[r12] = ((PrefixEntry) r5.get(r12)).f39159b;
            r12 = r12 + 1;
            goto L14
        L17:
            return new PrefixMap(r10, r11, r4, null);
        L5:
            r4 = Collections.EMPTY_LIST;
            goto L6
        }

        public Builder d(Bytes r3, Object r4) {
            Objects.requireNonNull(r3, "prefix must be non-null");
            Objects.requireNonNull(r4, "primitive must be non-null");
            if (r3.c() != 0) goto L5;
        L9:
            ((List) this.f39157a.computeIfAbsent(r3, new o())).add(r4);
            return this;
        L5:
            if (r3.c() == 5) goto L9;
            throw new GeneralSecurityException("PrefixMap only supports 0 and 5 byte prefixes");
        }
    }

    private static final class PrefixEntry<P> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final long f39158a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final List f39159b;

        PrefixEntry(long r3, List r4) {
            this.f39158a = r3;
            this.f39159b = r4;
        }
    }

    static {
        f39153d = Bytes.a(new byte[0]);
    }

    /* synthetic */ PrefixMap(long[] r3, List[] r4, List r5, q r6) {
        this(r3, r4, r5);
    }

    static /* bridge */ /* synthetic */ Bytes a() {
        return f39153d;
    }

    static /* bridge */ /* synthetic */ long b(byte[] r3) {
        return d(r3);
    }

    private static long d(byte[] r7) {
        return (((((((long) r7[0]) & 255) << 32) | ((((long) r7[1]) & 255) << 24)) | ((((long) r7[2]) & 255) << 16)) | ((((long) r7[3]) & 255) << 8)) | (255 & ((long) r7[4]));
    }

    public List c(byte[] r3) {
        Objects.requireNonNull(r3, "text must be non-null");
        if (this.f39154a.length == 0) goto L14;
        if (r3.length < 5) goto L14;
        long r4 = d(r3);
        int r5 = Arrays.binarySearch(this.f39154a, r4);
        if (r5 < 0) goto L12;
        return this.f39155b[r5];
    L12:
        return this.f39156c;
    L14:
        return this.f39156c;
    }

    private PrefixMap(long[] r3, List[] r4, List r5) {
        this.f39154a = r3;
        this.f39155b = r4;
        this.f39156c = r5;
    }
}
