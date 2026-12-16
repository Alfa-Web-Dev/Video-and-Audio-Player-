package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

/* JADX INFO: loaded from: classes7.dex */
public final enum TypeComponentPosition extends Enum<TypeComponentPosition> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final TypeComponentPosition f88394a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final TypeComponentPosition f88395b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final TypeComponentPosition f88396c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ TypeComponentPosition[] f88397d = null;

    static {
        f88394a = new TypeComponentPosition("FLEXIBLE_LOWER", 0);
        f88395b = new TypeComponentPosition("FLEXIBLE_UPPER", 1);
        f88396c = new TypeComponentPosition("INFLEXIBLE", 2);
        f88397d = d();
    }

    private TypeComponentPosition(String r3, int r4) {
        super(r3, r4);
    }

    private static final /* synthetic */ TypeComponentPosition[] d() {
        return new TypeComponentPosition[]{f88394a, f88395b, f88396c};
    }

    public static TypeComponentPosition valueOf(String r3) {
        return (TypeComponentPosition) Enum.valueOf(TypeComponentPosition.class, r3);
    }

    public static TypeComponentPosition[] values() {
        return (TypeComponentPosition[]) f88397d.clone();
    }
}
