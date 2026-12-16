package com.unity3d.coherence;

import android.content.Context;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class CoherenceInitConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f79941a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f79942b;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f79943a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f79944b;

        public Builder(Context r3) {
            Objects.requireNonNull(r3, "context must not be null");
            Context r4 = r3.getApplicationContext();
            if (r4 == null) goto L5;
            r3 = r4;
        L5:
            this.f79943a = r3;
        }

        public CoherenceInitConfig a() {
            return new CoherenceInitConfig(this.f79943a, this.f79944b, null);
        }

        public Builder b(int r3) {
            this.f79944b = r3;
            return this;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface Source {
    }

    /* synthetic */ CoherenceInitConfig(Context r3, int r4, a r5) {
        this(r3, r4);
    }

    Context a() {
        return this.f79941a;
    }

    int b() {
        return this.f79942b;
    }

    private CoherenceInitConfig(Context r3, int r4) {
        this.f79941a = r3;
        this.f79942b = r4;
    }
}
