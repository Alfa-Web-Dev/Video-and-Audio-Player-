package com.rareprob.core_pulgin.plugins.referral.utils;

import android.app.Activity;
import android.os.CountDownTimer;
import android.widget.TextView;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import x0.a;
import x0.b;
import x0.c;
import x0.d;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\u0018\u00002\u00020\u0001:\u0003,-.B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\u000b\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\r\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\r\u0010\fJ)\u0010\u000e\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\fJ)\u0010\u000f\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\fJ+\u0010\u0011\u001a\u00020\u00102\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\b¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010!\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\b2\b\b\u0002\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0016\u0010)\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006/"}, d2 = {"Lcom/rareprob/core_pulgin/plugins/referral/utils/CountDownTimerHelper;", "", "Landroid/app/Activity;", "activity", "<init>", "(Landroid/app/Activity;)V", "", "time", "Landroid/widget/TextView;", "textSwitcher", "", "t", "(Landroid/app/Activity;ILandroid/widget/TextView;)Ljava/lang/String;", CampaignEx.JSON_KEY_AD_Q, CmcdData.STREAM_TYPE_LIVE, "o", "", "r", "(Landroid/app/Activity;Ljava/lang/String;Landroid/widget/TextView;)V", "Lcom/rareprob/core_pulgin/plugins/referral/utils/CountDownTimerHelper$TimerFinishListener;", "timerFinishListener", "p", "(Lcom/rareprob/core_pulgin/plugins/referral/utils/CountDownTimerHelper$TimerFinishListener;)V", "", "timeInMillis", "timeTextViewHr", "timeTextViewMin", "Landroid/os/CountDownTimer;", CmcdData.OBJECT_TYPE_MANIFEST, "(JLandroid/widget/TextView;Landroid/widget/TextView;)Landroid/os/CountDownTimer;", "timeTextView", "", "isShowSecondsLabel", "n", "(JLandroid/widget/TextView;Z)Landroid/os/CountDownTimer;", "a", "Landroid/app/Activity;", CampaignEx.JSON_KEY_AD_K, "()Landroid/app/Activity;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "color", "c", "Lcom/rareprob/core_pulgin/plugins/referral/utils/CountDownTimerHelper$TimerFinishListener;", "FinishUploadTimer", "FinishStartTimer", "TimerFinishListener", "core-plugin-framework_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CountDownTimerHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Activity f59269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f59270b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TimerFinishListener f59271c;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/rareprob/core_pulgin/plugins/referral/utils/CountDownTimerHelper$FinishStartTimer;", "", "core-plugin-framework_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface FinishStartTimer {
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/rareprob/core_pulgin/plugins/referral/utils/CountDownTimerHelper$FinishUploadTimer;", "", "core-plugin-framework_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface FinishUploadTimer {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/rareprob/core_pulgin/plugins/referral/utils/CountDownTimerHelper$TimerFinishListener;", "", "", CmcdData.STREAMING_FORMAT_HLS, "()V", "core-plugin-framework_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface TimerFinishListener {
        void h();
    }

    public CountDownTimerHelper(Activity r3) {
        this.f59269a = r3;
        this.f59270b = -13421773;
    }

    public static /* synthetic */ void a(TextView r3, int r4) {
        v(r3, r4);
    }

    public static /* synthetic */ void b(TextView r3, String r4) {
        s(r3, r4);
    }

    public static /* synthetic */ void c(TextView r3) {
        u(r3);
    }

    public static /* synthetic */ void d(TextView r3, int r4) {
        w(r3, r4);
    }

    public static final /* synthetic */ TimerFinishListener e(CountDownTimerHelper r3) {
        return r3.f59271c;
    }

    public static final /* synthetic */ String f(CountDownTimerHelper r3, Activity r4, int r5, TextView r6) {
        return r3.l(r4, r5, r6);
    }

    public static final /* synthetic */ String g(CountDownTimerHelper r3, Activity r4, int r5, TextView r6) {
        return r3.o(r4, r5, r6);
    }

    public static final /* synthetic */ String h(CountDownTimerHelper r3, Activity r4, int r5, TextView r6) {
        return r3.q(r4, r5, r6);
    }

    public static final /* synthetic */ void i(CountDownTimerHelper r3, Activity r4, String r5, TextView r6) {
        r3.r(r4, r5, r6);
    }

    public static final /* synthetic */ String j(CountDownTimerHelper r3, Activity r4, int r5, TextView r6) {
        return r3.t(r4, r5, r6);
    }

    private final String l(Activity r3, int r4, TextView r5) {
        if (r4 >= 0) goto L6;
        return "00";
    L6:
        if (r4 < 10) goto L8;
        StringBuilder r6 = new StringBuilder();
        r6.append(r4);
        return r6.toString();
    L8:
        return "0" + r4;
    }

    private final String o(Activity r3, int r4, TextView r5) {
        if (r4 >= 0) goto L6;
        return "00";
    L6:
        if (r4 < 10) goto L8;
        StringBuilder r6 = new StringBuilder();
        r6.append(r4);
        return r6.toString();
    L8:
        return "0" + r4;
    }

    private final String q(Activity r3, int r4, TextView r5) {
        if (r4 >= 0) goto L6;
        return "00";
    L6:
        if (r4 >= 10) goto L9;
        StringBuilder r6 = new StringBuilder();
        r6.append(r4);
        return r6.toString();
    L9:
        StringBuilder r7 = new StringBuilder();
        r7.append(r4);
        return r7.toString();
    }

    private final void r(Activity r3, final String r4, final TextView r5) {
        if (r3 == null) goto L5;
        r3.runOnUiThread(new d(r5, r4));
        return;
    }

    private static final void s(TextView r3, String r4) {
        if (r3 == null) goto L5;
        r3.setText(r4);
        return;
    }

    private final String t(Activity r3, final int r4, final TextView r5) {
        if (r4 >= 0) goto L8;
        if (r3 == null) goto L17;
        r3.runOnUiThread(new a(r5));
        return "00";
    L17:
        return "00";
    L8:
        if (r4 >= 10) goto L13;
        if (r3 == null) goto L12;
        r3.runOnUiThread(new b(r5, r4));
    L12:
        return "0" + r4;
    L13:
        if (r3 == null) goto L15;
        r3.runOnUiThread(new c(r5, r4));
    L15:
        StringBuilder r6 = new StringBuilder();
        r6.append(r4);
        return r6.toString();
    }

    private static final void u(TextView r3) {
        r3.setText("00");
    }

    private static final void v(TextView r3, int r4) {
        r3.setText("0" + r4);
    }

    private static final void w(TextView r3, int r4) {
        StringBuilder r5 = new StringBuilder();
        r5.append(r4);
        r3.setText(r5.toString());
    }

    public final Activity k() {
        return this.f59269a;
    }

    public final CountDownTimer m(final long r9, final TextView r11, final TextView r12) {
        Intrinsics.h(r11, "timeTextViewHr");
        Intrinsics.h(r12, "timeTextViewMin");
        int r3 = ((int) (r9 / ((long) 1000))) / 60;
        int r4 = r3 % 60;
        Activity r5 = this.f59269a;
        t(r5, r3 / 60, r11);
        t(this.f59269a, r4, r12);
        CountDownTimer r6 = new CountDownTimerHelper$setDoubleDigitTimerForDoubleTextView$countDownTimer$1(r9, this, r11, r12);
        r6.start();
        return r6;
    }

    public final CountDownTimer n(final long r9, final TextView r11, final boolean r12) {
        Intrinsics.h(r11, "timeTextView");
        int r3 = (int) (r9 / ((long) 1000));
        int r4 = r3 % 60;
        int r5 = r3 / 60;
        int r6 = r5 % 60;
        String r7 = q(this.f59269a, r5 / 60, r11);
        String r8 = q(this.f59269a, r6, r11);
        String r10 = q(this.f59269a, r4, r11);
        if (r12 == false) goto L5;
        String r13 = r7 + ":" + r8 + ":" + r10;
    L6:
        r(this.f59269a, r13, r11);
        CountDownTimer r14 = new CountDownTimerHelper$setDoubleDigitTimerForTextView$countDownTimer$1(r9, this, r11, r12);
        r14.start();
        return r14;
    L5:
        r13 = r7 + ":" + r8;
        goto L6
    }

    public final void p(TimerFinishListener r3) {
        this.f59271c = r3;
    }
}
