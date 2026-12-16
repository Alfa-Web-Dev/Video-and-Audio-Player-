package com.google.crypto.tink.shaded.protobuf;

import java.util.Locale;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
public final class RuntimeVersion {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final RuntimeDomain f40652a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final RuntimeDomain f40653b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static int f40654c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static int f40655d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static boolean f40656e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f40657f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Logger f40658g = null;

    public static final class ProtobufRuntimeVersionException extends RuntimeException {
    }

    public static final enum RuntimeDomain extends java.lang.Enum<RuntimeDomain> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final RuntimeDomain f40659a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final RuntimeDomain f40660b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final /* synthetic */ RuntimeDomain[] f40661c = null;

        static {
            f40659a = new RuntimeDomain("GOOGLE_INTERNAL", 0);
            f40660b = new RuntimeDomain("PUBLIC", 1);
            f40661c = d();
        }

        private RuntimeDomain(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ RuntimeDomain[] d() {
            return new RuntimeDomain[]{f40659a, f40660b};
        }

        public static RuntimeDomain valueOf(String r3) {
            return (RuntimeDomain) java.lang.Enum.valueOf(RuntimeDomain.class, r3);
        }

        public static RuntimeDomain[] values() {
            return (RuntimeDomain[]) f40661c.clone();
        }
    }

    static {
        RuntimeDomain r3 = RuntimeDomain.f40660b;
        f40652a = r3;
        f40653b = r3;
        f40654c = 0;
        f40655d = 0;
        f40656e = false;
        f40657f = a(4, 33, 6, "");
        f40658g = Logger.getLogger(RuntimeVersion.class.getName());
    }

    private static String a(int r3, int r4, int r5, String r6) {
        return String.format(Locale.US, "%d.%d.%d%s", new Object[]{Integer.valueOf(r3), Integer.valueOf(r4), Integer.valueOf(r5), r6});
    }
}
