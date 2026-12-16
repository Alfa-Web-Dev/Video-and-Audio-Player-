package ir.mahozad.android;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import ir.mahozad.android.labels.LabelProperties;
import ir.mahozad.android.labels.SliceProperties;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.chromium.net.NetError;
import org.jacoco.agent.rt.internal_8ff85ea.Offline;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a+\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001f\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a=\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00162\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a=\u0010 \u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\b\b\u0001\u0010\u001b\u001a\u00020\u00062\b\b\u0001\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001d2\b\b\u0003\u0010\u001f\u001a\u00020\u0006H\u0000¢\u0006\u0004\b \u0010!\u001a!\u0010%\u001a\u00020\u00062\b\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010$\u001a\u00020\u0006H\u0000¢\u0006\u0004\b%\u0010&\u001a!\u0010)\u001a\u00020(2\b\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010'\u001a\u00020\u0006H\u0000¢\u0006\u0004\b)\u0010*\u001a/\u00100\u001a\u00020(2\u0006\u0010+\u001a\u00020(2\u0006\u0010,\u001a\u00020(2\u0006\u0010-\u001a\u00020\u00062\u0006\u0010/\u001a\u00020.H\u0000¢\u0006\u0004\b0\u00101\u001a'\u00103\u001a\u00020\u00062\u0006\u00102\u001a\u00020\u00062\u0006\u0010+\u001a\u00020(2\u0006\u0010,\u001a\u00020(H\u0002¢\u0006\u0004\b3\u00104\u001a\u001f\u00108\u001a\u00020(2\u0006\u00106\u001a\u0002052\u0006\u00107\u001a\u00020\u0019H\u0000¢\u0006\u0004\b8\u00109\u001a\u0017\u0010:\u001a\u00020.2\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b:\u0010;\u001a_\u0010C\u001a\u00020B2\u0006\u0010<\u001a\u00020\u00062\u0006\u0010=\u001a\u00020\u000b2\u0006\u0010>\u001a\u00020\u00062\u0006\u00106\u001a\u0002052\u0006\u00107\u001a\u00020\u00192\u0006\u0010,\u001a\u00020(2\u0006\u0010-\u001a\u00020\u00062\u0006\u0010/\u001a\u00020.2\u0006\u0010?\u001a\u00020\u00062\u0006\u0010A\u001a\u00020@H\u0000¢\u0006\u0004\bC\u0010D\u001aW\u0010E\u001a\u00020(2\u0006\u0010<\u001a\u00020\u00062\u0006\u0010=\u001a\u00020\u000b2\u0006\u0010>\u001a\u00020\u00062\u0006\u00106\u001a\u0002052\u0006\u00107\u001a\u00020\u00192\u0006\u0010,\u001a\u00020(2\u0006\u0010-\u001a\u00020\u00062\u0006\u0010/\u001a\u00020.2\u0006\u0010?\u001a\u00020\u0006H\u0000¢\u0006\u0004\bE\u0010F\u001aW\u0010G\u001a\u00020\u00062\u0006\u0010<\u001a\u00020\u00062\u0006\u0010>\u001a\u00020\u00062\u0006\u0010?\u001a\u00020\u00062\u0006\u00106\u001a\u0002052\u0006\u00107\u001a\u00020\u00192\u0006\u0010,\u001a\u00020(2\u0006\u0010-\u001a\u00020\u00062\u0006\u0010/\u001a\u00020.2\u0006\u0010A\u001a\u00020@H\u0000¢\u0006\u0004\bG\u0010H\u001a7\u0010J\u001a\u00020\u00062\u0006\u0010/\u001a\u00020.2\u0006\u0010I\u001a\u00020\u00062\u0006\u0010,\u001a\u00020(2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010<\u001a\u00020\u0006H\u0002¢\u0006\u0004\bJ\u0010K\u001aC\u0010U\u001a\u00020\u000e2\u0006\u0010M\u001a\u00020L2\u0006\u0010N\u001a\u00020\u000e2\f\u0010Q\u001a\b\u0012\u0004\u0012\u00020P0O2\f\u0010S\u001a\b\u0012\u0004\u0012\u00020R0O2\u0006\u0010T\u001a\u00020@H\u0000¢\u0006\u0004\bU\u0010V\u001a5\u0010W\u001a\u00020\u000e2\u0006\u0010M\u001a\u00020L2\u0006\u0010N\u001a\u00020\u000e2\f\u0010Q\u001a\b\u0012\u0004\u0012\u00020P0O2\u0006\u0010T\u001a\u00020@H\u0000¢\u0006\u0004\bW\u0010X\u001a\u001f\u0010[\u001a\u00020Z2\u0006\u0010Y\u001a\u0002052\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b[\u0010\\\u001a'\u0010a\u001a\u00020\u00062\u0006\u0010]\u001a\u00020\u00062\u0006\u0010^\u001a\u00020\u00062\u0006\u0010`\u001a\u00020_H\u0000¢\u0006\u0004\ba\u0010b\u001a'\u0010c\u001a\u00020\u00062\u0006\u0010]\u001a\u00020\u00062\u0006\u0010^\u001a\u00020\u00062\u0006\u0010`\u001a\u00020_H\u0000¢\u0006\u0004\bc\u0010b\u001a\u001f\u0010d\u001a\u00020\u00062\u0006\u0010^\u001a\u00020\u00062\u0006\u0010`\u001a\u00020_H\u0002¢\u0006\u0004\bd\u0010e\u001a'\u0010g\u001a\u00020\u00062\u0006\u0010]\u001a\u00020\u00062\u0006\u0010f\u001a\u00020\u00062\u0006\u0010`\u001a\u00020_H\u0000¢\u0006\u0004\bg\u0010b\u001a'\u0010i\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010h\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\bi\u0010j\u001a\u0017\u0010k\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0006H\u0000¢\u0006\u0004\bk\u0010l\u001a\u0017\u0010m\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0000H\u0000¢\u0006\u0004\bm\u0010n\u001a7\u0010q\u001a\u00020(2\u0006\u0010o\u001a\u00020(2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010>\u001a\u00020\u00062\u0006\u0010p\u001a\u00020\u0006H\u0000¢\u0006\u0004\bq\u0010r\u001a7\u0010t\u001a\u00020(2\u0006\u0010o\u001a\u00020(2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010>\u001a\u00020\u00062\u0006\u0010s\u001a\u00020\u0006H\u0000¢\u0006\u0004\bt\u0010r\u001a/\u0010u\u001a\u00020\u000b2\u0006\u0010o\u001a\u00020(2\u0006\u0010+\u001a\u00020(2\u0006\u00107\u001a\u00020\u00192\u0006\u0010/\u001a\u00020.H\u0000¢\u0006\u0004\bu\u0010v\u001a'\u0010w\u001a\u00020(2\u0006\u0010o\u001a\u00020(2\u0006\u0010,\u001a\u00020(2\u0006\u0010/\u001a\u00020.H\u0000¢\u0006\u0004\bw\u0010x\u001a'\u0010z\u001a\u00020\u00062\u0006\u0010y\u001a\u00020\u00062\u0006\u0010d\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0006H\u0002¢\u0006\u0004\bz\u0010{\u001aD\u0010\u0080\u0001\u001a\u00020B2\u0006\u0010h\u001a\u00020\u000b2\u0006\u0010|\u001a\u00020(2\u0006\u0010]\u001a\u00020\u00062\u0006\u0010^\u001a\u00020\u00062\u0006\u0010}\u001a\u00020_2\b\u0010\u007f\u001a\u0004\u0018\u00010~H\u0000¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0017\u0010\u0084\u0001\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001\"\u0017\u0010\u0087\u0001\u001a\u00030\u0085\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bq\u0010\u0086\u0001\"\u0015\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bt\u0010\u0088\u0001\"\u0016\u0010\u008a\u0001\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bg\u0010\u0089\u0001¨\u0006\u008b\u0001"}, d2 = {"", "widthMeasureSpec", "heightMeasureSpec", "Lkotlin/Pair;", "y", "(II)Lkotlin/Pair;", "", "width", "height", "v", "(FF)F", "Lir/mahozad/android/Coordinates;", "origin", "radius", "Lir/mahozad/android/Bounds;", "e", "(Lir/mahozad/android/Coordinates;F)Lir/mahozad/android/Bounds;", "angle", "gapWidth", "gapLength", "Lir/mahozad/android/PieChart$GapPosition;", "placement", "", CmcdData.STREAMING_FORMAT_HLS, "(Lir/mahozad/android/Coordinates;FFFLir/mahozad/android/PieChart$GapPosition;)[Lir/mahozad/android/Coordinates;", "Landroid/graphics/Paint;", "paint", "size", "color", "Landroid/graphics/Typeface;", "font", "alpha", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(Landroid/graphics/Paint;FILandroid/graphics/Typeface;F)Landroid/graphics/Paint;", "Landroid/graphics/drawable/Drawable;", "icon", "desiredHeight", "r", "(Landroid/graphics/drawable/Drawable;F)F", "iconHeight", "Landroid/graphics/RectF;", CmcdData.STREAM_TYPE_LIVE, "(Landroid/graphics/drawable/Drawable;F)Landroid/graphics/RectF;", "labelBounds", "iconBounds", "iconMargin", "Lir/mahozad/android/PieChart$IconPlacement;", "iconPlacement", "n", "(Landroid/graphics/RectF;Landroid/graphics/RectF;FLir/mahozad/android/PieChart$IconPlacement;)Landroid/graphics/RectF;", "margin", "C", "(FLandroid/graphics/RectF;Landroid/graphics/RectF;)F", "", "label", "labelPaint", "o", "(Ljava/lang/String;Landroid/graphics/Paint;)Landroid/graphics/RectF;", "F", "(Lir/mahozad/android/PieChart$IconPlacement;)Lir/mahozad/android/PieChart$IconPlacement;", "middleAngle", "pieCenter", "pieRadius", "outsideLabelMargin", "", "isOutward", "Landroid/graphics/Path;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(FLir/mahozad/android/Coordinates;FLjava/lang/String;Landroid/graphics/Paint;Landroid/graphics/RectF;FLir/mahozad/android/PieChart$IconPlacement;FZ)Landroid/graphics/Path;", "j", "(FLir/mahozad/android/Coordinates;FLjava/lang/String;Landroid/graphics/Paint;Landroid/graphics/RectF;FLir/mahozad/android/PieChart$IconPlacement;F)Landroid/graphics/RectF;", CmcdData.OBJECT_TYPE_MANIFEST, "(FFFLjava/lang/String;Landroid/graphics/Paint;Landroid/graphics/RectF;FLir/mahozad/android/PieChart$IconPlacement;Z)F", "combinedWidth", CampaignEx.JSON_KEY_AD_K, "(Lir/mahozad/android/PieChart$IconPlacement;FLandroid/graphics/RectF;FF)F", "Landroid/content/Context;", "context", "currentBounds", "", "Lir/mahozad/android/labels/LabelProperties;", "labelsProperties", "Lir/mahozad/android/labels/SliceProperties;", "slicesProperties", "shouldCenterPie", "u", "(Landroid/content/Context;Lir/mahozad/android/Bounds;Ljava/util/List;Ljava/util/List;Z)Lir/mahozad/android/Bounds;", "t", "(Landroid/content/Context;Lir/mahozad/android/Bounds;Ljava/util/List;Z)Lir/mahozad/android/Bounds;", "text", "Lir/mahozad/android/Size;", "x", "(Ljava/lang/String;Landroid/graphics/Paint;)Lir/mahozad/android/Size;", "startAngle", "fraction", "Lir/mahozad/android/PieChart$DrawDirection;", "direction", CmcdData.STREAMING_FORMAT_SS, "(FFLir/mahozad/android/PieChart$DrawDirection;)F", "g", "w", "(FLir/mahozad/android/PieChart$DrawDirection;)F", "endAngle", "d", "center", "f", "(FLir/mahozad/android/Coordinates;F)Lir/mahozad/android/Coordinates;", "D", "(F)F", ExifInterface.LONGITUDE_EAST, "(I)I", "labelAndIconCombinedBounds", "labelOffset", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/graphics/RectF;FLir/mahozad/android/Coordinates;FF)Landroid/graphics/RectF;", "labelMargin", "c", "p", "(Landroid/graphics/RectF;Landroid/graphics/RectF;Landroid/graphics/Paint;Lir/mahozad/android/PieChart$IconPlacement;)Lir/mahozad/android/Coordinates;", CampaignEx.JSON_KEY_AD_Q, "(Landroid/graphics/RectF;Landroid/graphics/RectF;Lir/mahozad/android/PieChart$IconPlacement;)Landroid/graphics/RectF;", "θ", "z", "(FFF)F", "enclosingRect", "drawDirection", "Lir/mahozad/android/PieChart$SlicePointer;", "pointer", "B", "(Lir/mahozad/android/Coordinates;Landroid/graphics/RectF;FFLir/mahozad/android/PieChart$DrawDirection;Lir/mahozad/android/PieChart$SlicePointer;)Landroid/graphics/Path;", "a", "Landroid/graphics/RectF;", "boundsF", "Landroid/graphics/Rect;", "Landroid/graphics/Rect;", "bounds", "Landroid/graphics/Paint;", "Landroid/graphics/Path;", "path", "piechart_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class SizeUtilKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final RectF f85767a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Rect f85768b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Paint f85769c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Path f85770d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static transient /* synthetic */ boolean[] f85771e;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f85772a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f85773b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static transient /* synthetic */ boolean[] f85774c;

        static {
            boolean[] r3 = a();
            int[] r4 = new int[PieChart.GapPosition.values().length];
            r4[PieChart.GapPosition.f85452b.ordinal()] = 1;
            r4[PieChart.GapPosition.f85453c.ordinal()] = 2;
            f85772a = r4;
            int[] r5 = new int[PieChart.IconPlacement.values().length];
            r5[PieChart.IconPlacement.f85464e.ordinal()] = 1;
            r5[PieChart.IconPlacement.f85465f.ordinal()] = 2;
            r5[PieChart.IconPlacement.f85462c.ordinal()] = 3;
            r5[PieChart.IconPlacement.f85463d.ordinal()] = 4;
            f85773b = r5;
            r3[0] = true;
        }

        private static /* synthetic */ boolean[] a() {
            boolean[] r3 = f85774c;
            if (r3 != null) goto L6;
            boolean[] r4 = Offline.a(5697959651903701178L, "ir/mahozad/android/SizeUtilKt$WhenMappings", 1);
            f85774c = r4;
            return r4;
        L6:
            return r3;
        }
    }

    static {
        boolean[] r3 = a();
        f85767a = new RectF();
        r3[370(0x172, float:5.18E-43)] = true;
        f85768b = new Rect();
        r3[371(0x173, float:5.2E-43)] = true;
        f85769c = new Paint();
        r3[372(0x174, float:5.21E-43)] = true;
        f85770d = new Path();
        r3[373(0x175, float:5.23E-43)] = true;
    }

    public static final Path A(float r18, Coordinates r19, float r20, String r21, Paint r22, RectF r23, float r24, PieChart.IconPlacement r25, float r26, boolean r27) {
        boolean[] r4 = a();
        Intrinsics.h(r19, "pieCenter");
        Intrinsics.h(r21, "label");
        Intrinsics.h(r22, "labelPaint");
        Intrinsics.h(r23, "iconBounds");
        Intrinsics.h(r25, "iconPlacement");
        r4[72] = true;
        RectF r5 = o(r21, r22);
        r4[73] = true;
        RectF r7 = n(r5, r23, r24, r25);
        r4[74] = true;
        float r8 = r7.width();
        r4[75] = true;
        float r3 = C(r24, r5, r23);
        r4[76] = true;
        PieChart.IconPlacement r6 = F(r25);
        r4[77] = true;
        float r10 = r5.height();
        r4[78] = true;
        float r9 = r23.height();
        r4[79] = true;
        float r11 = r22.descent();
        if (r27 == false) goto L5;
        r11 = r10 - r11;
        r4[80] = true;
    L6:
        r4[82] = true;
        int r12 = WhenMappings.f85773b[r6.ordinal()];
        if (r12 != 1) goto L9;
        r4[83] = true;
    L13:
        float r13 = r20 + r26;
        float r14 = r11 + r13;
        r4[86] = true;
        RectF r15 = new RectF(r19.d() - r14, r19.e() - r14, r19.d() + r14, r19.e() + r14);
        r4[87] = true;
        float r16 = r5.width() / (r14 * 6.2831855f);
        if (r6 != PieChart.IconPlacement.f85462c) goto L17;
        r4[88] = true;
        float r17 = r13 + (Math.max(r9, r10) / 2.0f);
        r4[89] = true;
        float r28 = r17 * 6.2831855f;
        float r29 = r5.width() / r28;
        r4[90] = true;
        float r30 = g(r18, (r8 / 2.0f) / r28, PieChart.DrawDirection.f85447a);
        r4[91] = true;
        float r31 = g(r30, r29, PieChart.DrawDirection.f85448b);
        r4[92] = true;
    L20:
        r4[97] = true;
        Path r32 = f85770d;
        r32.reset();
        if (r27 == false) goto L23;
        r4[98] = true;
        float r33 = g(r31, r16, PieChart.DrawDirection.f85447a);
        r4[99] = true;
        r32.addArc(r15, r33, (-r16) * 360);
        r4[100] = true;
    L24:
        r4[102(0x66, float:1.43E-43)] = true;
        return r32;
    L23:
        r32.addArc(r15, r31, r16 * 360);
        r4[101(0x65, float:1.42E-43)] = true;
        goto L24
    L17:
        if (r6 != PieChart.IconPlacement.f85463d) goto L19;
        r4[93] = true;
        float r34 = (r8 / 2.0f) / ((r14 - r22.descent()) * 6.2831855f);
        r4[94] = true;
        r31 = g(r18, r34, PieChart.DrawDirection.f85448b);
        r4[95] = true;
        goto L20
    L19:
        r31 = g(r18, r16 / 2.0f, PieChart.DrawDirection.f85448b);
        r4[96] = true;
        goto L20
    L9:
        if (r12 == 2) goto L11;
        r11 = r11 + ((Math.max(r9, r10) / 2.0f) - (r10 / 2.0f));
        r4[85] = true;
        goto L13
    L11:
        r11 = r11 + (r3 + r9);
        r4[84] = true;
        goto L13
    L5:
        r4[81] = true;
        goto L6
    }

    public static final Path B(Coordinates r9, RectF r10, float r11, float r12, PieChart.DrawDirection r13, PieChart.SlicePointer r14) {
        boolean[] r3 = a();
        Intrinsics.h(r9, "center");
        Intrinsics.h(r10, "enclosingRect");
        Intrinsics.h(r13, "drawDirection");
        r3[343(0x157, float:4.8E-43)] = true;
        float r4 = w(r12, r13);
        r3[344(0x158, float:4.82E-43)] = true;
        Path r5 = f85770d;
        r5.reset();
        r3[345(0x159, float:4.83E-43)] = true;
        r5.moveTo(r9.d(), r9.e());
        if (r14 == null) goto L5;
        float r6 = r14.b().b();
        float r7 = r10.left + r6;
        float r8 = r10.top + r6;
        float r15 = r10.right - r6;
        float r16 = r10.bottom - r6;
        r3[351(0x15f, float:4.92E-43)] = true;
        RectF r17 = new RectF(r7, r8, r15, r16);
        r3[352(0x160, float:4.93E-43)] = true;
        float r18 = s(r11, r12, r13);
        r3[353(0x161, float:4.95E-43)] = true;
        float r19 = r17.width() / 2.0f;
        r3[354(0x162, float:4.96E-43)] = true;
        float r20 = r14.c().b() / ((float) (((double) r19) * 6.283185307179586d));
        r3[355(0x163, float:4.97E-43)] = true;
        float r21 = s(r18, -r20, r13);
        r3[356(0x164, float:4.99E-43)] = true;
        float r22 = s(r18, r20, r13);
        r3[357(0x165, float:5.0E-43)] = true;
        float r110 = d(r11, r21, r13);
        r3[358(0x166, float:5.02E-43)] = true;
        Coordinates r23 = f(r22, r9, r19);
        r3[359(0x167, float:5.03E-43)] = true;
        Coordinates r24 = f(r18, r9, r19 + r14.b().b());
        float r111 = r24.b();
        float r25 = r24.c();
        r3[360(0x168, float:5.04E-43)] = true;
        r5.arcTo(r17, r11, r110);
        r3[361(0x169, float:5.06E-43)] = true;
        r5.lineTo(r111, r25);
        r3[362(0x16a, float:5.07E-43)] = true;
        r5.lineTo(r23.d(), r23.e());
        r3[363(0x16b, float:5.09E-43)] = true;
        r5.arcTo(r17, r22, r110);
        r3[364(0x16c, float:5.1E-43)] = true;
    L9:
        r5.close();
        r3[365(0x16d, float:5.11E-43)] = true;
        return r5;
    L5:
        if (r12 != 1.0f) goto L7;
        r3[346(0x15a, float:4.85E-43)] = true;
        r3[348(0x15c, float:4.88E-43)] = true;
        r5.addCircle(r9.d(), r9.e(), r10.width() / 2, Path.Direction.CW);
        r3[349(0x15d, float:4.89E-43)] = true;
        goto L9
    L7:
        r3[347(0x15b, float:4.86E-43)] = true;
        r5.arcTo(r10, r11, r4);
        r3[350(0x15e, float:4.9E-43)] = true;
        goto L9
    }

    private static final float C(float r3, RectF r4, RectF r5) {
        boolean[] r6 = a();
        if ((((r4.width() * r4.height()) * r5.width()) * r5.height()) != 0.0f) goto L5;
        r6[48] = true;
        r6[50] = true;
        r3 = 0.0f;
    L6:
        r6[52] = true;
        return r3;
    L5:
        r6[49] = true;
        r6[51] = true;
        goto L6
    }

    public static final float D(float r4) {
        boolean[] r3 = a();
        float r5 = 360;
        float r6 = r4 % r5;
        if (r6 >= 0.0f) goto L5;
        r6 = r6 + r5;
        r3[246(0xf6, float:3.45E-43)] = true;
    L6:
        r3[248(0xf8, float:3.48E-43)] = true;
        return r6;
    L5:
        r3[247(0xf7, float:3.46E-43)] = true;
        goto L6
    }

    public static final int E(int r3) {
        boolean[] r4 = a();
        int r5 = (int) D(r3);
        r4[249(0xf9, float:3.49E-43)] = true;
        return r5;
    }

    private static final PieChart.IconPlacement F(PieChart.IconPlacement r6) {
        boolean[] r3 = a();
        Locale r4 = Locale.getDefault();
        r3[56] = true;
        boolean r5 = false;
        if (TextUtils.getLayoutDirectionFromLocale(r4) != 0) goto L5;
        r3[57] = true;
        boolean r7 = true;
    L6:
        if (r7 == true) goto L8;
        r3[59] = true;
        r5 = true;
    L9:
        PieChart.IconPlacement r8 = PieChart.IconPlacement.f85464e;
        if (r6 != r8) goto L12;
        r3[61] = true;
    L31:
        r3[71] = true;
        return r8;
    L12:
        r8 = PieChart.IconPlacement.f85462c;
        if (r6 != r8) goto L15;
        r3[62] = true;
        goto L31
    L15:
        PieChart.IconPlacement r9 = PieChart.IconPlacement.f85465f;
        if (r6 != r9) goto L19;
        r3[63] = true;
        r8 = r9;
        goto L31
    L19:
        if (r6 == PieChart.IconPlacement.f85460a) goto L21;
        r3[64] = true;
    L24:
        if (r6 == PieChart.IconPlacement.f85461b) goto L26;
        r3[67] = true;
    L28:
        r8 = PieChart.IconPlacement.f85463d;
        r3[70] = true;
        goto L31
    L26:
        if (r5 == true) goto L29;
        r3[68] = true;
        goto L28
    L29:
        r3[69] = true;
        goto L31
    L21:
        if (r7 == true) goto L30;
        r3[65] = true;
        goto L24
    L30:
        r3[66] = true;
        goto L31
    L8:
        r3[60] = true;
        goto L9
    L5:
        r3[58] = true;
        r7 = false;
        goto L6
    }

    public static final Paint G(Paint r3, float r4, int r5, Typeface r6, float r7) {
        boolean[] r8 = a();
        Intrinsics.h(r3, "paint");
        Intrinsics.h(r6, "font");
        r8[22] = true;
        r3.setColor(r5);
        r8[23] = true;
        r3.setShader(null);
        r8[24] = true;
        r3.setTypeface(r6);
        r8[25] = true;
        r3.setTextSize(r4);
        r8[26] = true;
        r3.setTextAlign(Paint.Align.CENTER);
        r8[27] = true;
        r3.setAlpha((int) (r7 * 255));
        r8[28] = true;
        return r3;
    }

    public static /* synthetic */ Paint H(Paint r3, float r4, int r5, Typeface r6, float r7, int r8, Object r9) {
        boolean[] r10 = a();
        if ((r8 & 16) != 0) goto L5;
        r10[29] = true;
    L6:
        Paint r11 = G(r3, r4, r5, r6, r7);
        r10[31] = true;
        return r11;
    L5:
        r10[30] = true;
        r7 = 1.0f;
        goto L6
    }

    private static /* synthetic */ boolean[] a() {
        boolean[] r3 = f85771e;
        if (r3 != null) goto L6;
        boolean[] r4 = Offline.a(-4984393978546563540L, "ir/mahozad/android/SizeUtilKt", 374);
        f85771e = r4;
        return r4;
    L6:
        return r3;
    }

    public static final RectF b(RectF r5, float r6, Coordinates r7, float r8, float r9) {
        boolean[] r3 = a();
        Intrinsics.h(r5, "labelAndIconCombinedBounds");
        Intrinsics.h(r7, "origin");
        r3[250(0xfa, float:3.5E-43)] = true;
        float r10 = r8 * r9;
        float r4 = r7.d() + (((float) Math.cos(ExtensionsKt.b(r6))) * r10);
        r3[251(0xfb, float:3.52E-43)] = true;
        float r11 = r7.e() + (r10 * ((float) Math.sin(ExtensionsKt.b(r6))));
        r3[252(0xfc, float:3.53E-43)] = true;
        float r12 = r11 - (r5.height() / 2.0f);
        r3[253(0xfd, float:3.55E-43)] = true;
        float r13 = r4 - (r5.width() / 2.0f);
        r3[254(0xfe, float:3.56E-43)] = true;
        float r14 = r4 + (r5.width() / 2.0f);
        r3[255(0xff, float:3.57E-43)] = true;
        float r15 = r11 + (r5.height() / 2.0f);
        r3[256(0x100, float:3.59E-43)] = true;
        RectF r16 = new RectF(r13, r12, r14, r15);
        r3[257(0x101, float:3.6E-43)] = true;
        return r16;
    }

    public static final RectF c(RectF r21, float r22, Coordinates r23, float r24, float r25) {
        boolean[] r3 = a();
        Intrinsics.h(r21, "labelAndIconCombinedBounds");
        Intrinsics.h(r23, "origin");
        r3[258(0x102, float:3.62E-43)] = true;
        float r4 = D(r22);
        r3[259(0x103, float:3.63E-43)] = true;
        float r6 = ExtensionsKt.b(r4);
        r3[260(0x104, float:3.64E-43)] = true;
        float r7 = r21.width();
        r3[261(0x105, float:3.66E-43)] = true;
        float r8 = r21.height();
        if (90.0f <= r4) goto L5;
        r3[264(0x108, float:3.7E-43)] = true;
    L10:
        if (180.0f <= r4) goto L12;
        r3[268(0x10c, float:3.76E-43)] = true;
    L17:
        if (270.0f <= r4) goto L19;
        r3[272(0x110, float:3.81E-43)] = true;
    L23:
        r3[273(0x111, float:3.83E-43)] = true;
    L24:
        r3[275(0x113, float:3.85E-43)] = true;
        float r12 = 2;
        double r9 = (r8 / r12) / r24;
        float r11 = (float) Math.asin(r9);
        r3[276(0x114, float:3.87E-43)] = true;
        if (ExtensionsKt.c(0.0f, r11).contains(Float.valueOf(r6)) == false) goto L27;
        r8 = ((float) Math.sin(r6)) * r12;
        r3[277(0x115, float:3.88E-43)] = true;
    L35:
        float r10 = r7 / r24;
        float r13 = r8 / r24;
        double r14 = r6;
        float r15 = (z(r6, r10, r13) * r24) * ((float) Math.cos(r14));
        r3[284(0x11c, float:3.98E-43)] = true;
        float r16 = (z(r6, r10, r13) * r24) * ((float) Math.sin(r14));
        if (90.0f <= r4) goto L38;
        r3[287(0x11f, float:4.02E-43)] = true;
    L43:
        if (270.0f <= r4) goto L45;
        r3[291(0x123, float:4.08E-43)] = true;
    L50:
        if (180.0f <= r4) goto L52;
        r3[295(0x127, float:4.13E-43)] = true;
    L56:
        r3[296(0x128, float:4.15E-43)] = true;
    L58:
        if (r22 != 90.0f) goto L60;
        r3[298(0x12a, float:4.18E-43)] = true;
        r16 = r8 / r12;
        r3[301(0x12d, float:4.22E-43)] = true;
    L61:
        Coordinates r5 = f(r22, r23, r24 + r25);
        float r17 = r5.b();
        float r18 = r5.c();
        r3[302(0x12e, float:4.23E-43)] = true;
        float r19 = r17 + r15;
        float r20 = r18 + r16;
        RectF r26 = new RectF(r19 - (r21.width() / r12), r20 - (r21.height() / r12), r19 + (r21.width() / r12), r20 + (r21.height() / r12));
        r3[303(0x12f, float:4.25E-43)] = true;
        return r26;
    L60:
        r3[299(0x12b, float:4.19E-43)] = true;
        r3[300(0x12c, float:4.2E-43)] = true;
        goto L61
    L52:
        if (r4 > 270.0f) goto L54;
        r3[293(0x125, float:4.1E-43)] = true;
        r15 = -r15;
        r16 = -r16;
        r3[297(0x129, float:4.16E-43)] = true;
        goto L58
    L54:
        r3[294(0x126, float:4.12E-43)] = true;
        goto L56
    L45:
        if (r4 > 360.0f) goto L47;
        r3[289(0x121, float:4.05E-43)] = true;
        r16 = -r16;
        r3[292(0x124, float:4.09E-43)] = true;
        goto L58
    L47:
        r3[290(0x122, float:4.06E-43)] = true;
        goto L50
    L38:
        if (r4 > 180.0f) goto L40;
        r3[285(0x11d, float:4.0E-43)] = true;
        r15 = -r15;
        r3[288(0x120, float:4.04E-43)] = true;
        goto L58
    L40:
        r3[286(0x11e, float:4.01E-43)] = true;
        goto L43
    L27:
        float r27 = (float) Math.asin(r9);
        r3[278(0x116, float:3.9E-43)] = true;
        if (r6 <= ((float) Math.acos((r7 / r12) / r24))) goto L30;
        r3[281(0x119, float:3.94E-43)] = true;
    L34:
        r7 = ((float) Math.cos(r6)) * r12;
        r3[283(0x11b, float:3.97E-43)] = true;
        goto L35
    L30:
        if (r27 > r6) goto L32;
        r3[279(0x117, float:3.91E-43)] = true;
        r3[282(0x11a, float:3.95E-43)] = true;
        goto L35
    L32:
        r3[280(0x118, float:3.92E-43)] = true;
        goto L34
    L19:
        if (r4 > 360.0f) goto L21;
        r3[270(0x10e, float:3.78E-43)] = true;
        r6 = (6.2831855f - r6) % 6.2831855f;
        r3[274(0x112, float:3.84E-43)] = true;
        goto L24
    L21:
        r3[271(0x10f, float:3.8E-43)] = true;
        goto L23
    L12:
        if (r4 > 270.0f) goto L14;
        r3[266(0x10a, float:3.73E-43)] = true;
        r6 = r6 - 3.1415927f;
        r3[269(0x10d, float:3.77E-43)] = true;
        goto L24
    L14:
        r3[267(0x10b, float:3.74E-43)] = true;
        goto L17
    L5:
        if (r4 > 180.0f) goto L7;
        r3[262(0x106, float:3.67E-43)] = true;
        r6 = 3.1415927f - r6;
        r3[265(0x109, float:3.71E-43)] = true;
        goto L24
    L7:
        r3[263(0x107, float:3.69E-43)] = true;
        goto L10
    }

    public static final float d(float r4, float r5, PieChart.DrawDirection r6) {
        boolean[] r3 = a();
        Intrinsics.h(r6, "direction");
        float r7 = r5 - r4;
        if (r6 == PieChart.DrawDirection.f85447a) goto L6;
        r3[235(0xeb, float:3.3E-43)] = true;
    L9:
        if (r6 == PieChart.DrawDirection.f85448b) goto L12;
        r3[238(0xee, float:3.34E-43)] = true;
    L14:
        r3[241(0xf1, float:3.38E-43)] = true;
    L17:
        r3[242(0xf2, float:3.39E-43)] = true;
        return r7;
    L12:
        if (r7 >= 0.0f) goto L15;
        r3[239(0xef, float:3.35E-43)] = true;
        goto L14
    L15:
        r7 = r7 - 360;
        r3[240(0xf0, float:3.36E-43)] = true;
        goto L17
    L6:
        if (r7 < 0.0f) goto L16;
        r3[236(0xec, float:3.31E-43)] = true;
        goto L9
    L16:
        r7 = r7 + 360;
        r3[237(0xed, float:3.32E-43)] = true;
        goto L17
    }

    public static final Bounds e(Coordinates r6, float r7) {
        boolean[] r3 = a();
        Intrinsics.h(r6, "origin");
        r3[7] = true;
        float r4 = r6.e() - r7;
        r3[8] = true;
        float r5 = r6.d() - r7;
        r3[9] = true;
        float r8 = r6.d() + r7;
        r3[10] = true;
        float r9 = r6.e() + r7;
        r3[11] = true;
        Bounds r10 = new Bounds(r4, r5, r8, r9);
        r3[12] = true;
        return r10;
    }

    private static final Coordinates f(float r6, Coordinates r7, float r8) {
        boolean[] r3 = a();
        float r4 = r7.d() + (((float) Math.cos(ExtensionsKt.b(r6))) * r8);
        r3[243(0xf3, float:3.4E-43)] = true;
        float r9 = r7.e() + (r8 * ((float) Math.sin(ExtensionsKt.b(r6))));
        r3[244(0xf4, float:3.42E-43)] = true;
        Coordinates r10 = new Coordinates(r4, r9);
        r3[245(0xf5, float:3.43E-43)] = true;
        return r10;
    }

    public static final float g(float r3, float r4, PieChart.DrawDirection r5) {
        boolean[] r6 = a();
        Intrinsics.h(r5, "direction");
        r6[228(0xe4, float:3.2E-43)] = true;
        float r7 = D(r3);
        r6[229(0xe5, float:3.21E-43)] = true;
        float r8 = w(r4, r5);
        r6[230(0xe6, float:3.22E-43)] = true;
        float r9 = D(r7 + r8);
        r6[231(0xe7, float:3.24E-43)] = true;
        return r9;
    }

    public static final Coordinates[] h(Coordinates r3, float r4, float r5, float r6, PieChart.GapPosition r7) {
        boolean[] r8 = a();
        Intrinsics.h(r3, "origin");
        Intrinsics.h(r7, "placement");
        r8[13] = true;
        int r9 = WhenMappings.f85772a[r7.ordinal()];
        if (r9 != 1) goto L5;
        r8[14] = true;
        float r10 = 0.0f;
    L9:
        r8[17] = true;
        Coordinates r11 = i(r4, 90, r3, r10);
        r8[18] = true;
        Coordinates r12 = i(r4, 0, r11, r6);
        r8[19] = true;
        Coordinates r13 = i(r4, -90, r12, r5);
        r8[20] = true;
        Coordinates[] r14 = {r11, r12, r13, i(r4, NetError.ERR_TLS13_DOWNGRADE_DETECTED, r13, r6)};
        r8[21] = true;
        return r14;
    L5:
        if (r9 == 2) goto L7;
        r10 = r5 / 2;
        r8[16] = true;
        goto L9
    L7:
        r8[15] = true;
        r10 = r5;
        goto L9
    }

    private static final Coordinates i(float r6, int r7, Coordinates r8, float r9) {
        boolean[] r3 = a();
        float r10 = ExtensionsKt.b(r6 + r7);
        r3[366(0x16e, float:5.13E-43)] = true;
        double r4 = r10;
        float r11 = r8.d() + (((float) Math.cos(r4)) * r9);
        r3[367(0x16f, float:5.14E-43)] = true;
        float r12 = r8.e() + (r9 * ((float) Math.sin(r4)));
        r3[368(0x170, float:5.16E-43)] = true;
        Coordinates r13 = new Coordinates(r11, r12);
        r3[369(0x171, float:5.17E-43)] = true;
        return r13;
    }

    public static final RectF j(float r7, Coordinates r8, float r9, String r10, Paint r11, RectF r12, float r13, PieChart.IconPlacement r14, float r15) {
        boolean[] r3 = a();
        Intrinsics.h(r8, "pieCenter");
        Intrinsics.h(r10, "label");
        Intrinsics.h(r11, "labelPaint");
        Intrinsics.h(r12, "iconBounds");
        Intrinsics.h(r14, "iconPlacement");
        r3[103(0x67, float:1.44E-43)] = true;
        RectF r16 = o(r10, r11);
        r3[104(0x68, float:1.46E-43)] = true;
        RectF r17 = n(r16, r12, r13, r14);
        r3[105(0x69, float:1.47E-43)] = true;
        float r18 = r17.width();
        r3[106(0x6a, float:1.49E-43)] = true;
        float r19 = C(r13, r16, r12);
        r3[107(0x6b, float:1.5E-43)] = true;
        PieChart.IconPlacement r4 = F(r14);
        r3[108(0x6c, float:1.51E-43)] = true;
        float r5 = r12.height();
        r3[109(0x6d, float:1.53E-43)] = true;
        float r6 = r12.width();
        r3[110(0x6e, float:1.54E-43)] = true;
        float r20 = r16.height();
        r3[111(0x6f, float:1.56E-43)] = true;
        int r21 = WhenMappings.f85773b[r4.ordinal()];
        if (r21 != 1) goto L5;
        float r110 = (r16.height() + r19) + (r5 / 2.0f);
        r3[112(0x70, float:1.57E-43)] = true;
    L9:
        float r22 = (r9 + r15) + r110;
        r3[115(0x73, float:1.61E-43)] = true;
        float r23 = k(r14, r18, r12, r22, r7);
        r3[116(0x74, float:1.63E-43)] = true;
        float r111 = r8.d();
        float r112 = (float) Math.cos(ExtensionsKt.b(r23));
        r3[117(0x75, float:1.64E-43)] = true;
        float r24 = r8.e();
        float r25 = (float) Math.sin(ExtensionsKt.b(r23));
        r3[118(0x76, float:1.65E-43)] = true;
        Coordinates r113 = new Coordinates(r111 + (r112 * r22), r24 + (r22 * r25));
        r3[119(0x77, float:1.67E-43)] = true;
        float r26 = r6 / 2.0f;
        float r27 = r5 / 2.0f;
        RectF r28 = new RectF(r113.d() - r26, r113.e() - r27, r113.d() + r26, r113.e() + r27);
        r3[120(0x78, float:1.68E-43)] = true;
        return r28;
    L5:
        if (r21 == 2) goto L7;
        r110 = Math.max(r5, r20) / 2.0f;
        r3[114(0x72, float:1.6E-43)] = true;
        goto L9
    L7:
        r110 = r5 / 2.0f;
        r3[113(0x71, float:1.58E-43)] = true;
        goto L9
    }

    private static final float k(PieChart.IconPlacement r3, float r4, RectF r5, float r6, float r7) {
        boolean[] r8 = a();
        PieChart.IconPlacement r9 = F(r3);
        r8[135(0x87, float:1.89E-43)] = true;
        float r10 = ((r4 / 2.0f) - (r5.width() / 2.0f)) / (r6 * 6.2831855f);
        r8[136(0x88, float:1.9E-43)] = true;
        int r11 = WhenMappings.f85773b[r9.ordinal()];
        if (r11 != 3) goto L5;
        r7 = g(r7, r10, PieChart.DrawDirection.f85448b);
        r8[137(0x89, float:1.92E-43)] = true;
    L9:
        r8[140(0x8c, float:1.96E-43)] = true;
        return r7;
    L5:
        if (r11 == 4) goto L7;
        r8[139(0x8b, float:1.95E-43)] = true;
        goto L9
    L7:
        r7 = g(r7, r10, PieChart.DrawDirection.f85447a);
        r8[138(0x8a, float:1.93E-43)] = true;
        goto L9
    }

    public static final RectF l(Drawable r5, float r6) {
        boolean[] r3 = a();
        float r7 = r(r5, r6);
        r3[34] = true;
        RectF r4 = f85767a;
        if (r7 != 0.0f) goto L5;
        r3[35] = true;
        r3[37] = true;
        r6 = 0.0f;
    L6:
        r4.set(0.0f, 0.0f, r7, r6);
        r3[39] = true;
        return r4;
    L5:
        r3[36] = true;
        r3[38] = true;
        goto L6
    }

    public static final float m(float r5, float r6, float r7, String r8, Paint r9, RectF r10, float r11, PieChart.IconPlacement r12, boolean r13) {
        boolean[] r3 = a();
        Intrinsics.h(r8, "label");
        Intrinsics.h(r9, "labelPaint");
        Intrinsics.h(r10, "iconBounds");
        Intrinsics.h(r12, "iconPlacement");
        r3[121(0x79, float:1.7E-43)] = true;
        RectF r14 = o(r8, r9);
        r3[122(0x7a, float:1.71E-43)] = true;
        RectF r15 = n(r14, r10, r11, r12);
        r3[123(0x7b, float:1.72E-43)] = true;
        float r16 = r15.width();
        r3[124(0x7c, float:1.74E-43)] = true;
        PieChart.IconPlacement r4 = F(r12);
        r3[125(0x7d, float:1.75E-43)] = true;
        float r17 = r10.height();
        r3[126(0x7e, float:1.77E-43)] = true;
        float r18 = r14.height();
        r3[127(0x7f, float:1.78E-43)] = true;
        int r19 = WhenMappings.f85773b[r4.ordinal()];
        if (r19 != 1) goto L5;
        float r20 = (r18 + r11) + (r17 / 2.0f);
        r3[128(0x80, float:1.8E-43)] = true;
    L9:
        r3[131(0x83, float:1.84E-43)] = true;
        float r21 = k(r12, r16, r10, (r6 + r7) + r20, r5);
        if (r13 == false) goto L12;
        r3[132(0x84, float:1.85E-43)] = true;
        float r22 = 270.0f;
    L13:
        float r23 = r21 + r22;
        r3[134(0x86, float:1.88E-43)] = true;
        return r23;
    L12:
        r3[133(0x85, float:1.86E-43)] = true;
        r22 = 90.0f;
        goto L13
    L5:
        if (r19 == 2) goto L7;
        r20 = Math.max(r17, r18) / 2.0f;
        r3[130(0x82, float:1.82E-43)] = true;
        goto L9
    L7:
        r20 = r17 / 2.0f;
        r3[129(0x81, float:1.81E-43)] = true;
        goto L9
    }

    public static final RectF n(RectF r3, RectF r4, float r5, PieChart.IconPlacement r6) {
        boolean[] r7 = a();
        Intrinsics.h(r3, "labelBounds");
        Intrinsics.h(r4, "iconBounds");
        Intrinsics.h(r6, "iconPlacement");
        r7[40] = true;
        float r8 = C(r5, r3, r4);
        if (r6 != PieChart.IconPlacement.f85464e) goto L6;
        r7[41] = true;
    L8:
        float r9 = Math.max(r3.width(), r4.width());
        r7[43] = true;
        float r10 = (r3.height() + r8) + r4.height();
        r7[44] = true;
    L10:
        RectF r11 = new RectF(0.0f, 0.0f, r9, r10);
        r7[47] = true;
        return r11;
    L6:
        if (r6 != PieChart.IconPlacement.f85465f) goto L9;
        r7[42] = true;
        goto L8
    L9:
        r9 = (r3.width() + r8) + r4.width();
        r7[45] = true;
        r10 = Math.max(r3.height(), r4.height());
        r7[46] = true;
        goto L10
    }

    public static final RectF o(String r4, Paint r5) {
        boolean[] r3 = a();
        Intrinsics.h(r4, "label");
        Intrinsics.h(r5, "labelPaint");
        r3[53] = true;
        Size r6 = x(r4, r5);
        float r7 = r6.b();
        float r8 = r6.c();
        r3[54] = true;
        RectF r9 = new RectF(0.0f, 0.0f, r7, r8);
        r3[55] = true;
        return r9;
    }

    public static final Coordinates p(RectF r4, RectF r5, Paint r6, PieChart.IconPlacement r7) {
        boolean[] r3 = a();
        Intrinsics.h(r4, "labelAndIconCombinedBounds");
        Intrinsics.h(r5, "labelBounds");
        Intrinsics.h(r6, "labelPaint");
        Intrinsics.h(r7, "iconPlacement");
        r3[304(0x130, float:4.26E-43)] = true;
        PieChart.IconPlacement r8 = F(r7);
        if (r8 != PieChart.IconPlacement.f85464e) goto L6;
        r3[305(0x131, float:4.27E-43)] = true;
        float r9 = r4.centerX();
        r3[306(0x132, float:4.29E-43)] = true;
        float r10 = r4.bottom - r6.descent();
        r3[307(0x133, float:4.3E-43)] = true;
    L13:
        Coordinates r11 = new Coordinates(r9, r10);
        r3[316(0x13c, float:4.43E-43)] = true;
        return r11;
    L6:
        if (r8 != PieChart.IconPlacement.f85465f) goto L9;
        r3[308(0x134, float:4.32E-43)] = true;
        r9 = r4.centerX();
        r3[309(0x135, float:4.33E-43)] = true;
        r10 = r4.top - r6.ascent();
        r3[310(0x136, float:4.34E-43)] = true;
        goto L13
    L9:
        if (r8 != PieChart.IconPlacement.f85462c) goto L12;
        r3[311(0x137, float:4.36E-43)] = true;
        float r12 = r4.right - (r5.width() / 2.0f);
        r3[312(0x138, float:4.37E-43)] = true;
        r10 = (r4.centerY() + (r5.height() / 2.0f)) - r6.descent();
        r3[313(0x139, float:4.39E-43)] = true;
    L11:
        r9 = r12;
        goto L13
    L12:
        r12 = r4.left + (r5.width() / 2.0f);
        r3[314(0x13a, float:4.4E-43)] = true;
        r10 = (r4.centerY() + (r5.height() / 2.0f)) - r6.descent();
        r3[315(0x13b, float:4.41E-43)] = true;
        goto L11
    }

    public static final RectF q(RectF r5, RectF r6, PieChart.IconPlacement r7) {
        boolean[] r3 = a();
        Intrinsics.h(r5, "labelAndIconCombinedBounds");
        Intrinsics.h(r6, "iconBounds");
        Intrinsics.h(r7, "iconPlacement");
        r3[317(0x13d, float:4.44E-43)] = true;
        PieChart.IconPlacement r8 = F(r7);
        if (r8 != PieChart.IconPlacement.f85464e) goto L6;
        float r9 = r5.top;
        r3[318(0x13e, float:4.46E-43)] = true;
        float r10 = r5.centerX() - (r6.width() / 2.0f);
        r3[319(0x13f, float:4.47E-43)] = true;
        float r4 = r6.width() + r10;
        r3[320(0x140, float:4.48E-43)] = true;
        float r11 = r6.height() + r9;
        r3[321(0x141, float:4.5E-43)] = true;
    L12:
        RectF r12 = new RectF(r10, r9, r4, r11);
        r3[333(0x14d, float:4.67E-43)] = true;
        return r12;
    L6:
        if (r8 != PieChart.IconPlacement.f85465f) goto L9;
        float r13 = r5.bottom;
        r3[322(0x142, float:4.51E-43)] = true;
        r10 = r5.centerX() - (r6.width() / 2.0f);
        r3[323(0x143, float:4.53E-43)] = true;
        r4 = r6.width() + r10;
        r3[324(0x144, float:4.54E-43)] = true;
        float r14 = r13 - r6.height();
        r3[325(0x145, float:4.55E-43)] = true;
        r9 = r14;
        r11 = r13;
        goto L12
    L9:
        if (r8 != PieChart.IconPlacement.f85462c) goto L11;
        r3[326(0x146, float:4.57E-43)] = true;
        r9 = r5.centerY() - (r6.height() / 2.0f);
        r10 = r5.left;
        r3[327(0x147, float:4.58E-43)] = true;
        r4 = r6.width() + r10;
        r3[328(0x148, float:4.6E-43)] = true;
        r11 = r6.height() + r9;
        r3[329(0x149, float:4.61E-43)] = true;
        goto L12
    L11:
        r9 = r5.centerY() - (r6.height() / 2.0f);
        r4 = r5.right;
        r3[330(0x14a, float:4.62E-43)] = true;
        r10 = r4 - r6.width();
        r3[331(0x14b, float:4.64E-43)] = true;
        r11 = r6.height() + r9;
        r3[332(0x14c, float:4.65E-43)] = true;
        goto L12
    }

    public static final float r(Drawable r3, float r4) {
        boolean[] r5 = a();
        if (r3 != null) goto L6;
        r5[32] = true;
        return 0.0f;
    L6:
        float r6 = r4 * (r3.getIntrinsicWidth() / r3.getIntrinsicHeight());
        r5[33] = true;
        return r6;
    }

    public static final float s(float r3, float r4, PieChart.DrawDirection r5) {
        boolean[] r6 = a();
        Intrinsics.h(r5, "direction");
        r6[226(0xe2, float:3.17E-43)] = true;
        float r7 = g(r3, r4 / 2, r5);
        r6[227(0xe3, float:3.18E-43)] = true;
        return r7;
    }

    public static final Bounds t(Context r12, Bounds r13, List r14, boolean r15) {
        boolean[] r3 = a();
        Intrinsics.h(r12, "context");
        Intrinsics.h(r13, "currentBounds");
        Intrinsics.h(r14, "labelsProperties");
        r3[196(0xc4, float:2.75E-43)] = true;
        Iterator r16 = r14.iterator();
        r3[197(0xc5, float:2.76E-43)] = true;
        float r4 = 0.0f;
    L4:
        if (r16.hasNext() == false) goto L18;
        LabelProperties r5 = (LabelProperties) r16.next();
        r3[198(0xc6, float:2.77E-43)] = true;
        Paint r6 = f85769c;
        H(r6, r5.k(), r5.b(), r5.c(), 0.0f, 16, null);
        r3[199(0xc7, float:2.79E-43)] = true;
        Integer r7 = r5.d();
        Drawable r8 = null;
        if (r7 != null) goto L8;
        r3[200(0xc8, float:2.8E-43)] = true;
    L9:
        float r9 = r5.i();
        r3[203(0xcb, float:2.84E-43)] = true;
        PieChart.IconPlacement r10 = r5.g();
        r3[204(0xcc, float:2.86E-43)] = true;
        float r11 = r5.f();
        r3[205(0xcd, float:2.87E-43)] = true;
        float r17 = r5.e();
        r3[206(0xce, float:2.89E-43)] = true;
        RectF r18 = l(r8, r17);
        r3[207(0xcf, float:2.9E-43)] = true;
        RectF r19 = o(r5.l(), r6);
        r3[208(0xd0, float:2.91E-43)] = true;
        PieChart.IconPlacement r20 = F(r10);
        r3[209(0xd1, float:2.93E-43)] = true;
        float r21 = C(r11, r19, r18);
        if (r20 != PieChart.IconPlacement.f85462c) goto L13;
        r3[210(0xd2, float:2.94E-43)] = true;
    L15:
        float r22 = r9 + Math.max(r19.height(), r18.height());
        r3[212(0xd4, float:2.97E-43)] = true;
    L17:
        r3[214(0xd6, float:3.0E-43)] = true;
        r4 = Math.max(r4, r22);
        r3[215(0xd7, float:3.01E-43)] = true;
        goto L4
    L13:
        if (r20 != PieChart.IconPlacement.f85463d) goto L16;
        r3[211(0xd3, float:2.96E-43)] = true;
        goto L15
    L16:
        r22 = ((r9 + r19.height()) + r21) + r18.height();
        r3[213(0xd5, float:2.98E-43)] = true;
        goto L17
    L8:
        int r23 = r7.intValue();
        r3[201(0xc9, float:2.82E-43)] = true;
        r8 = r12.getResources().getDrawable(r23, null);
        r3[202(0xca, float:2.83E-43)] = true;
        goto L9
    L18:
        if (r15 == false) goto L21;
        r3[216(0xd8, float:3.03E-43)] = true;
        Bounds r110 = new Bounds(r13.h() + r4, r13.j() + r4, r13.i() - r4, r13.f() - r4);
        r3[217(0xd9, float:3.04E-43)] = true;
        return r110;
    L21:
        Bounds r111 = new Bounds(r13.h() + r4, r13.j() + r4, r13.i() - r4, r13.f() - r4);
        r3[218(0xda, float:3.05E-43)] = true;
        return r111;
    }

    public static final Bounds u(Context r27, Bounds r28, List r29, List r30, boolean r31) {
        List r3 = r30;
        boolean[] r4 = a();
        Context r5 = r27;
        Intrinsics.h(r5, "context");
        Intrinsics.h(r28, "currentBounds");
        Intrinsics.h(r29, "labelsProperties");
        Intrinsics.h(r3, "slicesProperties");
        boolean r6 = true;
        r4[141(0x8d, float:1.98E-43)] = true;
        float r8 = 2.0f;
        Coordinates r7 = new Coordinates((r28.i() + r28.h()) / 2.0f, (r28.f() + r28.j()) / 2.0f);
        r4[142(0x8e, float:1.99E-43)] = true;
        float r9 = r28.k() / 2.0f;
        r4[143(0x8f, float:2.0E-43)] = true;
        Iterator r10 = r29.iterator();
        r4[144(0x90, float:2.02E-43)] = true;
        int r11 = 0;
        float r12 = 0.0f;
        float r13 = 0.0f;
        float r14 = 0.0f;
        float r15 = 0.0f;
    L4:
        if (r10.hasNext() == false) goto L26;
        int r16 = r11 + 1;
        LabelProperties r17 = (LabelProperties) r10.next();
        r4[145(0x91, float:2.03E-43)] = r6;
        boolean r18 = r6;
        float r19 = r8;
        float r20 = s(((SliceProperties) r3.get(r11)).f(), ((SliceProperties) r3.get(r11)).d(), ((SliceProperties) r3.get(r11)).c());
        r4[146(0x92, float:2.05E-43)] = r18;
        Paint r21 = f85769c;
        H(r21, r17.k(), r17.b(), r17.c(), 0.0f, 16, null);
        r4[147(0x93, float:2.06E-43)] = r18;
        Integer r110 = r17.d();
        Drawable r22 = null;
        if (r110 != null) goto L8;
        r4[148(0x94, float:2.07E-43)] = r18;
    L9:
        float r23 = r17.i();
        r4[151(0x97, float:2.12E-43)] = r18;
        PieChart.IconPlacement r111 = r17.g();
        r4[152(0x98, float:2.13E-43)] = r18;
        boolean[] r112 = r4;
        float r24 = r17.f();
        r112[153(0x99, float:2.14E-43)] = r18;
        float r25 = r17.e();
        r112[154(0x9a, float:2.16E-43)] = r18;
        RectF r26 = l(r22, r25);
        r112[155(0x9b, float:2.17E-43)] = r18;
        RectF r32 = o(r17.l(), r21);
        r112[156(0x9c, float:2.19E-43)] = r18;
        RectF r33 = n(r32, r26, r24, r111);
        r112[157(0x9d, float:2.2E-43)] = r18;
        RectF r34 = c(r33, r20, r7, r9, r23);
        r112[158(0x9e, float:2.21E-43)] = r18;
        float r35 = (float) Math.sin(ExtensionsKt.b(r20));
        r112[159(0x9f, float:2.23E-43)] = r18;
        float r36 = Math.abs((r35 * r34.width()) * 0.6f);
        r112[160(0xa0, float:2.24E-43)] = r18;
        float r37 = (float) Math.cos(ExtensionsKt.b(r20));
        r112[161(0xa1, float:2.26E-43)] = r18;
        float r38 = Math.abs((r37 * r34.height()) * 0.6f);
        r112[162(0xa2, float:2.27E-43)] = r18;
        float r39 = r28.h() - (r34.left - r36);
        r112[163(0xa3, float:2.28E-43)] = r18;
        if (r33.width() != 0.0f) goto L12;
        r112[164(0xa4, float:2.3E-43)] = r18;
        r112[167(0xa7, float:2.34E-43)] = r18;
        r39 = 0.0f;
    L13:
        r12 = Math.max(r12, r39);
        r112[168(0xa8, float:2.35E-43)] = r18;
        float r40 = r28.j() - (r34.top - r38);
        r112[169(0xa9, float:2.37E-43)] = r18;
        if (r33.height() != 0.0f) goto L16;
        r112[170(0xaa, float:2.38E-43)] = r18;
        r112[173(0xad, float:2.42E-43)] = r18;
        r40 = 0.0f;
    L17:
        r14 = Math.max(r14, r40);
        r112[174(0xae, float:2.44E-43)] = r18;
        float r41 = (r34.right + r36) - r28.i();
        r112[175(0xaf, float:2.45E-43)] = r18;
        if (r33.width() != 0.0f) goto L20;
        r112[176(0xb0, float:2.47E-43)] = r18;
        r112[179(0xb3, float:2.51E-43)] = r18;
        r41 = 0.0f;
    L21:
        r13 = Math.max(r13, r41);
        r112[180(0xb4, float:2.52E-43)] = r18;
        float r42 = (r34.bottom + r38) - r28.f();
        r112[181(0xb5, float:2.54E-43)] = r18;
        if (r33.height() != 0.0f) goto L24;
        r112[182(0xb6, float:2.55E-43)] = r18;
        r112[185(0xb9, float:2.59E-43)] = r18;
        r42 = 0.0f;
    L25:
        r15 = Math.max(r15, r42);
        r112[186(0xba, float:2.6E-43)] = r18;
        r5 = r27;
        r3 = r30;
        r11 = r16;
        r4 = r112;
        r6 = r18;
        r8 = r19;
        goto L4
    L24:
        r112[183(0xb7, float:2.56E-43)] = r18;
        r112[184(0xb8, float:2.58E-43)] = r18;
        goto L25
    L20:
        r112[177(0xb1, float:2.48E-43)] = r18;
        r112[178(0xb2, float:2.5E-43)] = r18;
        goto L21
    L16:
        r112[171(0xab, float:2.4E-43)] = r18;
        r112[172(0xac, float:2.41E-43)] = r18;
        goto L17
    L12:
        r112[165(0xa5, float:2.31E-43)] = r18;
        r112[166(0xa6, float:2.33E-43)] = r18;
        goto L13
    L8:
        int r113 = r110.intValue();
        r4[149(0x95, float:2.09E-43)] = r18;
        r22 = r5.getResources().getDrawable(r113, null);
        r4[150(0x96, float:2.1E-43)] = r18;
        goto L9
    L26:
        boolean[] r114 = r4;
        boolean r115 = r6;
        float r116 = r8;
        if (r31 == true) goto L29;
        r114[187(0xbb, float:2.62E-43)] = r115;
    L30:
        float r43 = r28.k() - (r12 + r13);
        r114[191(0xbf, float:2.68E-43)] = r115;
        float r44 = r28.g() - (r14 + r15);
        if (r44 <= r43) goto L34;
        float r45 = (r44 - r43) / r116;
        r14 = r14 + r45;
        r15 = r15 + r45;
        r114[192(0xc0, float:2.69E-43)] = r115;
    L37:
        Bounds r46 = new Bounds(r28.h() + r12, r28.j() + r14, r28.i() - r13, r28.f() - r15);
        r114[195(0xc3, float:2.73E-43)] = r115;
        return r46;
    L34:
        if (r43 > r44) goto L36;
        r114[193(0xc1, float:2.7E-43)] = r115;
        goto L37
    L36:
        float r47 = (r43 - r44) / r116;
        r12 = r12 + r47;
        r13 = r13 + r47;
        r114[194(0xc2, float:2.72E-43)] = r115;
        goto L37
    L29:
        r114[188(0xbc, float:2.63E-43)] = r115;
        r12 = Math.max(r12, r13);
        r114[189(0xbd, float:2.65E-43)] = r115;
        r14 = Math.max(r14, r15);
        r114[190(0xbe, float:2.66E-43)] = r115;
        r13 = r12;
        r15 = r14;
        goto L30
    }

    public static final float v(float r3, float r4) {
        boolean[] r5 = a();
        float r6 = Math.min(r3, r4) / 2.0f;
        r5[6] = true;
        return r6;
    }

    private static final float w(float r3, PieChart.DrawDirection r4) {
        boolean[] r5 = a();
        float r6 = r3 * 360;
        if (r4 != PieChart.DrawDirection.f85447a) goto L5;
        r5[232(0xe8, float:3.25E-43)] = true;
    L6:
        r5[234(0xea, float:3.28E-43)] = true;
        return r6;
    L5:
        r6 = -r6;
        r5[233(0xe9, float:3.27E-43)] = true;
        goto L6
    }

    private static final Size x(String r5, Paint r6) {
        boolean[] r3 = a();
        float r7 = r6.measureText(r5);
        r3[219(0xdb, float:3.07E-43)] = true;
        float r4 = r6.descent() - r6.ascent();
        if ((r7 * r4) != 0.0f) goto L5;
        r3[220(0xdc, float:3.08E-43)] = true;
        boolean r8 = true;
    L6:
        r3[222(0xde, float:3.11E-43)] = true;
        if (r8 == false) goto L9;
        Size r9 = new Size(0.0f, 0.0f);
        r3[223(0xdf, float:3.12E-43)] = true;
    L10:
        r3[225(0xe1, float:3.15E-43)] = true;
        return r9;
    L9:
        Size r10 = new Size(r7, r4);
        r3[224(0xe0, float:3.14E-43)] = true;
        r9 = r10;
        goto L10
    L5:
        r3[221(0xdd, float:3.1E-43)] = true;
        r8 = false;
        goto L6
    }

    public static final Pair y(int r3, int r4) {
        boolean[] r5 = a();
        View.MeasureSpec.getMode(r3);
        r5[0] = true;
        View.MeasureSpec.getMode(r4);
        r5[1] = true;
        int r6 = View.MeasureSpec.getSize(r3);
        r5[2] = true;
        int r7 = View.MeasureSpec.getSize(r4);
        r5[3] = true;
        int r8 = Math.min(r6, r7);
        r5[4] = true;
        Pair r9 = new Pair(Integer.valueOf(r8), Integer.valueOf(r8));
        r5[5] = true;
        return r9;
    }

    private static final float z(float r13, float r14, float r15) {
        boolean[] r3 = a();
        r3[334(0x14e, float:4.68E-43)] = true;
        double r4 = r13;
        float r16 = (float) Math.sin(r4);
        r3[335(0x14f, float:4.7E-43)] = true;
        float r5 = (-2) + (r16 * r15);
        float r17 = (float) Math.cos(r4);
        r3[336(0x150, float:4.71E-43)] = true;
        float r6 = 4;
        double r9 = 2;
        float r7 = (float) Math.pow(r15, r9);
        r3[337(0x151, float:4.72E-43)] = true;
        float r8 = (2 * r15) * r14;
        float r18 = (float) Math.tan(r4);
        r3[338(0x152, float:4.74E-43)] = true;
        float r10 = (r6 - r7) + (r8 * r18);
        float r19 = (float) Math.pow(r14, r9);
        r3[339(0x153, float:4.75E-43)] = true;
        float r11 = (float) Math.tan(r4);
        r3[340(0x154, float:4.76E-43)] = true;
        float r12 = (float) Math.pow(r11, r9);
        r3[341(0x155, float:4.78E-43)] = true;
        float r20 = (r5 + (r17 * (r14 + ((float) Math.sqrt(r10 - ((r19 - r6) * r12)))))) * 0.5f;
        r3[342(0x156, float:4.79E-43)] = true;
        return r20;
    }
}
