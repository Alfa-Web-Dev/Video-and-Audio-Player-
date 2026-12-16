package com.google.android.material.animation;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class AnimatorSetCompat {
    public AnimatorSetCompat() {
    }

    public static void playTogether(@NonNull AnimatorSet r10, @NonNull List<Animator> r11) {
        int r3 = r11.size();
        long r4 = 0;
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L5;
        Animator r6 = r11.get(r5);
        r4 = Math.max(r4, r6.getStartDelay() + r6.getDuration());
        r5 = r5 + 1;
        goto L3
    L5:
        ValueAnimator r7 = ValueAnimator.ofInt(new int[]{0, 0});
        r7.setDuration(r4);
        r11.add(0, r7);
        r10.playTogether(r11);
    }
}
