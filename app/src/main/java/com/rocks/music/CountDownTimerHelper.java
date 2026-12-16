package com.rocks.music;

import android.app.Activity;
import android.os.CountDownTimer;
import android.widget.TextView;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001:\u0001&B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\nJ+\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\f2\b\b\u0002\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0016\u0010#\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006'"}, d2 = {"Lcom/rocks/music/CountDownTimerHelper;", "", "Landroid/app/Activity;", "activity", "<init>", "(Landroid/app/Activity;)V", "", "time", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(I)Ljava/lang/String;", "f", "Landroid/widget/TextView;", "textSwitcher", "", "j", "(Landroid/app/Activity;Ljava/lang/String;Landroid/widget/TextView;)V", "Lcom/rocks/music/CountDownTimerHelper$TimerFinishListener;", "timerFinishListener", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/rocks/music/CountDownTimerHelper$TimerFinishListener;)V", "", "timeInMillis", "timeTextView", "", "isShowSecondsLabel", "Landroid/os/CountDownTimer;", "g", "(JLandroid/widget/TextView;Z)Landroid/os/CountDownTimer;", "a", "Landroid/app/Activity;", "e", "()Landroid/app/Activity;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "color", "c", "Lcom/rocks/music/CountDownTimerHelper$TimerFinishListener;", "TimerFinishListener", "videoplayer_freeRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CountDownTimerHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Activity f61326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f61327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TimerFinishListener f61328c;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/rocks/music/CountDownTimerHelper$TimerFinishListener;", "", "", CmcdData.STREAMING_FORMAT_HLS, "()V", "videoplayer_freeRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface TimerFinishListener {
        void h();
    }

    public CountDownTimerHelper(Activity r3) {
        this.f61326a = r3;
        this.f61327b = -13421773;
    }

    public static /* synthetic */ void a(TextView r3, String r4) {
        k(r3, r4);
    }

    public static final /* synthetic */ TimerFinishListener b(CountDownTimerHelper r3) {
        return r3.f61328c;
    }

    public static final /* synthetic */ String c(CountDownTimerHelper r3, int r4) {
        return r3.f(r4);
    }

    public static final /* synthetic */ void d(CountDownTimerHelper r3, Activity r4, String r5, TextView r6) {
        r3.j(r4, r5, r6);
    }

    private final String f(int r3) {
        if (r3 >= 0) goto L6;
        return "00";
    L6:
        if (r3 < 10) goto L8;
        StringBuilder r4 = new StringBuilder();
        r4.append(r3);
        return r4.toString();
    L8:
        return "0" + r3;
    }

    private final String i(int r3) {
        if (r3 >= 0) goto L6;
        return "00";
    L6:
        if (r3 >= 10) goto L9;
        StringBuilder r4 = new StringBuilder();
        r4.append(r3);
        return r4.toString();
    L9:
        StringBuilder r5 = new StringBuilder();
        r5.append(r3);
        return r5.toString();
    }

    private final void j(Activity r3, final String r4, final TextView r5) {
        if (r3 == null) goto L5;
        r3.runOnUiThread(new t0(r5, r4));
        return;
    }

    private static final void k(TextView r3, String r4) {
        if (r3 == null) goto L5;
        r3.setText(r4);
        return;
    }

    public final Activity e() {
        return this.f61326a;
    }

    public final CountDownTimer g(final long r9, final TextView r11, final boolean r12) {
        Intrinsics.h(r11, "timeTextView");
        int r3 = (int) (r9 / ((long) 1000));
        int r4 = r3 % 60;
        int r5 = r3 / 60;
        int r6 = r5 % 60;
        String r7 = i(r5 / 60);
        String r8 = i(r6);
        String r10 = i(r4);
        if (r12 == false) goto L5;
        String r13 = r7 + "h : " + r8 + "m : " + r10 + CmcdData.STREAMING_FORMAT_SS;
    L6:
        j(this.f61326a, r13, r11);
        CountDownTimer r14 = new CountDownTimerHelper$setDoubleDigitTimerForTextView$countDownTimer$1(r9, this, r12, r11);
        r14.start();
        return r14;
    L5:
        r13 = r7 + " : " + r8;
        goto L6
    }

    public final void h(TimerFinishListener r3) {
        this.f61328c = r3;
    }
}
