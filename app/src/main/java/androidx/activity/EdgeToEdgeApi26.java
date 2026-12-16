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
@RequiresApi(26)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0013\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J8\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0017¨\u0006\u000f"}, d2 = {"Landroidx/activity/EdgeToEdgeApi26;", "Landroidx/activity/EdgeToEdgeBase;", "()V", "setUp", "", "statusBarStyle", "Landroidx/activity/SystemBarStyle;", "navigationBarStyle", "window", "Landroid/view/Window;", "view", "Landroid/view/View;", "statusBarIsDark", "", "navigationBarIsDark", "activity_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
class EdgeToEdgeApi26 extends EdgeToEdgeBase {
    public EdgeToEdgeApi26() {
    }

    @Override // androidx.activity.EdgeToEdgeBase, androidx.activity.EdgeToEdgeImpl
    @DoNotInline
    public void setUp(@NotNull SystemBarStyle r3, @NotNull SystemBarStyle r4, @NotNull Window r5, @NotNull View r6, boolean r7, boolean r8) {
        Intrinsics.h(r3, "statusBarStyle");
        Intrinsics.h(r4, "navigationBarStyle");
        Intrinsics.h(r5, "window");
        Intrinsics.h(r6, "view");
        WindowCompat.setDecorFitsSystemWindows(r5, false);
        r5.setStatusBarColor(r3.getScrim$activity_release(r7));
        r5.setNavigationBarColor(r4.getScrim$activity_release(r8));
        WindowInsetsControllerCompat r9 = new WindowInsetsControllerCompat(r5, r6);
        r9.setAppearanceLightStatusBars(!r7);
        r9.setAppearanceLightNavigationBars(!r8);
    }
}
