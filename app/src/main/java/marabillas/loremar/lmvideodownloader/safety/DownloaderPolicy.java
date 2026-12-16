package marabillas.loremar.lmvideodownloader.safety;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.FacebookSdk;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.tiktok.util.UrlConst;
import cz.msebera.android.httpclient.message.TokenParser;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.concurrent.ThreadsKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001CB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u0015\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0013J\u000f\u0010\u0016\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0018\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0019\u0010\u0017J\u0019\u0010\u001b\u001a\u00020\r2\b\u0010\u001a\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001d\u001a\u00020\r2\b\u0010\u001a\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\u001d\u0010\u001cJ#\u0010 \u001a\u00020\r2\b\u0010\u001e\u001a\u0004\u0018\u00010\t2\b\u0010\u001f\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b \u0010!J#\u0010\"\u001a\u00020\r2\b\u0010\u001e\u001a\u0004\u0018\u00010\t2\b\u0010\u001f\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\"\u0010!J\u0019\u0010#\u001a\u00020\r2\b\u0010\u001e\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b#\u0010\u001cJ\u001b\u0010$\u001a\u0004\u0018\u00010\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b$\u0010\fJ%\u0010'\u001a\u00020\r2\u0006\u0010%\u001a\u00020\t2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\t0\u0011H\u0002¢\u0006\u0004\b'\u0010(J\u0019\u0010*\u001a\u0004\u0018\u00010\t2\u0006\u0010)\u001a\u00020\tH\u0002¢\u0006\u0004\b*\u0010\fJ\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00020\t0\u00112\u0006\u0010+\u001a\u00020\tH\u0002¢\u0006\u0004\b,\u0010-R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\t0\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\t0\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010/R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\t0\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010/R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\t0\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010/R\u0014\u00107\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u00106R\u001c\u00108\u001a\b\u0012\u0004\u0012\u00020\t0\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010/R\u0014\u0010;\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010:R\u0014\u0010<\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010:R\u0014\u0010>\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010:R\u0014\u0010B\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010A¨\u0006D"}, d2 = {"Lmarabillas/loremar/lmvideodownloader/safety/DownloaderPolicy;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Landroid/content/Context;)V", "", "key", "v", "(Ljava/lang/String;)Ljava/lang/String;", "", "default", "w", "(Ljava/lang/String;Z)Z", "", "e", "()Ljava/util/Set;", "f", "d", CmcdData.STREAMING_FORMAT_SS, "()Z", CampaignEx.JSON_KEY_AD_Q, "o", "url", "p", "(Ljava/lang/String;)Z", CmcdData.STREAM_TYPE_LIVE, "pageUrl", "mediaUrl", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/lang/String;Ljava/lang/String;)Z", "n", "r", CmcdData.STREAMING_FORMAT_HLS, "host", "set", "t", "(Ljava/lang/String;Ljava/util/Set;)Z", "line", "u", "csv", "g", "(Ljava/lang/String;)Ljava/util/Set;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/Set;", "ALWAYS_OPEN_PAGES", "c", "DEFAULT_ALLOWED_DOWNLOAD", "DEFAULT_BLOCKED", "DEFAULT_ADULT_KEYWORDS", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "initStarted", "bundledAdultDomains", "Lmarabillas/loremar/lmvideodownloader/safety/DownloaderPolicy$ListCache;", "Lmarabillas/loremar/lmvideodownloader/safety/DownloaderPolicy$ListCache;", "allowedCache", "blockedCache", "j", "keywordCache", "Lkotlin/text/Regex;", CampaignEx.JSON_KEY_AD_K, "Lkotlin/text/Regex;", "WHITESPACE", "ListCache", "videoDownloader_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class DownloaderPolicy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final DownloaderPolicy f95998a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set f95999b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Set f96000c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Set f96001d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Set f96002e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final AtomicBoolean f96003f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile Set f96004g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final ListCache f96005h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final ListCache f96006i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final ListCache f96007j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Regex f96008k = null;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\nR\u0018\u0010\r\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\n¨\u0006\u0010"}, d2 = {"Lmarabillas/loremar/lmvideodownloader/safety/DownloaderPolicy$ListCache;", "", "", "", "default", "<init>", "(Ljava/util/Set;)V", "rcValue", "a", "(Ljava/lang/String;)Ljava/util/Set;", "Ljava/util/Set;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "raw", "c", "parsed", "videoDownloader_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class ListCache {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Set f96009a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile String f96010b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private volatile Set f96011c;

        public ListCache(Set r3) {
            Intrinsics.h(r3, "default");
            this.f96009a = r3;
            this.f96011c = r3;
        }

        public final Set a(String r3) {
            Intrinsics.h(r3, "rcValue");
            if (StringsKt.w0(r3) == false) goto L7;
            return this.f96009a;
        L7:
            if (Intrinsics.c(r3, this.f96010b) == true) goto L13;
            Set r4 = DownloaderPolicy.c(DownloaderPolicy.f95998a, r3);
            if (r4.isEmpty() == false) goto L11;
            r4 = this.f96009a;
        L11:
            this.f96011c = r4;
            this.f96010b = r3;
        L13:
            return this.f96011c;
        }
    }

    static {
        f95998a = new DownloaderPolicy();
        f95999b = SetsKt.d("play.google.com");
        Set r3 = SetsKt.j(new String[]{FacebookSdk.FACEBOOK_COM, "fb.watch", FacebookSdk.INSTAGRAM_COM, "twitter.com", "x.com", "tiktok.com", "snapchat.com", "pinterest.com", "reddit.com", "9gag.com", "vimeo.com", "dailymotion.com", "pexels.com", "pixabay.com", "mixkit.co", "coverr.co", "wikimedia.org"});
        f96000c = r3;
        Set r4 = SetsKt.j(new String[]{"youtube.com", "youtu.be", "youtube-nocookie.com", "googlevideo.com", "netflix.com", "primevideo.com", "hotstar.com", "jiocinema.com", "sonyliv.com", "zee5.com", "mxplayer.in", "voot.com"});
        f96001d = r4;
        Set r5 = SetsKt.j(new String[]{"porn", "xxx", "xvideo", "xnxx", "xhamster", "hentai", "nsfw", "redtube", "youporn", "brazzers", "onlyfans", "chaturbate", "camgirl", "spankbang", "eporner", "tube8", "desi49", "fsiblog", "masa49", "antarvasna"});
        f96002e = r5;
        f96003f = new AtomicBoolean(false);
        f96004g = SetsKt.e();
        f96005h = new ListCache(r3);
        f96006i = new ListCache(r4);
        f96007j = new ListCache(r5);
        f96008k = new Regex("\\s+");
    }

    private DownloaderPolicy() {
    }

    public static /* synthetic */ Unit a(Context r3) {
        return j(r3);
    }

    public static /* synthetic */ String b(String r3) {
        return k(r3);
    }

    public static final /* synthetic */ Set c(DownloaderPolicy r3, String r4) {
        return r3.g(r4);
    }

    private final Set d() {
        return f96007j.a(v("browser_adult_keywords"));
    }

    private final Set e() {
        return f96005h.a(v("downloader_allowed_domains"));
    }

    private final Set f() {
        return f96006i.a(v("browser_blocked_domains"));
    }

    private final Set g(String r8) {
        List r9 = StringsKt.Y0(r8, new char[]{',', '\n', TokenParser.SP}, false, 0, 6, null);
        ArrayList r3 = new ArrayList(CollectionsKt.y(r9, 10));
        Iterator r10 = r9.iterator();
    L4:
        if (r10.hasNext() == false) goto L6;
        String r4 = StringsKt.x1((String) r10.next()).toString().toLowerCase(Locale.ROOT);
        Intrinsics.g(r4, "toLowerCase(...)");
        r3.add(StringsKt.A1(StringsKt.O0(StringsKt.O0(StringsKt.O0(r4, UrlConst.HTTPS), "http://"), "www."), new char[]{'/'}));
        goto L4
    L6:
        ArrayList r11 = new ArrayList();
        Iterator r5 = r3.iterator();
    L8:
        if (r5.hasNext() == false) goto L13;
        Object r6 = r5.next();
        if (((String) r6).length() <= 0) goto L8;
        r11.add(r6);
        goto L8
    L13:
        return CollectionsKt.o1(r11);
    }

    public static final String h(String r4) {
        if (r4 != null) goto L24;
    L22:
        return null;
    L24:
        if (StringsKt.w0(r4) == true) goto L22;
        if (StringsKt.g0(r4, "://", false, 2, null) == true) goto L11;
        r4 = UrlConst.HTTPS + r4;     // Catch: Throwable -> L23
    L11:
        String r5 = Uri.parse(r4).getHost();     // Catch: Throwable -> L23
        if (r5 == null) goto L22;
        String r6 = r5.toLowerCase(Locale.ROOT);     // Catch: Throwable -> L23
        Intrinsics.g(r6, "toLowerCase(...)");     // Catch: Throwable -> L23
        if (r6 == null) goto L22;
        String r7 = StringsKt.A1(r6, new char[]{'.'});     // Catch: Throwable -> L23
        if (r7 == null) goto L22;
        String r8 = StringsKt.O0(r7, "www.");     // Catch: Throwable -> L23
        if (r8 == null) goto L22;
        if (r8.length() <= 0) goto L22;
        return r8;
    }

    public static final void i(Context r8) {
        if (r8 != null) goto L4;
        return;
    L4:
        if (f96003f.compareAndSet(false, true) == false) goto L14;
        final Context r9 = r8.getApplicationContext();     // Catch: Throwable -> L8
        ThreadsKt.b(false, true, null, "adult-list-loader", 0, new a(r9), 21, null);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        Log.e("BrowserPolicy", "init failed", th);
        return;
    }

    private static final Unit j(Context r3) {
        InputStream r4 = r3.getAssets().open("adult_domains.txt");     // Catch: Throwable -> L12
        Intrinsics.g(r4, "open(...)");     // Catch: Throwable -> L12
        BufferedReader r5 = new BufferedReader(new InputStreamReader(r4, Charsets.f90872b), 8192);     // Catch: Throwable -> L12
        Set r6 = SequencesKt.U(SequencesKt.M(TextStreamsKt.d(r5), new b()));     // Catch: Throwable -> L7
    L5:
        CloseableKt.a(r5, null);     // Catch: Throwable -> L12
    L13:
        f96004g = r6;
        return Unit.f86163a;
    L7:
        th = move-exception;
        throw th;     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        CloseableKt.a(r5, th);     // Catch: Throwable -> L12
        throw th;     // Catch: Throwable -> L12
    L12:
        r6 = SetsKt.e();
        goto L13
    }

    private static final String k(String r3) {
        Intrinsics.h(r3, "it");
        return f95998a.u(r3);
    }

    public static final boolean l(String r6) {
        String r7 = h(r6);     // Catch: Throwable -> L17
        if (r7 != null) goto L6;
        return false;
    L6:
        DownloaderPolicy r3 = f95998a;     // Catch: Throwable -> L17
        if (r3.t(r7, r3.f()) == false) goto L10;
        return true;
    L10:
        if (r3.t(r7, f96004g) == false) goto L12;
        return true;
    L12:
        Set r4 = r3.d();     // Catch: Throwable -> L17
        if ((r4 instanceof Collection) == true) goto L15;
    L19:
        Iterator r5 = r4.iterator();     // Catch: Throwable -> L17
    L20:
        if (r5.hasNext() == false) goto L25;
        if (StringsKt.g0(r7, (String) r5.next(), false, 2, null) == false) goto L20;
        return true;
    L25:
        return false;
    L15:
        if (r4.isEmpty() == false) goto L19;
        return false;
    L17:
        th = move-exception;
        Log.e("BrowserPolicy", "isBlocked failed", th);
        return false;
    }

    public static final boolean m(String r3, String r4) {
        if (l(r3) == false) goto L5;
        return true;
    L5:
        if (l(r4) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public static final boolean n(String r3, String r4) {
    L9:
        th = move-exception;
        Log.e("BrowserPolicy", "isDownloadAllowed failed", th);
        return false;
    L4:
        if (m(r3, r4) == false) goto L6;
        return false;
    L6:
        String r5 = h(r3);     // Catch: Throwable -> L9
        if (r5 != null) goto L11;
        r5 = h(r4);     // Catch: Throwable -> L9
    L11:
        if (r5 == null) goto L16;
        DownloaderPolicy r6 = f95998a;     // Catch: Throwable -> L9
        if (r6.t(r5, r6.e()) == false) goto L16;
        return true;
    L16:
        return false;
    }

    public static final boolean o() {
        return f95998a.w("browser_only_allowed_sites", false);
    }

    public static final boolean p(String r4) {
    L16:
        th = move-exception;
        Log.e("BrowserPolicy", "isPageBlocked failed", th);
        return false;
    L4:
        if (l(r4) == false) goto L7;
        return true;
    L7:
        if (o() == true) goto L9;
        return false;
    L9:
        String r5 = h(r4);     // Catch: Throwable -> L16
        if (r5 == null) goto L18;
        DownloaderPolicy r3 = f95998a;     // Catch: Throwable -> L16
        if (r3.t(r5, r3.e()) == true) goto L18;
        if (r3.t(r5, f95999b) == true) goto L18;
        return true;
    L18:
        return false;
    }

    public static final boolean q() {
        return f95998a.w("browser_safe_search_enabled", true);
    }

    public static final boolean r(String r3) {
        if (s() == true) goto L5;
        return false;
    L5:
        if (n(r3, r3) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public static final boolean s() {
        return f95998a.w("downloader_scan_enabled", true);
    }

    private final boolean t(String r9, Set r10) {
        if (r10.isEmpty() == false) goto L5;
        return false;
    L5:
        String r3 = r9;
    L7:
        if (r10.contains(r3) == true) goto L8;
        int r11 = StringsKt.s0(r3, '.', 0, false, 6, null);
        if (r11 < 0) goto L12;
        r3 = r3.substring(r11 + 1);
        Intrinsics.g(r3, "substring(...)");
        goto L7
    L12:
        return false;
    L8:
        return true;
    }

    private final String u(String r5) {
        String r6 = StringsKt.x1(StringsKt.q1(r5, '#', null, 2, null)).toString();
        if (r6.length() != 0) goto L5;
        return null;
    L5:
        List r7 = f96008k.o(r6, 0);
        if (r7.size() < 2) goto L9;
        Object r8 = r7.get(1);
    L8:
        String r9 = (String) r8;
        String r10 = r9.toLowerCase(Locale.ROOT);
        Intrinsics.g(r10, "toLowerCase(...)");
        String r11 = StringsKt.O0(r10, "www.");
        if (StringsKt.f0(r11, '.', false, 2, null) == true) goto L13;
    L17:
        return null;
    L13:
        if (Intrinsics.c(r11, "0.0.0.0") == true) goto L17;
        if (Intrinsics.c(r11, "127.0.0.1") == true) goto L17;
        return r11;
    L9:
        r8 = r7.get(0);
        goto L8
    }

    private final String v(String r3) {
        String r4 = FirebaseRemoteConfig.n().r(r3);     // Catch: Throwable -> L4
        Intrinsics.g(r4, "getString(...)");     // Catch: Throwable -> L4
        return StringsKt.x1(r4).toString();
    L4:
        return "";
    }

    private final boolean w(String r3, boolean r4) {
        String r5 = v(r3).toLowerCase(Locale.ROOT);
        Intrinsics.g(r5, "toLowerCase(...)");
        int r6 = r5.hashCode();
        if (r6 == 48) goto L33;
        if (r6 == 49) goto L28;
        if (r6 == 3521) goto L25;
        if (r6 == 119527) goto L22;
        if (r6 == 3569038) goto L19;
        if (r6 == 97196323) goto L16;
    L34:
        return r4;
    L16:
        if (r5.equals("false") == false) goto L34;
        return false;
    L19:
        if (r5.equals("true") == false) goto L34;
        return true;
    L22:
        if (r5.equals("yes") == false) goto L34;
        return true;
    L25:
        if (r5.equals("no") == false) goto L34;
        return false;
    L28:
        if (r5.equals("1") == false) goto L34;
        return true;
    L33:
        if (r5.equals("0") == false) goto L34;
        return false;
    }
}
