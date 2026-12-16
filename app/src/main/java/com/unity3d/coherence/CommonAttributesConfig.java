package com.unity3d.coherence;

/* JADX INFO: loaded from: classes6.dex */
public final class CommonAttributesConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f79950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f79951b;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f79952a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f79953b;

        public Builder() {
            this.f79952a = 0;
            this.f79953b = 0;
        }

        public CommonAttributesConfig a() {
            return new CommonAttributesConfig(this.f79952a, this.f79953b, null);
        }
    }

    /* synthetic */ CommonAttributesConfig(int r3, int r4, b r5) {
        this(r3, r4);
    }

    int a() {
        return this.f79951b;
    }

    int b() {
        return this.f79950a;
    }

    private CommonAttributesConfig(int r3, int r4) {
        this.f79950a = r3;
        this.f79951b = r4;
    }
}
