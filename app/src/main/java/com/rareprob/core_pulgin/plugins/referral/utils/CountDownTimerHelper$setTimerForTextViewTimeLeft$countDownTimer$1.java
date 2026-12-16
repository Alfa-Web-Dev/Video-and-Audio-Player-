package com.rareprob.core_pulgin.plugins.referral.utils;

import android.os.CountDownTimer;
import android.text.TextUtils;
import android.widget.TextView;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/rareprob/core_pulgin/plugins/referral/utils/CountDownTimerHelper$setTimerForTextViewTimeLeft$countDownTimer$1", "Landroid/os/CountDownTimer;", "", "millisUntilFinished", "", "onTick", "(J)V", "onFinish", "()V", "core-plugin-framework_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CountDownTimerHelper$setTimerForTextViewTimeLeft$countDownTimer$1 extends CountDownTimer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ CountDownTimerHelper f59278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ TextView f59279b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f59280c;

    @Override // android.os.CountDownTimer
    public void onFinish() {
        CountDownTimerHelper.TimerFinishListener r3 = CountDownTimerHelper.e(this.f59278a);
        if (r3 == null) goto L6;
        r3.h();
        return;
    }

    @Override // android.os.CountDownTimer
    public void onTick(long r5) {
        int r6 = (int) (r5 / ((long) 1000));
        int r7 = r6 % 60;
        int r8 = r6 / 60;
        int r3 = r8 % 60;
        CountDownTimerHelper r4 = this.f59278a;
        String r9 = CountDownTimerHelper.h(r4, r4.k(), r8 / 60, this.f59279b);
        CountDownTimerHelper r10 = this.f59278a;
        String r11 = CountDownTimerHelper.h(r10, r10.k(), r3, this.f59279b);
        CountDownTimerHelper r12 = this.f59278a;
        CountDownTimerHelper.g(r12, r12.k(), r7, this.f59279b);
        String r13 = r9 + "h " + r11 + "m ";
        if (TextUtils.isEmpty(this.f59280c) == true) goto L5;
        r13 = r13 + this.f59280c;
    L5:
        CountDownTimerHelper r14 = this.f59278a;
        CountDownTimerHelper.i(r14, r14.k(), r13, this.f59279b);
    }
}
