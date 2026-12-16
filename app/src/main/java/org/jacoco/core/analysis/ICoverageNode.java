package org.jacoco.core.analysis;

/* JADX INFO: loaded from: classes7.dex */
public interface ICoverageNode {

    public static final enum CounterEntity extends Enum<CounterEntity> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final CounterEntity f98882a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final CounterEntity f98883b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final CounterEntity f98884c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final CounterEntity f98885d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final CounterEntity f98886e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final CounterEntity f98887f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final /* synthetic */ CounterEntity[] f98888g = null;

        static {
            CounterEntity r3 = new CounterEntity("INSTRUCTION", 0);
            f98882a = r3;
            CounterEntity r4 = new CounterEntity("BRANCH", 1);
            f98883b = r4;
            CounterEntity r5 = new CounterEntity("LINE", 2);
            f98884c = r5;
            CounterEntity r6 = new CounterEntity("COMPLEXITY", 3);
            f98885d = r6;
            CounterEntity r7 = new CounterEntity("METHOD", 4);
            f98886e = r7;
            CounterEntity r8 = new CounterEntity("CLASS", 5);
            f98887f = r8;
            f98888g = new CounterEntity[]{r3, r4, r5, r6, r7, r8};
        }

        private CounterEntity(String r3, int r4) {
            super(r3, r4);
        }

        public static CounterEntity valueOf(String r3) {
            return (CounterEntity) Enum.valueOf(CounterEntity.class, r3);
        }

        public static final CounterEntity[] values() {
            return (CounterEntity[]) f98888g.clone();
        }
    }

    public static final enum ElementType extends Enum<ElementType> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final ElementType f98889a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final ElementType f98890b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final ElementType f98891c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final ElementType f98892d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final ElementType f98893e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final ElementType f98894f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final /* synthetic */ ElementType[] f98895g = null;

        static {
            ElementType r3 = new ElementType("METHOD", 0);
            f98889a = r3;
            ElementType r4 = new ElementType("CLASS", 1);
            f98890b = r4;
            ElementType r5 = new ElementType("SOURCEFILE", 2);
            f98891c = r5;
            ElementType r6 = new ElementType("PACKAGE", 3);
            f98892d = r6;
            ElementType r7 = new ElementType("BUNDLE", 4);
            f98893e = r7;
            ElementType r8 = new ElementType("GROUP", 5);
            f98894f = r8;
            f98895g = new ElementType[]{r3, r4, r5, r6, r7, r8};
        }

        private ElementType(String r3, int r4) {
            super(r3, r4);
        }

        public static ElementType valueOf(String r3) {
            return (ElementType) Enum.valueOf(ElementType.class, r3);
        }

        public static final ElementType[] values() {
            return (ElementType[]) f98895g.clone();
        }
    }

    ICounter a(CounterEntity r3);
}
