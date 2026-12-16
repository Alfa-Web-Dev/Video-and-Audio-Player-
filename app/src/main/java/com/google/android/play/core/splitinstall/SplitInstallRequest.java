package com.google.android.play.core.splitinstall;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class SplitInstallRequest {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f34682a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f34683b;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f34684a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f34685b;

        /* synthetic */ Builder(zzai r3) {
            this.f34684a = new ArrayList();
            this.f34685b = new ArrayList();
        }

        static /* bridge */ /* synthetic */ List c(Builder r3) {
            return r3.f34685b;
        }

        static /* bridge */ /* synthetic */ List d(Builder r3) {
            return r3.f34684a;
        }

        public Builder a(String r3) {
            this.f34684a.add(r3);
            return this;
        }

        public SplitInstallRequest b() {
            return new SplitInstallRequest(this, null);
        }
    }

    /* synthetic */ SplitInstallRequest(Builder r3, zzaj r4) {
        this.f34682a = new ArrayList(Builder.d(r3));
        this.f34683b = new ArrayList(Builder.c(r3));
    }

    public static Builder c() {
        return new Builder(null);
    }

    public List a() {
        return this.f34683b;
    }

    public List b() {
        return this.f34682a;
    }

    public String toString() {
        return String.format("SplitInstallRequest{modulesNames=%s,languages=%s}", new Object[]{this.f34682a, this.f34683b});
    }
}
