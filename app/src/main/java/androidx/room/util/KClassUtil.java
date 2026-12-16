package androidx.room.util;

import androidx.annotation.RestrictTo;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a1\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u0007¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {"findAndInstantiateDatabaseImpl", "T", "C", "klass", "Ljava/lang/Class;", "suffix", "", "(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Object;", "room-runtime_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
@JvmName
public final class KClassUtil {
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static final <T, C> T findAndInstantiateDatabaseImpl(@NotNull Class<C> r10, @NotNull String r11) {
        Intrinsics.h(r10, "klass");
        Intrinsics.h(r11, "suffix");
        Package r3 = r10.getPackage();
        if (r3 == null) goto L6;
        String r4 = r3.getName();
        if (r4 == null) goto L6;
    L7:
        String r5 = r10.getCanonicalName();
        Intrinsics.e(r5);
        if (r4.length() == 0) goto L11;
        r5 = r5.substring(r4.length() + 1);
        Intrinsics.g(r5, "substring(...)");
    L11:
        String r12 = StringsKt.T(r5, '.', '_', false, 4, null) + r11;
    L22:
        e = move-exception;
        throw new RuntimeException("Cannot find implementation for " + r10.getCanonicalName() + ". " + r12 + " does not exist. Is Room annotation processor correctly configured?", e);
    L20:
        e = move-exception;
        throw new RuntimeException("Cannot access the constructor " + r10.getCanonicalName(), e);
    L18:
        e = move-exception;
        throw new RuntimeException("Failed to create an instance of " + r10.getCanonicalName(), e);
    L13:
        if (r4.length() != 0) goto L15;
        String r6 = r12;
    L16:
        Class<?> r7 = Class.forName(r6, true, r10.getClassLoader());     // Catch: InstantiationException -> L18 IllegalAccessException -> L20 ClassNotFoundException -> L22
        Intrinsics.f(r7, "null cannot be cast to non-null type java.lang.Class<T of androidx.room.util.KClassUtil.findAndInstantiateDatabaseImpl>");     // Catch: InstantiationException -> L18 IllegalAccessException -> L20 ClassNotFoundException -> L22
        return (T) r7.getDeclaredConstructor(null).newInstance(null);
    L15:
        r6 = r4 + '.' + r12;     // Catch: InstantiationException -> L18 IllegalAccessException -> L20 ClassNotFoundException -> L22
    L6:
        r4 = "";
        goto L7
    }

    public static /* synthetic */ Object findAndInstantiateDatabaseImpl$default(Class r3, String r4, int r5, Object r6) {
        if ((r5 & 2) == 0) goto L6;
        r4 = "_Impl";
    L6:
        return findAndInstantiateDatabaseImpl(r3, r4);
    }
}
