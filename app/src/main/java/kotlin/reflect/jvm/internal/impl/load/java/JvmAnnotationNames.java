package kotlin.reflect.jvm.internal.impl.load.java;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmClassName;

/* JADX INFO: loaded from: classes7.dex */
public final class JvmAnnotationNames {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final FqName f87942a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f87943b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Name f87944c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final FqName f87945d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final FqName f87946e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final FqName f87947f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final FqName f87948g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final FqName f87949h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final FqName f87950i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final FqName f87951j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final FqName f87952k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final FqName f87953l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final FqName f87954m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final FqName f87955n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final FqName f87956o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final FqName f87957p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final FqName f87958q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final FqName f87959r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final FqName f87960s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final String f87961t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final FqName f87962u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final FqName f87963v = null;

    static {
        FqName r3 = new FqName("kotlin.Metadata");
        f87942a = r3;
        f87943b = "L" + JvmClassName.c(r3).f() + ";";
        f87944c = Name.i("value");
        f87945d = new FqName(Target.class.getName());
        f87946e = new FqName(ElementType.class.getName());
        f87947f = new FqName(Retention.class.getName());
        f87948g = new FqName(RetentionPolicy.class.getName());
        f87949h = new FqName(Deprecated.class.getName());
        f87950i = new FqName(Documented.class.getName());
        f87951j = new FqName("java.lang.annotation.Repeatable");
        f87952k = new FqName("org.jetbrains.annotations.NotNull");
        f87953l = new FqName("org.jetbrains.annotations.Nullable");
        f87954m = new FqName("org.jetbrains.annotations.Mutable");
        f87955n = new FqName("org.jetbrains.annotations.ReadOnly");
        f87956o = new FqName("kotlin.annotations.jvm.ReadOnly");
        f87957p = new FqName("kotlin.annotations.jvm.Mutable");
        f87958q = new FqName("kotlin.jvm.PurelyImplements");
        f87959r = new FqName("kotlin.jvm.internal");
        FqName r4 = new FqName("kotlin.jvm.internal.SerializedIr");
        f87960s = r4;
        f87961t = "L" + JvmClassName.c(r4).f() + ";";
        f87962u = new FqName("kotlin.jvm.internal.EnhancedNullability");
        f87963v = new FqName("kotlin.jvm.internal.EnhancedMutability");
    }
}
