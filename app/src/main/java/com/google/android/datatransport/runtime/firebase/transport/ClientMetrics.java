package com.google.android.datatransport.runtime.firebase.transport;

import com.google.android.datatransport.runtime.ProtoEncoderDoNotUse;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class ClientMetrics {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ClientMetrics f33161e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TimeWindow f33162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f33163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final GlobalMetrics f33164c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f33165d;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private TimeWindow f33166a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List f33167b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private GlobalMetrics f33168c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f33169d;

        Builder() {
            this.f33166a = null;
            this.f33167b = new ArrayList();
            this.f33168c = null;
            this.f33169d = "";
        }

        public Builder a(LogSourceMetrics r3) {
            this.f33167b.add(r3);
            return this;
        }

        public ClientMetrics b() {
            return new ClientMetrics(this.f33166a, Collections.unmodifiableList(this.f33167b), this.f33168c, this.f33169d);
        }

        public Builder c(String r3) {
            this.f33169d = r3;
            return this;
        }

        public Builder d(GlobalMetrics r3) {
            this.f33168c = r3;
            return this;
        }

        public Builder e(TimeWindow r3) {
            this.f33166a = r3;
            return this;
        }
    }

    static {
        f33161e = new Builder().b();
    }

    ClientMetrics(TimeWindow r3, List r4, GlobalMetrics r5, String r6) {
        this.f33162a = r3;
        this.f33163b = r4;
        this.f33164c = r5;
        this.f33165d = r6;
    }

    public static Builder e() {
        return new Builder();
    }

    public String a() {
        return this.f33165d;
    }

    public GlobalMetrics b() {
        return this.f33164c;
    }

    public List c() {
        return this.f33163b;
    }

    public TimeWindow d() {
        return this.f33162a;
    }

    public byte[] f() {
        return ProtoEncoderDoNotUse.a(this);
    }
}
