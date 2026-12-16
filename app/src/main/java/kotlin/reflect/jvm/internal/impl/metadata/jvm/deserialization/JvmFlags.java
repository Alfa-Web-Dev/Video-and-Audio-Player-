package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;

/* JADX INFO: loaded from: classes7.dex */
public final class JvmFlags {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final JvmFlags f89260a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Flags.BooleanFlagField f89261b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Flags.BooleanFlagField f89262c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Flags.BooleanFlagField f89263d = null;

    static {
        f89260a = new JvmFlags();
        f89261b = Flags.FlagField.c();
        Flags.BooleanFlagField r3 = Flags.FlagField.c();
        f89262c = r3;
        f89263d = Flags.FlagField.b(r3);
    }

    private JvmFlags() {
    }

    public final Flags.BooleanFlagField a() {
        return f89261b;
    }
}
