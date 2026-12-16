package com.google.common.base;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;

/* JADX INFO: loaded from: classes4.dex */
@J2ktIncompatible
@GwtIncompatible
@ElementTypesAreNonnullByDefault
public final enum StandardSystemProperty extends Enum<StandardSystemProperty> {
    public static final StandardSystemProperty A = null;
    public static final StandardSystemProperty B = null;
    public static final StandardSystemProperty C = null;
    private static final /* synthetic */ StandardSystemProperty[] D = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final StandardSystemProperty f35788b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final StandardSystemProperty f35789c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final StandardSystemProperty f35790d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final StandardSystemProperty f35791e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final StandardSystemProperty f35792f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final StandardSystemProperty f35793g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final StandardSystemProperty f35794h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final StandardSystemProperty f35795i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final StandardSystemProperty f35796j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final StandardSystemProperty f35797k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final StandardSystemProperty f35798l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final StandardSystemProperty f35799m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final StandardSystemProperty f35800n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final StandardSystemProperty f35801o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final StandardSystemProperty f35802p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final StandardSystemProperty f35803q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final StandardSystemProperty f35804r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final StandardSystemProperty f35805s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final StandardSystemProperty f35806t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final StandardSystemProperty f35807u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final StandardSystemProperty f35808v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final StandardSystemProperty f35809w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final StandardSystemProperty f35810x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final StandardSystemProperty f35811y = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final StandardSystemProperty f35812z = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f35813a;

    static {
        f35788b = new StandardSystemProperty("JAVA_VERSION", 0, "java.version");
        f35789c = new StandardSystemProperty("JAVA_VENDOR", 1, "java.vendor");
        f35790d = new StandardSystemProperty("JAVA_VENDOR_URL", 2, "java.vendor.url");
        f35791e = new StandardSystemProperty("JAVA_HOME", 3, "java.home");
        f35792f = new StandardSystemProperty("JAVA_VM_SPECIFICATION_VERSION", 4, "java.vm.specification.version");
        f35793g = new StandardSystemProperty("JAVA_VM_SPECIFICATION_VENDOR", 5, "java.vm.specification.vendor");
        f35794h = new StandardSystemProperty("JAVA_VM_SPECIFICATION_NAME", 6, "java.vm.specification.name");
        f35795i = new StandardSystemProperty("JAVA_VM_VERSION", 7, "java.vm.version");
        f35796j = new StandardSystemProperty("JAVA_VM_VENDOR", 8, "java.vm.vendor");
        f35797k = new StandardSystemProperty("JAVA_VM_NAME", 9, "java.vm.name");
        f35798l = new StandardSystemProperty("JAVA_SPECIFICATION_VERSION", 10, "java.specification.version");
        f35799m = new StandardSystemProperty("JAVA_SPECIFICATION_VENDOR", 11, "java.specification.vendor");
        f35800n = new StandardSystemProperty("JAVA_SPECIFICATION_NAME", 12, "java.specification.name");
        f35801o = new StandardSystemProperty("JAVA_CLASS_VERSION", 13, "java.class.version");
        f35802p = new StandardSystemProperty("JAVA_CLASS_PATH", 14, "java.class.path");
        f35803q = new StandardSystemProperty("JAVA_LIBRARY_PATH", 15, "java.library.path");
        f35804r = new StandardSystemProperty("JAVA_IO_TMPDIR", 16, "java.io.tmpdir");
        f35805s = new StandardSystemProperty("JAVA_COMPILER", 17, "java.compiler");
        f35806t = new StandardSystemProperty("JAVA_EXT_DIRS", 18, "java.ext.dirs");
        f35807u = new StandardSystemProperty("OS_NAME", 19, "os.name");
        f35808v = new StandardSystemProperty("OS_ARCH", 20, "os.arch");
        f35809w = new StandardSystemProperty("OS_VERSION", 21, "os.version");
        f35810x = new StandardSystemProperty("FILE_SEPARATOR", 22, "file.separator");
        f35811y = new StandardSystemProperty("PATH_SEPARATOR", 23, "path.separator");
        f35812z = new StandardSystemProperty("LINE_SEPARATOR", 24, "line.separator");
        A = new StandardSystemProperty("USER_NAME", 25, "user.name");
        B = new StandardSystemProperty("USER_HOME", 26, "user.home");
        C = new StandardSystemProperty("USER_DIR", 27, "user.dir");
        D = d();
    }

    private StandardSystemProperty(String r3, int r4, String r5) {
        super(r3, r4);
        this.f35813a = r5;
    }

    private static /* synthetic */ StandardSystemProperty[] d() {
        return new StandardSystemProperty[]{f35788b, f35789c, f35790d, f35791e, f35792f, f35793g, f35794h, f35795i, f35796j, f35797k, f35798l, f35799m, f35800n, f35801o, f35802p, f35803q, f35804r, f35805s, f35806t, f35807u, f35808v, f35809w, f35810x, f35811y, f35812z, A, B, C};
    }

    public static StandardSystemProperty valueOf(String r3) {
        return (StandardSystemProperty) Enum.valueOf(StandardSystemProperty.class, r3);
    }

    public static StandardSystemProperty[] values() {
        return (StandardSystemProperty[]) D.clone();
    }

    public String h() {
        return this.f35813a;
    }

    public String i() {
        return System.getProperty(this.f35813a);
    }

    @Override // java.lang.Enum
    public String toString() {
        return h() + "=" + i();
    }
}
