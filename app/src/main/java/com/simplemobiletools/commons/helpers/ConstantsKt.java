package com.simplemobiletools.commons.helpers;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import androidx.core.content.res.ResourcesCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.cast.HlsSegmentFormat;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.simplemobiletools.commons.R;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import w1.a;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u001d\n\u0002\u0010\u0011\n\u0002\b\t\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u001b\u0010\u0006\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a\r\u0010\b\u001a\u00020\u0000¢\u0006\u0004\b\b\u0010\u0002\u001a\r\u0010\t\u001a\u00020\u0000¢\u0006\u0004\b\t\u0010\u0002\u001a\r\u0010\n\u001a\u00020\u0000¢\u0006\u0004\b\n\u0010\u0002\u001a9\u0010\u0011\u001a\u00020\r2\"\u0010\u000f\u001a\u001e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bj\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r`\u000e2\u0006\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012\u001a5\u0010\u0018\u001a\"\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0015j\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u0016`\u00172\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001f\u0010\u001b\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u001b\u0010\u001c\"\u0017\u0010\"\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\"\u0010'\u001a\u00020\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010#\u001a\u0004\b$\u0010\u0002\"\u0004\b%\u0010&\"\"\u0010/\u001a\u00020(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.\"\"\u00103\u001a\u00020(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010*\u001a\u0004\b1\u0010,\"\u0004\b2\u0010.\"\"\u00107\u001a\u00020(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010*\u001a\u0004\b5\u0010,\"\u0004\b6\u0010.\"\"\u0010:\u001a\u00020(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u0010*\u001a\u0004\b0\u0010,\"\u0004\b9\u0010.\"\"\u0010=\u001a\u00020(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010*\u001a\u0004\b;\u0010,\"\u0004\b<\u0010.\"\"\u0010B\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010>\u001a\u0004\b8\u0010?\"\u0004\b@\u0010A\"\"\u0010E\u001a\u00020\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010#\u001a\u0004\bC\u0010\u0002\"\u0004\bD\u0010&\"\u0017\u0010I\u001a\b\u0012\u0004\u0012\u00020\f0F8F¢\u0006\u0006\u001a\u0004\bG\u0010H\"\u0017\u0010K\u001a\b\u0012\u0004\u0012\u00020\f0F8F¢\u0006\u0006\u001a\u0004\bJ\u0010H\"\u0017\u0010L\u001a\b\u0012\u0004\u0012\u00020\f0F8F¢\u0006\u0006\u001a\u0004\b4\u0010H\"\u0017\u0010N\u001a\b\u0012\u0004\u0012\u00020\f0F8F¢\u0006\u0006\u001a\u0004\bM\u0010H¨\u0006O"}, d2 = {"", "v", "()Z", "Lkotlin/Function0;", "", "callback", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/jvm/functions/Function0;)V", "t", "u", "w", "Ljava/util/LinkedHashMap;", "", "", "Lkotlin/collections/LinkedHashMap;", "resolutions", "path", "g", "(Ljava/util/LinkedHashMap;Ljava/lang/String;)I", "Landroid/content/Context;", "context", "Ljava/util/HashMap;", "Landroid/graphics/drawable/Drawable;", "Lkotlin/collections/HashMap;", "j", "(Landroid/content/Context;)Ljava/util/HashMap;", "value", CmcdData.STREAMING_FORMAT_HLS, "(ILandroid/content/Context;)Landroid/graphics/drawable/Drawable;", "Lkotlin/text/Regex;", "a", "Lkotlin/text/Regex;", CampaignEx.JSON_KEY_AD_K, "()Lkotlin/text/Regex;", "normalizeRegex", "Z", "r", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Z)V", "isHeaderContentShow", "", "c", "J", CmcdData.STREAM_TYPE_LIVE, "()J", "C", "(J)V", "PHOTOS_CLICK", "d", CampaignEx.JSON_KEY_AD_Q, ExifInterface.LONGITUDE_EAST, "WHATSAPP_CLICK", "e", "o", "D", "VIDEOS_CLICK", "f", "x", "AUDIO_CLICK", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "z", "FILTER_DUPLICATE_CLICK", "Ljava/lang/String;", "()Ljava/lang/String;", "y", "(Ljava/lang/String;)V", "CURRENT_HEADER", CmcdData.STREAMING_FORMAT_SS, "B", "isLongPressClick", "", CmcdData.OBJECT_TYPE_MANIFEST, "()[Ljava/lang/String;", "photoExtensions", "p", "videoExtensions", "audioExtensions", "n", "rawExtensions", "common_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class ConstantsKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Regex f78803a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f78804b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static long f78805c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static long f78806d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static long f78807e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static long f78808f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static long f78809g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static String f78810h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static boolean f78811i;

    static {
        f78803a = new Regex("\\p{InCombiningDiacriticalMarks}+");
        f78810h = "";
    }

    public static final void A(boolean r3) {
        f78804b = r3;
    }

    public static final void B(boolean r3) {
        f78811i = r3;
    }

    public static final void C(long r3) {
        f78805c = r3;
    }

    public static final void D(long r3) {
        f78807e = r3;
    }

    public static final void E(long r3) {
        f78806d = r3;
    }

    public static /* synthetic */ void a(Function0 r3) {
        c(r3);
    }

    public static final void b(final Function0 r3) {
        Intrinsics.h(r3, "callback");
        if (v() == false) goto L6;
        new Thread(new a(r3)).start();
        return;
    L6:
        r3.invoke();
    }

    private static final void c(Function0 r3) {
        r3.invoke();
    }

    public static final long d() {
        return f78808f;
    }

    public static final String[] e() {
        return new String[]{".mp3", ".wav", ".wma", ".ogg", ".m4a", ".opus", ".flac", ".aac"};
    }

    public static final String f() {
        return f78810h;
    }

    public static final int g(LinkedHashMap r3, String r4) {
        Intrinsics.h(r3, "resolutions");
        Intrinsics.h(r4, "path");
        if (r3.size() != 1) goto L9;
        if (r3.containsKey("") == false) goto L9;
        Object r5 = r3.get("");
        Intrinsics.e(r5);
        return ((Number) r5).intValue();
    L9:
        if (r3.containsKey(r4) == false) goto L12;
        Object r6 = r3.get(r4);
        Intrinsics.e(r6);
        return ((Number) r6).intValue();
    L12:
        return 1;
    }

    public static final Drawable h(int r3, Context r4) {
        Intrinsics.h(r4, "context");
        return ResourcesCompat.getDrawable(r4.getResources(), r3, null);
    L5:
        return null;
    }

    public static final long i() {
        return f78809g;
    }

    public static final HashMap j(Context r4) {
        Intrinsics.h(r4, "context");
        HashMap r3 = new HashMap();
        HashMap r5 = new HashMap();
        r5.put("aep", Integer.valueOf(R.drawable.ic_file_aep));
        r5.put("ai", Integer.valueOf(R.drawable.photo_placeholder));
        r5.put("bmp", Integer.valueOf(R.drawable.photo_placeholder));
        r5.put("webp", Integer.valueOf(R.drawable.photo_placeholder));
        r5.put("avi", Integer.valueOf(R.drawable.video_placeholder1));
        r5.put("css", Integer.valueOf(R.drawable.ic_file_css));
        r5.put("csv", Integer.valueOf(R.drawable.ic_file_csv));
        r5.put("dbf", Integer.valueOf(R.drawable.ic_file_dbf));
        r5.put("doc", Integer.valueOf(R.drawable.ic_file_doc));
        r5.put("docx", Integer.valueOf(R.drawable.ic_file_doc));
        r5.put("dwg", Integer.valueOf(R.drawable.ic_file_dwg));
        r5.put("exe", Integer.valueOf(R.drawable.ic_file_exe));
        r5.put("fla", Integer.valueOf(R.drawable.video_placeholder1));
        r5.put("flv", Integer.valueOf(R.drawable.video_placeholder1));
        r5.put("htm", Integer.valueOf(R.drawable.ic_file_html));
        r5.put("html", Integer.valueOf(R.drawable.ic_file_html));
        r5.put("ics", Integer.valueOf(R.drawable.ic_file_ics));
        r5.put("indd", Integer.valueOf(R.drawable.ic_file_indd));
        r5.put("iso", Integer.valueOf(R.drawable.ic_file_iso));
        r5.put("jpg", Integer.valueOf(R.drawable.photo_placeholder));
        r5.put("jpeg", Integer.valueOf(R.drawable.photo_placeholder));
        r5.put("js", Integer.valueOf(R.drawable.ic_file_js));
        r5.put("json", Integer.valueOf(R.drawable.ic_file_json));
        r5.put("m4a", Integer.valueOf(R.drawable.music_placeholder));
        r5.put(HlsSegmentFormat.MP3, Integer.valueOf(R.drawable.music_placeholder));
        r5.put(HlsSegmentFormat.AAC, Integer.valueOf(R.drawable.music_placeholder));
        r5.put("wma", Integer.valueOf(R.drawable.music_placeholder));
        r5.put("mp4", Integer.valueOf(R.drawable.video_placeholder1));
        r5.put("ogg", Integer.valueOf(R.drawable.music_placeholder));
        r5.put("pdf", Integer.valueOf(R.drawable.ic_file_pdf));
        r5.put("plproj", Integer.valueOf(R.drawable.ic_file_plproj));
        r5.put("prproj", Integer.valueOf(R.drawable.ic_file_prproj));
        r5.put("psd", Integer.valueOf(R.drawable.ic_file_psd));
        r5.put("rtf", Integer.valueOf(R.drawable.ic_file_rtf));
        r5.put("sesx", Integer.valueOf(R.drawable.ic_file_sesx));
        r5.put("sql", Integer.valueOf(R.drawable.ic_file_sql));
        r5.put("svg", Integer.valueOf(R.drawable.ic_file_svg));
        r5.put("txt", Integer.valueOf(R.drawable.ic_file_txt));
        r5.put("vcf", Integer.valueOf(R.drawable.ic_file_txt));
        r5.put("wav", Integer.valueOf(R.drawable.music_placeholder));
        r5.put("flac", Integer.valueOf(R.drawable.music_placeholder));
        r5.put("opus", Integer.valueOf(R.drawable.music_placeholder));
        r5.put("wmv", Integer.valueOf(R.drawable.video_placeholder1));
        r5.put("xls", Integer.valueOf(R.drawable.ic_file_xls));
        r5.put("xml", Integer.valueOf(R.drawable.ic_file_xml));
        r5.put("zip", Integer.valueOf(R.drawable.ic_file_zip));
        r5.put("webm", Integer.valueOf(R.drawable.video_placeholder1));
        r5.put("3gp", Integer.valueOf(R.drawable.video_placeholder1));
        r5.put("3gpp", Integer.valueOf(R.drawable.video_placeholder1));
        r5.put("mov", Integer.valueOf(R.drawable.video_placeholder1));
        r5.put("m4v", Integer.valueOf(R.drawable.video_placeholder1));
        Iterator r6 = r5.entrySet().iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        Map.Entry r7 = (Map.Entry) r6.next();
        r3.put((String) r7.getKey(), h(((Number) r7.getValue()).intValue(), r4));
        goto L4
    L6:
        return r3;
    }

    public static final Regex k() {
        return f78803a;
    }

    public static final long l() {
        return f78805c;
    }

    public static final String[] m() {
        return new String[]{".jpg", ".png", ".jpeg", ".bmp", ".webp", ".heic", ".heif"};
    }

    public static final String[] n() {
        return new String[]{".dng", ".orf", ".nef", ".arw", ".rw2", ".cr2", ".cr3"};
    }

    public static final long o() {
        return f78807e;
    }

    public static final String[] p() {
        return new String[]{".mp4", ".mkv", ".webm", ".avi", ".3gp", ".mov", ".m4v", ".3gpp"};
    }

    public static final long q() {
        return f78806d;
    }

    public static final boolean r() {
        return f78804b;
    }

    public static final boolean s() {
        return f78811i;
    }

    public static final boolean t() {
        return true;
    }

    public static final boolean u() {
        return true;
    }

    public static final boolean v() {
        return Intrinsics.c(Looper.myLooper(), Looper.getMainLooper());
    }

    public static final boolean w() {
        if (Build.VERSION.SDK_INT < 30) goto L6;
        return true;
    L6:
        return false;
    }

    public static final void x(long r3) {
        f78808f = r3;
    }

    public static final void y(String r3) {
        Intrinsics.h(r3, "<set-?>");
        f78810h = r3;
    }

    public static final void z(long r3) {
        f78809g = r3;
    }
}
