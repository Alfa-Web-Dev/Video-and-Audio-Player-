package com.rocks.music;

import android.content.Context;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageButton;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001-B)\b\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001f\u0010\u001eR\u0016\u0010\"\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010%\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010'\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010&R\u0016\u0010(\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010!R\u0014\u0010,\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006."}, d2 = {"Lcom/rocks/music/RepeatingImageButton;", "Landroid/widget/ImageButton;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "last", "", "c", "(Z)V", "Lcom/rocks/music/RepeatingImageButton$RepeatListener;", CmcdData.STREAM_TYPE_LIVE, "", "interval", "d", "(Lcom/rocks/music/RepeatingImageButton$RepeatListener;J)V", "performLongClick", "()Z", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "keyCode", "Landroid/view/KeyEvent;", "onKeyDown", "(ILandroid/view/KeyEvent;)Z", "onKeyUp", "a", "J", "mStartTime", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "mRepeatCount", "Lcom/rocks/music/RepeatingImageButton$RepeatListener;", "mListener", "mInterval", "Ljava/lang/Runnable;", "e", "Ljava/lang/Runnable;", "mRepeater", "RepeatListener", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RepeatingImageButton extends ImageButton {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f61861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f61862b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RepeatListener f61863c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f61864d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Runnable f61865e;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/rocks/music/RepeatingImageButton$RepeatListener;", "", "Landroid/view/View;", "v", "", TypedValues.TransitionType.S_DURATION, "", "repeatcount", "", "a", "(Landroid/view/View;JI)V", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface RepeatListener {
        void a(View r3, long r4, int r5);
    }

    @JvmOverloads
    public RepeatingImageButton(@Nullable Context r7, @Nullable AttributeSet r8) {
        int r3 = 0;
        this(r7, r8, r3, 4, null);
    }

    public static final /* synthetic */ void a(RepeatingImageButton r3, boolean r4) {
        r3.c(r4);
    }

    public static final /* synthetic */ long b(RepeatingImageButton r3) {
        return r3.f61864d;
    }

    private final void c(boolean r6) {
        long r3 = SystemClock.elapsedRealtime();
        RepeatListener r4 = this.f61863c;
        if (r4 == null) goto L10;
        Intrinsics.e(r4);
        long r5 = r3 - this.f61861a;
        if (r6 == false) goto L7;
        int r7 = -1;
    L8:
        r4.a(this, r5, r7);
        return;
    L7:
        r7 = this.f61862b;
        this.f61862b = r7 + 1;
        goto L8
    }

    public final void d(RepeatListener r3, long r4) {
        this.f61863c = r3;
        this.f61864d = r4;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int r3, KeyEvent r4) {
        if (r3 != 23) goto L5;
    L8:
        super.onKeyDown(r3, r4);
        return true;
    L5:
        if (r3 == 66) goto L8;
        return super.onKeyDown(r3, r4);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int r5, KeyEvent r6) {
        if (r5 != 23) goto L5;
    L7:
        removeCallbacks(this.f61865e);
        if (this.f61861a == 0) goto L11;
        c(true);
        this.f61861a = 0;
    L11:
        return super.onKeyUp(r5, r6);
    L5:
        if (r5 == 66) goto L7;
        goto L7
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent r7) {
        Intrinsics.h(r7, NotificationCompat.CATEGORY_EVENT);
        if (r7.getAction() != 1) goto L8;
        removeCallbacks(this.f61865e);
        if (this.f61861a == 0) goto L8;
        c(true);
        this.f61861a = 0;
    L8:
        return super.onTouchEvent(r7);
    }

    @Override // android.view.View
    public boolean performLongClick() {
        this.f61861a = SystemClock.elapsedRealtime();
        this.f61862b = 0;
        post(this.f61865e);
        return true;
    }

    public /* synthetic */ RepeatingImageButton(Context r3, AttributeSet r4, int r5, int r6, DefaultConstructorMarker r7) {
        if ((r6 & 2) == 0) goto L6;
        r4 = null;
    L6:
        if ((r6 & 4) == 0) goto L8;
        r5 = android.R.attr.imageButtonStyle;
    L8:
        this(r3, r4, r5);
    }

    public RepeatingImageButton(Context r3, AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.f61864d = 500;
        this.f61865e = new RepeatingImageButton$mRepeater$1(this);
        setFocusable(true);
        setLongClickable(true);
    }
}
