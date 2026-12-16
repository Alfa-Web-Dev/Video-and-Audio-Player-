package com.google.firebase.installations.local;

import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes4.dex */
@AutoValue
public abstract class PersistedInstallationEntry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static PersistedInstallationEntry f44134a;

    @AutoValue.Builder
    public static abstract class Builder {
        public Builder() {
        }

        public abstract PersistedInstallationEntry a();

        public abstract Builder b(String r3);

        public abstract Builder c(long r3);

        public abstract Builder d(String r3);

        public abstract Builder e(String r3);

        public abstract Builder f(String r3);

        public abstract Builder g(PersistedInstallation.RegistrationStatus r3);

        public abstract Builder h(long r3);
    }

    static {
        f44134a = a().a();
    }

    public PersistedInstallationEntry() {
    }

    public static Builder a() {
        return new AutoValue_PersistedInstallationEntry.Builder().h(0).g(PersistedInstallation.RegistrationStatus.f44128a).c(0);
    }

    public abstract String b();

    public abstract long c();

    public abstract String d();

    public abstract String e();

    public abstract String f();

    public abstract PersistedInstallation.RegistrationStatus g();

    public abstract long h();

    public boolean i() {
        if (g() != PersistedInstallation.RegistrationStatus.f44132e) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean j() {
        if (g() != PersistedInstallation.RegistrationStatus.f44129b) goto L5;
        return true;
    L5:
        if (g() == PersistedInstallation.RegistrationStatus.f44128a) goto L11;
        return false;
    L11:
        return true;
    }

    public boolean k() {
        if (g() != PersistedInstallation.RegistrationStatus.f44131d) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean l() {
        if (g() != PersistedInstallation.RegistrationStatus.f44130c) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean m() {
        if (g() != PersistedInstallation.RegistrationStatus.f44128a) goto L6;
        return true;
    L6:
        return false;
    }

    public abstract Builder n();

    public PersistedInstallationEntry o(String r3, long r4, long r5) {
        return n().b(r3).c(r4).h(r5).a();
    }

    public PersistedInstallationEntry p() {
        return n().b(null).a();
    }

    public PersistedInstallationEntry q(String r3) {
        return n().e(r3).g(PersistedInstallation.RegistrationStatus.f44132e).a();
    }

    public PersistedInstallationEntry r() {
        return n().g(PersistedInstallation.RegistrationStatus.f44129b).a();
    }

    public PersistedInstallationEntry s(String r3, String r4, long r5, String r6, long r7) {
        return n().d(r3).g(PersistedInstallation.RegistrationStatus.f44131d).b(r6).f(r4).c(r7).h(r5).a();
    }

    public PersistedInstallationEntry t(String r3) {
        return n().d(r3).g(PersistedInstallation.RegistrationStatus.f44130c).a();
    }
}
