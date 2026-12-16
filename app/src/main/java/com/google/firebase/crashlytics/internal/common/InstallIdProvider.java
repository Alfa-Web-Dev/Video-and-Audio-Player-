package com.google.firebase.crashlytics.internal.common;

import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes4.dex */
public interface InstallIdProvider {

    @AutoValue
    public static abstract class InstallIds {
        public InstallIds() {
        }

        static InstallIds a(String r3, FirebaseInstallationId r4) {
            return new AutoValue_InstallIdProvider_InstallIds(r3, r4.b(), r4.a());
        }

        public static InstallIds b(String r3) {
            return new AutoValue_InstallIdProvider_InstallIds(r3, null, null);
        }

        public abstract String c();

        public abstract String d();

        public abstract String e();
    }

    InstallIds a();
}
