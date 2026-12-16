package com.rocks.slidinguppanel;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jaudiotagger.tag.id3.AbstractID3v1Tag;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b.\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b#\u0018\u0000 Ò\u00012\u00020\u0001:\fÓ\u0001Ô\u0001Õ\u0001Ö\u0001×\u0001Ø\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ)\u0010\u000f\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u001aH\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u001aH\u0014¢\u0006\u0004\b\"\u0010\u001eJ\u0015\u0010$\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\u0006¢\u0006\u0004\b$\u0010!J\u000f\u0010%\u001a\u00020\u001aH\u0004¢\u0006\u0004\b%\u0010\u001eJ\u0015\u0010'\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020\u0006¢\u0006\u0004\b'\u0010!J\u0017\u0010*\u001a\u00020\u001a2\b\u0010)\u001a\u0004\u0018\u00010(¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020\u001a2\b\u0010)\u001a\u0004\u0018\u00010,¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020\u001a2\b\u0010/\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b0\u00101J\u0015\u00100\u001a\u00020\u001a2\u0006\u00102\u001a\u00020\u0006¢\u0006\u0004\b0\u0010!J\u0017\u00104\u001a\u00020\u001a2\b\u00103\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b4\u00101J\u0015\u00107\u001a\u00020\u001a2\u0006\u00106\u001a\u000205¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u00020\u001a2\b\u00109\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b:\u00101J+\u0010=\u001a\u00020\u001a2\b\u00109\u001a\u0004\u0018\u00010\n2\b\u0010;\u001a\u0004\u0018\u00010\u00182\b\u0010<\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b=\u0010>J\r\u0010?\u001a\u00020\u001a¢\u0006\u0004\b?\u0010\u001eJ\r\u0010\f\u001a\u00020\u001a¢\u0006\u0004\b\f\u0010\u001eJ\u000f\u0010@\u001a\u00020\u001aH\u0014¢\u0006\u0004\b@\u0010\u001eJ\u000f\u0010A\u001a\u00020\u001aH\u0014¢\u0006\u0004\bA\u0010\u001eJ\u001f\u0010D\u001a\u00020\u001a2\u0006\u0010B\u001a\u00020\u00062\u0006\u0010C\u001a\u00020\u0006H\u0014¢\u0006\u0004\bD\u0010EJ7\u0010I\u001a\u00020\u001a2\u0006\u0010F\u001a\u00020\u000e2\u0006\u0010G\u001a\u00020\u00062\u0006\u0010=\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010H\u001a\u00020\u0006H\u0014¢\u0006\u0004\bI\u0010JJ/\u0010N\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u00062\u0006\u0010K\u001a\u00020\u00062\u0006\u0010L\u001a\u00020\u00062\u0006\u0010M\u001a\u00020\u0006H\u0014¢\u0006\u0004\bN\u0010OJ\u0017\u0010R\u001a\u00020\u000e2\u0006\u0010Q\u001a\u00020PH\u0016¢\u0006\u0004\bR\u0010SJ\u0017\u0010T\u001a\u00020\u000e2\u0006\u0010Q\u001a\u00020PH\u0016¢\u0006\u0004\bT\u0010SJ\u0017\u0010U\u001a\u00020\u000e2\u0006\u0010Q\u001a\u00020PH\u0016¢\u0006\u0004\bU\u0010SJ)\u0010[\u001a\u00020\u000e2\u0006\u0010W\u001a\u00020V2\b\u0010X\u001a\u0004\u0018\u00010\n2\u0006\u0010Z\u001a\u00020YH\u0014¢\u0006\u0004\b[\u0010\\J\u001d\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010]\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010^J\u000f\u0010_\u001a\u00020\u001aH\u0016¢\u0006\u0004\b_\u0010\u001eJ\u0017\u0010a\u001a\u00020\u001a2\u0006\u0010`\u001a\u00020VH\u0016¢\u0006\u0004\ba\u0010bJ\u000f\u0010d\u001a\u00020cH\u0014¢\u0006\u0004\bd\u0010eJ\u0019\u0010f\u001a\u00020c2\b\u0010\u001d\u001a\u0004\u0018\u00010cH\u0014¢\u0006\u0004\bf\u0010gJ\u0019\u0010h\u001a\u00020\u000e2\b\u0010\u001d\u001a\u0004\u0018\u00010cH\u0014¢\u0006\u0004\bh\u0010iJ\u0019\u0010f\u001a\u00020c2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\bf\u0010jJ\u000f\u0010l\u001a\u00020kH\u0016¢\u0006\u0004\bl\u0010mJ\u0019\u0010n\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010kH\u0016¢\u0006\u0004\bn\u0010oR*\u0010v\u001a\u00020\u00062\u0006\u0010p\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bq\u0010r\u001a\u0004\bs\u0010t\"\u0004\bu\u0010!R\u0016\u0010w\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010rR\u0014\u0010z\u001a\u00020x8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010yR\u0016\u0010~\u001a\u0004\u0018\u00010{8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b|\u0010}R\u0017\u0010\u0080\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u007f\u0010rR\u0018\u0010\u0082\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010rR\u0018\u0010\u0084\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010rR\u0018\u0010\u0086\u0001\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bK\u0010\u0085\u0001R)\u0010\u0088\u0001\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0087\u0001\u0010\u0085\u0001\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001\"\u0006\b\u008a\u0001\u0010\u008b\u0001R)\u0010\u008d\u0001\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u008c\u0001\u0010\u0085\u0001\u001a\u0006\b\u008d\u0001\u0010\u0089\u0001\"\u0006\b\u008e\u0001\u0010\u008b\u0001R\u001b\u0010\u0091\u0001\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u0017\u0010\u0092\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010rR\u001b\u0010\u0094\u0001\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0090\u0001R\u0018\u0010\u0096\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0095\u0001\u0010rR\u0018\u0010\u0098\u0001\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b*\u0010\u0097\u0001R\u001a\u0010\u0099\u0001\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u001d\u0010\u0090\u0001R\u001a\u0010\u009a\u0001\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0013\u0010\u0090\u0001R\u001a\u0010\u009c\u0001\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0016\u0010\u009b\u0001R\u001a\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b:\u0010\u009b\u0001R\u0018\u0010\u009f\u0001\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b=\u0010\u009e\u0001R\u0018\u0010¡\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b \u0001\u0010rR\u0018\u0010¢\u0001\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u000f\u0010\u009e\u0001R\u0018\u0010£\u0001\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b \u0010\u0085\u0001R\u0018\u0010¤\u0001\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\f\u0010\u0085\u0001R\u0018\u0010¥\u0001\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\r\u0010\u009e\u0001R\u0018\u0010¦\u0001\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b%\u0010\u009e\u0001R\u0018\u0010§\u0001\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b?\u0010\u009e\u0001R\u0019\u0010©\u0001\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¨\u0001\u0010\u0085\u0001R\u001e\u0010\u00ad\u0001\u001a\t\u0012\u0004\u0012\u00020(0ª\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b«\u0001\u0010¬\u0001R\u001b\u0010°\u0001\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b®\u0001\u0010¯\u0001R\u001a\u0010´\u0001\u001a\u0005\u0018\u00010±\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b²\u0001\u0010³\u0001R\u0019\u0010µ\u0001\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u0085\u0001R\u0018\u0010¹\u0001\u001a\u00030¶\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b·\u0001\u0010¸\u0001R(\u0010½\u0001\u001a\u00020\u00062\u0007\u0010º\u0001\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b»\u0001\u0010t\"\u0005\b¼\u0001\u0010!R*\u0010À\u0001\u001a\u00020\u000e2\u0007\u0010¾\u0001\u001a\u00020\u000e8F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b \u0001\u0010\u0089\u0001\"\u0006\b¿\u0001\u0010\u008b\u0001R'\u0010Ã\u0001\u001a\u00020\u00062\u0006\u0010p\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bÁ\u0001\u0010t\"\u0005\bÂ\u0001\u0010!R'\u0010Æ\u0001\u001a\u00020\u00062\u0006\u0010p\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bÄ\u0001\u0010t\"\u0005\bÅ\u0001\u0010!R\u0013\u0010È\u0001\u001a\u00020\u00068F¢\u0006\u0007\u001a\u0005\bÇ\u0001\u0010tR*\u0010É\u0001\u001a\u00020\u00112\u0007\u0010É\u0001\u001a\u00020\u00118F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\bÊ\u0001\u0010Ë\u0001\"\u0006\bÌ\u0001\u0010Í\u0001R,\u0010Ñ\u0001\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u00188F@FX\u0086\u000e¢\u0006\u000f\u001a\u0006\bÎ\u0001\u0010Ï\u0001\"\u0005\bÐ\u0001\u0010\u001c¨\u0006Ù\u0001"}, d2 = {"Lcom/rocks/slidinguppanel/SlidingUpPanelLayout;", "Landroid/view/ViewGroup;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/view/View;", "view", "x", "y", "", "v", "(Landroid/view/View;II)Z", "", "slideOffset", CampaignEx.JSON_KEY_AD_Q, "(F)I", "topPosition", "r", "(I)F", "Lcom/rocks/slidinguppanel/SlidingUpPanelLayout$PanelState;", "state", "", "setPanelStateInternal", "(Lcom/rocks/slidinguppanel/SlidingUpPanelLayout$PanelState;)V", "p", "()V", "newTop", "w", "(I)V", "onFinishInflate", "gravity", "setGravity", "z", "val", "setParallaxOffset", "Lcom/rocks/slidinguppanel/SlidingUpPanelLayout$PanelSlideListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "o", "(Lcom/rocks/slidinguppanel/SlidingUpPanelLayout$PanelSlideListener;)V", "Landroid/view/View$OnClickListener;", "setFadeOnClickListener", "(Landroid/view/View$OnClickListener;)V", "dragView", "setDragView", "(Landroid/view/View;)V", "dragViewResId", "scrollableView", "setScrollableView", "Lcom/rocks/slidinguppanel/ScrollableViewHelper;", "helper", "setScrollableViewHelper", "(Lcom/rocks/slidinguppanel/ScrollableViewHelper;)V", "panel", CmcdData.STREAMING_FORMAT_SS, "previousState", "newState", "t", "(Landroid/view/View;Lcom/rocks/slidinguppanel/SlidingUpPanelLayout$PanelState;Lcom/rocks/slidinguppanel/SlidingUpPanelLayout$PanelState;)V", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "onAttachedToWindow", "onDetachedFromWindow", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "changed", CmcdData.STREAM_TYPE_LIVE, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "onLayout", "(ZIIII)V", CmcdData.STREAMING_FORMAT_HLS, "oldw", "oldh", "onSizeChanged", "(IIII)V", "Landroid/view/MotionEvent;", "ev", "onInterceptTouchEvent", "(Landroid/view/MotionEvent;)Z", "onTouchEvent", "dispatchTouchEvent", "Landroid/graphics/Canvas;", "canvas", "child", "", "drawingTime", "drawChild", "(Landroid/graphics/Canvas;Landroid/view/View;J)Z", "velocity", "(FI)Z", "computeScroll", "c", "draw", "(Landroid/graphics/Canvas;)V", "Landroid/view/ViewGroup$LayoutParams;", "generateDefaultLayoutParams", "()Landroid/view/ViewGroup$LayoutParams;", "generateLayoutParams", "(Landroid/view/ViewGroup$LayoutParams;)Landroid/view/ViewGroup$LayoutParams;", "checkLayoutParams", "(Landroid/view/ViewGroup$LayoutParams;)Z", "(Landroid/util/AttributeSet;)Landroid/view/ViewGroup$LayoutParams;", "Landroid/os/Parcelable;", "onSaveInstanceState", "()Landroid/os/Parcelable;", "onRestoreInstanceState", "(Landroid/os/Parcelable;)V", "value", "a", "I", "getMinFlingVelocity", "()I", "setMinFlingVelocity", "minFlingVelocity", "mCoveredFadeColor", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "mCoveredFadePaint", "Landroid/graphics/drawable/Drawable;", "d", "Landroid/graphics/drawable/Drawable;", "mShadowDrawable", "e", "mPanelHeight", "f", "mShadowHeight", "g", "mParallaxOffset", "Z", "mIsSlidingUp", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "isOverlayed", "()Z", "setOverlayed", "(Z)V", "j", "isClipPanel", "setClipPanel", CampaignEx.JSON_KEY_AD_K, "Landroid/view/View;", "mDragView", "mDragViewResId", CmcdData.OBJECT_TYPE_MANIFEST, "mScrollableView", "n", "mScrollableViewResId", "Lcom/rocks/slidinguppanel/ScrollableViewHelper;", "mScrollableViewHelper", "mSlideableView", "mMainView", "Lcom/rocks/slidinguppanel/SlidingUpPanelLayout$PanelState;", "mSlideState", "mLastNotDraggingSlideState", "F", "mSlideOffset", "u", "mSlideRange", "mAnchorPoint", "mIsUnableToDrag", "mIsTouchEnabled", "mPrevMotionY", "mInitialMotionX", "mInitialMotionY", "B", "mIsScrollableViewHandlingTouch", "", "C", "Ljava/util/List;", "mPanelSlideListeners", "D", "Landroid/view/View$OnClickListener;", "mFadeOnClickListener", "Lcom/rocks/slidinguppanel/ViewDragHelper;", ExifInterface.LONGITUDE_EAST, "Lcom/rocks/slidinguppanel/ViewDragHelper;", "mDragHelper", "mFirstLayout", "Landroid/graphics/Rect;", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "Landroid/graphics/Rect;", "mTmpRect", "color", "getCoveredFadeColor", "setCoveredFadeColor", "coveredFadeColor", "enabled", "setTouchEnabled", "isTouchEnabled", "getShadowHeight", "setShadowHeight", "shadowHeight", "getPanelHeight", "setPanelHeight", "panelHeight", "getCurrentParallaxOffset", "currentParallaxOffset", "anchorPoint", "getAnchorPoint", "()F", "setAnchorPoint", "(F)V", "getPanelState", "()Lcom/rocks/slidinguppanel/SlidingUpPanelLayout$PanelState;", "setPanelState", "panelState", "H", "PanelState", "PanelSlideListener", "SimplePanelSlideListener", "DragHelperCallback", "LayoutParams", "Companion", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class SlidingUpPanelLayout extends ViewGroup {
    public static final Companion H = null;
    private static final String I = null;
    private static final PanelState J = null;
    private static final int[] K = null;
    private float A;
    private boolean B;
    private final List C;
    private View.OnClickListener D;
    private final ViewDragHelper E;
    private boolean F;
    private final Rect G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f73186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f73187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Paint f73188c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Drawable f73189d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f73190e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f73191f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f73192g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f73193h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f73194i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f73195j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View f73196k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f73197l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private View f73198m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f73199n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ScrollableViewHelper f73200o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View f73201p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View f73202q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private PanelState f73203r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private PanelState f73204s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f73205t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f73206u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f73207v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f73208w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f73209x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f73210y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f73211z;

    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0015\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u000eR\u0014\u0010\u0016\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u000eR\u0014\u0010\u0017\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u000eR\u0014\u0010\u0018\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\u000bR\u0014\u0010\u001f\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010\u000e¨\u0006 "}, d2 = {"Lcom/rocks/slidinguppanel/SlidingUpPanelLayout$Companion;", "", "<init>", "()V", "Landroid/view/View;", "v", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/view/View;)Z", "", AbstractID3v1Tag.TAG, "Ljava/lang/String;", "", "DEFAULT_PANEL_HEIGHT", "I", "", "DEFAULT_ANCHOR_POINT", "F", "Lcom/rocks/slidinguppanel/SlidingUpPanelLayout$PanelState;", "DEFAULT_SLIDE_STATE", "Lcom/rocks/slidinguppanel/SlidingUpPanelLayout$PanelState;", "DEFAULT_SHADOW_HEIGHT", "DEFAULT_FADE_COLOR", "DEFAULT_MIN_FLING_VELOCITY", "DEFAULT_OVERLAY_FLAG", "Z", "DEFAULT_CLIP_PANEL_FLAG", "", "DEFAULT_ATTRS", "[I", "SLIDING_STATE", "DEFAULT_PARALLAX_OFFSET", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public static final /* synthetic */ boolean a(Companion r3, View r4) {
            return r3.b(r4);
        }

        private final boolean b(View r3) {
            Drawable r4 = r3.getBackground();
            if (r4 != null) goto L5;
            return false;
        L5:
            if (r4.getOpacity() != (-1)) goto L10;
            return true;
        L10:
            return false;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u0007\n\u0002\b\t\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0011\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J9\u0010\u0018\u001a\u00020\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J)\u0010\u001e\u001a\u00020\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010 \u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b \u0010!J)\u0010\"\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/rocks/slidinguppanel/SlidingUpPanelLayout$DragHelperCallback;", "Lcom/rocks/slidinguppanel/ViewDragHelper$Callback;", "<init>", "(Lcom/rocks/slidinguppanel/SlidingUpPanelLayout;)V", "Landroid/view/View;", "child", "", "pointerId", "", CmcdData.OBJECT_TYPE_MANIFEST, "(Landroid/view/View;I)Z", "state", "", "j", "(I)V", "capturedChild", "activePointerId", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Landroid/view/View;I)V", "changedView", "left", ViewHierarchyConstants.DIMENSION_TOP_KEY, "dx", "dy", CampaignEx.JSON_KEY_AD_K, "(Landroid/view/View;IIII)V", "releasedChild", "", "xvel", "yvel", CmcdData.STREAM_TYPE_LIVE, "(Landroid/view/View;FF)V", "e", "(Landroid/view/View;)I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/view/View;II)I", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    private final class DragHelperCallback extends ViewDragHelper.Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ SlidingUpPanelLayout f73212a;

        public DragHelperCallback(SlidingUpPanelLayout r3) {
            this.f73212a = r3;
        }

        @Override // com.rocks.slidinguppanel.ViewDragHelper.Callback
        public int b(View r3, int r4, int r5) {
            int r6 = SlidingUpPanelLayout.b(this.f73212a, 0.0f);
            int r7 = SlidingUpPanelLayout.b(this.f73212a, 1.0f);
            if (SlidingUpPanelLayout.f(this.f73212a) == false) goto L7;
            return Math.min(Math.max(r4, r7), r6);
        L7:
            return Math.min(Math.max(r4, r6), r7);
        }

        @Override // com.rocks.slidinguppanel.ViewDragHelper.Callback
        public int e(View r3) {
            return SlidingUpPanelLayout.i(this.f73212a);
        }

        @Override // com.rocks.slidinguppanel.ViewDragHelper.Callback
        public void i(View r3, int r4) {
            this.f73212a.x();
        }

        @Override // com.rocks.slidinguppanel.ViewDragHelper.Callback
        public void j(int r3) {
            ViewDragHelper r4 = SlidingUpPanelLayout.e(this.f73212a);
            Intrinsics.e(r4);
            if (r4.v() != 0) goto L18;
            SlidingUpPanelLayout r5 = this.f73212a;
            View r6 = SlidingUpPanelLayout.k(r5);
            Intrinsics.e(r6);
            SlidingUpPanelLayout.m(r5, SlidingUpPanelLayout.c(r5, r6.getTop()));
            SlidingUpPanelLayout.a(this.f73212a);
            if (SlidingUpPanelLayout.h(this.f73212a) != 1.0f) goto L9;
            this.f73212a.A();
            SlidingUpPanelLayout.n(this.f73212a, PanelState.f73216a);
            return;
        L9:
            if (SlidingUpPanelLayout.h(this.f73212a) != 0.0f) goto L13;
            SlidingUpPanelLayout.n(this.f73212a, PanelState.f73217b);
            return;
        L13:
            if (SlidingUpPanelLayout.h(this.f73212a) >= 0.0f) goto L16;
            SlidingUpPanelLayout.n(this.f73212a, PanelState.f73219d);
            View r7 = SlidingUpPanelLayout.k(this.f73212a);
            Intrinsics.e(r7);
            r7.setVisibility(4);
            return;
        L16:
            this.f73212a.A();
            SlidingUpPanelLayout.n(this.f73212a, PanelState.f73218c);
            return;
        }

        @Override // com.rocks.slidinguppanel.ViewDragHelper.Callback
        public void k(View r3, int r4, int r5, int r6, int r7) {
            SlidingUpPanelLayout.l(this.f73212a, r5);
            this.f73212a.invalidate();
        }

        @Override // com.rocks.slidinguppanel.ViewDragHelper.Callback
        public void l(View r4, float r5, float r6) {
            if (SlidingUpPanelLayout.f(this.f73212a) == false) goto L6;
            r6 = -r6;
        L6:
            if (r6 <= 0.0f) goto L11;
            if (SlidingUpPanelLayout.h(this.f73212a) > SlidingUpPanelLayout.d(this.f73212a)) goto L11;
            SlidingUpPanelLayout r7 = this.f73212a;
            int r8 = SlidingUpPanelLayout.b(r7, SlidingUpPanelLayout.d(r7));
        L31:
            if (r4 == null) goto L33;
            ViewDragHelper r9 = SlidingUpPanelLayout.e(this.f73212a);
            Intrinsics.e(r9);
            r9.G(r4.getLeft(), r8);
        L33:
            this.f73212a.invalidate();
            return;
        L11:
            if (r6 <= 0.0f) goto L16;
            if (SlidingUpPanelLayout.h(this.f73212a) <= SlidingUpPanelLayout.d(this.f73212a)) goto L16;
            r8 = SlidingUpPanelLayout.b(this.f73212a, 1.0f);
        L16:
            if (r6 < 0.0f) goto L18;
        L20:
            if (r6 < 0.0f) goto L22;
        L24:
            float r3 = 2;
            if (SlidingUpPanelLayout.h(this.f73212a) < ((SlidingUpPanelLayout.d(this.f73212a) + 1.0f) / r3)) goto L28;
            r8 = SlidingUpPanelLayout.b(this.f73212a, 1.0f);
            goto L31
        L28:
            if (SlidingUpPanelLayout.h(this.f73212a) < (SlidingUpPanelLayout.d(this.f73212a) / r3)) goto L30;
            SlidingUpPanelLayout r10 = this.f73212a;
            r8 = SlidingUpPanelLayout.b(r10, SlidingUpPanelLayout.d(r10));
            goto L31
        L30:
            r8 = SlidingUpPanelLayout.b(this.f73212a, 0.0f);
            goto L31
        L22:
            if (SlidingUpPanelLayout.h(this.f73212a) >= SlidingUpPanelLayout.d(this.f73212a)) goto L24;
            r8 = SlidingUpPanelLayout.b(this.f73212a, 0.0f);
            goto L31
        L18:
            if (SlidingUpPanelLayout.h(this.f73212a) < SlidingUpPanelLayout.d(this.f73212a)) goto L20;
            SlidingUpPanelLayout r11 = this.f73212a;
            r8 = SlidingUpPanelLayout.b(r11, SlidingUpPanelLayout.d(r11));
            goto L31
        }

        @Override // com.rocks.slidinguppanel.ViewDragHelper.Callback
        public boolean m(View r3, int r4) {
            if (SlidingUpPanelLayout.g(this.f73212a) == false) goto L6;
            return false;
        L6:
            if (r3 != SlidingUpPanelLayout.k(this.f73212a)) goto L9;
            return true;
        L9:
            return false;
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\t\u0018\u0000 \u00142\u00020\u0001:\u0001\u0015B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0013\b\u0016\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0002\u0010\u0006B\u0013\b\u0016\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0002\u0010\u0007B\u001b\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0002\u0010\fR\"\u0010\u0013\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/rocks/slidinguppanel/SlidingUpPanelLayout$LayoutParams;", "Landroid/view/ViewGroup$MarginLayoutParams;", "<init>", "()V", "Landroid/view/ViewGroup$LayoutParams;", "source", "(Landroid/view/ViewGroup$LayoutParams;)V", "(Landroid/view/ViewGroup$MarginLayoutParams;)V", "Landroid/content/Context;", "c", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "a", "F", "()F", "setWeight", "(F)V", "weight", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Companion f73213b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final int[] f73214c = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private float f73215a;

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/rocks/slidinguppanel/SlidingUpPanelLayout$LayoutParams$Companion;", "", "<init>", "()V", "ATTRS", "", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker r3) {
                this();
            }

            private Companion() {
            }
        }

        static {
            f73213b = new Companion(null);
            f73214c = new int[]{R.attr.layout_weight};
        }

        public LayoutParams() {
            super(-1, -1);
        }

        public final float a() {
            return this.f73215a;
        }

        public LayoutParams(ViewGroup.LayoutParams r3) {
            super(r3);
        }

        public LayoutParams(ViewGroup.MarginLayoutParams r3) {
            super(r3);
        }

        public LayoutParams(Context r3, AttributeSet r4) {
            Intrinsics.h(r3, "c");
            super(r3, r4);
            TypedArray r5 = r3.obtainStyledAttributes(r4, f73214c);
            Intrinsics.g(r5, "obtainStyledAttributes(...)");
            this.f73215a = r5.getFloat(0, 0.0f);
            r5.recycle();
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\f\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\tH&¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/rocks/slidinguppanel/SlidingUpPanelLayout$PanelSlideListener;", "", "Landroid/view/View;", "panel", "", "slideOffset", "", "onPanelSlide", "(Landroid/view/View;F)V", "Lcom/rocks/slidinguppanel/SlidingUpPanelLayout$PanelState;", "previousState", "newState", "a", "(Landroid/view/View;Lcom/rocks/slidinguppanel/SlidingUpPanelLayout$PanelState;Lcom/rocks/slidinguppanel/SlidingUpPanelLayout$PanelState;)V", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface PanelSlideListener {
        void a(View r3, PanelState r4, PanelState r5);

        void onPanelSlide(View r3, float r4);
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/rocks/slidinguppanel/SlidingUpPanelLayout$PanelState;", "", "<init>", "(Ljava/lang/String;I)V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "d", "e", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum PanelState extends Enum<PanelState> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final PanelState f73216a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final PanelState f73217b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final PanelState f73218c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final PanelState f73219d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final PanelState f73220e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final /* synthetic */ PanelState[] f73221f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f73222g = null;

        static {
            f73216a = new PanelState("EXPANDED", 0);
            f73217b = new PanelState("COLLAPSED", 1);
            f73218c = new PanelState("ANCHORED", 2);
            f73219d = new PanelState("HIDDEN", 3);
            f73220e = new PanelState("DRAGGING", 4);
            PanelState[] r3 = d();
            f73221f = r3;
            f73222g = EnumEntriesKt.a(r3);
        }

        private PanelState(String r3, int r4) {
            super(r3, r4);
        }

        private static final /* synthetic */ PanelState[] d() {
            return new PanelState[]{f73216a, f73217b, f73218c, f73219d, f73220e};
        }

        public static EnumEntries h() {
            return f73222g;
        }

        public static PanelState valueOf(String r3) {
            return (PanelState) Enum.valueOf(PanelState.class, r3);
        }

        public static PanelState[] values() {
            return (PanelState[]) f73221f.clone();
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\f\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/rocks/slidinguppanel/SlidingUpPanelLayout$SimplePanelSlideListener;", "Lcom/rocks/slidinguppanel/SlidingUpPanelLayout$PanelSlideListener;", "Landroid/view/View;", "panel", "", "slideOffset", "", "onPanelSlide", "(Landroid/view/View;F)V", "Lcom/rocks/slidinguppanel/SlidingUpPanelLayout$PanelState;", "previousState", "newState", "a", "(Landroid/view/View;Lcom/rocks/slidinguppanel/SlidingUpPanelLayout$PanelState;Lcom/rocks/slidinguppanel/SlidingUpPanelLayout$PanelState;)V", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class SimplePanelSlideListener implements PanelSlideListener {
        @Override // com.rocks.slidinguppanel.SlidingUpPanelLayout.PanelSlideListener
        public void a(View r3, PanelState r4, PanelState r5) {
        }

        @Override // com.rocks.slidinguppanel.SlidingUpPanelLayout.PanelSlideListener
        public void onPanelSlide(View r3, float r4) {
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f73223a = null;

        static {
            int[] r3 = new int[PanelState.values().length];
            r3[PanelState.f73216a.ordinal()] = 1;     // Catch: NoSuchFieldError -> L10
        L15:
            r3[PanelState.f73218c.ordinal()] = 2;     // Catch: NoSuchFieldError -> L11
        L23:
            r3[PanelState.f73219d.ordinal()] = 3;     // Catch: NoSuchFieldError -> L12
        L17:
            r3[PanelState.f73220e.ordinal()] = 4;     // Catch: NoSuchFieldError -> L13
        L19:
            r3[PanelState.f73217b.ordinal()] = 5;     // Catch: NoSuchFieldError -> L14
        L8:
            f73223a = r3;
        }
    }

    static {
        H = new Companion(null);
        String r3 = SlidingUpPanelLayout.class.getSimpleName();
        Intrinsics.g(r3, "getSimpleName(...)");
        I = r3;
        J = PanelState.f73217b;
        K = new int[]{R.attr.gravity};
    }

    @JvmOverloads
    public SlidingUpPanelLayout(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.h(r8, "context");
        int r4 = 0;
        this(r8, r9, r4, 4, null);
    }

    public static final /* synthetic */ void a(SlidingUpPanelLayout r3) {
        r3.p();
    }

    public static final /* synthetic */ int b(SlidingUpPanelLayout r3, float r4) {
        return r3.q(r4);
    }

    public static final /* synthetic */ float c(SlidingUpPanelLayout r3, int r4) {
        return r3.r(r4);
    }

    public static final /* synthetic */ float d(SlidingUpPanelLayout r3) {
        return r3.f73207v;
    }

    public static final /* synthetic */ ViewDragHelper e(SlidingUpPanelLayout r3) {
        return r3.E;
    }

    public static final /* synthetic */ boolean f(SlidingUpPanelLayout r3) {
        return r3.f73193h;
    }

    public static final /* synthetic */ boolean g(SlidingUpPanelLayout r3) {
        return r3.f73208w;
    }

    public static final /* synthetic */ float h(SlidingUpPanelLayout r3) {
        return r3.f73205t;
    }

    public static final /* synthetic */ int i(SlidingUpPanelLayout r3) {
        return r3.f73206u;
    }

    public static final /* synthetic */ PanelState j(SlidingUpPanelLayout r3) {
        return r3.f73203r;
    }

    public static final /* synthetic */ View k(SlidingUpPanelLayout r3) {
        return r3.f73201p;
    }

    public static final /* synthetic */ void l(SlidingUpPanelLayout r3, int r4) {
        r3.w(r4);
    }

    public static final /* synthetic */ void m(SlidingUpPanelLayout r3, float r4) {
        r3.f73205t = r4;
    }

    public static final /* synthetic */ void n(SlidingUpPanelLayout r3, PanelState r4) {
        r3.setPanelStateInternal(r4);
    }

    private final void p() {
        if (this.f73192g <= 0) goto L6;
        ViewCompat.setTranslationY(this.f73202q, getCurrentParallaxOffset());
        return;
    }

    private final int q(float r3) {
        View r4 = this.f73201p;
        if (r4 == null) goto L5;
        Intrinsics.e(r4);
        int r5 = r4.getMeasuredHeight();
    L6:
        int r6 = (int) (r3 * this.f73206u);
        if (this.f73193h == false) goto L11;
        return ((getMeasuredHeight() - getPaddingBottom()) - this.f73190e) - r6;
    L11:
        return ((getPaddingTop() - r5) + this.f73190e) + r6;
    L5:
        r5 = 0;
        goto L6
    }

    private final float r(int r3) {
        int r4 = q(0.0f);
        if (this.f73193h == false) goto L7;
        float r5 = r4 - r3;
        int r6 = this.f73206u;
    L6:
        return r5 / r6;
    L7:
        r5 = r3 - r4;
        r6 = this.f73206u;
        goto L6
    }

    private final void setPanelStateInternal(PanelState r3) {
        PanelState r4 = this.f73203r;
        if (r4 != r3) goto L5;
        return;
    L5:
        this.f73203r = r3;
        t(this, r4, r3);
    }

    private final boolean v(View r6, int r7, int r8) {
        if (r6 != null) goto L5;
        return false;
    L5:
        int[] r3 = new int[2];
        r6.getLocationOnScreen(r3);
        int[] r4 = new int[2];
        getLocationOnScreen(r4);
        int r5 = r4[0] + r7;
        int r9 = r4[1] + r8;
        int r10 = r3[0];
        if (r5 >= r10) goto L8;
    L14:
        return false;
    L8:
        if (r5 >= (r10 + r6.getWidth())) goto L14;
        int r11 = r3[1];
        if (r9 < r11) goto L14;
        if (r9 >= (r11 + r6.getHeight())) goto L14;
        return true;
    }

    private final void w(int r6) {
        PanelState r3 = this.f73203r;
        PanelState r4 = PanelState.f73220e;
        if (r3 == r4) goto L5;
        this.f73204s = r3;
    L5:
        setPanelStateInternal(r4);
        this.f73205t = r(r6);
        p();
        s(this.f73201p);
        View r5 = this.f73202q;
        Intrinsics.e(r5);
        ViewGroup.LayoutParams r7 = r5.getLayoutParams();
        Intrinsics.f(r7, "null cannot be cast to non-null type com.rocks.slidinguppanel.SlidingUpPanelLayout.LayoutParams");
        LayoutParams r8 = (LayoutParams) r7;
        int r9 = ((getHeight() - getPaddingBottom()) - getPaddingTop()) - this.f73190e;
        if (this.f73205t > 0.0f) goto L19;
        if (this.f73194i == true) goto L19;
        if (this.f73193h == false) goto L12;
        int r10 = r6 - getPaddingBottom();
    L13:
        ((ViewGroup.MarginLayoutParams) r8).height = r10;
        if (r10 != r9) goto L16;
        ((ViewGroup.MarginLayoutParams) r8).height = -1;
    L16:
        View r11 = this.f73202q;
        Intrinsics.e(r11);
        r11.requestLayout();
        return;
    L12:
        int r12 = getHeight() - getPaddingBottom();
        View r13 = this.f73201p;
        Intrinsics.e(r13);
        r10 = (r12 - r13.getMeasuredHeight()) - r6;
    L19:
        if (((ViewGroup.MarginLayoutParams) r8).height != (-1)) goto L21;
        return;
    L21:
        if (this.f73194i == true) goto L25;
        ((ViewGroup.MarginLayoutParams) r8).height = -1;
        View r14 = this.f73202q;
        Intrinsics.e(r14);
        r14.requestLayout();
        return;
    }

    public final void A() {
        if (getChildCount() != 0) goto L5;
        return;
    L5:
        int r3 = getPaddingLeft();
        int r4 = getWidth() - getPaddingRight();
        int r5 = getPaddingTop();
        int r6 = getHeight() - getPaddingBottom();
        View r7 = this.f73201p;
        int r8 = 0;
        if (r7 == null) goto L10;
        Companion r9 = H;
        Intrinsics.e(r7);
        if (Companion.a(r9, r7) == false) goto L10;
        View r10 = this.f73201p;
        Intrinsics.e(r10);
        int r11 = r10.getLeft();
        View r12 = this.f73201p;
        Intrinsics.e(r12);
        int r13 = r12.getRight();
        View r14 = this.f73201p;
        Intrinsics.e(r14);
        int r15 = r14.getTop();
        View r16 = this.f73201p;
        Intrinsics.e(r16);
        int r17 = r16.getBottom();
    L11:
        View r18 = getChildAt(0);
        int r19 = Math.max(r3, r18.getLeft());
        int r20 = Math.max(r5, r18.getTop());
        int r21 = Math.min(r4, r18.getRight());
        int r22 = Math.min(r6, r18.getBottom());
        if (r19 < r11) goto L17;
        if (r20 < r15) goto L17;
        if (r21 > r13) goto L17;
        if (r22 > r17) goto L17;
        r8 = 4;
    L17:
        r18.setVisibility(r8);
        return;
    L10:
        r11 = 0;
        r13 = 0;
        r15 = 0;
        r17 = 0;
        goto L11
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams r3) {
        if ((r3 instanceof LayoutParams) == true) goto L5;
        return false;
    L5:
        if (super.checkLayoutParams(r3) == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // android.view.View
    public void computeScroll() {
        ViewDragHelper r3 = this.E;
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.m(true) == true) goto L7;
        return;
    L7:
        if (isEnabled() == true) goto L10;
        this.E.a();
        return;
    L10:
        ViewCompat.postInvalidateOnAnimation(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent r8) {
        Intrinsics.h(r8, "ev");
        int r3 = MotionEventCompat.getActionMasked(r8);
        if (isEnabled() == true) goto L5;
    L57:
        ViewDragHelper r4 = this.E;
        Intrinsics.e(r4);
        r4.a();
        return super.dispatchTouchEvent(r8);
    L5:
        if (u() == false) goto L57;
        if (this.f73208w == false) goto L10;
        if (r3 != 0) goto L57;
    L10:
        float r5 = r8.getY();
        if (r3 != 0) goto L13;
        this.B = false;
        this.f73210y = r5;
    L56:
        return super.dispatchTouchEvent(r8);
    L13:
        if (r3 == 1) goto L52;
        if (r3 != 2) goto L56;
        float r6 = r5 - this.f73210y;
        this.f73210y = r5;
        if (v(this.f73198m, (int) this.f73211z, (int) this.A) == false) goto L20;
        boolean r7 = this.f73193h;
        int r9 = -1;
        if (r7 == false) goto L24;
        int r10 = 1;
    L26:
        if ((r10 * r6) > 0.0f) goto L28;
        if (r7 == false) goto L39;
        r9 = 1;
    L39:
        if ((r6 * r9) >= 0.0f) goto L56;
        if (this.f73205t >= 1.0f) goto L45;
        this.B = false;
        return onTouchEvent(r8);
    L45:
        if (this.B == true) goto L49;
        ViewDragHelper r11 = this.E;
        Intrinsics.e(r11);
        if (r11.x() == false) goto L49;
        this.E.c();
        r8.setAction(0);
    L49:
        this.B = true;
        return super.dispatchTouchEvent(r8);
    L28:
        if (this.f73200o.a(this.f73198m, r7) <= 0) goto L32;
        this.B = true;
        return super.dispatchTouchEvent(r8);
    L32:
        if (this.B == false) goto L34;
        MotionEvent r12 = MotionEvent.obtain(r8);
        r12.setAction(3);
        super.dispatchTouchEvent(r12);
        r12.recycle();
        r8.setAction(0);
    L34:
        this.B = false;
        return onTouchEvent(r8);
    L24:
        r10 = -1;
        goto L26
    L20:
        return super.dispatchTouchEvent(r8);
    L52:
        if (this.B == false) goto L56;
        ViewDragHelper r13 = this.E;
        Intrinsics.e(r13);
        r13.E(0);
        goto L56
    }

    @Override // android.view.View
    public void draw(Canvas r6) {
        Intrinsics.h(r6, "c");
        super.draw(r6);
        if (this.f73189d == null) goto L12;
        View r3 = this.f73201p;
        if (r3 == null) goto L13;
        Intrinsics.e(r3);
        int r4 = r3.getRight();
        if (this.f73193h == false) goto L9;
        View r5 = this.f73201p;
        Intrinsics.e(r5);
        int r7 = r5.getTop() - this.f73191f;
        View r8 = this.f73201p;
        Intrinsics.e(r8);
        int r9 = r8.getTop();
    L10:
        View r10 = this.f73201p;
        Intrinsics.e(r10);
        int r11 = r10.getLeft();
        this.f73189d.setBounds(r11, r7, r4, r9);
        this.f73189d.draw(r6);
        return;
    L9:
        View r12 = this.f73201p;
        Intrinsics.e(r12);
        r7 = r12.getBottom();
        View r13 = this.f73201p;
        Intrinsics.e(r13);
        r9 = r13.getBottom() + this.f73191f;
        goto L10
    L13:
        return;
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas r5, View r6, long r7) {
        Intrinsics.h(r5, "canvas");
        int r3 = r5.save();
        View r4 = this.f73201p;
        if (r4 == null) goto L19;
        if (r4 == r6) goto L19;
        r5.getClipBounds(this.G);
        if (this.f73194i == true) goto L12;
        if (this.f73193h == false) goto L10;
        Rect r8 = this.G;
        int r9 = r8.bottom;
        View r10 = this.f73201p;
        Intrinsics.e(r10);
        r8.bottom = Math.min(r9, r10.getTop());
        goto L12
    L10:
        Rect r11 = this.G;
        int r12 = r11.top;
        View r13 = this.f73201p;
        Intrinsics.e(r13);
        r11.top = Math.max(r12, r13.getBottom());
    L12:
        if (this.f73195j == false) goto L14;
        r5.clipRect(this.G);
    L14:
        boolean r14 = super.drawChild(r5, r6, r7);
        int r15 = this.f73187b;
        if (r15 == 0) goto L20;
        float r16 = this.f73205t;
        if (r16 <= 0.0f) goto L20;
        this.f73188c.setColor((r15 & ViewCompat.MEASURED_SIZE_MASK) | (((int) ((((-16777216) & r15) >>> 24) * r16)) << 24));
        r5.drawRect(this.G, this.f73188c);
    L20:
        r5.restoreToCount(r3);
        return r14;
    L19:
        r14 = super.drawChild(r5, r6, r7);
        goto L20
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams();
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams r3) {
        if ((r3 instanceof ViewGroup.MarginLayoutParams) == false) goto L7;
        return new LayoutParams((ViewGroup.MarginLayoutParams) r3);
    L7:
        return new LayoutParams(r3);
    }

    public final float getAnchorPoint() {
        return this.f73207v;
    }

    public final int getCoveredFadeColor() {
        return this.f73187b;
    }

    public final int getCurrentParallaxOffset() {
        int r3 = (int) (this.f73192g * Math.max(this.f73205t, 0.0f));
        if (this.f73193h == true) goto L5;
        return r3;
    L5:
        return -r3;
    }

    public final int getMinFlingVelocity() {
        return this.f73186a;
    }

    public final int getPanelHeight() {
        return this.f73190e;
    }

    @Nullable
    public final PanelState getPanelState() {
        return this.f73203r;
    }

    public final int getShadowHeight() {
        return this.f73191f;
    }

    public final void o(PanelSlideListener r3) {
        List r4 = this.C;
        monitor-enter(r4);
        List r5 = this.C;     // Catch: Throwable -> L7
        Intrinsics.e(r3);     // Catch: Throwable -> L7
        r5.add(r3);     // Catch: Throwable -> L7
        monitor-exit(r4);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.F = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.F = true;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        int r3 = this.f73197l;
        if (r3 == (-1)) goto L5;
        setDragView(findViewById(r3));
    L5:
        int r4 = this.f73199n;
        if (r4 == (-1)) goto L9;
        setScrollableView(findViewById(r4));
        return;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent r9) {
        Intrinsics.h(r9, "ev");
        if (this.B == false) goto L5;
    L43:
        ViewDragHelper r10 = this.E;
        Intrinsics.e(r10);
        r10.a();
        return false;
    L5:
        if (u() == false) goto L43;
        int r3 = MotionEventCompat.getActionMasked(r9);
        float r4 = r9.getX();
        float r5 = r9.getY();
        float r6 = Math.abs(r4 - this.f73211z);
        float r7 = Math.abs(r5 - this.A);
        ViewDragHelper r8 = this.E;
        Intrinsics.e(r8);
        int r11 = r8.u();
        if (r3 == 0) goto L37;
        if (r3 == 1) goto L22;
        if (r3 == 2) goto L16;
        if (r3 == 3) goto L22;
    L42:
        return this.E.H(r9);
    L16:
        if (r7 <= r11) goto L42;
        if (r6 <= r7) goto L42;
        this.E.c();
        this.f73208w = true;
        return false;
    L22:
        if (this.E.x() == false) goto L25;
        this.E.z(r9);
        return true;
    L25:
        float r12 = r11;
        if (r7 > r12) goto L42;
        if (r6 > r12) goto L42;
        if (this.f73205t <= 0.0f) goto L42;
        if (v(this.f73201p, (int) this.f73211z, (int) this.A) == true) goto L42;
        if (this.D == null) goto L42;
        playSoundEffect(0);
        View.OnClickListener r13 = this.D;
        Intrinsics.e(r13);
        r13.onClick(this);
        return true;
    L37:
        this.f73208w = false;
        this.f73211z = r4;
        this.A = r5;
        if (v(this.f73196k, (int) r4, (int) r5) == true) goto L42;
        this.E.c();
        this.f73208w = true;
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r6, int r7, int r8, int r9, int r10) {
        int r11 = getPaddingLeft();
        int r12 = getPaddingTop();
        int r13 = getChildCount();
        if (this.F == false) goto L31;
        PanelState r14 = this.f73203r;
        if (r14 != null) goto L7;
        int r15 = -1;
    L9:
        if (r15 != (-1)) goto L11;
    L30:
        this.f73205t = 0.0f;
        goto L31
    L11:
        if (r15 != 1) goto L13;
        this.f73205t = 1.0f;
        goto L31
    L13:
        if (r15 != 2) goto L15;
        this.f73205t = this.f73207v;
        goto L31
    L15:
        if (r15 != 3) goto L17;
        int r16 = q(0.0f);
        if (this.f73193h == false) goto L26;
        int r17 = this.f73190e;
    L27:
        this.f73205t = r(r16 + r17);
        goto L31
    L26:
        r17 = -this.f73190e;
        goto L27
    L17:
        if (r15 == 4) goto L30;
        if (r15 == 5) goto L30;
        throw new NoWhenBranchMatchedException();
    L7:
        r15 = WhenMappings.f73223a[r14.ordinal()];
    L31:
        int r18 = 0;
    L32:
        if (r18 >= r13) goto L53;
        View r3 = getChildAt(r18);
        ViewGroup.LayoutParams r4 = r3.getLayoutParams();
        Intrinsics.f(r4, "null cannot be cast to non-null type com.rocks.slidinguppanel.SlidingUpPanelLayout.LayoutParams");
        LayoutParams r5 = (LayoutParams) r4;
        if (r3.getVisibility() != 8) goto L39;
        if (r18 == 0) goto L51;
        if (this.F == false) goto L39;
    L51:
        r18 = r18 + 1;
    L39:
        int r19 = r3.getMeasuredHeight();
        if (r3 != this.f73201p) goto L42;
        int r20 = q(this.f73205t);
    L44:
        if (this.f73193h == false) goto L46;
    L50:
        int r21 = ((ViewGroup.MarginLayoutParams) r5).leftMargin + r11;
        r3.layout(r21, r20, r3.getMeasuredWidth() + r21, r19 + r20);
        goto L51
    L46:
        if (r3 != this.f73202q) goto L50;
        if (this.f73194i == true) goto L50;
        int r22 = q(this.f73205t);
        View r23 = this.f73201p;
        Intrinsics.e(r23);
        r20 = r22 + r23.getMeasuredHeight();
        goto L50
    L42:
        r20 = r12;
        goto L44
    L53:
        if (this.F == false) goto L55;
        A();
    L55:
        p();
        this.F = false;
    }

    @Override // android.view.View
    protected void onMeasure(int r14, int r15) {
        int r3 = View.MeasureSpec.getMode(r14);
        int r16 = View.MeasureSpec.getSize(r14);
        int r4 = View.MeasureSpec.getMode(r15);
        int r17 = View.MeasureSpec.getSize(r15);
        if (r3 == 1073741824) goto L8;
        if (r3 == Integer.MIN_VALUE) goto L8;
        throw new IllegalStateException("Width must have an exact value or MATCH_PARENT");
    L8:
        if (r4 == 1073741824) goto L13;
        if (r4 == Integer.MIN_VALUE) goto L13;
        throw new IllegalStateException("Height must have an exact value or MATCH_PARENT");
    L13:
        int r5 = getChildCount();
        if (r5 != 2) goto L66;
        int r6 = 0;
        this.f73202q = getChildAt(0);
        View r7 = getChildAt(1);
        this.f73201p = r7;
        if (this.f73196k != null) goto L18;
        setDragView(r7);
    L18:
        View r8 = this.f73201p;
        Intrinsics.e(r8);
        if (r8.getVisibility() == 0) goto L21;
        this.f73203r = PanelState.f73219d;
    L21:
        int r9 = (r17 - getPaddingTop()) - getPaddingBottom();
        int r10 = (r16 - getPaddingLeft()) - getPaddingRight();
    L22:
        if (r6 >= r5) goto L63;
        View r11 = getChildAt(r6);
        ViewGroup.LayoutParams r12 = r11.getLayoutParams();
        Intrinsics.f(r12, "null cannot be cast to non-null type com.rocks.slidinguppanel.SlidingUpPanelLayout.LayoutParams");
        LayoutParams r13 = (LayoutParams) r12;
        if (r11.getVisibility() != 8) goto L28;
        if (r6 != 0) goto L28;
    L62:
        r6 = r6 + 1;
    L28:
        if (r11 != this.f73202q) goto L37;
        if (this.f73194i == false) goto L32;
    L34:
        int r18 = r9;
    L35:
        int r19 = r10 - (((ViewGroup.MarginLayoutParams) r13).leftMargin + ((ViewGroup.MarginLayoutParams) r13).rightMargin);
    L41:
        int r110 = ((ViewGroup.MarginLayoutParams) r13).width;
        if (r110 != (-2)) goto L44;
        int r20 = View.MeasureSpec.makeMeasureSpec(r19, Integer.MIN_VALUE);
    L48:
        if (((ViewGroup.MarginLayoutParams) r13).height != (-2)) goto L51;
        int r21 = View.MeasureSpec.makeMeasureSpec(r18, Integer.MIN_VALUE);
    L59:
        r11.measure(r20, r21);
        View r22 = this.f73201p;
        if (r11 != r22) goto L62;
        Intrinsics.e(r22);
        this.f73206u = r22.getMeasuredHeight() - this.f73190e;
        goto L62
    L51:
        if (r13.a() > 0.0f) goto L53;
    L55:
        int r23 = ((ViewGroup.MarginLayoutParams) r13).height;
        if (r23 == (-1)) goto L58;
        r18 = r23;
    L58:
        r21 = View.MeasureSpec.makeMeasureSpec(r18, 1073741824);
        goto L59
    L53:
        if (r13.a() >= 1.0f) goto L55;
        r18 = (int) (r18 * r13.a());
        goto L58
    L44:
        if (r110 != (-1)) goto L46;
        r20 = View.MeasureSpec.makeMeasureSpec(r19, 1073741824);
        goto L48
    L46:
        r20 = View.MeasureSpec.makeMeasureSpec(r110, 1073741824);
        goto L48
    L32:
        if (this.f73203r == PanelState.f73219d) goto L34;
        r18 = r9 - this.f73190e;
        goto L35
    L37:
        if (r11 != this.f73201p) goto L40;
        r18 = r9 - ((ViewGroup.MarginLayoutParams) r13).topMargin;
    L39:
        r19 = r10;
        goto L41
    L40:
        r18 = r9;
        goto L39
    L63:
        setMeasuredDimension(r16, r17);
        return;
    L66:
        throw new IllegalStateException("Sliding up panel layout must have exactly 2 children!");
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable r3) {
        if ((r3 instanceof Bundle) == false) goto L8;
        Bundle r4 = (Bundle) r3;
        PanelState r5 = (PanelState) r4.getSerializable("sliding_state");
        this.f73203r = r5;
        if (r5 != null) goto L7;
        r5 = J;
    L7:
        this.f73203r = r5;
        r3 = r4.getParcelable("superState");
    L8:
        super.onRestoreInstanceState(r3);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle r3 = new Bundle();
        r3.putParcelable("superState", super.onSaveInstanceState());
        PanelState r4 = this.f73203r;
        if (r4 != PanelState.f73220e) goto L6;
        r4 = this.f73204s;
    L6:
        r3.putSerializable("sliding_state", r4);
        return r3;
    }

    @Override // android.view.View
    protected void onSizeChanged(int r3, int r4, int r5, int r6) {
        super.onSizeChanged(r3, r4, r5, r6);
        if (r4 == r6) goto L6;
        this.F = true;
        return;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent r3) {
        Intrinsics.h(r3, "ev");
        if (isEnabled() == false) goto L13;
        if (u() == false) goto L13;
        ViewDragHelper r4 = this.E;     // Catch: Exception -> L10
        Intrinsics.e(r4);     // Catch: Exception -> L10
        r4.z(r3);     // Catch: Exception -> L10
        return true;
    L10:
        return false;
    L13:
        return super.onTouchEvent(r3);
    }

    public final void s(View r5) {
        List r3 = this.C;
        monitor-enter(r3);
        Iterator r4 = this.C.iterator();     // Catch: Throwable -> L8
    L6:
        if (r4.hasNext() == false) goto L10;
        ((PanelSlideListener) r4.next()).onPanelSlide(r5, this.f73205t);     // Catch: Throwable -> L8
        goto L6
    L10:
        Unit r6 = Unit.f86163a;     // Catch: Throwable -> L8
        monitor-exit(r3);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public final void setAnchorPoint(float r3) {
        if (r3 > 0.0f) goto L5;
        return;
    L5:
        if (r3 > 1.0f) goto L9;
        this.f73207v = r3;
        this.F = true;
        requestLayout();
        return;
    }

    public final void setClipPanel(boolean r3) {
        this.f73195j = r3;
    }

    public final void setCoveredFadeColor(int r3) {
        this.f73187b = r3;
        requestLayout();
    }

    public final void setDragView(@Nullable View r3) {
        View r4 = this.f73196k;
        if (r4 == null) goto L5;
        Intrinsics.e(r4);
        r4.setOnClickListener(null);
    L5:
        this.f73196k = r3;
        if (r3 == null) goto L9;
        Intrinsics.e(r3);
        r3.setClickable(true);
        View r5 = this.f73196k;
        Intrinsics.e(r5);
        r5.setFocusable(false);
        View r6 = this.f73196k;
        Intrinsics.e(r6);
        r6.setFocusableInTouchMode(false);
        View r7 = this.f73196k;
        Intrinsics.e(r7);
        r7.setOnClickListener(new AnonymousClass1(this));
        return;
    }

    public final void setFadeOnClickListener(@Nullable View.OnClickListener r3) {
        this.D = r3;
    }

    public final void setGravity(int r3) {
        if (r3 == 48) goto L8;
        if (r3 == 80) goto L8;
        throw new IllegalArgumentException("gravity must be set to either top or bottom");
    L8:
        if (r3 != 80) goto L10;
        boolean r4 = true;
    L11:
        this.f73193h = r4;
        if (this.F == true) goto L15;
        requestLayout();
        return;
    L15:
        return;
    L10:
        r4 = false;
        goto L11
    }

    public final void setMinFlingVelocity(int r3) {
        this.f73186a = r3;
    }

    public final void setOverlayed(boolean r3) {
        this.f73194i = r3;
    }

    public final void setPanelHeight(int r3) {
        if (this.f73190e == r3) goto L13;
        this.f73190e = r3;
        if (this.F == true) goto L9;
        requestLayout();
    L9:
        if (getPanelState() != PanelState.f73217b) goto L12;
        z();
        invalidate();
        return;
    L12:
        return;
    }

    public final void setPanelState(@Nullable PanelState r4) {
        if (r4 == null) goto L49;
        PanelState r3 = PanelState.f73220e;
        if (r4 == r3) goto L49;
        if (isEnabled() == false) goto L50;
        boolean r5 = this.F;
        if (r5 == false) goto L10;
    L11:
        PanelState r6 = this.f73203r;
        if (r4 == r6) goto L52;
        if (r6 == r3) goto L54;
        if (r5 == false) goto L19;
        setPanelStateInternal(r4);
        return;
    L19:
        if (r6 != PanelState.f73219d) goto L21;
        View r7 = this.f73201p;
        Intrinsics.e(r7);
        r7.setVisibility(0);
        requestLayout();
    L21:
        if (r4 != null) goto L23;
        int r8 = -1;
    L25:
        if (r8 != 1) goto L27;
        y(1.0f, 0);
        return;
    L27:
        if (r8 != 2) goto L29;
        y(this.f73207v, 0);
        return;
    L29:
        if (r8 != 3) goto L31;
        int r9 = q(0.0f);
        if (this.f73193h == false) goto L41;
        int r10 = this.f73190e;
    L42:
        y(r(r9 + r10), 0);
        return;
    L41:
        r10 = -this.f73190e;
        goto L42
    L31:
        if (r8 != 4) goto L33;
        return;
    L33:
        if (r8 != 5) goto L37;
        y(0.0f, 0);
        return;
    L37:
        throw new NoWhenBranchMatchedException();
    L23:
        r8 = WhenMappings.f73223a[r4.ordinal()];
        goto L25
    L54:
        return;
    L52:
        return;
    L10:
        if (this.f73201p != null) goto L11;
        return;
    L50:
        return;
    L49:
        throw new IllegalArgumentException("Panel state cannot be null or DRAGGING.");
    }

    public final void setParallaxOffset(int r3) {
        this.f73192g = r3;
        if (this.F == true) goto L6;
        requestLayout();
        return;
    }

    public final void setScrollableView(@Nullable View r3) {
        this.f73198m = r3;
    }

    public final void setScrollableViewHelper(@NotNull ScrollableViewHelper r3) {
        Intrinsics.h(r3, "helper");
        this.f73200o = r3;
    }

    public final void setShadowHeight(int r3) {
        this.f73191f = r3;
        if (this.F == true) goto L6;
        invalidate();
        return;
    }

    public final void setTouchEnabled(boolean r3) {
        this.f73209x = r3;
    }

    public final void t(View r4, PanelState r5, PanelState r6) {
        List r3 = this.C;
        monitor-enter(r3);
        Iterator r7 = this.C.iterator();     // Catch: Throwable -> L8
    L6:
        if (r7.hasNext() == false) goto L10;
        ((PanelSlideListener) r7.next()).a(r4, r5, r6);     // Catch: Throwable -> L8
        goto L6
    L10:
        Unit r8 = Unit.f86163a;     // Catch: Throwable -> L8
        monitor-exit(r3);
        sendAccessibilityEvent(32);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public final boolean u() {
        if (this.f73209x == true) goto L5;
        return false;
    L5:
        if (this.f73201p != null) goto L7;
        return false;
    L7:
        if (this.f73203r == PanelState.f73219d) goto L13;
        return true;
    L13:
        return false;
    }

    public final void x() {
        int r3 = getChildCount();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L8;
        View r5 = getChildAt(r4);
        if (r5.getVisibility() != 4) goto L7;
        r5.setVisibility(0);
    L7:
        r4 = r4 + 1;
        goto L3
    }

    public final boolean y(float r4, int r5) {
        if (isEnabled() == true) goto L5;
    L11:
        return false;
    L5:
        if (this.f73201p == null) goto L11;
        int r6 = q(r4);
        ViewDragHelper r7 = this.E;
        Intrinsics.e(r7);
        View r3 = this.f73201p;
        Intrinsics.e(r3);
        if (r7.I(r3, r3.getLeft(), r6) == false) goto L11;
        x();
        ViewCompat.postInvalidateOnAnimation(this);
        return true;
    }

    protected final void z() {
        y(0.0f, 0);
    }

    public /* synthetic */ SlidingUpPanelLayout(Context r3, AttributeSet r4, int r5, int r6, DefaultConstructorMarker r7) {
        if ((r6 & 2) == 0) goto L6;
        r4 = null;
    L6:
        if ((r6 & 4) == 0) goto L8;
        r5 = 0;
    L8:
        this(r3, r4, r5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SlidingUpPanelLayout(Context r11, AttributeSet r12, int r13) {
        Intrinsics.h(r11, "context");
        super(r11, r12, r13);
        this.f73186a = 400;
        this.f73187b = -1728053248;
        this.f73188c = new Paint();
        this.f73190e = -1;
        this.f73191f = -1;
        this.f73192g = -1;
        this.f73195j = true;
        this.f73197l = -1;
        this.f73200o = new ScrollableViewHelper();
        PanelState r3 = J;
        this.f73203r = r3;
        this.f73204s = r3;
        this.f73207v = 1.0f;
        this.C = new ArrayList();
        this.F = true;
        this.G = new Rect();
        if (isInEditMode() == false) goto L7;
        this.f73189d = null;
        this.E = null;
        return;
    L7:
        if (r12 == null) goto L13;
        TypedArray r7 = r11.obtainStyledAttributes(r12, K);
        Intrinsics.g(r7, "obtainStyledAttributes(...)");
        setGravity(r7.getInt(0, 0));
        r7.recycle();
        TypedArray r14 = r11.obtainStyledAttributes(r12, com.rocks.music.R.styleable.SlidingUpPanelLayout);
        Intrinsics.g(r14, "obtainStyledAttributes(...)");
        this.f73190e = r14.getDimensionPixelSize(com.rocks.music.R.styleable.SlidingUpPanelLayout_umanoPanelHeight, -1);
        this.f73191f = r14.getDimensionPixelSize(com.rocks.music.R.styleable.SlidingUpPanelLayout_umanoShadowHeight, -1);
        this.f73192g = r14.getDimensionPixelSize(com.rocks.music.R.styleable.SlidingUpPanelLayout_umanoParallaxOffset, -1);
        setMinFlingVelocity(r14.getInt(com.rocks.music.R.styleable.SlidingUpPanelLayout_umanoFlingVelocity, 400));
        this.f73187b = r14.getColor(com.rocks.music.R.styleable.SlidingUpPanelLayout_umanoFadeColor, -1728053248);
        this.f73197l = r14.getResourceId(com.rocks.music.R.styleable.SlidingUpPanelLayout_umanoDragView, -1);
        this.f73199n = r14.getResourceId(com.rocks.music.R.styleable.SlidingUpPanelLayout_umanoScrollableView, -1);
        this.f73194i = r14.getBoolean(com.rocks.music.R.styleable.SlidingUpPanelLayout_umanoOverlay, false);
        this.f73195j = r14.getBoolean(com.rocks.music.R.styleable.SlidingUpPanelLayout_umanoClipPanel, true);
        this.f73207v = r14.getFloat(com.rocks.music.R.styleable.SlidingUpPanelLayout_umanoAnchorPoint, 1.0f);
        this.f73203r = (PanelState) PanelState.h().get(r14.getInt(com.rocks.music.R.styleable.SlidingUpPanelLayout_umanoInitialState, r3.ordinal()));
        int r15 = r14.getResourceId(com.rocks.music.R.styleable.SlidingUpPanelLayout_umanoScrollInterpolator, -1);
        if (r15 == (-1)) goto L11;
        Interpolator r16 = AnimationUtils.loadInterpolator(r11, r15);
    L12:
        r14.recycle();
    L14:
        float r17 = r11.getResources().getDisplayMetrics().density;
        if (this.f73190e != (-1)) goto L18;
        this.f73190e = (int) ((68 * r17) + 0.5f);
    L18:
        if (this.f73191f != (-1)) goto L21;
        this.f73191f = (int) ((4 * r17) + 0.5f);
    L21:
        if (this.f73192g != (-1)) goto L24;
        this.f73192g = (int) (0 * r17);
    L24:
        if (this.f73191f > 0) goto L26;
        this.f73189d = null;
    L30:
        setWillNotDraw(false);
        ViewDragHelper r18 = ViewDragHelper.f73225w.a(this, 0.5f, r16, new DragHelperCallback(this));
        this.E = r18;
        r18.F(this.f73186a * r17);
        this.f73209x = true;
        return;
    L26:
        if (this.f73193h == false) goto L28;
        this.f73189d = getResources().getDrawable(com.rocks.music.R.drawable.below_shadow);
        goto L30
    L28:
        this.f73189d = getResources().getDrawable(com.rocks.music.R.drawable.below_shadow);
        goto L30
    L11:
        r16 = null;
        goto L12
    L13:
        r16 = null;
        goto L14
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet r4) {
        Context r3 = getContext();
        Intrinsics.g(r3, "getContext(...)");
        return new LayoutParams(r3, r4);
    }

    public final void setDragView(int r3) {
        this.f73197l = r3;
        setDragView(findViewById(r3));
    }
}
