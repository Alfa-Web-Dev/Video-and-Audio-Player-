package com.google.crypto.tink.config.internal;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
public final class TinkFipsUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Logger f38781a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AtomicBoolean f38782b = null;

    public static abstract enum AlgorithmFipsCompatibility extends Enum<AlgorithmFipsCompatibility> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final AlgorithmFipsCompatibility f38783a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final AlgorithmFipsCompatibility f38784b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final /* synthetic */ AlgorithmFipsCompatibility[] f38785c = null;

        /* JADX INFO: renamed from: com.google.crypto.tink.config.internal.TinkFipsUtil$AlgorithmFipsCompatibility$1, reason: invalid class name */
        final enum AnonymousClass1 extends AlgorithmFipsCompatibility {
            /* synthetic */ AnonymousClass1(String r3, int r4, a r5) {
                this(r3, r4);
            }

            @Override // com.google.crypto.tink.config.internal.TinkFipsUtil.AlgorithmFipsCompatibility
            public boolean h() {
                return !TinkFipsUtil.c();
            }

            private AnonymousClass1(String r3, int r4) {
                super(r3, r4, null);
            }
        }

        /* JADX INFO: renamed from: com.google.crypto.tink.config.internal.TinkFipsUtil$AlgorithmFipsCompatibility$2, reason: invalid class name */
        final enum AnonymousClass2 extends AlgorithmFipsCompatibility {
            /* synthetic */ AnonymousClass2(String r3, int r4, a r5) {
                this(r3, r4);
            }

            @Override // com.google.crypto.tink.config.internal.TinkFipsUtil.AlgorithmFipsCompatibility
            public boolean h() {
                if (TinkFipsUtil.c() == true) goto L5;
                return true;
            L5:
                if (TinkFipsUtil.b() == true) goto L11;
                return false;
            L11:
                return true;
            }

            private AnonymousClass2(String r3, int r4) {
                super(r3, r4, null);
            }
        }

        static {
            a r3 = null;
            f38783a = new AnonymousClass1("ALGORITHM_NOT_FIPS", 0, r3);
            f38784b = new AnonymousClass2("ALGORITHM_REQUIRES_BORINGCRYPTO", 1, r3);
            f38785c = d();
        }

        /* synthetic */ AlgorithmFipsCompatibility(String r3, int r4, a r5) {
            this(r3, r4);
        }

        private static /* synthetic */ AlgorithmFipsCompatibility[] d() {
            return new AlgorithmFipsCompatibility[]{f38783a, f38784b};
        }

        public static AlgorithmFipsCompatibility valueOf(String r3) {
            return (AlgorithmFipsCompatibility) Enum.valueOf(AlgorithmFipsCompatibility.class, r3);
        }

        public static AlgorithmFipsCompatibility[] values() {
            return (AlgorithmFipsCompatibility[]) f38785c.clone();
        }

        public abstract boolean h();

        private AlgorithmFipsCompatibility(String r3, int r4) {
            super(r3, r4);
        }
    }

    static {
        f38781a = Logger.getLogger(TinkFipsUtil.class.getName());
        f38782b = new AtomicBoolean(false);
    }

    static Boolean a() {
        return (Boolean) Class.forName("org.conscrypt.Conscrypt").getMethod("isBoringSslFIPSBuild", null).invoke(null, null);
    L4:
        f38781a.info("Conscrypt is not available or does not support checking for FIPS build.");
        return Boolean.FALSE;
    }

    public static boolean b() {
        return a().booleanValue();
    }

    public static boolean c() {
        if (TinkFipsStatus.a() == false) goto L5;
        return true;
    L5:
        if (f38782b.get() == true) goto L11;
        return false;
    L11:
        return true;
    }
}
