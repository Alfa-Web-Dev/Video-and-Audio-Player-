package com.google.android.ump;

/* JADX INFO: loaded from: classes4.dex */
public class ConsentRequestParameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f34953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f34954b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ConsentDebugSettings f34955c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f34956d;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f34957a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f34958b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ConsentDebugSettings f34959c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f34960d;

        public Builder() {
        }

        static /* bridge */ /* synthetic */ ConsentDebugSettings c(Builder r3) {
            return r3.f34959c;
        }

        static /* bridge */ /* synthetic */ String d(Builder r3) {
            return r3.f34958b;
        }

        static /* bridge */ /* synthetic */ String e(Builder r3) {
            return r3.f34960d;
        }

        static /* bridge */ /* synthetic */ boolean f(Builder r3) {
            return r3.f34957a;
        }

        public ConsentRequestParameters a() {
            return new ConsentRequestParameters(this, null);
        }

        public Builder b(boolean r3) {
            this.f34957a = r3;
            return this;
        }
    }

    /* synthetic */ ConsentRequestParameters(Builder r3, zzb r4) {
        this.f34953a = Builder.f(r3);
        this.f34954b = Builder.d(r3);
        this.f34955c = Builder.c(r3);
        this.f34956d = Builder.e(r3);
    }

    public ConsentDebugSettings a() {
        return this.f34955c;
    }

    public String b() {
        return this.f34956d;
    }

    public boolean c() {
        return this.f34953a;
    }

    public final String d() {
        return this.f34954b;
    }
}
