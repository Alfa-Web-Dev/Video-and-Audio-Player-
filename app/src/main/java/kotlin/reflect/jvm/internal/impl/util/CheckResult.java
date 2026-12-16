package kotlin.reflect.jvm.internal.impl.util;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public abstract class CheckResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f90552a;

    public static final class IllegalFunctionName extends CheckResult {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final IllegalFunctionName f90553b = null;

        static {
            f90553b = new IllegalFunctionName();
        }

        private IllegalFunctionName() {
            super(false, null);
        }
    }

    public static final class IllegalSignature extends CheckResult {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f90554b;

        public IllegalSignature(String r3) {
            Intrinsics.h(r3, "error");
            super(false, null);
            this.f90554b = r3;
        }
    }

    public static final class SuccessCheck extends CheckResult {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final SuccessCheck f90555b = null;

        static {
            f90555b = new SuccessCheck();
        }

        private SuccessCheck() {
            super(true, null);
        }
    }

    public /* synthetic */ CheckResult(boolean r3, DefaultConstructorMarker r4) {
        this(r3);
    }

    public final boolean a() {
        return this.f90552a;
    }

    private CheckResult(boolean r3) {
        this.f90552a = r3;
    }
}
