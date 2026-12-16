package androidx.test.platform.app;

import android.app.Activity;
import android.app.AppComponentFactory;
import android.app.Application;
import android.content.Intent;
import android.os.Build;
import androidx.annotation.ChecksSdkIntAtLeast;
import androidx.annotation.RestrictTo;
import f.a;
import f.b;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0007J\u001a\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007J\b\u0010\u0015\u001a\u00020\u0016H\u0003R0\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@FX\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0006\u0010\u0002\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0017"}, d2 = {"Landroidx/test/platform/app/AppComponentFactoryRegistry;", "", "()V", "value", "Landroid/app/AppComponentFactory;", "appComponentFactory", "getAppComponentFactory$annotations", "getAppComponentFactory", "()Landroid/app/AppComponentFactory;", "setAppComponentFactory", "(Landroid/app/AppComponentFactory;)V", "instantiateActivity", "Landroid/app/Activity;", "cl", "Ljava/lang/ClassLoader;", "className", "", "intent", "Landroid/content/Intent;", "instantiateApplication", "Landroid/app/Application;", "isVersionCodeAtLeastP", "", "runner_monitor_java_androidx_test-monitor_kt"}, k = 1, mv = {1, 8, 0}, xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class AppComponentFactoryRegistry {

    @NotNull
    public static final AppComponentFactoryRegistry INSTANCE = null;

    @Nullable
    private static volatile AppComponentFactory appComponentFactory;

    static {
        INSTANCE = new AppComponentFactoryRegistry();
    }

    private AppComponentFactoryRegistry() {
    }

    @Nullable
    public static final AppComponentFactory getAppComponentFactory() {
        return appComponentFactory;
    }

    @JvmStatic
    public static /* synthetic */ void getAppComponentFactory$annotations() {
    }

    @JvmStatic
    @Nullable
    public static final Activity instantiateActivity(@NotNull ClassLoader r3, @NotNull String r4, @Nullable Intent r5) {
        Intrinsics.h(r3, "cl");
        Intrinsics.h(r4, "className");
        if (INSTANCE.isVersionCodeAtLeastP() == false) goto L8;
        AppComponentFactory r6 = appComponentFactory;
        if (r6 == null) goto L8;
        return a.a(r6, r3, r4, r5);
    L8:
        return null;
    }

    public static /* synthetic */ Activity instantiateActivity$default(ClassLoader r3, String r4, Intent r5, int r6, Object r7) {
        if ((r6 & 4) == 0) goto L6;
        r5 = null;
    L6:
        return instantiateActivity(r3, r4, r5);
    }

    @JvmStatic
    @Nullable
    public static final Application instantiateApplication(@NotNull ClassLoader r3, @NotNull String r4) {
        Intrinsics.h(r3, "cl");
        Intrinsics.h(r4, "className");
        if (INSTANCE.isVersionCodeAtLeastP() == false) goto L8;
        AppComponentFactory r5 = appComponentFactory;
        if (r5 == null) goto L8;
        return b.a(r5, r3, r4);
    L8:
        return null;
    }

    @ChecksSdkIntAtLeast(api = 28)
    private final boolean isVersionCodeAtLeastP() {
        if (Build.VERSION.SDK_INT < 28) goto L6;
        return true;
    L6:
        return false;
    }

    public static final void setAppComponentFactory(@Nullable AppComponentFactory r3) {
        if (INSTANCE.isVersionCodeAtLeastP() == false) goto L7;
        appComponentFactory = r3;
        return;
    L7:
        throw new IllegalStateException("AppComponentFactoryRegistry is not supported on 'VERSION.SDK_INT < VERSION_CODES.P'");
    }
}
