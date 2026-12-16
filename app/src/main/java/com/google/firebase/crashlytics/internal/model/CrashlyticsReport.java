package com.google.firebase.crashlytics.internal.model;

import com.google.auto.value.AutoValue;
import com.google.firebase.encoders.annotations.Encodable;
import com.rocks.smartplaylist.data.SmartPlaylistEntity;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.charset.Charset;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@AutoValue
@Encodable
public abstract class CrashlyticsReport {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Charset f42699a = null;

    @AutoValue
    public static abstract class ApplicationExitInfo {

        @AutoValue
        public static abstract class BuildIdMappingForArch {

            @AutoValue.Builder
            public static abstract class Builder {
                public Builder() {
                }

                public abstract BuildIdMappingForArch a();

                public abstract Builder b(String r3);

                public abstract Builder c(String r3);

                public abstract Builder d(String r3);
            }

            public BuildIdMappingForArch() {
            }

            public static Builder a() {
                return new AutoValue_CrashlyticsReport_ApplicationExitInfo_BuildIdMappingForArch.Builder();
            }

            public abstract String b();

            public abstract String c();

            public abstract String d();
        }

        @AutoValue.Builder
        public static abstract class Builder {
            public Builder() {
            }

            public abstract ApplicationExitInfo a();

            public abstract Builder b(List r3);

            public abstract Builder c(int r3);

            public abstract Builder d(int r3);

            public abstract Builder e(String r3);

            public abstract Builder f(long r3);

            public abstract Builder g(int r3);

            public abstract Builder h(long r3);

            public abstract Builder i(long r3);

            public abstract Builder j(String r3);
        }

        public ApplicationExitInfo() {
        }

        public static Builder a() {
            return new AutoValue_CrashlyticsReport_ApplicationExitInfo.Builder();
        }

        public abstract List b();

        public abstract int c();

        public abstract int d();

        public abstract String e();

        public abstract long f();

        public abstract int g();

        public abstract long h();

        public abstract long i();

        public abstract String j();
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface Architecture {
    }

    @AutoValue.Builder
    public static abstract class Builder {
        public Builder() {
        }

        public abstract CrashlyticsReport a();

        public abstract Builder b(ApplicationExitInfo r3);

        public abstract Builder c(String r3);

        public abstract Builder d(String r3);

        public abstract Builder e(String r3);

        public abstract Builder f(String r3);

        public abstract Builder g(String r3);

        public abstract Builder h(String r3);

        public abstract Builder i(String r3);

        public abstract Builder j(FilesPayload r3);

        public abstract Builder k(int r3);

        public abstract Builder l(String r3);

        public abstract Builder m(Session r3);
    }

    @AutoValue
    public static abstract class CustomAttribute {

        @AutoValue.Builder
        public static abstract class Builder {
            public Builder() {
            }

            public abstract CustomAttribute a();

            public abstract Builder b(String r3);

            public abstract Builder c(String r3);
        }

        public CustomAttribute() {
        }

        public static Builder a() {
            return new AutoValue_CrashlyticsReport_CustomAttribute.Builder();
        }

        public abstract String b();

        public abstract String c();
    }

    @AutoValue
    public static abstract class FilesPayload {

        @AutoValue.Builder
        public static abstract class Builder {
            public Builder() {
            }

            public abstract FilesPayload a();

            public abstract Builder b(List r3);

            public abstract Builder c(String r3);
        }

        @AutoValue
        public static abstract class File {

            @AutoValue.Builder
            public static abstract class Builder {
                public Builder() {
                }

                public abstract File a();

                public abstract Builder b(byte[] r3);

                public abstract Builder c(String r3);
            }

            public File() {
            }

            public static Builder a() {
                return new AutoValue_CrashlyticsReport_FilesPayload_File.Builder();
            }

            public abstract byte[] b();

            public abstract String c();
        }

        public FilesPayload() {
        }

        public static Builder a() {
            return new AutoValue_CrashlyticsReport_FilesPayload.Builder();
        }

        public abstract List b();

        public abstract String c();
    }

    @AutoValue
    public static abstract class Session {

        @AutoValue
        public static abstract class Application {

            @AutoValue.Builder
            public static abstract class Builder {
                public Builder() {
                }

                public abstract Application a();

                public abstract Builder b(String r3);

                public abstract Builder c(String r3);

                public abstract Builder d(String r3);

                public abstract Builder e(String r3);

                public abstract Builder f(String r3);

                public abstract Builder g(String r3);
            }

            @AutoValue
            public static abstract class Organization {

                @AutoValue.Builder
                public static abstract class Builder {
                }

                public abstract String a();
            }

            public Application() {
            }

            public static Builder a() {
                return new AutoValue_CrashlyticsReport_Session_Application.Builder();
            }

            public abstract String b();

            public abstract String c();

            public abstract String d();

            public abstract String e();

            public abstract String f();

            public abstract Organization g();

            public abstract String h();
        }

        @AutoValue.Builder
        public static abstract class Builder {
            public Builder() {
            }

            public abstract Session a();

            public abstract Builder b(Application r3);

            public abstract Builder c(String r3);

            public abstract Builder d(boolean r3);

            public abstract Builder e(Device r3);

            public abstract Builder f(Long r3);

            public abstract Builder g(List r3);

            public abstract Builder h(String r3);

            public abstract Builder i(int r3);

            public abstract Builder j(String r3);

            public Builder k(byte[] r3) {
                return j(new String(r3, CrashlyticsReport.a()));
            }

            public abstract Builder l(OperatingSystem r3);

            public abstract Builder m(long r3);

            public abstract Builder n(User r3);
        }

        @AutoValue
        public static abstract class Device {

            @AutoValue.Builder
            public static abstract class Builder {
                public Builder() {
                }

                public abstract Device a();

                public abstract Builder b(int r3);

                public abstract Builder c(int r3);

                public abstract Builder d(long r3);

                public abstract Builder e(String r3);

                public abstract Builder f(String r3);

                public abstract Builder g(String r3);

                public abstract Builder h(long r3);

                public abstract Builder i(boolean r3);

                public abstract Builder j(int r3);
            }

            public Device() {
            }

            public static Builder a() {
                return new AutoValue_CrashlyticsReport_Session_Device.Builder();
            }

            public abstract int b();

            public abstract int c();

            public abstract long d();

            public abstract String e();

            public abstract String f();

            public abstract String g();

            public abstract long h();

            public abstract int i();

            public abstract boolean j();
        }

        @AutoValue
        public static abstract class Event {

            @AutoValue
            public static abstract class Application {

                @AutoValue.Builder
                public static abstract class Builder {
                    public Builder() {
                    }

                    public abstract Application a();

                    public abstract Builder b(List r3);

                    public abstract Builder c(Boolean r3);

                    public abstract Builder d(ProcessDetails r3);

                    public abstract Builder e(List r3);

                    public abstract Builder f(Execution r3);

                    public abstract Builder g(List r3);

                    public abstract Builder h(int r3);
                }

                @AutoValue
                public static abstract class Execution {

                    @AutoValue
                    public static abstract class BinaryImage {

                        @AutoValue.Builder
                        public static abstract class Builder {
                            public Builder() {
                            }

                            public abstract BinaryImage a();

                            public abstract Builder b(long r3);

                            public abstract Builder c(String r3);

                            public abstract Builder d(long r3);

                            public abstract Builder e(String r3);

                            public Builder f(byte[] r3) {
                                return e(new String(r3, CrashlyticsReport.a()));
                            }
                        }

                        public BinaryImage() {
                        }

                        public static Builder a() {
                            return new AutoValue_CrashlyticsReport_Session_Event_Application_Execution_BinaryImage.Builder();
                        }

                        public abstract long b();

                        public abstract String c();

                        public abstract long d();

                        public abstract String e();

                        public byte[] f() {
                            String r3 = e();
                            if (r3 != null) goto L5;
                            return null;
                        L5:
                            return r3.getBytes(CrashlyticsReport.a());
                        }
                    }

                    @AutoValue.Builder
                    public static abstract class Builder {
                        public Builder() {
                        }

                        public abstract Execution a();

                        public abstract Builder b(ApplicationExitInfo r3);

                        public abstract Builder c(List r3);

                        public abstract Builder d(Exception r3);

                        public abstract Builder e(Signal r3);

                        public abstract Builder f(List r3);
                    }

                    @AutoValue
                    public static abstract class Exception {

                        @AutoValue.Builder
                        public static abstract class Builder {
                            public Builder() {
                            }

                            public abstract Exception a();

                            public abstract Builder b(Exception r3);

                            public abstract Builder c(List r3);

                            public abstract Builder d(int r3);

                            public abstract Builder e(String r3);

                            public abstract Builder f(String r3);
                        }

                        public Exception() {
                        }

                        public static Builder a() {
                            return new AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Exception.Builder();
                        }

                        public abstract Exception b();

                        public abstract List c();

                        public abstract int d();

                        public abstract String e();

                        public abstract String f();
                    }

                    @AutoValue
                    public static abstract class Signal {

                        @AutoValue.Builder
                        public static abstract class Builder {
                            public Builder() {
                            }

                            public abstract Signal a();

                            public abstract Builder b(long r3);

                            public abstract Builder c(String r3);

                            public abstract Builder d(String r3);
                        }

                        public Signal() {
                        }

                        public static Builder a() {
                            return new AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Signal.Builder();
                        }

                        public abstract long b();

                        public abstract String c();

                        public abstract String d();
                    }

                    @AutoValue
                    public static abstract class Thread {

                        @AutoValue.Builder
                        public static abstract class Builder {
                            public Builder() {
                            }

                            public abstract Thread a();

                            public abstract Builder b(List r3);

                            public abstract Builder c(int r3);

                            public abstract Builder d(String r3);
                        }

                        @AutoValue
                        public static abstract class Frame {

                            @AutoValue.Builder
                            public static abstract class Builder {
                                public Builder() {
                                }

                                public abstract Frame a();

                                public abstract Builder b(String r3);

                                public abstract Builder c(int r3);

                                public abstract Builder d(long r3);

                                public abstract Builder e(long r3);

                                public abstract Builder f(String r3);
                            }

                            public Frame() {
                            }

                            public static Builder a() {
                                return new AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread_Frame.Builder();
                            }

                            public abstract String b();

                            public abstract int c();

                            public abstract long d();

                            public abstract long e();

                            public abstract String f();
                        }

                        public Thread() {
                        }

                        public static Builder a() {
                            return new AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread.Builder();
                        }

                        public abstract List b();

                        public abstract int c();

                        public abstract String d();
                    }

                    public Execution() {
                    }

                    public static Builder a() {
                        return new AutoValue_CrashlyticsReport_Session_Event_Application_Execution.Builder();
                    }

                    public abstract ApplicationExitInfo b();

                    public abstract List c();

                    public abstract Exception d();

                    public abstract Signal e();

                    public abstract List f();
                }

                @AutoValue
                public static abstract class ProcessDetails {

                    @AutoValue.Builder
                    public static abstract class Builder {
                        public Builder() {
                        }

                        public abstract ProcessDetails a();

                        public abstract Builder b(boolean r3);

                        public abstract Builder c(int r3);

                        public abstract Builder d(int r3);

                        public abstract Builder e(String r3);
                    }

                    public ProcessDetails() {
                    }

                    public static Builder a() {
                        return new AutoValue_CrashlyticsReport_Session_Event_Application_ProcessDetails.Builder();
                    }

                    public abstract int b();

                    public abstract int c();

                    public abstract String d();

                    public abstract boolean e();
                }

                public Application() {
                }

                public static Builder a() {
                    return new AutoValue_CrashlyticsReport_Session_Event_Application.Builder();
                }

                public abstract List b();

                public abstract Boolean c();

                public abstract ProcessDetails d();

                public abstract List e();

                public abstract Execution f();

                public abstract List g();

                public abstract int h();

                public abstract Builder i();
            }

            @AutoValue.Builder
            public static abstract class Builder {
                public Builder() {
                }

                public abstract Event a();

                public abstract Builder b(Application r3);

                public abstract Builder c(Device r3);

                public abstract Builder d(Log r3);

                public abstract Builder e(RolloutsState r3);

                public abstract Builder f(long r3);

                public abstract Builder g(String r3);
            }

            @AutoValue
            public static abstract class Device {

                @AutoValue.Builder
                public static abstract class Builder {
                    public Builder() {
                    }

                    public abstract Device a();

                    public abstract Builder b(Double r3);

                    public abstract Builder c(int r3);

                    public abstract Builder d(long r3);

                    public abstract Builder e(int r3);

                    public abstract Builder f(boolean r3);

                    public abstract Builder g(long r3);
                }

                public Device() {
                }

                public static Builder a() {
                    return new AutoValue_CrashlyticsReport_Session_Event_Device.Builder();
                }

                public abstract Double b();

                public abstract int c();

                public abstract long d();

                public abstract int e();

                public abstract long f();

                public abstract boolean g();
            }

            @AutoValue
            public static abstract class Log {

                @AutoValue.Builder
                public static abstract class Builder {
                    public Builder() {
                    }

                    public abstract Log a();

                    public abstract Builder b(String r3);
                }

                public Log() {
                }

                public static Builder a() {
                    return new AutoValue_CrashlyticsReport_Session_Event_Log.Builder();
                }

                public abstract String b();
            }

            @AutoValue
            public static abstract class RolloutAssignment {

                @AutoValue.Builder
                public static abstract class Builder {
                    public Builder() {
                    }

                    public abstract RolloutAssignment a();

                    public abstract Builder b(String r3);

                    public abstract Builder c(String r3);

                    public abstract Builder d(RolloutVariant r3);

                    public abstract Builder e(long r3);
                }

                @AutoValue
                public static abstract class RolloutVariant {

                    @AutoValue.Builder
                    public static abstract class Builder {
                        public Builder() {
                        }

                        public abstract RolloutVariant a();

                        public abstract Builder b(String r3);

                        public abstract Builder c(String r3);
                    }

                    public RolloutVariant() {
                    }

                    public static Builder a() {
                        return new AutoValue_CrashlyticsReport_Session_Event_RolloutAssignment_RolloutVariant.Builder();
                    }

                    public abstract String b();

                    public abstract String c();
                }

                public RolloutAssignment() {
                }

                public static Builder a() {
                    return new AutoValue_CrashlyticsReport_Session_Event_RolloutAssignment.Builder();
                }

                public abstract String b();

                public abstract String c();

                public abstract RolloutVariant d();

                public abstract long e();
            }

            @AutoValue
            public static abstract class RolloutsState {

                @AutoValue.Builder
                public static abstract class Builder {
                    public Builder() {
                    }

                    public abstract RolloutsState a();

                    public abstract Builder b(List r3);
                }

                public RolloutsState() {
                }

                public static Builder a() {
                    return new AutoValue_CrashlyticsReport_Session_Event_RolloutsState.Builder();
                }

                public abstract List b();
            }

            public Event() {
            }

            public static Builder a() {
                return new AutoValue_CrashlyticsReport_Session_Event.Builder();
            }

            public abstract Application b();

            public abstract Device c();

            public abstract Log d();

            public abstract RolloutsState e();

            public abstract long f();

            public abstract String g();

            public abstract Builder h();
        }

        @AutoValue
        public static abstract class OperatingSystem {

            @AutoValue.Builder
            public static abstract class Builder {
                public Builder() {
                }

                public abstract OperatingSystem a();

                public abstract Builder b(String r3);

                public abstract Builder c(boolean r3);

                public abstract Builder d(int r3);

                public abstract Builder e(String r3);
            }

            public OperatingSystem() {
            }

            public static Builder a() {
                return new AutoValue_CrashlyticsReport_Session_OperatingSystem.Builder();
            }

            public abstract String b();

            public abstract int c();

            public abstract String d();

            public abstract boolean e();
        }

        @AutoValue
        public static abstract class User {

            @AutoValue.Builder
            public static abstract class Builder {
                public Builder() {
                }

                public abstract User a();

                public abstract Builder b(String r3);
            }

            public User() {
            }

            public static Builder a() {
                return new AutoValue_CrashlyticsReport_Session_User.Builder();
            }

            public abstract String b();
        }

        public Session() {
        }

        public static Builder a() {
            return new AutoValue_CrashlyticsReport_Session.Builder().d(false);
        }

        public abstract Application b();

        public abstract String c();

        public abstract Device d();

        public abstract Long e();

        public abstract List f();

        public abstract String g();

        public abstract int h();

        public abstract String i();

        public byte[] j() {
            return i().getBytes(CrashlyticsReport.a());
        }

        public abstract OperatingSystem k();

        public abstract long l();

        public abstract User m();

        public abstract boolean n();

        public abstract Builder o();

        Session p(String r3) {
            return o().c(r3).a();
        }

        Session q(List r3) {
            return o().g(r3).a();
        }

        Session r(long r3, boolean r4, String r5) {
            Builder r6 = o();
            r6.f(Long.valueOf(r3));
            r6.d(r4);
            if (r5 == null) goto L6;
            r6.n(User.a().b(r5).a());
        L6:
            return r6.a();
        }
    }

    public static final enum Type extends Enum<Type> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Type f42700a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Type f42701b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Type f42702c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ Type[] f42703d = null;

        static {
            f42700a = new Type("INCOMPLETE", 0);
            f42701b = new Type("JAVA", 1);
            f42702c = new Type(SmartPlaylistEntity.ORIGIN_NATIVE, 2);
            f42703d = d();
        }

        private Type(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ Type[] d() {
            return new Type[]{f42700a, f42701b, f42702c};
        }

        public static Type valueOf(String r3) {
            return (Type) Enum.valueOf(Type.class, r3);
        }

        public static Type[] values() {
            return (Type[]) f42703d.clone();
        }
    }

    static {
        f42699a = Charset.forName("UTF-8");
    }

    public CrashlyticsReport() {
    }

    static /* synthetic */ Charset a() {
        return f42699a;
    }

    public static Builder b() {
        return new AutoValue_CrashlyticsReport.Builder();
    }

    public abstract ApplicationExitInfo c();

    public abstract String d();

    public abstract String e();

    public abstract String f();

    public abstract String g();

    public abstract String h();

    public abstract String i();

    public abstract String j();

    public abstract FilesPayload k();

    public abstract int l();

    public abstract String m();

    public abstract Session n();

    protected abstract Builder o();

    public CrashlyticsReport p(String r3) {
        Builder r4 = o().c(r3);
        if (n() == null) goto L6;
        r4.m(n().p(r3));
    L6:
        return r4.a();
    }

    public CrashlyticsReport q(ApplicationExitInfo r3) {
        if (r3 != null) goto L5;
        return this;
    L5:
        return o().b(r3).a();
    }

    public CrashlyticsReport r(List r3) {
        if (n() == null) goto L7;
        return o().m(n().q(r3)).a();
    L7:
        throw new IllegalStateException("Reports without sessions cannot have events added to them.");
    }

    public CrashlyticsReport s(String r3) {
        return o().f(r3).a();
    }

    public CrashlyticsReport t(String r3) {
        return o().g(r3).a();
    }

    public CrashlyticsReport u(FilesPayload r3) {
        return o().m(null).j(r3).a();
    }

    public CrashlyticsReport v(long r3, boolean r5, String r6) {
        Builder r4 = o();
        if (n() == null) goto L6;
        r4.m(n().r(r3, r5, r6));
    L6:
        return r4.a();
    }
}
