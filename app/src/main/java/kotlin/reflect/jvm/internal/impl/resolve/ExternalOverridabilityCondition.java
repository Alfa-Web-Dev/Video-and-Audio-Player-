package kotlin.reflect.jvm.internal.impl.resolve;

import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;

/* JADX INFO: loaded from: classes7.dex */
public interface ExternalOverridabilityCondition {

    public static final enum Contract extends Enum<Contract> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Contract f89669a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Contract f89670b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Contract f89671c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ Contract[] f89672d = null;

        static {
            Contract r3 = new Contract("CONFLICTS_ONLY", 0);
            f89669a = r3;
            Contract r4 = new Contract("SUCCESS_ONLY", 1);
            f89670b = r4;
            Contract r5 = new Contract("BOTH", 2);
            f89671c = r5;
            f89672d = new Contract[]{r3, r4, r5};
        }

        private Contract(String r3, int r4) {
            super(r3, r4);
        }

        public static Contract valueOf(String r3) {
            return (Contract) Enum.valueOf(Contract.class, r3);
        }

        public static Contract[] values() {
            return (Contract[]) f89672d.clone();
        }
    }

    public static final enum Result extends Enum<Result> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Result f89673a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Result f89674b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Result f89675c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Result f89676d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ Result[] f89677e = null;

        static {
            Result r3 = new Result("OVERRIDABLE", 0);
            f89673a = r3;
            Result r4 = new Result("CONFLICT", 1);
            f89674b = r4;
            Result r5 = new Result("INCOMPATIBLE", 2);
            f89675c = r5;
            Result r6 = new Result("UNKNOWN", 3);
            f89676d = r6;
            f89677e = new Result[]{r3, r4, r5, r6};
        }

        private Result(String r3, int r4) {
            super(r3, r4);
        }

        public static Result valueOf(String r3) {
            return (Result) Enum.valueOf(Result.class, r3);
        }

        public static Result[] values() {
            return (Result[]) f89677e.clone();
        }
    }

    Contract a();

    Result b(CallableDescriptor r3, CallableDescriptor r4, ClassDescriptor r5);
}
