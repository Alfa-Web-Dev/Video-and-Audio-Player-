package com.google.android.datatransport.runtime.firebase.transport;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class LogSourceMetrics {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final LogSourceMetrics f33187c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f33188a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f33189b;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f33190a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List f33191b;

        Builder() {
            this.f33190a = "";
            this.f33191b = new ArrayList();
        }

        public LogSourceMetrics a() {
            return new LogSourceMetrics(this.f33190a, Collections.unmodifiableList(this.f33191b));
        }

        public Builder b(List r3) {
            this.f33191b = r3;
            return this;
        }

        public Builder c(String r3) {
            this.f33190a = r3;
            return this;
        }
    }

    static {
        f33187c = new Builder().a();
    }

    LogSourceMetrics(String r3, List r4) {
        this.f33188a = r3;
        this.f33189b = r4;
    }

    public static Builder c() {
        return new Builder();
    }

    public List a() {
        return this.f33189b;
    }

    public String b() {
        return this.f33188a;
    }
}
