package androidx.activity;

import android.view.View;
import android.view.Window;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(29)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0013\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J8\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0017¨\u0006\u000f"}, d2 = {"Landroidx/activity/EdgeToEdgeApi29;", "Landroidx/activity/EdgeToEdgeApi28;", "()V", "setUp", "", "statusBarStyle", "Landroidx/activity/SystemBarStyle;", "navigationBarStyle", "window", "Landroid/view/Window;", "view", "Landroid/view/View;", "statusBarIsDark", "", "navigationBarIsDark", "activity_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
class EdgeToEdgeApi29 extends EdgeToEdgeApi28 {
    public EdgeToEdgeApi29() {
    }

    @Override // androidx.activity.EdgeToEdgeApi26, androidx.activity.EdgeToEdgeBase, androidx.activity.EdgeToEdgeImpl
    @DoNotInline
    public void setUp(@NotNull SystemBarStyle r3, @NotNull SystemBarStyle r4, @NotNull Window r5, @NotNull View r6, boolean r7, boolean r8) {
        Intrinsics.h(r3, "statusBarStyle");
        Intrinsics.h(r4, "navigationBarStyle");
        Intrinsics.h(r5, "window");
        Intrinsics.h(r6, "view");
        boolean r9 = false;
        WindowCompat.setDecorFitsSystemWindows(r5, false);
        r5.setStatusBarColor(r3.getScrimWithEnforcedContrast$activity_release(r7));
        r5.setNavigationBarColor(r4.getScrimWithEnforcedContrast$activity_release(r8));
        o.a(r5, false);
        if (r4.getNightMode$activity_release() != 0) goto L5;
        r9 = true;
    L5:
        p.a(r5, r9);
        WindowInsetsControllerCompat r10 = new WindowInsetsControllerCompat(r5, r6);
        r10.setAppearanceLightStatusBars(!r7);
        r10.setAppearanceLightNavigationBars(true ^ r8);
    }
}
