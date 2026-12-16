package kotlin.reflect.jvm.internal.impl.incremental.components;

/* JADX INFO: loaded from: classes7.dex */
public final enum NoLookupLocation extends Enum<NoLookupLocation> implements LookupLocation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final NoLookupLocation f87829a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final NoLookupLocation f87830b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final NoLookupLocation f87831c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final NoLookupLocation f87832d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final NoLookupLocation f87833e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final NoLookupLocation f87834f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final NoLookupLocation f87835g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final NoLookupLocation f87836h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final NoLookupLocation f87837i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final NoLookupLocation f87838j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final NoLookupLocation f87839k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final NoLookupLocation f87840l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final NoLookupLocation f87841m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final NoLookupLocation f87842n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final NoLookupLocation f87843o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final NoLookupLocation f87844p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final NoLookupLocation f87845q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final NoLookupLocation f87846r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final NoLookupLocation f87847s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final NoLookupLocation f87848t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final NoLookupLocation f87849u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final NoLookupLocation f87850v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final NoLookupLocation f87851w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final /* synthetic */ NoLookupLocation[] f87852x = null;

    static {
        f87829a = new NoLookupLocation("FROM_IDE", 0);
        f87830b = new NoLookupLocation("FROM_BACKEND", 1);
        f87831c = new NoLookupLocation("FROM_TEST", 2);
        f87832d = new NoLookupLocation("FROM_BUILTINS", 3);
        f87833e = new NoLookupLocation("WHEN_CHECK_DECLARATION_CONFLICTS", 4);
        f87834f = new NoLookupLocation("WHEN_CHECK_OVERRIDES", 5);
        f87835g = new NoLookupLocation("FOR_SCRIPT", 6);
        f87836h = new NoLookupLocation("FROM_REFLECTION", 7);
        f87837i = new NoLookupLocation("WHEN_RESOLVE_DECLARATION", 8);
        f87838j = new NoLookupLocation("WHEN_GET_DECLARATION_SCOPE", 9);
        f87839k = new NoLookupLocation("WHEN_RESOLVING_DEFAULT_TYPE_ARGUMENTS", 10);
        f87840l = new NoLookupLocation("FOR_ALREADY_TRACKED", 11);
        f87841m = new NoLookupLocation("WHEN_GET_ALL_DESCRIPTORS", 12);
        f87842n = new NoLookupLocation("WHEN_TYPING", 13);
        f87843o = new NoLookupLocation("WHEN_GET_SUPER_MEMBERS", 14);
        f87844p = new NoLookupLocation("FOR_NON_TRACKED_SCOPE", 15);
        f87845q = new NoLookupLocation("FROM_SYNTHETIC_SCOPE", 16);
        f87846r = new NoLookupLocation("FROM_DESERIALIZATION", 17);
        f87847s = new NoLookupLocation("FROM_JAVA_LOADER", 18);
        f87848t = new NoLookupLocation("WHEN_GET_LOCAL_VARIABLE", 19);
        f87849u = new NoLookupLocation("WHEN_FIND_BY_FQNAME", 20);
        f87850v = new NoLookupLocation("WHEN_GET_COMPANION_OBJECT", 21);
        f87851w = new NoLookupLocation("FOR_DEFAULT_IMPORTS", 22);
        f87852x = d();
    }

    private NoLookupLocation(String r3, int r4) {
        super(r3, r4);
    }

    private static final /* synthetic */ NoLookupLocation[] d() {
        return new NoLookupLocation[]{f87829a, f87830b, f87831c, f87832d, f87833e, f87834f, f87835g, f87836h, f87837i, f87838j, f87839k, f87840l, f87841m, f87842n, f87843o, f87844p, f87845q, f87846r, f87847s, f87848t, f87849u, f87850v, f87851w};
    }

    public static NoLookupLocation valueOf(String r3) {
        return (NoLookupLocation) Enum.valueOf(NoLookupLocation.class, r3);
    }

    public static NoLookupLocation[] values() {
        return (NoLookupLocation[]) f87852x.clone();
    }

    @Override // kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation
    public LocationInfo getLocation() {
        return null;
    }
}
