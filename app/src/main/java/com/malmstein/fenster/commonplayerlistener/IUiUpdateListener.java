package com.malmstein.fenster.commonplayerlistener;

import android.graphics.Bitmap;
import android.view.MotionEvent;
import android.widget.SeekBar;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.common.VideoSize;
import com.google.android.gms.ads.RequestConfiguration;
import com.malmstein.fenster.VideoFilter;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00022\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H&¢\u0006\u0004\b\u000f\u0010\bJ\u000f\u0010\u0010\u001a\u00020\u0004H&¢\u0006\u0004\b\u0010\u0010\bJ\u001f\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\fH&¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0002H&¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010\"\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001fH\u0016¢\u0006\u0004\b\"\u0010#J'\u0010'\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020\u001f2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0004H\u0016¢\u0006\u0004\b+\u0010\bJ\u0017\u0010-\u001a\u00020\u00042\u0006\u0010,\u001a\u00020%H&¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020\u00042\u0006\u0010/\u001a\u00020\u0011H&¢\u0006\u0004\b0\u0010\u001cJ\u000f\u00101\u001a\u00020\u0004H&¢\u0006\u0004\b1\u0010\bJ#\u00105\u001a\u00020\u00042\b\u00102\u001a\u0004\u0018\u00010\u00022\b\u00104\u001a\u0004\u0018\u000103H&¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0004H&¢\u0006\u0004\b7\u0010\bJ\u0017\u00109\u001a\u00020\u00042\u0006\u00108\u001a\u00020\fH&¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u0004H&¢\u0006\u0004\b;\u0010\bJ\u000f\u0010<\u001a\u00020\u0004H&¢\u0006\u0004\b<\u0010\bJ\u001f\u0010?\u001a\u00020\u00042\u0006\u0010=\u001a\u00020%2\u0006\u0010>\u001a\u00020\u0011H&¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\u0004H&¢\u0006\u0004\bA\u0010\bJ\u0017\u0010C\u001a\u00020\u00042\u0006\u0010B\u001a\u00020\fH&¢\u0006\u0004\bC\u0010:J\u000f\u0010D\u001a\u00020\u0004H&¢\u0006\u0004\bD\u0010\bJ\u000f\u0010E\u001a\u00020\u0004H&¢\u0006\u0004\bE\u0010\bJ\u000f\u0010F\u001a\u00020\u0004H\u0016¢\u0006\u0004\bF\u0010\bJ\u0017\u0010H\u001a\u00020\u00042\u0006\u0010G\u001a\u00020\u0011H&¢\u0006\u0004\bH\u0010\u001cJ\u000f\u0010I\u001a\u00020\u0004H&¢\u0006\u0004\bI\u0010\bJ\u000f\u0010J\u001a\u00020\u0004H&¢\u0006\u0004\bJ\u0010\bJ\u0017\u0010L\u001a\u00020\u00042\u0006\u0010K\u001a\u00020\u0011H&¢\u0006\u0004\bL\u0010\u001cJ\u0017\u0010N\u001a\u00020\u00042\u0006\u0010M\u001a\u00020\u001fH&¢\u0006\u0004\bN\u0010OJ\u0017\u0010Q\u001a\u00020\u00042\u0006\u0010P\u001a\u00020\fH&¢\u0006\u0004\bQ\u0010:J\u000f\u0010R\u001a\u00020\u0004H&¢\u0006\u0004\bR\u0010\bJ\u001f\u0010U\u001a\u00020\u00042\u0006\u0010S\u001a\u00020\f2\u0006\u0010T\u001a\u00020\u0011H&¢\u0006\u0004\bU\u0010VJ\u0017\u0010W\u001a\u00020\u00042\u0006\u0010/\u001a\u00020\u0011H&¢\u0006\u0004\bW\u0010\u001cJ\u000f\u0010X\u001a\u00020\u0004H&¢\u0006\u0004\bX\u0010\bJ\u000f\u0010Y\u001a\u00020\u0004H&¢\u0006\u0004\bY\u0010\bJ\u000f\u0010Z\u001a\u00020\u0004H&¢\u0006\u0004\bZ\u0010\bJ\u000f\u0010[\u001a\u00020\u0004H&¢\u0006\u0004\b[\u0010\bJ\u000f\u0010\\\u001a\u00020\u0004H&¢\u0006\u0004\b\\\u0010\bJ\u000f\u0010]\u001a\u00020\fH&¢\u0006\u0004\b]\u0010^J\u000f\u0010_\u001a\u00020\u0004H&¢\u0006\u0004\b_\u0010\bJ\u000f\u0010`\u001a\u00020\u0004H&¢\u0006\u0004\b`\u0010\bJ\u0019\u0010b\u001a\u00020\u00042\b\u0010N\u001a\u0004\u0018\u00010aH&¢\u0006\u0004\bb\u0010cJ\u000f\u0010d\u001a\u00020\u0004H&¢\u0006\u0004\bd\u0010\bJ\u000f\u0010e\u001a\u00020\fH\u0016¢\u0006\u0004\be\u0010^J\u000f\u0010f\u001a\u00020\u0004H&¢\u0006\u0004\bf\u0010\bJ\u000f\u0010g\u001a\u00020\u0004H&¢\u0006\u0004\bg\u0010\bJ\u000f\u0010h\u001a\u00020\u0004H&¢\u0006\u0004\bh\u0010\bJ\u000f\u0010i\u001a\u00020\u0004H&¢\u0006\u0004\bi\u0010\bJ\u000f\u0010j\u001a\u00020\u0004H&¢\u0006\u0004\bj\u0010\bJ\u000f\u0010k\u001a\u00020\u0004H&¢\u0006\u0004\bk\u0010\bJ\u000f\u0010l\u001a\u00020\u0004H&¢\u0006\u0004\bl\u0010\bJ\u000f\u0010n\u001a\u00020mH&¢\u0006\u0004\bn\u0010oJ\u000f\u0010p\u001a\u00020\fH&¢\u0006\u0004\bp\u0010^J\u000f\u0010q\u001a\u00020\u0004H&¢\u0006\u0004\bq\u0010\bJ\u0017\u0010t\u001a\u00020\u00042\u0006\u0010s\u001a\u00020rH&¢\u0006\u0004\bt\u0010uJ\u0011\u0010v\u001a\u0004\u0018\u00010\u001fH&¢\u0006\u0004\bv\u0010wJ\u000f\u0010x\u001a\u00020\fH&¢\u0006\u0004\bx\u0010^J\u000f\u0010y\u001a\u00020\fH&¢\u0006\u0004\by\u0010^J\u000f\u0010z\u001a\u00020\u0004H&¢\u0006\u0004\bz\u0010\bJ\u000f\u0010{\u001a\u00020\u0004H&¢\u0006\u0004\b{\u0010\bJ\u000f\u0010|\u001a\u00020\u0004H&¢\u0006\u0004\b|\u0010\bJ\u000f\u0010}\u001a\u00020\u0004H\u0016¢\u0006\u0004\b}\u0010\b¨\u0006~"}, d2 = {"Lcom/malmstein/fenster/commonplayerlistener/IUiUpdateListener;", "", "", "title", "", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "(Ljava/lang/String;)V", "e4", "()V", "point", "Lkotlin/Function0;", "proceed", "", "g", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "f0", "", "REPEAT_OPTION", "mLoopMode", "O1", "(IZ)V", "seekTime", "totalTime", "i4", "(Ljava/lang/String;Ljava/lang/String;)V", "percent", "M2", "(I)V", "Landroid/widget/SeekBar;", "seekBar", "", "currentPositionMs", "durationMs", "g2", "(Landroid/widget/SeekBar;JJ)V", "targetPositionMs", "", "fraction", "E1", "(Landroid/widget/SeekBar;JF)V", "J3", "(Landroid/widget/SeekBar;)V", "j4", "distance", "K2", "(F)V", "visibility", "Z1", "C3", "path", "Landroid/graphics/Bitmap;", "bitmap", "n4", "(Ljava/lang/String;Landroid/graphics/Bitmap;)V", CampaignEx.JSON_KEY_AD_Q, "isActive", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(Z)V", "R3", "I", "volumePercent", "mGestureDownVolume", "T1", "(FI)V", "l0", "lockedScreen", "K3", "R2", "z0", "h1", "rotationMode", "N1", "C1", "p3", "currentVideoPosition", "e1", "resumePosition", "e", "(J)V", "netWorkStream", "T3", "Y0", "isForward", "skipTime", "z1", "(ZI)V", "c1", "Y", "d4", "c0", "P3", "U3", "A0", "()Z", "t3", "D3", "Landroid/view/MotionEvent;", "I0", "(Landroid/view/MotionEvent;)V", "s1", "s0", "p0", "X3", "B1", "h4", "G1", "M0", "Z0", "Lcom/malmstein/fenster/VideoFilter;", "getFilter", "()Lcom/malmstein/fenster/VideoFilter;", "p1", "U1", "Landroidx/media3/common/VideoSize;", "videoSize", "l1", "(Landroidx/media3/common/VideoSize;)V", "getDuration", "()Ljava/lang/Long;", "d1", "a0", "U", "trim", "a3", "H0", "texture_library_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface IUiUpdateListener {

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    boolean A0();

    void B1();

    void C1();

    void C3();

    void D3();

    void E1(SeekBar r3, long r4, float r5);

    void G(boolean r3);

    void G1();

    void H0();

    void I();

    void I0(MotionEvent r3);

    void J3(SeekBar r3);

    void K2(float r3);

    void K3(boolean r3);

    void M0();

    void M2(int r3);

    void N1(int r3);

    void O1(int r3, boolean r4);

    void P3();

    void R2();

    void R3();

    void T1(float r3, int r4);

    void T3(boolean r3);

    void U();

    void U1();

    void U3();

    void V(String r3);

    void X3();

    void Y();

    void Y0();

    void Z0();

    void Z1(int r3);

    boolean a0();

    void a3();

    void b();

    void c0();

    void c1(int r3);

    boolean d1();

    void d4();

    void e(long r3);

    void e1(int r3);

    void e4();

    void f0();

    boolean g(String r3, Function0 r4);

    void g2(SeekBar r3, long r4, long r5);

    Long getDuration();

    VideoFilter getFilter();

    void h1();

    void h4();

    void i4(String r3, String r4);

    void j4();

    void l0();

    void l1(VideoSize r3);

    void n4(String r3, Bitmap r4);

    void p0();

    boolean p1();

    void p3();

    void q();

    boolean s0();

    void s1();

    void t3();

    void trim();

    void z0();

    void z1(boolean r3, int r4);
}
