package com.google.firebase.crashlytics.internal.model;

import com.google.auto.value.AutoValue;
import com.google.firebase.crashlytics.internal.DevelopmentPlatformProvider;

/* JADX INFO: loaded from: classes4.dex */
@AutoValue
public abstract class StaticSessionData {

    @AutoValue
    public static abstract class AppData {
        public AppData() {
        }

        public static AppData b(String r7, String r8, String r9, String r10, int r11, DevelopmentPlatformProvider r12) {
            return new AutoValue_StaticSessionData_AppData(r7, r8, r9, r10, r11, r12);
        }

        public abstract String a();

        public abstract int c();

        public abstract DevelopmentPlatformProvider d();

        public abstract String e();

        public abstract String f();

        public abstract String g();
    }

    @AutoValue
    public static abstract class DeviceData {
        public DeviceData() {
        }

        public static DeviceData c(int r12, String r13, int r14, long r15, long r17, boolean r19, int r20, String r21, String r22) {
            return new AutoValue_StaticSessionData_DeviceData(r12, r13, r14, r15, r17, r19, r20, r21, r22);
        }

        public abstract int a();

        public abstract int b();

        public abstract long d();

        public abstract boolean e();

        public abstract String f();

        public abstract String g();

        public abstract String h();

        public abstract int i();

        public abstract long j();
    }

    @AutoValue
    public static abstract class OsData {
        public OsData() {
        }

        public static OsData a(String r3, String r4, boolean r5) {
            return new AutoValue_StaticSessionData_OsData(r3, r4, r5);
        }

        public abstract boolean b();

        public abstract String c();

        public abstract String d();
    }

    public StaticSessionData() {
    }

    public static StaticSessionData b(AppData r3, OsData r4, DeviceData r5) {
        return new AutoValue_StaticSessionData(r3, r4, r5);
    }

    public abstract AppData a();

    public abstract DeviceData c();

    public abstract OsData d();
}
