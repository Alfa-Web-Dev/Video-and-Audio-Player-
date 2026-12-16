package com.rocks.slidinguppanel;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Interpolator;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.VelocityTrackerCompat;
import androidx.core.widget.ScrollerCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jaudiotagger.tag.id3.AbstractID3v1Tag;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b0\n\u0002\u0010\u0014\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \\2\u00020\u0001:\u0004\u0091\u0001\u0092\u0001B+\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ/\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J9\u0010\u0018\u001a\u00020\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ'\u0010\"\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\f2\u0006\u0010 \u001a\u00020\f2\u0006\u0010!\u001a\u00020\fH\u0002¢\u0006\u0004\b\"\u0010\u001eJ'\u0010$\u001a\u00020#2\u0006\u0010\u001f\u001a\u00020#2\u0006\u0010 \u001a\u00020#2\u0006\u0010!\u001a\u00020#H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020#2\u0006\u0010&\u001a\u00020#H\u0002¢\u0006\u0004\b'\u0010(J\u001f\u0010*\u001a\u00020)2\u0006\u0010\u000f\u001a\u00020#2\u0006\u0010\u0010\u001a\u00020#H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020)H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020)2\u0006\u0010.\u001a\u00020\fH\u0002¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020)2\u0006\u0010.\u001a\u00020\fH\u0002¢\u0006\u0004\b1\u00100J'\u00104\u001a\u00020)2\u0006\u00102\u001a\u00020#2\u0006\u00103\u001a\u00020#2\u0006\u0010.\u001a\u00020\fH\u0002¢\u0006\u0004\b4\u00105J\u0017\u00108\u001a\u00020)2\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\b8\u00109J'\u0010:\u001a\u00020)2\u0006\u0010\u0016\u001a\u00020#2\u0006\u0010\u0017\u001a\u00020#2\u0006\u0010.\u001a\u00020\fH\u0002¢\u0006\u0004\b:\u00105J/\u0010=\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020#2\u0006\u0010;\u001a\u00020#2\u0006\u0010.\u001a\u00020\f2\u0006\u0010<\u001a\u00020\fH\u0002¢\u0006\u0004\b=\u0010>J)\u0010&\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0016\u001a\u00020#2\u0006\u0010\u0017\u001a\u00020#H\u0002¢\u0006\u0004\b&\u0010?J\u000f\u0010@\u001a\u00020)H\u0002¢\u0006\u0004\b@\u0010-J/\u0010C\u001a\u00020)2\u0006\u0010A\u001a\u00020\f2\u0006\u0010B\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\fH\u0002¢\u0006\u0004\bC\u0010DJ\u001f\u0010E\u001a\u00020\f2\u0006\u00102\u001a\u00020\f2\u0006\u00103\u001a\u00020\fH\u0002¢\u0006\u0004\bE\u0010FJ\u001d\u0010I\u001a\u00020)2\u0006\u0010G\u001a\u00020\u00142\u0006\u0010H\u001a\u00020\f¢\u0006\u0004\bI\u0010JJ\r\u0010K\u001a\u00020)¢\u0006\u0004\bK\u0010-J\r\u0010L\u001a\u00020)¢\u0006\u0004\bL\u0010-J'\u0010M\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\bM\u0010NJ\u001d\u0010O\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\bO\u0010PJ\u0015\u0010R\u001a\u00020\u00112\u0006\u0010Q\u001a\u00020\u0011¢\u0006\u0004\bR\u0010SJ\u0015\u0010U\u001a\u00020)2\u0006\u0010T\u001a\u00020\f¢\u0006\u0004\bU\u00100J\u001f\u0010W\u001a\u00020\u00112\b\u0010V\u001a\u0004\u0018\u00010\u00142\u0006\u0010.\u001a\u00020\f¢\u0006\u0004\bW\u0010XJ\u0015\u0010Y\u001a\u00020\u00112\u0006\u00107\u001a\u000206¢\u0006\u0004\bY\u0010ZJ\u0015\u0010[\u001a\u00020)2\u0006\u00107\u001a\u000206¢\u0006\u0004\b[\u00109J\u001d\u0010\\\u001a\u00020\u00112\u0006\u00102\u001a\u00020\f2\u0006\u00103\u001a\u00020\f¢\u0006\u0004\b\\\u0010PJ'\u00103\u001a\u00020\u00112\b\u0010]\u001a\u0004\u0018\u00010\u00142\u0006\u00102\u001a\u00020\f2\u0006\u00103\u001a\u00020\f¢\u0006\u0004\b3\u0010NJ\u001f\u0010^\u001a\u0004\u0018\u00010\u00142\u0006\u00102\u001a\u00020\f2\u0006\u00103\u001a\u00020\f¢\u0006\u0004\b^\u0010_R$\u0010b\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\b`\u0010aR$\u0010e\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bc\u0010M\u001a\u0004\bd\u0010aR$\u0010H\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bK\u0010M\u001a\u0004\bf\u0010aR\u0016\u0010i\u001a\u00020g8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010hR\u0016\u0010j\u001a\u00020g8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010hR\u0016\u0010k\u001a\u00020g8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010hR\u0016\u0010l\u001a\u00020g8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010hR\u0016\u0010o\u001a\u00020m8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010nR\u0016\u0010p\u001a\u00020m8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010nR\u0016\u0010q\u001a\u00020m8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010nR\u0016\u0010r\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010MR\u0018\u0010u\u001a\u0004\u0018\u00010s8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010tR\u0014\u0010w\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010vR\"\u0010{\u001a\u00020#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010v\u001a\u0004\bx\u0010y\"\u0004\bv\u0010zR\u0017\u0010}\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b'\u0010M\u001a\u0004\b|\u0010aR\u0016\u0010~\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010MR\u0016\u0010\u0081\u0001\u001a\u00020\u007f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b1\u0010\u0080\u0001R\u0016\u0010\u0083\u0001\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b^\u0010\u0082\u0001R,\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u00142\b\u0010\u001f\u001a\u0004\u0018\u00010\u00148\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0005\b\u0012\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R\u0018\u0010\u0089\u0001\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bE\u0010\u0088\u0001R\u0016\u0010\u008b\u0001\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bd\u0010\u008a\u0001R\u0017\u0010\u008e\u0001\u001a\u00030\u008c\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b`\u0010\u008d\u0001R\u0013\u0010\u0090\u0001\u001a\u00020\u00118F¢\u0006\u0007\u001a\u0005\b2\u0010\u008f\u0001¨\u0006\u0093\u0001"}, d2 = {"Lcom/rocks/slidinguppanel/ViewDragHelper;", "", "Landroid/content/Context;", "context", "Landroid/view/ViewGroup;", "forParent", "Landroid/view/animation/Interpolator;", "interpolator", "Lcom/rocks/slidinguppanel/ViewDragHelper$Callback;", "cb", "<init>", "(Landroid/content/Context;Landroid/view/ViewGroup;Landroid/view/animation/Interpolator;Lcom/rocks/slidinguppanel/ViewDragHelper$Callback;)V", "", "finalLeft", "finalTop", "xvel", "yvel", "", CmcdData.STREAMING_FORMAT_SS, "(IIII)Z", "Landroid/view/View;", "child", "dx", "dy", CmcdData.STREAM_TYPE_LIVE, "(Landroid/view/View;IIII)I", "delta", "velocity", "motionRange", CampaignEx.JSON_KEY_AD_K, "(III)I", "value", "absMin", "absMax", CmcdData.STREAMING_FORMAT_HLS, "", "g", "(FFF)F", "f", "o", "(F)F", "", "n", "(FF)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()V", "pointerId", "j", "(I)V", CampaignEx.JSON_KEY_AD_Q, "x", "y", "C", "(FFI)V", "Landroid/view/MotionEvent;", "ev", "D", "(Landroid/view/MotionEvent;)V", "B", "odelta", "edge", "e", "(FFII)Z", "(Landroid/view/View;FF)Z", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "left", ViewHierarchyConstants.DIMENSION_TOP_KEY, "p", "(IIII)V", "t", "(II)I", "childView", "activePointerId", "d", "(Landroid/view/View;I)V", "c", "a", "I", "(Landroid/view/View;II)Z", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(II)Z", "deferCallbacks", CmcdData.OBJECT_TYPE_MANIFEST, "(Z)Z", "state", ExifInterface.LONGITUDE_EAST, "toCapture", "J", "(Landroid/view/View;I)Z", "H", "(Landroid/view/MotionEvent;)Z", "z", "w", "view", "r", "(II)Landroid/view/View;", "v", "()I", "viewDragState", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "u", "touchSlop", "getActivePointerId", "", "[F", "mInitialMotionX", "mInitialMotionY", "mLastMotionX", "mLastMotionY", "", "[I", "mInitialEdgesTouched", "mEdgeDragsInProgress", "mEdgeDragsLocked", "mPointersDown", "Landroid/view/VelocityTracker;", "Landroid/view/VelocityTracker;", "mVelocityTracker", "F", "mMaxVelocity", "getMinVelocity", "()F", "(F)V", "minVelocity", "getEdgeSize", "edgeSize", "mTrackingEdges", "Landroidx/core/widget/ScrollerCompat;", "Landroidx/core/widget/ScrollerCompat;", "mScroller", "Lcom/rocks/slidinguppanel/ViewDragHelper$Callback;", "mCallback", "Landroid/view/View;", "getCapturedView", "()Landroid/view/View;", "capturedView", "Z", "mReleaseInProgress", "Landroid/view/ViewGroup;", "mParentView", "Ljava/lang/Runnable;", "Ljava/lang/Runnable;", "mSetIdleRunnable", "()Z", "isDragging", "Callback", "Companion", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class ViewDragHelper {
    private static final int A = 0;
    private static final int B = 0;
    private static final int C = 0;
    private static final int D = 0;
    private static final int E = 0;
    private static final int F = 0;
    private static final Interpolator G = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final Companion f73225w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final int f73226x = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final int f73227y = 0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int f73228z = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f73229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f73230b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f73231c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float[] f73232d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float[] f73233e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float[] f73234f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float[] f73235g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int[] f73236h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int[] f73237i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int[] f73238j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f73239k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private VelocityTracker f73240l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final float f73241m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f73242n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f73243o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f73244p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ScrollerCompat f73245q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Callback f73246r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private View f73247s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f73248t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final ViewGroup f73249u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Runnable f73250v;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0010\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ9\u0010\u000f\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0013\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0019\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u0004¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010 \u001a\u00020\u001f2\u0006\u0010\u001b\u001a\u00020\u0004¢\u0006\u0004\b \u0010!J\u001d\u0010\"\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u0004¢\u0006\u0004\b\"\u0010\u001eJ\u0015\u0010$\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u0004¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\u00042\b\u0010&\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b'\u0010(J\u0019\u0010)\u001a\u00020\u00042\b\u0010&\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b)\u0010(J!\u0010*\u001a\u00020\u001f2\b\u0010&\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001c\u001a\u00020\u0004H&¢\u0006\u0004\b*\u0010+J'\u0010,\u001a\u00020\u00042\b\u0010&\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b,\u0010-J)\u0010.\u001a\u00020\u00042\b\u0010&\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b.\u0010-¨\u0006/"}, d2 = {"Lcom/rocks/slidinguppanel/ViewDragHelper$Callback;", "", "<init>", "()V", "", "state", "", "j", "(I)V", "Landroid/view/View;", "changedView", "left", ViewHierarchyConstants.DIMENSION_TOP_KEY, "dx", "dy", CampaignEx.JSON_KEY_AD_K, "(Landroid/view/View;IIII)V", "capturedChild", "activePointerId", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Landroid/view/View;I)V", "releasedChild", "", "xvel", "yvel", CmcdData.STREAM_TYPE_LIVE, "(Landroid/view/View;FF)V", "edgeFlags", "pointerId", CmcdData.STREAMING_FORMAT_HLS, "(II)V", "", "g", "(I)Z", "f", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "c", "(I)I", "child", "d", "(Landroid/view/View;)I", "e", CmcdData.OBJECT_TYPE_MANIFEST, "(Landroid/view/View;I)Z", "a", "(Landroid/view/View;II)I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class Callback {
        public Callback() {
        }

        public final int a(View r3, int r4, int r5) {
            return 0;
        }

        public int b(View r3, int r4, int r5) {
            return 0;
        }

        public final int c(int r3) {
            return r3;
        }

        public final int d(View r3) {
            return 0;
        }

        public int e(View r3) {
            return 0;
        }

        public final void f(int r3, int r4) {
        }

        public final boolean g(int r3) {
            return false;
        }

        public final void h(int r3, int r4) {
        }

        public void i(View r3, int r4) {
        }

        public void j(int r3) {
        }

        public void k(View r3, int r4, int r5, int r6, int r7) {
        }

        public void l(View r3, float r4, float r5) {
        }

        public abstract boolean m(View r3, int r4);
    }

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00148\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00148\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00148\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00148\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00148\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0016R\u0014\u0010\u001c\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/rocks/slidinguppanel/ViewDragHelper$Companion;", "", "<init>", "()V", "Landroid/view/ViewGroup;", "forParent", "Landroid/view/animation/Interpolator;", "interpolator", "Lcom/rocks/slidinguppanel/ViewDragHelper$Callback;", "cb", "Lcom/rocks/slidinguppanel/ViewDragHelper;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/view/ViewGroup;Landroid/view/animation/Interpolator;Lcom/rocks/slidinguppanel/ViewDragHelper$Callback;)Lcom/rocks/slidinguppanel/ViewDragHelper;", "", "sensitivity", "a", "(Landroid/view/ViewGroup;FLandroid/view/animation/Interpolator;Lcom/rocks/slidinguppanel/ViewDragHelper$Callback;)Lcom/rocks/slidinguppanel/ViewDragHelper;", "", AbstractID3v1Tag.TAG, "Ljava/lang/String;", "", "STATE_IDLE", "I", "STATE_DRAGGING", "STATE_SETTLING", "EDGE_SIZE", "BASE_SETTLE_DURATION", "MAX_SETTLE_DURATION", "sInterpolator", "Landroid/view/animation/Interpolator;", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final ViewDragHelper a(ViewGroup r3, float r4, Interpolator r5, Callback r6) {
            Intrinsics.h(r3, "forParent");
            Intrinsics.h(r6, "cb");
            ViewDragHelper r7 = b(r3, r5, r6);
            ViewDragHelper.b(r7, (int) (r7.u() * (1 / r4)));
            return r7;
        }

        public final ViewDragHelper b(ViewGroup r8, Interpolator r9, Callback r10) {
            Intrinsics.h(r8, "forParent");
            Intrinsics.h(r10, "cb");
            Context r3 = r8.getContext();
            Intrinsics.g(r3, "getContext(...)");
            return new ViewDragHelper(r3, r8, r9, r10, null);
        }

        private Companion() {
        }
    }

    static {
        f73225w = new Companion(null);
        f73226x = -1;
        f73227y = 1;
        f73228z = 2;
        A = 4;
        B = 8;
        C = (4 | 1) | 10;
        D = 1;
        E = 2;
        F = 1 | 2;
        G = new ViewDragHelper$Companion$sInterpolator$1();
    }

    public /* synthetic */ ViewDragHelper(Context r3, ViewGroup r4, Interpolator r5, Callback r6, DefaultConstructorMarker r7) {
        this(r3, r4, r5, r6);
    }

    private final void A() {
        VelocityTracker r3 = this.f73240l;
        Intrinsics.e(r3);
        r3.computeCurrentVelocity(1000, this.f73241m);
        n(g(VelocityTrackerCompat.getXVelocity(this.f73240l, this.f73231c), this.f73242n, this.f73241m), g(VelocityTrackerCompat.getYVelocity(this.f73240l, this.f73231c), this.f73242n, this.f73241m));
    }

    private final void B(float r4, float r5, int r6) {
        int r3 = f73227y;
        if (e(r4, r5, r6, r3) == true) goto L6;
        r3 = 0;
    L6:
        int r7 = A;
        if (e(r5, r4, r6, r7) == false) goto L9;
        r3 = r3 | r7;
    L9:
        int r8 = f73228z;
        if (e(r4, r5, r6, r8) == false) goto L12;
        r3 = r3 | r8;
    L12:
        int r9 = B;
        if (e(r5, r4, r6, r9) == false) goto L15;
        r3 = r3 | r9;
    L15:
        if (r3 == 0) goto L18;
        int[] r10 = this.f73237i;
        r10[r6] = r10[r6] | r3;
        this.f73246r.f(r3, r6);
        return;
    }

    private final void C(float r3, float r4, int r5) {
        q(r5);
        float[] r6 = this.f73234f;
        Intrinsics.e(r6);
        r6[r5] = r3;
        float[] r7 = this.f73232d;
        Intrinsics.e(r7);
        float[] r8 = this.f73234f;
        Intrinsics.e(r8);
        r7[r5] = r8[r5];
        float[] r9 = this.f73235g;
        Intrinsics.e(r9);
        r9[r5] = r4;
        float[] r10 = this.f73233e;
        Intrinsics.e(r10);
        float[] r11 = this.f73235g;
        Intrinsics.e(r11);
        r10[r5] = r11[r5];
        this.f73236h[r5] = t((int) r3, (int) r4);
        this.f73239k |= 1 << r5;
    }

    private final void D(MotionEvent r9) {
        int r3 = MotionEventCompat.getPointerCount(r9);
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L14;
        int r5 = MotionEventCompat.getPointerId(r9, r4);
        float r6 = MotionEventCompat.getX(r9, r4);
        float r7 = MotionEventCompat.getY(r9, r4);
        float[] r8 = this.f73234f;
        if (r8.length != 0) goto L13;
        float[] r10 = this.f73235g;
        if (r10.length != 0) goto L13;
        if (r8.length <= r5) goto L13;
        if (r10.length <= r5) goto L13;
        r8[r5] = r6;
        r10[r5] = r7;
    L13:
        r4 = r4 + 1;
        goto L3
    }

    public static final /* synthetic */ void b(ViewDragHelper r3, int r4) {
        r3.f73230b = r4;
    }

    private final boolean e(float r4, float r5, int r6, int r7) {
        float r8 = Math.abs(r4);
        float r9 = Math.abs(r5);
        if ((this.f73236h[r6] & r7) == r7) goto L5;
    L27:
        return false;
    L5:
        if ((this.f73244p & r7) == 0) goto L27;
        if ((this.f73238j[r6] & r7) == r7) goto L27;
        if ((this.f73237i[r6] & r7) == r7) goto L27;
        int r3 = this.f73230b;
        if (r8 > r3) goto L16;
        if (r9 <= r3) goto L27;
    L16:
        if (r8 >= (r9 * 0.5f)) goto L22;
        if (this.f73246r.g(r7) == false) goto L22;
        int[] r10 = this.f73238j;
        r10[r6] = r10[r6] | r7;
        return false;
    L22:
        if ((this.f73237i[r6] & r7) != 0) goto L27;
        if (r8 <= this.f73230b) goto L27;
        return true;
    }

    private final boolean f(View r5, float r6, float r7) {
        if (r5 != null) goto L6;
        return false;
    L6:
        if (this.f73246r.d(r5) <= 0) goto L8;
        boolean r3 = true;
    L10:
        if (this.f73246r.e(r5) <= 0) goto L12;
        boolean r8 = true;
    L13:
        if (r3 == false) goto L19;
        if (r8 == false) goto L19;
        float r9 = (r6 * r6) + (r7 * r7);
        int r10 = this.f73230b;
        if (r9 <= (r10 * r10)) goto L18;
        return true;
    L18:
        return false;
    L19:
        if (r3 == true) goto L21;
        if (r8 == true) goto L26;
    L28:
        return false;
    L26:
        if (Math.abs(r7) <= this.f73230b) goto L28;
        return true;
    L21:
        if (Math.abs(r6) <= this.f73230b) goto L23;
        return true;
    L23:
        return false;
    L12:
        r8 = false;
        goto L13
    L8:
        r3 = false;
        goto L10
    }

    private final float g(float r3, float r4, float r5) {
        float r6 = Math.abs(r3);
        if (r6 >= r4) goto L6;
        return 0.0f;
    L6:
        if (r6 > r5) goto L8;
        return r3;
    L8:
        if (r3 <= 0.0f) goto L11;
        return r5;
    L11:
        return -r5;
    }

    private final int h(int r3, int r4, int r5) {
        int r6 = Math.abs(r3);
        if (r6 >= r4) goto L6;
        return 0;
    L6:
        if (r6 <= r5) goto L11;
        if (r3 <= 0) goto L10;
        return r5;
    L10:
        return -r5;
    L11:
        return r3;
    }

    private final void i() {
        float[] r3 = this.f73232d;
        if (r3.length != 0) goto L5;
        return;
    L5:
        Arrays.fill(r3, 0.0f);
        Arrays.fill(this.f73233e, 0.0f);
        Arrays.fill(this.f73234f, 0.0f);
        Arrays.fill(this.f73235g, 0.0f);
        Arrays.fill(this.f73236h, 0);
        Arrays.fill(this.f73237i, 0);
        Arrays.fill(this.f73238j, 0);
        this.f73239k = 0;
    }

    private final void j(int r3) {
        float[] r4 = this.f73232d;
        if (r4.length != 0) goto L6;
        return;
    L6:
        if (r4.length > r3) goto L8;
        return;
    L8:
        r4[r3] = 0.0f;
        this.f73233e[r3] = 0.0f;
        this.f73234f[r3] = 0.0f;
        this.f73235g[r3] = 0.0f;
        this.f73236h[r3] = 0;
        this.f73237i[r3] = 0;
        this.f73238j[r3] = 0;
        int r5 = this.f73239k;
        this.f73239k = (~(1 << r3)) & r5;
    }

    private final int k(int r4, int r5, int r6) {
        if (r4 != 0) goto L5;
        return 0;
    L5:
        int r3 = this.f73249u.getWidth();
        float r7 = r3 / 2;
        float r8 = r7 + (o(Math.min(1.0f, Math.abs(r4) / r3)) * r7);
        int r9 = Math.abs(r5);
        if (r9 <= 0) goto L8;
        int r10 = Math.round(1000 * Math.abs(r8 / r9)) * 4;
    L10:
        return Math.min(r10, 600);
    L8:
        r10 = (int) (((Math.abs(r4) / r6) + 1) * 256);
        goto L10
    }

    private final int l(View r7, int r8, int r9, int r10, int r11) {
        int r12 = h(r10, (int) this.f73242n, (int) this.f73241m);
        int r13 = h(r11, (int) this.f73242n, (int) this.f73241m);
        int r3 = Math.abs(r8);
        int r4 = Math.abs(r9);
        int r5 = Math.abs(r12);
        int r6 = Math.abs(r13);
        int r14 = r5 + r6;
        int r15 = r3 + r4;
        if (r12 == 0) goto L6;
        float r16 = r5;
        float r17 = r14;
    L5:
        float r18 = r16 / r17;
        if (r13 == 0) goto L10;
        float r19 = r6;
        float r20 = r14;
    L9:
        float r21 = r19 / r20;
        return (int) ((k(r8, r12, this.f73246r.d(r7)) * r18) + (k(r9, r13, this.f73246r.e(r7)) * r21));
    L10:
        r19 = r4;
        r20 = r15;
        goto L9
    L6:
        r16 = r3;
        r17 = r15;
        goto L5
    }

    private final void n(float r4, float r5) {
        this.f73248t = true;
        this.f73246r.l(this.f73247s, r4, r5);
        this.f73248t = false;
        if (this.f73229a != 1) goto L6;
        E(0);
        return;
    }

    private final float o(float r3) {
        return (float) Math.sin((r3 - 0.5f) * 0.4712389f);
    }

    private final void p(int r11, int r12, int r13, int r14) {
        View r3 = this.f73247s;
        Intrinsics.e(r3);
        int r4 = r3.getLeft();
        View r5 = this.f73247s;
        Intrinsics.e(r5);
        int r6 = r5.getTop();
        if (r13 == 0) goto L5;
        r11 = this.f73246r.a(this.f73247s, r11, r13);
        View r7 = this.f73247s;
        Intrinsics.e(r7);
        r7.offsetLeftAndRight(r11 - r4);
    L5:
        int r8 = r11;
        if (r14 == 0) goto L8;
        r12 = this.f73246r.b(this.f73247s, r12, r14);
        View r15 = this.f73247s;
        Intrinsics.e(r15);
        r15.offsetTopAndBottom(r12 - r6);
    L8:
        int r9 = r12;
        if (r13 != 0) goto L13;
        if (r14 != 0) goto L13;
        return;
    L13:
        Callback r10 = this.f73246r;
        View r16 = this.f73247s;
        r10.k(r16, r8, r9, r8 - r4, r9 - r6);
    }

    private final void q(int r10) {
        float[] r3 = this.f73232d;
        if (r3.length != 0) goto L6;
    L7:
        int r11 = r10 + 1;
        float[] r4 = new float[r11];
        float[] r5 = new float[r11];
        float[] r6 = new float[r11];
        float[] r7 = new float[r11];
        int[] r8 = new int[r11];
        int[] r9 = new int[r11];
        int[] r12 = new int[r11];
        if (r3.length != 0) goto L10;
        Intrinsics.e(r3);
        System.arraycopy(r3, 0, r4, 0, r3.length);
        float[] r13 = this.f73233e;
        Intrinsics.e(r13);
        System.arraycopy(r13, 0, r5, 0, r13.length);
        float[] r14 = this.f73234f;
        Intrinsics.e(r14);
        System.arraycopy(r14, 0, r6, 0, r14.length);
        float[] r15 = this.f73235g;
        Intrinsics.e(r15);
        System.arraycopy(r15, 0, r7, 0, r15.length);
        int[] r16 = this.f73236h;
        System.arraycopy(r16, 0, r8, 0, r16.length);
        int[] r17 = this.f73237i;
        System.arraycopy(r17, 0, r9, 0, r17.length);
        int[] r18 = this.f73238j;
        System.arraycopy(r18, 0, r12, 0, r18.length);
    L10:
        this.f73232d = r4;
        this.f73233e = r5;
        this.f73234f = r6;
        this.f73235g = r7;
        this.f73236h = r8;
        this.f73237i = r9;
        this.f73238j = r12;
        return;
    L6:
        if (r3.length <= r10) goto L7;
    }

    private final boolean s(int r11, int r12, int r13, int r14) {
        View r3 = this.f73247s;
        Intrinsics.e(r3);
        int r4 = r3.getLeft();
        View r5 = this.f73247s;
        Intrinsics.e(r5);
        int r6 = r5.getTop();
        int r7 = r11 - r4;
        int r8 = r12 - r6;
        if (r7 != 0) goto L7;
        if (r8 != 0) goto L7;
        this.f73245q.abortAnimation();
        E(0);
        return false;
    L7:
        int r15 = l(this.f73247s, r7, r8, r13, r14);
        this.f73245q.startScroll(r4, r6, r7, r8, r15);
        E(2);
        return true;
    }

    private final int t(int r4, int r5) {
        if (r4 >= (this.f73249u.getLeft() + this.f73243o)) goto L5;
        int r3 = f73227y;
    L7:
        if (r5 >= (this.f73249u.getTop() + this.f73243o)) goto L10;
        r3 = r3 | A;
    L10:
        if (r4 <= (this.f73249u.getRight() - this.f73243o)) goto L13;
        r3 = r3 | f73228z;
    L13:
        if (r5 > (this.f73249u.getBottom() - this.f73243o)) goto L15;
        return r3;
    L15:
        return B | r3;
    L5:
        r3 = 0;
        goto L7
    }

    public final void E(int r3) {
        if (this.f73229a == r3) goto L8;
        this.f73229a = r3;
        this.f73246r.j(r3);
        if (this.f73229a != 0) goto L9;
        this.f73247s = null;
        return;
    L9:
        return;
    }

    public final void F(float r3) {
        this.f73242n = r3;
    }

    public final boolean G(int r4, int r5) {
        if (this.f73248t == false) goto L7;
        return s(r4, r5, (int) VelocityTrackerCompat.getXVelocity(this.f73240l, this.f73231c), (int) VelocityTrackerCompat.getYVelocity(this.f73240l, this.f73231c));
    L7:
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    public final boolean H(MotionEvent r10) {
        Intrinsics.h(r10, "ev");
        int r3 = MotionEventCompat.getActionMasked(r10);
        int r4 = MotionEventCompat.getActionIndex(r10);
        if (r3 != 0) goto L6;
        c();
    L6:
        if (this.f73240l != null) goto L8;
        this.f73240l = VelocityTracker.obtain();
    L8:
        VelocityTracker r5 = this.f73240l;
        Intrinsics.e(r5);
        r5.addMovement(r10);
        if (r3 == 0) goto L53;
        if (r3 == 1) goto L52;
        if (r3 != 2) goto L13;
        int r6 = MotionEventCompat.getPointerCount(r10);
        int r7 = 0;
    L30:
        if (r7 >= r6) goto L51;
        if (this.f73232d.length != 0) goto L51;
        if (this.f73233e.length != 0) goto L51;
        int r8 = MotionEventCompat.getPointerId(r10, r7);
        float[] r9 = this.f73232d;
        Intrinsics.e(r9);
        if (r8 >= r9.length) goto L50;
        float[] r11 = this.f73233e;
        Intrinsics.e(r11);
        if (r8 >= r11.length) goto L50;
        float r12 = MotionEventCompat.getX(r10, r7);
        float r13 = MotionEventCompat.getY(r10, r7);
        float[] r14 = this.f73232d;
        Intrinsics.e(r14);
        float r15 = r12 - r14[r8];
        float[] r16 = this.f73233e;
        Intrinsics.e(r16);
        float r17 = r13 - r16[r8];
        B(r15, r17, r8);
        if (this.f73229a == 1) goto L51;
        float[] r18 = this.f73232d;
        Intrinsics.e(r18);
        int r19 = (int) r18[r8];
        float[] r20 = this.f73233e;
        Intrinsics.e(r20);
        View r21 = r(r19, (int) r20[r8]);
        if (r21 == null) goto L50;
        if (f(r21, r15, r17) == false) goto L50;
        if (J(r21, r8) == true) goto L51;
    L50:
        r7 = r7 + 1;
    L51:
        D(r10);
    L62:
        if (this.f73229a != 1) goto L64;
        return true;
    L64:
        return false;
    L13:
        if (r3 == 3) goto L52;
        if (r3 != 5) goto L17;
        int r22 = MotionEventCompat.getPointerId(r10, r4);
        float r23 = MotionEventCompat.getX(r10, r4);
        float r110 = MotionEventCompat.getY(r10, r4);
        C(r23, r110, r22);
        int r24 = this.f73229a;
        if (r24 != 0) goto L25;
        int r111 = this.f73236h[r22];
        int r25 = this.f73244p;
        if ((r111 & r25) == 0) goto L62;
        this.f73246r.h(r111 & r25, r22);
        goto L62
    L25:
        if (r24 != 2) goto L62;
        View r112 = r((int) r23, (int) r110);
        if (r112 != this.f73247s) goto L62;
        J(r112, r22);
        goto L62
    L17:
        if (r3 != 6) goto L62;
        j(MotionEventCompat.getPointerId(r10, r4));
    L52:
        c();
        goto L62
    L53:
        float r26 = r10.getX();
        float r27 = r10.getY();
        int r113 = MotionEventCompat.getPointerId(r10, 0);
        C(r26, r27, r113);
        View r28 = r((int) r26, (int) r27);
        if (r28 == this.f73247s) goto L56;
    L58:
        int r29 = this.f73236h[r113];
        int r30 = this.f73244p;
        if ((r29 & r30) == 0) goto L62;
        this.f73246r.h(r29 & r30, r113);
        goto L62
    L56:
        if (this.f73229a != 2) goto L58;
        J(r28, r113);
        goto L58
    }

    public final boolean I(View r3, int r4, int r5) {
        this.f73247s = r3;
        this.f73231c = f73226x;
        return s(r4, r5, 0, 0);
    }

    public final boolean J(View r3, int r4) {
        if (r3 == this.f73247s) goto L5;
    L7:
        if (r3 != null) goto L9;
        return false;
    L9:
        if (this.f73246r.m(r3, r4) == false) goto L14;
        this.f73231c = r4;
        d(r3, r4);
        return true;
    L14:
        return false;
    L5:
        if (this.f73231c != r4) goto L7;
        return true;
    }

    public final void a() {
        c();
        if (this.f73229a != 2) goto L5;
        int r3 = this.f73245q.getCurrX();
        int r4 = this.f73245q.getCurrY();
        this.f73245q.abortAnimation();
        int r5 = this.f73245q.getCurrX();
        int r6 = this.f73245q.getCurrY();
        this.f73246r.k(this.f73247s, r5, r6, r5 - r3, r6 - r4);
    L5:
        E(0);
    }

    public final void c() {
        this.f73231c = f73226x;
        i();
        VelocityTracker r3 = this.f73240l;
        if (r3 == null) goto L6;
        Intrinsics.e(r3);
        r3.recycle();
        this.f73240l = null;
        return;
    }

    public final void d(View r3, int r4) {
        Intrinsics.h(r3, "childView");
        ViewParent r5 = r3.getParent();
        ViewGroup r6 = this.f73249u;
        if (r5 != r6) goto L7;
        this.f73247s = r3;
        this.f73231c = r4;
        this.f73246r.i(r3, r4);
        E(1);
        return;
    L7:
        throw new IllegalArgumentException(("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + r6 + ")").toString());
    }

    public final boolean m(boolean r12) {
        if (this.f73247s != null) goto L6;
        return false;
    L6:
        if (this.f73229a != 2) goto L30;
        boolean r3 = this.f73245q.computeScrollOffset();
        int r7 = this.f73245q.getCurrX();
        int r8 = this.f73245q.getCurrY();
        View r4 = this.f73247s;
        Intrinsics.e(r4);
        int r9 = r7 - r4.getLeft();
        View r5 = this.f73247s;
        Intrinsics.e(r5);
        int r10 = r8 - r5.getTop();
        if (r3 == true) goto L12;
        if (r10 == 0) goto L12;
        View r13 = this.f73247s;
        Intrinsics.e(r13);
        r13.setTop(0);
        return true;
    L12:
        if (r9 == 0) goto L14;
        View r6 = this.f73247s;
        Intrinsics.e(r6);
        r6.offsetLeftAndRight(r9);
    L14:
        if (r10 == 0) goto L16;
        View r11 = this.f73247s;
        Intrinsics.e(r11);
        r11.offsetTopAndBottom(r10);
    L16:
        if (r9 != 0) goto L18;
        if (r10 != 0) goto L18;
    L19:
        if (r3 == true) goto L21;
    L25:
        if (r3 == true) goto L30;
        if (r12 == false) goto L28;
        this.f73249u.post(this.f73250v);
        goto L30
    L28:
        E(0);
        goto L30
    L21:
        if (r7 != this.f73245q.getFinalX()) goto L25;
        if (r8 != this.f73245q.getFinalY()) goto L25;
        this.f73245q.abortAnimation();
        r3 = this.f73245q.isFinished();
    L18:
        this.f73246r.k(this.f73247s, r7, r8, r9, r10);
    L30:
        if (this.f73229a != 2) goto L32;
        return true;
    L32:
        return false;
    }

    public final View r(int r4, int r5) {
        int r3 = this.f73249u.getChildCount();
    L3:
        r3 = r3 - 1;
        if ((-1) >= r3) goto L15;
        View r6 = this.f73249u.getChildAt(this.f73246r.c(r3));
        if (r4 < r6.getLeft()) goto L3;
        if (r4 >= r6.getRight()) goto L3;
        if (r5 < r6.getTop()) goto L3;
        if (r5 >= r6.getBottom()) goto L3;
        return r6;
    L15:
        return null;
    }

    public final int u() {
        return this.f73230b;
    }

    public final int v() {
        return this.f73229a;
    }

    public final boolean w(int r3, int r4) {
        return y(this.f73247s, r3, r4);
    }

    public final boolean x() {
        if (this.f73229a != 1) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean y(View r3, int r4, int r5) {
        if (r3 != null) goto L6;
        return false;
    L6:
        if (r4 >= r3.getLeft()) goto L8;
    L15:
        return false;
    L8:
        if (r4 >= r3.getRight()) goto L15;
        if (r5 < r3.getTop()) goto L15;
        if (r5 >= r3.getBottom()) goto L15;
        return true;
    }

    public final void z(MotionEvent r9) {
        Intrinsics.h(r9, "ev");
        int r3 = MotionEventCompat.getActionMasked(r9);
        int r4 = MotionEventCompat.getActionIndex(r9);
        if (r3 != 0) goto L6;
        c();
    L6:
        if (this.f73240l != null) goto L8;
        this.f73240l = VelocityTracker.obtain();
    L8:
        VelocityTracker r5 = this.f73240l;
        Intrinsics.e(r5);
        r5.addMovement(r9);
        int r6 = 0;
        if (r3 != 0) goto L11;
        float r7 = r9.getX();
        float r8 = r9.getY();
        int r10 = MotionEventCompat.getPointerId(r9, 0);
        View r11 = r((int) r7, (int) r8);
        C(r7, r8, r10);
        J(r11, r10);
        int r12 = this.f73236h[r10];
        int r13 = this.f73244p;
        if ((r12 & r13) == 0) goto L93;
        this.f73246r.h(r12 & r13, r10);
        return;
    L93:
        return;
    L11:
        if (r3 == 1) goto L73;
        if (r3 == 2) goto L56;
        if (r3 == 3) goto L51;
        if (r3 != 5) goto L19;
        int r14 = MotionEventCompat.getPointerId(r9, r4);
        float r15 = MotionEventCompat.getX(r9, r4);
        float r16 = MotionEventCompat.getY(r9, r4);
        C(r15, r16, r14);
        if (this.f73229a != 0) goto L47;
        J(r((int) r15, (int) r16), r14);
        int r17 = this.f73236h[r14];
        int r18 = this.f73244p;
        if ((r17 & r18) == 0) goto L91;
        this.f73246r.h(r17 & r18, r14);
        return;
    L91:
        return;
    L47:
        if (w((int) r15, (int) r16) == false) goto L92;
        J(this.f73247s, r14);
        return;
    L92:
        return;
    L19:
        if (r3 != 6) goto L94;
        int r19 = MotionEventCompat.getPointerId(r9, r4);
        if (this.f73229a == 1) goto L24;
    L38:
        j(r19);
        return;
    L24:
        if (r19 != this.f73231c) goto L38;
        int r20 = f73226x;
        int r21 = MotionEventCompat.getPointerCount(r9);
    L26:
        if (r6 >= r21) goto L36;
        int r22 = MotionEventCompat.getPointerId(r9, r6);
        if (r22 == this.f73231c) goto L29;
        float r23 = MotionEventCompat.getX(r9, r6);
        View r24 = r((int) r23, (int) MotionEventCompat.getY(r9, r6));
        View r25 = this.f73247s;
        if (r24 != r25) goto L29;
        if (J(r25, r22) == false) goto L29;
        r20 = this.f73231c;
    L29:
        r6 = r6 + 1;
    L36:
        if (r20 != f73226x) goto L38;
        A();
        goto L38
    L94:
        return;
    L51:
        if (this.f73229a != 1) goto L53;
        n(0.0f, 0.0f);
    L53:
        c();
        return;
    L56:
        if (this.f73229a != 1) goto L59;
        int r26 = MotionEventCompat.findPointerIndex(r9, this.f73231c);
        float r27 = MotionEventCompat.getX(r9, r26);
        float r28 = MotionEventCompat.getY(r9, r26);
        float[] r29 = this.f73234f;
        Intrinsics.e(r29);
        int r30 = (int) (r27 - r29[this.f73231c]);
        float[] r31 = this.f73235g;
        Intrinsics.e(r31);
        int r32 = (int) (r28 - r31[this.f73231c]);
        View r33 = this.f73247s;
        Intrinsics.e(r33);
        int r34 = r33.getLeft() + r30;
        View r35 = this.f73247s;
        Intrinsics.e(r35);
        p(r34, r35.getTop() + r32, r30, r32);
        D(r9);
        return;
    L59:
        int r36 = MotionEventCompat.getPointerCount(r9);
    L60:
        if (r6 >= r36) goto L70;
        int r37 = MotionEventCompat.getPointerId(r9, r6);
        float r38 = MotionEventCompat.getX(r9, r6);
        float r39 = MotionEventCompat.getY(r9, r6);
        float[] r40 = this.f73232d;
        Intrinsics.e(r40);
        float r41 = r38 - r40[r37];
        float[] r42 = this.f73233e;
        Intrinsics.e(r42);
        float r43 = r39 - r42[r37];
        B(r41, r43, r37);
        if (this.f73229a == 1) goto L70;
        float[] r44 = this.f73232d;
        Intrinsics.e(r44);
        int r45 = (int) r44[r37];
        float[] r46 = this.f73233e;
        Intrinsics.e(r46);
        View r47 = r(r45, (int) r46[r37]);
        if (f(r47, r41, r43) == false) goto L69;
        if (J(r47, r37) == true) goto L70;
    L69:
        r6 = r6 + 1;
    L70:
        D(r9);
        return;
    L73:
        if (this.f73229a != 1) goto L75;
        A();
    L75:
        c();
    }

    private ViewDragHelper(Context r3, ViewGroup r4, Interpolator r5, Callback r6) {
        this.f73231c = f73226x;
        this.f73232d = new float[0];
        this.f73233e = new float[0];
        this.f73234f = new float[0];
        this.f73235g = new float[0];
        this.f73236h = new int[0];
        this.f73237i = new int[0];
        this.f73238j = new int[0];
        this.f73250v = new ViewDragHelper$mSetIdleRunnable$1(this);
        if (r4 == null) goto L13;
        if (r6 == null) goto L11;
        this.f73249u = r4;
        this.f73246r = r6;
        ViewConfiguration r7 = ViewConfiguration.get(r3);
        this.f73243o = (int) ((20 * r3.getResources().getDisplayMetrics().density) + 0.5f);
        this.f73230b = r7.getScaledTouchSlop();
        this.f73241m = r7.getScaledMaximumFlingVelocity();
        this.f73242n = r7.getScaledMinimumFlingVelocity();
        if (r5 != null) goto L8;
        r5 = G;
    L8:
        this.f73245q = ScrollerCompat.create(r3, r5);
        return;
    L11:
        throw new IllegalArgumentException("Callback may not be null");
    L13:
        throw new IllegalArgumentException("Parent view may not be null");
    }
}
