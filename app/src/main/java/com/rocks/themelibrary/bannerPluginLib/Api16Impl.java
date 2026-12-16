package com.rocks.themelibrary.bannerPluginLib;

import android.view.View;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@RequiresApi(16)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/rocks/themelibrary/bannerPluginLib/Api16Impl;", "", "<init>", "()V", "Landroid/view/View;", "view", "Ljava/lang/Runnable;", "action", "", "delayInMillis", "", "a", "(Landroid/view/View;Ljava/lang/Runnable;J)V", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class Api16Impl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Api16Impl f75337a = null;

    static {
        f75337a = new Api16Impl();
    }

    private Api16Impl() {
    }

    @JvmStatic
    @DoNotInline
    public static final void a(@NotNull View r3, @NotNull Runnable r4, long r5) {
        Intrinsics.h(r3, "view");
        Intrinsics.h(r4, "action");
        r3.postOnAnimationDelayed(r4, r5);
    }
}
