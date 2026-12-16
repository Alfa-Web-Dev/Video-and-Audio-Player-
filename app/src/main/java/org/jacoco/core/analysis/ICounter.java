package org.jacoco.core.analysis;

/* JADX INFO: loaded from: classes7.dex */
public interface ICounter {

    public static final enum CounterValue extends Enum<CounterValue> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final CounterValue f98876a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final CounterValue f98877b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final CounterValue f98878c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final CounterValue f98879d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final CounterValue f98880e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final /* synthetic */ CounterValue[] f98881f = null;

        static {
            CounterValue r3 = new CounterValue("TOTALCOUNT", 0);
            f98876a = r3;
            CounterValue r4 = new CounterValue("MISSEDCOUNT", 1);
            f98877b = r4;
            CounterValue r5 = new CounterValue("COVEREDCOUNT", 2);
            f98878c = r5;
            CounterValue r6 = new CounterValue("MISSEDRATIO", 3);
            f98879d = r6;
            CounterValue r7 = new CounterValue("COVEREDRATIO", 4);
            f98880e = r7;
            f98881f = new CounterValue[]{r3, r4, r5, r6, r7};
        }

        private CounterValue(String r3, int r4) {
            super(r3, r4);
        }

        public static CounterValue valueOf(String r3) {
            return (CounterValue) Enum.valueOf(CounterValue.class, r3);
        }

        public static final CounterValue[] values() {
            return (CounterValue[]) f98881f.clone();
        }
    }

    int a();

    int b();

    double c(CounterValue r3);
}
