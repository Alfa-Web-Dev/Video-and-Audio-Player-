package com.google.crypto.tink.internal;

import com.google.crypto.tink.Annotations;
import com.google.crypto.tink.annotations.Alpha;
import com.google.errorprone.annotations.Immutable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
@Alpha
public final class MonitoringAnnotations implements Annotations {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final MonitoringAnnotations f39129b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f39130a;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private HashMap f39131a;

        public Builder() {
            this.f39131a = new HashMap();
        }

        public MonitoringAnnotations a() {
            if (this.f39131a == null) goto L7;
            MonitoringAnnotations r3 = new MonitoringAnnotations(Collections.unmodifiableMap(this.f39131a), null);
            this.f39131a = null;
            return r3;
        L7:
            throw new IllegalStateException("cannot call build() twice");
        }
    }

    static {
        f39129b = b().a();
    }

    /* synthetic */ MonitoringAnnotations(Map r3, g r4) {
        this(r3);
    }

    public static Builder b() {
        return new Builder();
    }

    public boolean a() {
        return this.f39130a.isEmpty();
    }

    public boolean equals(Object r3) {
        if ((r3 instanceof MonitoringAnnotations) == true) goto L7;
        return false;
    L7:
        return this.f39130a.equals(((MonitoringAnnotations) r3).f39130a);
    }

    public int hashCode() {
        return this.f39130a.hashCode();
    }

    public String toString() {
        return this.f39130a.toString();
    }

    private MonitoringAnnotations(Map r3) {
        this.f39130a = r3;
    }
}
