package com.isseiaoki.simplecropview.crop.horizontalwheel;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.steelkiwi.cropiwa.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001f\u0018\u0000 b2\u00020\u0001:\u0002cdB\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\r¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\r¢\u0006\u0004\b\u001d\u0010\u001bJ\u0015\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\r¢\u0006\u0004\b\u001f\u0010\u001bJ\u0015\u0010!\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u0010¢\u0006\u0004\b!\u0010\"J\u0015\u0010#\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u0010¢\u0006\u0004\b#\u0010\"J\u0015\u0010%\u001a\u00020\b2\u0006\u0010$\u001a\u00020\r¢\u0006\u0004\b%\u0010\u001bJ\u0017\u0010(\u001a\u00020\r2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b(\u0010)J/\u0010.\u001a\u00020\b2\u0006\u0010*\u001a\u00020\u00102\u0006\u0010+\u001a\u00020\u00102\u0006\u0010,\u001a\u00020\u00102\u0006\u0010-\u001a\u00020\u0010H\u0014¢\u0006\u0004\b.\u0010/J\u001f\u00102\u001a\u00020\b2\u0006\u00100\u001a\u00020\u00102\u0006\u00101\u001a\u00020\u0010H\u0014¢\u0006\u0004\b2\u00103J\u0017\u00106\u001a\u00020\b2\u0006\u00105\u001a\u000204H\u0014¢\u0006\u0004\b6\u00107J\u0011\u00109\u001a\u0004\u0018\u000108H\u0016¢\u0006\u0004\b9\u0010:J\u0017\u0010<\u001a\u00020\b2\u0006\u0010;\u001a\u000208H\u0016¢\u0006\u0004\b<\u0010=J\u001d\u0010A\u001a\u00020\u00102\u0006\u0010>\u001a\u00020\u00102\u0006\u0010@\u001a\u00020?¢\u0006\u0004\bA\u0010BR\u0018\u0010E\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010DR\u0014\u0010H\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010GR\u0016\u0010J\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010IR\u0016\u0010\u0019\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010KR\u0016\u0010M\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010KR\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR$\u0010T\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR$\u0010X\u001a\u00020\u000b2\u0006\u0010U\u001a\u00020\u000b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bV\u0010Q\"\u0004\bW\u0010SR$\u0010\\\u001a\u00020\u000b2\u0006\u0010Y\u001a\u00020\u000b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bZ\u0010Q\"\u0004\b[\u0010SR(\u0010]\u001a\u0004\u0018\u00010\u00102\b\u0010]\u001a\u0004\u0018\u00010\u00108F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b^\u0010_\"\u0004\b`\u0010a¨\u0006e"}, d2 = {"Lcom/isseiaoki/simplecropview/crop/horizontalwheel/HorizontalWheelView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "c", "(Landroid/util/AttributeSet;)V", "", "radians", "", "a", "(D)Z", "", "measureSpec", "dpDefault", "d", "(II)I", "Lcom/isseiaoki/simplecropview/crop/horizontalwheel/HorizontalWheelView$Listener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, InAppPurchaseConstants.METHOD_SET_LISTENER, "(Lcom/isseiaoki/simplecropview/crop/horizontalwheel/HorizontalWheelView$Listener;)V", "onlyPositiveValues", "setOnlyPositiveValues", "(Z)V", "lock", "setEndLock", "show", "setShowActiveRange", "color", "setNormaColor", "(I)V", "setActiveColor", "snapToMarks", "setSnapToMarks", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "w", CmcdData.STREAMING_FORMAT_HLS, "oldw", "oldh", "onSizeChanged", "(IIII)V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "Landroid/os/Parcelable;", "onSaveInstanceState", "()Landroid/os/Parcelable;", "state", "onRestoreInstanceState", "(Landroid/os/Parcelable;)V", "dp", "Landroid/content/res/Resources;", "resources", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(ILandroid/content/res/Resources;)I", "Lcom/isseiaoki/simplecropview/crop/horizontalwheel/Drawer;", "Lcom/isseiaoki/simplecropview/crop/horizontalwheel/Drawer;", "drawer", "Lcom/isseiaoki/simplecropview/crop/horizontalwheel/TouchHandler;", "Lcom/isseiaoki/simplecropview/crop/horizontalwheel/TouchHandler;", "touchHandler", "D", "angle", "Z", "e", "endLock", "f", "Lcom/isseiaoki/simplecropview/crop/horizontalwheel/HorizontalWheelView$Listener;", "getRadiansAngle", "()D", "setRadiansAngle", "(D)V", "radiansAngle", "degrees", "getDegreesAngle", "setDegreesAngle", "degreesAngle", "fraction", "getCompleteTurnFraction", "setCompleteTurnFraction", "completeTurnFraction", "marksCount", "getMarksCount", "()Ljava/lang/Integer;", "setMarksCount", "(Ljava/lang/Integer;)V", "g", "Listener", "Companion", "cropLibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class HorizontalWheelView extends View {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Companion f50140g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Drawer f50141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TouchHandler f50142b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private double f50143c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f50144d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f50145e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Listener f50146f;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/isseiaoki/simplecropview/crop/horizontalwheel/HorizontalWheelView$Companion;", "", "<init>", "()V", "DP_DEFAULT_WIDTH", "", "DP_DEFAULT_HEIGHT", "DEFAULT_MARKS_COUNT", "DEFAULT_NORMAL_COLOR", "DEFAULT_ACTIVE_COLOR", "DEFAULT_SHOW_ACTIVE_RANGE", "", "DEFAULT_SNAP_TO_MARKS", "DEFAULT_END_LOCK", "DEFAULT_ONLY_POSITIVE_VALUES", "SCROLL_STATE_IDLE", "SCROLL_STATE_DRAGGING", "SCROLL_STATE_SETTLING", "cropLibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/isseiaoki/simplecropview/crop/horizontalwheel/HorizontalWheelView$Listener;", "", "<init>", "()V", "", "radians", "", "a", "(D)V", "", "state", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)V", "cropLibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static class Listener {
        public Listener() {
        }

        public void a(double r3) {
        }

        public final void b(int r3) {
        }
    }

    static {
        f50140g = new Companion(null);
    }

    public HorizontalWheelView(@Nullable Context r3, @NotNull AttributeSet r4) {
        Intrinsics.h(r4, "attrs");
        super(r3, r4);
        this.f50141a = new Drawer(this);
        this.f50142b = new TouchHandler(this);
        c(r4);
    }

    private final boolean a(double r6) {
        boolean r3 = false;
        if (this.f50145e == true) goto L6;
        return false;
    L6:
        if (r6 < 6.283185307179586d) goto L10;
        this.f50143c = Math.nextAfter(6.283185307179586d, Double.NEGATIVE_INFINITY);
    L8:
        r3 = true;
    L17:
        if (r3 == false) goto L19;
        this.f50142b.c();
    L19:
        return r3;
    L10:
        if (this.f50144d == false) goto L15;
        if (r6 >= 0.0d) goto L15;
        this.f50143c = 0.0d;
    L15:
        if (r6 > (-6.283185307179586d)) goto L17;
        this.f50143c = Math.nextAfter(-6.283185307179586d, Double.POSITIVE_INFINITY);
        goto L8
    }

    private final void c(AttributeSet r4) {
        TypedArray r5 = getContext().obtainStyledAttributes(r4, R.styleable.HorizontalWheelView);
        Intrinsics.g(r5, "obtainStyledAttributes(...)");
        int r3 = r5.getInt(R.styleable.HorizontalWheelView_marksCount, 40);
        Drawer r6 = this.f50141a;
        if (r6 == null) goto L5;
        r6.n(r3);
    L5:
        int r7 = r5.getColor(R.styleable.HorizontalWheelView_normalColor, -1);
        Drawer r8 = this.f50141a;
        if (r8 == null) goto L8;
        r8.o(r7);
    L8:
        int r9 = r5.getColor(R.styleable.HorizontalWheelView_activeColor, -11227920);
        Drawer r10 = this.f50141a;
        if (r10 == null) goto L11;
        r10.m(r9);
    L11:
        boolean r11 = r5.getBoolean(R.styleable.HorizontalWheelView_showActiveRange, true);
        Drawer r12 = this.f50141a;
        if (r12 == null) goto L14;
        r12.p(r11);
    L14:
        boolean r13 = r5.getBoolean(R.styleable.HorizontalWheelView_snapToMarks, false);
        this.f50142b.i(r13);
        this.f50145e = r5.getBoolean(R.styleable.HorizontalWheelView_endLock, false);
        this.f50144d = r5.getBoolean(R.styleable.HorizontalWheelView_onlyPositiveValues, false);
        r5.recycle();
    }

    private final int d(int r5, int r6) {
        int r3 = View.MeasureSpec.getMode(r5);
        if (r3 != 1073741824) goto L5;
        return r5;
    L5:
        Resources r4 = getResources();
        Intrinsics.g(r4, "getResources(...)");
        int r7 = b(r6, r4);
        if (r3 != Integer.MIN_VALUE) goto L9;
        r7 = Math.min(r7, View.MeasureSpec.getSize(r5));
    L9:
        return View.MeasureSpec.makeMeasureSpec(r7, 1073741824);
    }

    public final int b(int r3, Resources r4) {
        Intrinsics.h(r4, "resources");
        return (int) TypedValue.applyDimension(1, r3, r4.getDisplayMetrics());
    }

    public final double getCompleteTurnFraction() {
        return getRadiansAngle() / 6.283185307179586d;
    }

    public final double getDegreesAngle() {
        return (getRadiansAngle() * ((double) 180)) / 3.141592653589793d;
    }

    @Nullable
    public final Integer getMarksCount() {
        Drawer r3 = this.f50141a;
        if (r3 != null) goto L5;
        return null;
    L5:
        return Integer.valueOf(r3.i());
    }

    public final double getRadiansAngle() {
        return this.f50143c;
    }

    @Override // android.view.View
    protected void onDraw(Canvas r3) {
        Intrinsics.h(r3, "canvas");
        Drawer r4 = this.f50141a;
        if (r4 == null) goto L6;
        r4.k(r3);
        return;
    }

    @Override // android.view.View
    protected void onMeasure(int r3, int r4) {
        super.onMeasure(d(r3, 200), d(r4, 32));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable r3) {
        Intrinsics.h(r3, "state");
        SavedState r4 = (SavedState) r3;
        super.onRestoreInstanceState(r4.getSuperState());
        this.f50143c = r4.a();
        invalidate();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState r3 = new SavedState(super.onSaveInstanceState());
        r3.b(this.f50143c);
        return r3;
    }

    @Override // android.view.View
    protected void onSizeChanged(int r3, int r4, int r5, int r6) {
        Drawer r7 = this.f50141a;
        if (r7 == null) goto L6;
        r7.l();
        return;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent r3) {
        Intrinsics.h(r3, NotificationCompat.CATEGORY_EVENT);
        return this.f50142b.f(r3);
    }

    public final void setActiveColor(int r3) {
        Drawer r4 = this.f50141a;
        if (r4 == null) goto L5;
        r4.m(r3);
    L5:
        invalidate();
    }

    public final void setCompleteTurnFraction(double r3) {
        setRadiansAngle((r3 * ((double) 2)) * 3.141592653589793d);
    }

    public final void setDegreesAngle(double r3) {
        setRadiansAngle((r3 * 3.141592653589793d) / ((double) 180));
    }

    public final void setEndLock(boolean r3) {
        this.f50145e = r3;
    }

    public final void setListener(@Nullable Listener r3) {
        this.f50146f = r3;
        this.f50142b.h(r3);
    }

    public final void setMarksCount(@Nullable Integer r3) {
        if (r3 == null) goto L6;
        int r4 = r3.intValue();
        Drawer r5 = this.f50141a;
        if (r5 == null) goto L6;
        r5.n(r4);
    L6:
        invalidate();
    }

    public final void setNormaColor(int r3) {
        Drawer r4 = this.f50141a;
        if (r4 == null) goto L5;
        r4.o(r3);
    L5:
        invalidate();
    }

    public final void setOnlyPositiveValues(boolean r3) {
        this.f50144d = r3;
    }

    public final void setRadiansAngle(double r6) {
        if (a(r6) == true) goto L6;
        this.f50143c = r6 % 6.283185307179586d;
    L6:
        if (this.f50144d == false) goto L10;
        double r7 = this.f50143c;
        if (r7 >= 0.0d) goto L10;
        this.f50143c = r7 + 6.283185307179586d;
    L10:
        invalidate();
        Listener r8 = this.f50146f;
        if (r8 == null) goto L14;
        Intrinsics.e(r8);
        r8.a(this.f50143c);
        return;
    }

    public final void setShowActiveRange(boolean r3) {
        Drawer r4 = this.f50141a;
        if (r4 == null) goto L5;
        r4.p(r3);
    L5:
        invalidate();
    }

    public final void setSnapToMarks(boolean r3) {
        this.f50142b.i(r3);
    }
}
