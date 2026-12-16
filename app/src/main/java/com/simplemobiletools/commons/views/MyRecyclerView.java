package com.simplemobiletools.commons.views;

import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.simplemobiletools.commons.R;
import com.simplemobiletools.commons.interfaces.RecyclerScrollCallback;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000{\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\t*\u0001w\b\u0016\u0018\u00002\u00020\u0001:\u0004{|}~B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\n¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001e\u0010\u001cJ/\u0010#\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\n2\u0006\u0010 \u001a\u00020\n2\u0006\u0010!\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\nH\u0014¢\u0006\u0004\b#\u0010$R\u0014\u0010(\u001a\u00020%8\u0002X\u0082D¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010+\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010-\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010*R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00102\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u00101R\u0016\u00106\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00108\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010*R\u0016\u0010;\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010=\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010:R\u0016\u0010>\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010:R\u0016\u0010\u001a\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010:R\u0016\u0010@\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010:R\u0016\u0010B\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010:R\u0016\u0010D\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010:R\u0016\u0010F\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010:R\u0016\u0010H\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010:R\u0016\u0010J\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010:R\u0016\u0010L\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010:R\u0016\u0010N\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010:R\u0016\u0010O\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010*R\u0016\u0010Q\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010*R\u0016\u0010U\u001a\u00020R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010W\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010'R$\u0010_\u001a\u0004\u0018\u00010X8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\u0016\u0010a\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010:R\u0016\u0010c\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010:R\u0016\u0010e\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010:R\u0016\u0010g\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010:R$\u0010o\u001a\u0004\u0018\u00010h8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bi\u0010j\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR\u0016\u0010q\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010:R\u0016\u0010s\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010:R\u0018\u0010v\u001a\u0004\u0018\u00010t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010uR\u0014\u0010z\u001a\u00020w8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010y¨\u0006\u007f"}, d2 = {"Lcom/simplemobiletools/commons/views/MyRecyclerView;", "Landroidx/recyclerview/widget/RecyclerView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/view/MotionEvent;", "e", "", "j", "(Landroid/view/MotionEvent;)I", "widthSpec", "heightSpec", "", "onMeasure", "(II)V", "ev", "", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "Lcom/simplemobiletools/commons/views/MyRecyclerView$MyZoomListener;", "zoomListener", "setupZoomListener", "(Lcom/simplemobiletools/commons/views/MyRecyclerView$MyZoomListener;)V", "initialSelection", "setDragSelectActive", "(I)V", "state", "onScrollStateChanged", CmcdData.STREAM_TYPE_LIVE, "t", "oldl", "oldt", "onScrollChanged", "(IIII)V", "", "a", "J", "AUTO_SCROLL_DELAY", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "isZoomEnabled", "c", "isDragSelectionEnabled", "d", "Lcom/simplemobiletools/commons/views/MyRecyclerView$MyZoomListener;", "Landroid/os/Handler;", "Landroid/os/Handler;", "autoScrollHandler", "Landroid/view/ScaleGestureDetector;", "f", "Landroid/view/ScaleGestureDetector;", "scaleDetector", "g", "dragSelectActive", CmcdData.STREAMING_FORMAT_HLS, "I", "lastDraggedIndex", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "minReached", "maxReached", CampaignEx.JSON_KEY_AD_K, "hotspotHeight", CmcdData.OBJECT_TYPE_MANIFEST, "hotspotOffsetTop", "n", "hotspotOffsetBottom", "o", "hotspotTopBoundStart", "p", "hotspotTopBoundEnd", CampaignEx.JSON_KEY_AD_Q, "hotspotBottomBoundStart", "r", "hotspotBottomBoundEnd", CmcdData.STREAMING_FORMAT_SS, "autoScrollVelocity", "inTopHotspot", "u", "inBottomHotspot", "", "v", "F", "currScaleFactor", "w", "lastUp", "Lcom/simplemobiletools/commons/interfaces/RecyclerScrollCallback;", "x", "Lcom/simplemobiletools/commons/interfaces/RecyclerScrollCallback;", "getRecyclerScrollCallback", "()Lcom/simplemobiletools/commons/interfaces/RecyclerScrollCallback;", "setRecyclerScrollCallback", "(Lcom/simplemobiletools/commons/interfaces/RecyclerScrollCallback;)V", "recyclerScrollCallback", "y", "mPrevFirstVisiblePosition", "z", "mPrevScrolledChildrenHeight", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "mPrevFirstVisibleChildHeight", "B", "mScrollY", "Lcom/simplemobiletools/commons/views/MyRecyclerView$EndlessScrollListener;", "C", "Lcom/simplemobiletools/commons/views/MyRecyclerView$EndlessScrollListener;", "getEndlessScrollListener", "()Lcom/simplemobiletools/commons/views/MyRecyclerView$EndlessScrollListener;", "setEndlessScrollListener", "(Lcom/simplemobiletools/commons/views/MyRecyclerView$EndlessScrollListener;)V", "endlessScrollListener", "D", "totalItemCount", ExifInterface.LONGITUDE_EAST, "lastMaxItemIndex", "Landroidx/recyclerview/widget/LinearLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "linearLayoutManager", "com/simplemobiletools/commons/views/MyRecyclerView$autoScrollRunnable$1", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "Lcom/simplemobiletools/commons/views/MyRecyclerView$autoScrollRunnable$1;", "autoScrollRunnable", "GestureListener", "MyZoomListener", "MyGestureListener", "EndlessScrollListener", "common_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class MyRecyclerView extends RecyclerView {
    private int A;
    private int B;
    private EndlessScrollListener C;
    private int D;
    private int E;
    private LinearLayoutManager F;
    private final MyRecyclerView$autoScrollRunnable$1 G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f78838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f78839b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f78840c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MyZoomListener f78841d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Handler f78842e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ScaleGestureDetector f78843f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f78844g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f78845h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f78846i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f78847j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f78848k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f78849l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f78850m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f78851n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f78852o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f78853p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f78854q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f78855r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f78856s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f78857t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f78858u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f78859v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f78860w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private RecyclerScrollCallback f78861x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f78862y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f78863z;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/simplemobiletools/commons/views/MyRecyclerView$EndlessScrollListener;", "", "", "a", "()V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "common_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface EndlessScrollListener {
        void a();

        void b();
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\r8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0011\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/simplemobiletools/commons/views/MyRecyclerView$GestureListener;", "Landroid/view/ScaleGestureDetector$SimpleOnScaleGestureListener;", "Lcom/simplemobiletools/commons/views/MyRecyclerView$MyGestureListener;", "gestureListener", "<init>", "(Lcom/simplemobiletools/commons/views/MyRecyclerView$MyGestureListener;)V", "Landroid/view/ScaleGestureDetector;", "detector", "", "onScale", "(Landroid/view/ScaleGestureDetector;)Z", "a", "Lcom/simplemobiletools/commons/views/MyRecyclerView$MyGestureListener;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "F", "ZOOM_IN_THRESHOLD", "c", "ZOOM_OUT_THRESHOLD", "common_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class GestureListener extends ScaleGestureDetector.SimpleOnScaleGestureListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final MyGestureListener f78864a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final float f78865b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final float f78866c;

        public GestureListener(MyGestureListener r3) {
            Intrinsics.h(r3, "gestureListener");
            this.f78864a = r3;
            this.f78865b = -0.4f;
            this.f78866c = 0.15f;
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector r6) {
            Intrinsics.h(r6, "detector");
            MyGestureListener r3 = this.f78864a;
            if ((System.currentTimeMillis() - r3.b()) >= 1000) goto L5;
            return false;
        L5:
            float r4 = r3.d() - r6.getScaleFactor();
            if (r4 >= this.f78865b) goto L14;
            if (r3.d() != 1.0f) goto L14;
            MyZoomListener r5 = r3.a();
            if (r5 == null) goto L12;
            r5.a();
        L12:
            r3.c(r6.getScaleFactor());
        L21:
            return false;
        L14:
            if (r4 <= this.f78866c) goto L21;
            if (r3.d() != 1.0f) goto L21;
            MyZoomListener r7 = r3.a();
            if (r7 == null) goto L20;
            r7.b();
        L20:
            r3.c(r6.getScaleFactor());
            goto L21
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0005H&¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH&¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/simplemobiletools/commons/views/MyRecyclerView$MyGestureListener;", "", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()J", "", "d", "()F", "value", "", "c", "(F)V", "Lcom/simplemobiletools/commons/views/MyRecyclerView$MyZoomListener;", "a", "()Lcom/simplemobiletools/commons/views/MyRecyclerView$MyZoomListener;", "common_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface MyGestureListener {
        MyZoomListener a();

        long b();

        void c(float r3);

        float d();
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/simplemobiletools/commons/views/MyRecyclerView$MyZoomListener;", "", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()V", "a", "common_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface MyZoomListener {
        void a();

        void b();
    }

    /* JADX WARN: Type inference failed for: r3v10, types: [com.simplemobiletools.commons.views.MyRecyclerView$autoScrollRunnable$1] */
    public MyRecyclerView(@NotNull Context r3, @NotNull AttributeSet r4) {
        Intrinsics.h(r3, "context");
        Intrinsics.h(r4, "attrs");
        super(r3, r4);
        this.f78838a = 25;
        this.f78842e = new Handler();
        this.f78845h = -1;
        this.f78859v = 1.0f;
        this.A = -1;
        this.f78849l = getContext().getResources().getDimensionPixelSize(R.dimen.dragselect_hotspot_height);
        if ((getLayoutManager() instanceof LinearLayoutManager) == false) goto L5;
        RecyclerView.LayoutManager r5 = getLayoutManager();
        Intrinsics.f(r5, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        this.F = (LinearLayoutManager) r5;
    L5:
        MyGestureListener r6 = new MyRecyclerView$gestureListener$1(this);
        this.f78843f = new ScaleGestureDetector(getContext(), new GestureListener(r6));
        this.G = new MyRecyclerView$autoScrollRunnable$1(this);
    }

    public static final /* synthetic */ long a(MyRecyclerView r3) {
        return r3.f78838a;
    }

    public static final /* synthetic */ Handler b(MyRecyclerView r3) {
        return r3.f78842e;
    }

    public static final /* synthetic */ int c(MyRecyclerView r3) {
        return r3.f78856s;
    }

    public static final /* synthetic */ float d(MyRecyclerView r3) {
        return r3.f78859v;
    }

    public static final /* synthetic */ boolean e(MyRecyclerView r3) {
        return r3.f78858u;
    }

    public static final /* synthetic */ boolean f(MyRecyclerView r3) {
        return r3.f78857t;
    }

    public static final /* synthetic */ long g(MyRecyclerView r3) {
        return r3.f78860w;
    }

    public static final /* synthetic */ MyZoomListener h(MyRecyclerView r3) {
        return r3.f78841d;
    }

    public static final /* synthetic */ void i(MyRecyclerView r3, float r4) {
        r3.f78859v = r4;
    }

    private final int j(MotionEvent r3) {
        View r4 = findChildViewUnder(r3.getX(), r3.getY());
        if (r4 != null) goto L7;
        return -1;
    L7:
        if (r4.getTag() == null) goto L13;
        if ((r4.getTag() instanceof RecyclerView.ViewHolder) == false) goto L13;
        Object r5 = r4.getTag();
        Intrinsics.f(r5, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.ViewHolder");
        return ((RecyclerView.ViewHolder) r5).getAdapterPosition();
    L13:
        throw new IllegalStateException("Make sure your adapter makes a call to super.onBindViewHolder(), and doesn't override itemView tags.");
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent r9) {
        Intrinsics.h(r9, "ev");
        if (this.f78844g == false) goto L63;
    L5:
        int r3 = r9.getAction();
        if (r3 != 1) goto L8;
    L60:
        this.f78844g = false;
        this.f78857t = false;
        this.f78858u = false;
        this.f78842e.removeCallbacks(this.G);
        this.f78859v = 1.0f;
        this.f78860w = System.currentTimeMillis();
        return true;
    L8:
        if (r3 == 2) goto L13;
        if (r3 == 3) goto L60;
    L57:
        if (this.f78839b == true) goto L59;
        return true;
    L59:
        return this.f78843f.onTouchEvent(r9);
    L13:
        if (this.f78844g == false) goto L57;
        int r4 = j(r9);
        if (this.f78849l <= (-1)) goto L37;
        float r5 = this.f78852o;
        float r6 = this.f78853p;
        float r7 = r9.getY();
        if (r5 <= r7) goto L19;
    L24:
        float r8 = this.f78854q;
        float r10 = this.f78855r;
        float r11 = r9.getY();
        if (r8 > r11) goto L33;
        if (r11 > r10) goto L33;
        this.f78857t = false;
        if (this.f78858u == true) goto L31;
        this.f78858u = true;
        this.f78842e.removeCallbacks(this.G);
        this.f78842e.postDelayed(this.G, this.f78838a);
    L31:
        float r12 = r9.getY();
        int r13 = this.f78855r;
        this.f78856s = ((int) ((r12 + r13) - (this.f78854q + r13))) / 2;
    L33:
        if (this.f78857t == false) goto L35;
    L36:
        this.f78842e.removeCallbacks(this.G);
        this.f78857t = false;
        this.f78858u = false;
        goto L37
    L35:
        if (this.f78858u == false) goto L37;
    L19:
        if (r7 > r6) goto L24;
        this.f78858u = false;
        if (this.f78857t == true) goto L23;
        this.f78857t = true;
        this.f78842e.removeCallbacks(this.G);
        this.f78842e.postDelayed(this.G, this.f78838a);
    L23:
        this.f78856s = ((int) ((this.f78853p - this.f78852o) - (r9.getY() - this.f78852o))) / 2;
    L37:
        if (r4 != (-1)) goto L39;
    L55:
        return true;
    L39:
        if (this.f78845h == r4) goto L55;
        this.f78845h = r4;
        if (this.f78846i != (-1)) goto L44;
        this.f78846i = r4;
    L44:
        if (this.f78847j != (-1)) goto L47;
        this.f78847j = r4;
    L47:
        if (r4 <= this.f78847j) goto L50;
        this.f78847j = r4;
    L50:
        if (r4 >= this.f78846i) goto L53;
        this.f78846i = r4;
    L53:
        if (this.f78848k != r4) goto L55;
        this.f78846i = r4;
        this.f78847j = r4;
        goto L55
    L63:
        super.dispatchTouchEvent(r9);     // Catch: Exception -> L62
        goto L5
    }

    @Nullable
    public final EndlessScrollListener getEndlessScrollListener() {
        return this.C;
    }

    @Nullable
    public final RecyclerScrollCallback getRecyclerScrollCallback() {
        return this.f78861x;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    protected void onMeasure(int r3, int r4) {
        super.onMeasure(r3, r4);
        int r5 = this.f78849l;
        if (r5 <= (-1)) goto L6;
        int r6 = this.f78850m;
        this.f78852o = r6;
        this.f78853p = r6 + r5;
        this.f78854q = (getMeasuredHeight() - this.f78849l) - this.f78851n;
        this.f78855r = getMeasuredHeight() - this.f78851n;
        return;
    }

    @Override // android.view.View
    protected void onScrollChanged(int r3, int r4, int r5, int r6) {
        super.onScrollChanged(r3, r4, r5, r6);
        if (this.f78861x != null) goto L5;
        return;
    L5:
        if (getChildCount() <= 0) goto L21;
        int r7 = getChildAdapterPosition(getChildAt(0));
        View r8 = getChildAt(0);
        if (r8 != null) goto L9;
        return;
    L9:
        if (this.f78862y >= r7) goto L11;
        this.f78863z += this.A;
    L11:
        if (r7 != 0) goto L14;
        this.A = r8.getHeight();
        this.f78863z = 0;
    L14:
        if (this.A >= 0) goto L16;
        this.A = 0;
    L16:
        int r9 = this.f78863z - r8.getTop();
        this.B = r9;
        RecyclerScrollCallback r10 = this.f78861x;
        if (r10 == null) goto L23;
        r10.a(r9);
        return;
    L23:
        return;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void onScrollStateChanged(int r3) {
        super.onScrollStateChanged(r3);
        if (this.C != null) goto L5;
        return;
    L5:
        if (this.D != 0) goto L7;
        RecyclerView.Adapter r4 = getAdapter();
        Intrinsics.e(r4);
        this.D = r4.getItemCount();
    L7:
        if (r3 != 0) goto L29;
        LinearLayoutManager r5 = this.F;
        if (r5 == null) goto L11;
        int r6 = r5.findLastVisibleItemPosition();
    L13:
        if (r6 != this.E) goto L15;
    L19:
        LinearLayoutManager r7 = this.F;
        if (r7 == null) goto L22;
        int r8 = r7.findFirstVisibleItemPosition();
    L23:
        if (r8 != 0) goto L30;
        EndlessScrollListener r9 = this.C;
        if (r9 == null) goto L31;
        r9.a();
        return;
    L31:
        return;
    L30:
        return;
    L22:
        r8 = -1;
        goto L23
    L15:
        if (r6 != (this.D - 1)) goto L19;
        this.E = r6;
        EndlessScrollListener r10 = this.C;
        if (r10 == null) goto L19;
        r10.b();
        goto L19
    L11:
        r6 = 0;
        goto L13
    }

    public final void setDragSelectActive(int r3) {
        if (this.f78844g == false) goto L5;
        return;
    L5:
        if (this.f78840c == false) goto L10;
        this.f78845h = -1;
        this.f78846i = -1;
        this.f78847j = -1;
        this.f78848k = r3;
        this.f78844g = true;
        return;
    }

    public final void setEndlessScrollListener(@Nullable EndlessScrollListener r3) {
        this.C = r3;
    }

    public final void setRecyclerScrollCallback(@Nullable RecyclerScrollCallback r3) {
        this.f78861x = r3;
    }

    public final void setupZoomListener(@Nullable MyZoomListener r3) {
        if (r3 == null) goto L4;
        boolean r4 = true;
    L5:
        this.f78839b = r4;
        this.f78841d = r3;
        return;
    L4:
        r4 = false;
        goto L5
    }
}
