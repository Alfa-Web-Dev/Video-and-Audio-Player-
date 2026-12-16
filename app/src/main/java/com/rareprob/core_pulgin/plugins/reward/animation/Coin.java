package com.rareprob.core_pulgin.plugins.reward.animation;

import android.content.Context;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.rareprob.core_pulgin.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00062\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\b"}, d2 = {"Lcom/rareprob/core_pulgin/plugins/reward/animation/Coin;", "Landroidx/appcompat/widget/AppCompatImageView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "a", "Companion", "core-plugin-framework_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Coin extends AppCompatImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Companion f59353a = null;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/rareprob/core_pulgin/plugins/reward/animation/Coin$Companion;", "", "<init>", "()V", "Landroid/widget/FrameLayout;", "frameLayout", "Landroid/widget/FrameLayout$LayoutParams;", "layoutParams", "Lcom/rareprob/core_pulgin/plugins/reward/animation/Coin;", "a", "(Landroid/widget/FrameLayout;Landroid/widget/FrameLayout$LayoutParams;)Lcom/rareprob/core_pulgin/plugins/reward/animation/Coin;", "core-plugin-framework_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public static /* synthetic */ Coin b(Companion r3, FrameLayout r4, FrameLayout.LayoutParams r5, int r6, Object r7) {
            if ((r6 & 2) == 0) goto L6;
            r5 = new FrameLayout.LayoutParams(-2, -2);
            r5.gravity = 17;
        L6:
            return r3.a(r4, r5);
        }

        public final Coin a(FrameLayout r4, FrameLayout.LayoutParams r5) {
            Intrinsics.h(r4, "frameLayout");
            Intrinsics.h(r5, "layoutParams");
            Context r3 = r4.getContext();
            Intrinsics.g(r3, "getContext(...)");
            Coin r6 = new Coin(r3);
            r6.setLayoutParams(r5);
            r6.setVisibility(8);
            r6.setAlpha(0.4f);
            r4.addView(r6);
            return r6;
        }

        private Companion() {
        }
    }

    static {
        f59353a = new Companion(null);
    }

    public Coin(Context r3) {
        Intrinsics.h(r3, "context");
        super(r3);
        setImageResource(R.drawable.ic_coin);
    }
}
