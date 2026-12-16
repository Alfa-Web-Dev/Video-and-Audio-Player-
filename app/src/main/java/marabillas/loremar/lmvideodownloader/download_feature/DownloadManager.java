package marabillas.loremar.lmvideodownloader.download_feature;

import android.app.IntentService;
import android.content.Context;
import android.content.Intent;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.CookieManager;
import androidx.media3.exoplayer.ExoPlayer;
import com.facebook.GraphResponse;
import com.rocks.themelibrary.FirebaseAnalyticsUtils;
import com.rocks.themelibrary.MemorySizeUtils;
import com.rocks.themelibrary.MyLogsKt;
import com.rocks.themelibrary.R;
import com.rocks.themelibrary.ThemeUtils;
import com.rocks.themelibrary.dbstorage.HiderDatabase;
import com.rocks.themelibrary.dbstorage.HiderDbEntity;
import com.rocks.themelibrary.dbstorage.MediaScanner;
import com.rocks.themelibrary.dbstorage.StorageUtils;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import es.dmoral.toasty.Toasty;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.ref.WeakReference;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import marabillas.loremar.lmvideodownloader.DownloadStartListener;
import marabillas.loremar.lmvideodownloader.LMvdApp;
import marabillas.loremar.lmvideodownloader.browsing_feature.Mp4Muxer;
import marabillas.loremar.lmvideodownloader.download_feature.lists.CompletedVideos;
import marabillas.loremar.lmvideodownloader.download_feature.lists.DownloadQueuesNew;
import marabillas.loremar.lmvideodownloader.safety.DownloaderPolicy;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes7.dex */
public class DownloadManager extends IntentService {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f94968d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static File f94969e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static long f94970f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static long f94971g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static long f94972h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static boolean f94973i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static ByteArrayOutputStream f94974j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static DownloadNotifier f94975k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static String f94976l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static boolean f94977m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static Thread f94978n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static DownloadStartListener f94979o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static volatile long f94980p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static volatile int f94981q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static volatile int f94982r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static volatile boolean f94983s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static volatile boolean f94984t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static boolean f94985u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static OnDownloadFinishedListener f94986v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static WeakReference f94987w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static OnDownloadStopListener f94988x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static OnQueueUpdateListener f94989y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f94990a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f94991b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f94992c;

    public interface OnDownloadFinishedListener {
        void G(File r3, DownloadQueuesNew r4);
    }

    public interface OnDownloadStopListener {
        void d0();
    }

    public interface OnLinkNotFoundListener {
    }

    public interface OnQueueUpdateListener {
        void a();
    }

    public interface onDownloadFailExceptionListener {
        void C0(String r3);
    }

    static {
    }

    public DownloadManager() {
        super("DownloadManager");
        this.f94990a = "null";
        this.f94991b = true;
    }

    public static File A() {
        File r3 = StorageUtils.getPublicDownloadedVideoStorageDir();
        if (r3 != null) goto L5;
    L13:
        File r4 = Environment.getExternalStorageDirectory();
        String r5 = Environment.getExternalStorageState();
        if (r4 != null) goto L16;
    L27:
        File r6 = LMvdApp.n().getExternalFilesDir(null);
        if (r6 != null) goto L30;
    L39:
        r5.getClass();
        byte r7 = -1;
        switch(r5.hashCode()) {
            case -1792139919: goto L83;
            case -1340233281: goto L79;
            case -903566235: goto L75;
            case -284840886: goto L71;
            case 3386958: goto L67;
            case 525888122: goto L63;
            case 1091836000: goto L59;
            case 1203725746: goto L55;
            case 1242932856: goto L51;
            case 1299749220: goto L47;
            case 1536898522: goto L43;
            default: goto L86;
        };
    L86:
        switch(r7) {
            case 0: goto L98;
            case 1: goto L97;
            case 2: goto L96;
            case 3: goto L95;
            case 4: goto L94;
            case 5: goto L93;
            case 6: goto L92;
            case 7: goto L91;
            case 8: goto L90;
            case 9: goto L89;
            case 10: goto L88;
            default: goto L87;
        };
    L87:
        String r8 = "External storage is not available. No reason.";
    L100:
        throw new DownloadFailException(r8);
    L88:
        r8 = "Still checking for external storage.";
        goto L100
    L89:
        r8 = "External storage is mounted but has no write access.";
        goto L100
    L90:
        r8 = "External storage is mounted but for some unknown reason is not available.";
        goto L100
    L91:
        r8 = "External storage was removed without being properly ejected.";
        goto L100
    L92:
        r8 = "External storage does not exist. Probably removed.";
        goto L100
    L93:
        r8 = "External storage is un-mountable.";
        goto L100
    L94:
        r8 = "External storage is blank or has unsupported filesystem.";
        goto L100
    L95:
        r8 = "External storage is not available for some unknown reason.";
        goto L100
    L96:
        r8 = "USB mass storage is turned on. Can not mount external storage.";
        goto L100
    L97:
        r8 = "External storage is not mounted.";
        goto L100
    L98:
        r8 = "External storage is currently being ejected.";
        goto L100
    L43:
        if (r5.equals("checking") == false) goto L86;
        r7 = 10;
        goto L86
    L47:
        if (r5.equals("mounted_ro") == false) goto L86;
        r7 = 9;
        goto L86
    L51:
        if (r5.equals("mounted") == false) goto L86;
        r7 = 8;
        goto L86
    L55:
        if (r5.equals("bad_removal") == false) goto L86;
        r7 = 7;
        goto L86
    L59:
        if (r5.equals("removed") == false) goto L86;
        r7 = 6;
        goto L86
    L63:
        if (r5.equals("unmountable") == false) goto L86;
        r7 = 5;
        goto L86
    L67:
        if (r5.equals("nofs") == false) goto L86;
        r7 = 4;
        goto L86
    L71:
        if (r5.equals("unknown") == false) goto L86;
        r7 = 3;
        goto L86
    L75:
        if (r5.equals("shared") == false) goto L86;
        r7 = 2;
        goto L86
    L79:
        if (r5.equals("unmounted") == false) goto L86;
        r7 = 1;
        goto L86
    L83:
        if (r5.equals("ejecting") == false) goto L86;
        r7 = 0;
        goto L86
    L30:
        if (r6.exists() == true) goto L36;
        if (r6.mkdir() == true) goto L36;
        if (r6.createNewFile() == false) goto L39;
    L36:
        if (r6.canWrite() == false) goto L39;
        return new File(r6, "Rocks Download");
    L16:
        if (r4.exists() == true) goto L22;
        if (r4.mkdir() == true) goto L22;
        if (r4.createNewFile() == false) goto L27;
    L22:
        if (r4.canWrite() == false) goto L27;
        if (r5.equals("mounted") == false) goto L27;
        return new File(r4, "Download");
    L5:
        if (r3.exists() == true) goto L11;
        if (r3.mkdir() == true) goto L11;
        if (r3.createNewFile() == false) goto L13;
    L11:
        if (r3.canWrite() == false) goto L13;
        return r3;
    }

    public static void B() {
        f94977m = false;
        f94984t = false;
        f94985u = false;
    }

    public static void C(Context r3) {
        f94984t = false;
        Log.d("DM_DEBUG", "resume() called from notification");
        Log.d("DM_DEBUG", "isPaused after resume = " + f94984t);
        Intent r4 = LMvdApp.n().m();
        if (r4 == null) goto L5;
        r4.putExtra("FROM_NOTIFICATION", true);
        r4.setAction(String.valueOf(System.currentTimeMillis()));
        r3.startService(r4);
    L5:
        DownloadNotifier r5 = f94975k;
        if (r5 == null) goto L9;
        r5.k();
        return;
    }

    private void D(long r3, String r5, String r6) {
        HiderDatabase r4 = HiderDatabase.Companion.getDatabase(getApplicationContext());
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.getDaoInterface() == null) goto L9;
        r4.getDaoInterface().insertHider(new HiderDbEntity(r3, r5, r6));
        return;
    }

    private void E(File r5) {
        String r6 = r5.getPath();     // Catch: Exception -> L6
        String r3 = StorageUtils.getFileNameFromPath(r6);     // Catch: Exception -> L6
        if (ThemeUtils.R0(getBaseContext()) == false) goto L8;
        File r4 = StorageUtils.getPrivateVideoStorageDirR();     // Catch: Exception -> L6
        String r7 = r4.getPath() + "/" + StorageUtils.newEncode(r3);     // Catch: Exception -> L6
    L10:
        if (StorageUtils.move(r6, r7) == false) goto L19;
        new MediaScanner(getApplicationContext()).scan(r7);     // Catch: Exception -> L6
        if (ThemeUtils.R0(getBaseContext()) == true) goto L20;
        D(0, r6, r7);     // Catch: Exception -> L6
        return;
    L20:
        return;
    L19:
        return;
    L8:
        File r8 = StorageUtils.getPrivateVideoStorageDir(null);     // Catch: Exception -> L6
        r7 = r8.getPath() + "/" + StorageUtils.encode(r3, 17);     // Catch: Exception -> L6
    L6:
        e = move-exception;
        e.printStackTrace();
        Log.d("@ASHISH", e.toString());
    }

    private void F(File r3, long r4, boolean r6) {
        FileOutputStream r5 = new FileOutputStream(r3, false);     // Catch: Exception -> L4
        DataOutputStream r7 = new DataOutputStream(r5);     // Catch: Exception -> L4
        r7.writeLong(r4);     // Catch: Exception -> L4
        r7.writeBoolean(r6);     // Catch: Exception -> L4
        r7.close();     // Catch: Exception -> L4
        r5.close();     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        Log.w("DM_DEBUG", "Progress save error: " + e.getMessage());
    }

    private void H(String r8) {
        if (f94985u == false) goto L8;
        if ("failed".equals(r8) == false) goto L8;
        return;
    L8:
        if (ThemeUtils.J == false) goto L10;
        String r3 = "shared_link";
    L16:
        String r4 = MemorySizeUtils.a(f94972h);     // Catch: Throwable -> L13
    L14:
        FirebaseAnalyticsUtils.H(getApplicationContext(), "download_event", new String[]{"status", "size", "source", IjkMediaMeta.IJKM_KEY_FORMAT}, new String[]{r8, r4, r3, this.f94990a});
        return;
    L13:
        r4 = "";
        goto L14
    L10:
        r3 = "browser";
        goto L16
    }

    public static void I(DownloadStartListener r3) {
        f94979o = r3;
    }

    public static void J(Boolean r3) {
    }

    public static void K(onDownloadFailExceptionListener r3) {
        f94987w = new WeakReference(r3);
    }

    public static void L(OnDownloadFinishedListener r3) {
        f94986v = (OnDownloadFinishedListener) new WeakReference(r3).get();
    }

    public static void M(OnDownloadStopListener r3) {
        f94988x = (OnDownloadStopListener) new WeakReference(r3).get();
    }

    public static void N(OnQueueUpdateListener r3) {
        f94989y = r3;
    }

    public static void O() {
        f94985u = true;
        f94977m = true;
        if (f94983s == false) goto L6;
        Log.d("DM_DEBUG", "Pause ignored — muxing in progress");
        return;
    L6:
        Thread r3 = f94978n;
        if (r3 != null) goto L9;
    L11:
        DownloadNotifier r4 = f94975k;
        if (r4 == null) goto L15;
        r4.h();
        f94975k = null;
        return;
    L15:
        return;
    L9:
        if (r3.isAlive() == false) goto L11;
        f94978n.interrupt();
        goto L11
    }

    public static /* synthetic */ void a() {
        Toasty.error(LMvdApp.n(), LMvdApp.n().getString(R.string.error_creating_folder)).show();
    }

    public static /* synthetic */ void b() {
        Toasty.error(LMvdApp.n(), LMvdApp.n().getString(R.string.no_download_directory)).show();
    }

    static /* bridge */ /* synthetic */ int c(DownloadManager r3) {
        return r3.f94992c;
    }

    static /* bridge */ /* synthetic */ void d(DownloadManager r3, boolean r4) {
        r3.f94991b = r4;
    }

    static /* bridge */ /* synthetic */ DownloadVideo e(DownloadManager r3, DownloadProgressVideo r4) {
        return r3.n(r4);
    }

    static /* bridge */ /* synthetic */ void f(DownloadManager r3, File r4) {
        r3.E(r4);
    }

    static /* bridge */ /* synthetic */ OnDownloadFinishedListener g() {
        return f94986v;
    }

    public static void h(Context r3) {
        Log.d("DM_NOTIFICATION_DEBUG", "cancelDownload() called");
        f94984t = false;
        f94977m = true;
        Thread r4 = f94978n;
        if (r4 == null) goto L5;
        r4.interrupt();
    L5:
        DownloadNotifier r5 = f94975k;
        if (r5 == null) goto L21;
        r5.h();
        f94975k = null;
    L21:
        DownloadQueuesNew r6 = DownloadQueuesNew.n(r3);     // Catch: Exception -> L18
        if (r6 == null) goto L11;
        r6.c(r3, 0);     // Catch: Exception -> L18
    L11:
        OnQueueUpdateListener r7 = f94989y;     // Catch: Exception -> L18
        if (r7 == null) goto L14;
        r7.a();     // Catch: Exception -> L18
    L14:
        OnDownloadStopListener r8 = f94988x;     // Catch: Exception -> L18
        if (r8 == null) goto L23;
        r8.d0();     // Catch: Exception -> L18
        return;
    L23:
        return;
    L18:
        e = move-exception;
        Log.e("DM_DEBUG", "cancel error: " + e.getMessage());
    }

    private static boolean i() {
        if (f94977m == false) goto L6;
        return false;
    L6:
        if (f94984t == false) goto L16;
    L12:
        Thread.currentThread().interrupt();
        if (f94977m == false) goto L16;
        return false;
    L8:
        if (f94977m == true) goto L9;
        Thread.sleep(300);     // Catch: InterruptedException -> L12
        goto L6
    L9:
        return false;
    L16:
        return !f94977m;
    }

    private void j(final String r4, final File r5) {
        Log.d("DM_DEBUG", "Final File Size: " + f94969e.length());
        if (r5 == null) goto L9;
        G(r5.getPath());
        DownloadNotifier r3 = f94975k;
        if (r3 == null) goto L7;
        r3.i();
    L7:
        new AnonymousClass1(this, r5, r4).execute();
        return;
    }

    private boolean k(String r24, String r25, String r26, File r27, String r28) {
        DownloadManager r3 = this;
        Log.d("DM_DEBUG", "Fetching " + r28 + " playlist: " + r24);     // Catch: Exception -> L6
        HttpURLConnection r4 = (HttpURLConnection) new URL(r24).openConnection();     // Catch: Exception -> L6
        r4.setRequestProperty("User-Agent", r26);     // Catch: Exception -> L6
        if (TextUtils.isEmpty(r25) == true) goto L8;
        r4.setRequestProperty("Referer", r25);     // Catch: Exception -> L6
    L8:
        r4.setConnectTimeout(15000);     // Catch: Exception -> L6
        r4.setReadTimeout(15000);     // Catch: Exception -> L6
        r4.connect();     // Catch: Exception -> L6
        int r5 = r4.getResponseCode();     // Catch: Exception -> L6
        if (r5 == 200) goto L12;
        Log.e("DM_DEBUG", r28 + " playlist HTTP error: " + r5);     // Catch: Exception -> L6
        r4.disconnect();     // Catch: Exception -> L6
        return false;
    L12:
        ArrayList r10 = new ArrayList();     // Catch: Exception -> L6
        boolean r11 = true;
        String r6 = r24.substring(0, r24.lastIndexOf(47) + 1);     // Catch: Exception -> L6
        BufferedReader r7 = new BufferedReader(new InputStreamReader(r4.getInputStream()));     // Catch: Exception -> L6
        String r8 = null;
    L13:
        String r9 = r7.readLine();     // Catch: Exception -> L6
        if (r9 == null) goto L38;
        if (i() == false) goto L17;
        String r12 = r9.trim();     // Catch: Exception -> L6
        if (r12.startsWith("#EXT-X-MAP:") == true) goto L21;
        if (r12.isEmpty() == true) goto L13;
        if (r12.startsWith("#") == true) goto L13;
        if (r12.startsWith("http") == true) goto L37;
        r12 = r6 + r12;     // Catch: Exception -> L6
    L37:
        r10.add(r12);     // Catch: Exception -> L6
        goto L13
    L21:
        int r13 = r12.indexOf("URI=\"");     // Catch: Exception -> L6
        if (r13 == (-1)) goto L13;
        int r14 = r13 + 5;     // Catch: Exception -> L6
        int r15 = r12.indexOf("\"", r14);     // Catch: Exception -> L6
        if (r15 <= r14) goto L13;
        r8 = r12.substring(r14, r15);     // Catch: Exception -> L6
        if (r8.startsWith("http") == true) goto L13;
        r8 = r6 + r8;     // Catch: Exception -> L6
        goto L13
    L17:
        return false;
    L38:
        r7.close();     // Catch: Exception -> L6
        r4.disconnect();     // Catch: Exception -> L6
        if (r10.isEmpty() == false) goto L42;
        Log.e("DM_DEBUG", r28 + " — no segments found");     // Catch: Exception -> L6
        return false;
    L42:
        File r16 = new File(LMvdApp.n().getCacheDir(), r27.getName() + ".prog");     // Catch: Exception -> L6
        long r17 = 0;
        if (r16.exists() == false) goto L54;
        if (r27.exists() == false) goto L54;
        if (r27.length() <= 0) goto L54;
        DataInputStream r18 = new DataInputStream(new FileInputStream(r16));     // Catch: Exception -> L51
        long r19 = r18.readLong();     // Catch: Exception -> L51
        boolean r20 = r18.readBoolean();     // Catch: Exception -> L51
        r18.close();     // Catch: Exception -> L51
    L56:
        int r21 = r10.size();     // Catch: Exception -> L6
        if (r8 == null) goto L59;
        int r22 = 1;
    L60:
        int r23 = r21 + r22;     // Catch: Exception -> L6
        FileOutputStream r29 = new FileOutputStream(r27, true);     // Catch: Exception -> L6
        if (r8 == null) goto L81;
        if (r20 == true) goto L81;
        if (r3.l(r8, r25, r29) == true) goto L72;
        r29.flush();     // Catch: Exception -> L6
        r29.close();     // Catch: Exception -> L6
        r3.F(r16, 0, false);     // Catch: Exception -> L6
        if (f94977m == false) goto L70;
        Log.w("DM_DEBUG", r28 + " stopped during init");     // Catch: Exception -> L6
        return false;
    L70:
        Log.e("DM_DEBUG", r28 + " init segment failed");     // Catch: Exception -> L6
        return false;
    L72:
        r29.flush();     // Catch: Exception -> L6
        r3.F(r16, r19, true);     // Catch: Exception -> L6
        if (r28.equals("audio") == false) goto L75;
        boolean r110 = false;
        Object r30 = "audio";
        int r31 = r23;
        FileOutputStream r210 = r29;
    L80:
        Log.d("DM_DEBUG", r28 + " init written — file size: " + r27.length());     // Catch: Exception -> L77
        r20 = true;
    L82:
        long r211 = r19;
        int r111 = (int) r19;     // Catch: Exception -> L77
        long r32 = r211;
    L84:
        if (r111 >= r10.size()) goto L108;
        if (f94977m == true) goto L87;
        boolean r212 = r11;
        FileOutputStream r112 = r210;
        long r113 = r17;
        if (r3.l((String) r10.get(r111), r25, r112) == false) goto L92;
        long r33 = r32 + 1;     // Catch: Exception -> L77
        r3.F(r16, r33, r20);     // Catch: Exception -> L77
        File r213 = r16;
        if ((r33 % 5) != r113) goto L101;
    L104:
        r112.flush();     // Catch: Exception -> L77
        if (r28.equals(r30) == false) goto L106;
    L103:
        int r34 = r31;
    L107:
        Log.i("DM_DEBUG", r28 + " segment " + r111 + "/" + r10.size() + " done — total: " + r27.length() + " bytes");     // Catch: Exception -> L77
        r111 = r111 + 1;     // Catch: Exception -> L77
        r3 = this;
        r31 = r34;
        r17 = r113;
        r32 = r33;
        r20 = r20;
        r16 = r213;
        r210 = r112;
        r11 = r212;
        goto L84
    L106:
        r34 = r31;
        y(r28, (int) r33, r34, r27.length());     // Catch: Exception -> L77
        goto L107
    L101:
        if (r33 != r31) goto L103;
    L92:
        r112.flush();     // Catch: Exception -> L77
        r112.close();     // Catch: Exception -> L77
        if (f94977m == false) goto L96;
        r3.F(r16, r32, r20);     // Catch: Exception -> L77
        Log.w("DM_DEBUG", r28 + " paused mid-segment at " + r111 + " — saved at " + r32);     // Catch: Exception -> L77
        return r110;
    L96:
        r3.F(r16, r32, r20);     // Catch: Exception -> L77
        Log.e("DM_DEBUG", r28 + " segment " + (r111 + 1) + " failed (network)");     // Catch: Exception -> L77
        return r110;
    L87:
        r210.flush();     // Catch: Exception -> L77
        r210.close();     // Catch: Exception -> L77
        r3.F(r16, r32, r20);     // Catch: Exception -> L77
        Log.w("DM_DEBUG", r28 + " paused by user at segment " + r111 + " — progress saved");     // Catch: Exception -> L77
        return r110;
    L108:
        boolean r214 = r11;
        FileOutputStream r114 = r210;
        File r215 = r16;
        r114.flush();     // Catch: Exception -> L77
        r114.close();     // Catch: Exception -> L77
        if (r215.exists() == false) goto L111;
        r215.delete();     // Catch: Exception -> L77
    L111:
        Log.d("DM_DEBUG", r28 + " track complete. Size: " + r27.length());     // Catch: Exception -> L77
        return r214;
    L75:
        r210 = r29;
        r110 = false;
        r30 = "audio";
        r3.y(r28, 1, r23, r27.length());     // Catch: Exception -> L77
        r31 = r23;
    L77:
        e = e;
    L113:
        Log.e("DM_DEBUG", "downloadHlsTrack(" + r28 + ") error: " + e.getMessage());
        return r110;
    L81:
        r110 = false;
        r30 = "audio";
        r31 = r23;
        r210 = r29;
        goto L82
    L59:
        r22 = 0;
        goto L60
    L51:
        Log.w("DM_DEBUG", r28 + " corrupt progress file — restarting");     // Catch: Exception -> L6
        r27.delete();     // Catch: Exception -> L6
    L52:
        r20 = false;
        r19 = 0;
    L54:
        if (r27.exists() == false) goto L52;
        r27.delete();     // Catch: Exception -> L6
    L6:
        e = e;
        r110 = false;
        goto L113
    }

    private boolean l(String r8, String r9, FileOutputStream r10) {
        HttpURLConnection r3 = (HttpURLConnection) new URL(r8).openConnection();     // Catch: Exception -> L6
        r3.setRequestProperty("User-Agent", "Mozilla/5.0 (Linux; Android 10; Mobile) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Mobile Safari/537.36");     // Catch: Exception -> L6
        if (TextUtils.isEmpty(r9) == true) goto L8;
        r3.setRequestProperty("Referer", r9);     // Catch: Exception -> L6
        r3.setRequestProperty("Origin", "https://player.vimeo.com");     // Catch: Exception -> L6
    L8:
        r3.setConnectTimeout(15000);     // Catch: Exception -> L6
        r3.setReadTimeout(ExoPlayer.DEFAULT_STUCK_PLAYING_NOT_ENDING_TIMEOUT_MS);     // Catch: Exception -> L6
        r3.connect();     // Catch: Exception -> L6
        int r11 = r3.getResponseCode();     // Catch: Exception -> L6
        Log.d("DM_DEBUG", "Chunk response: " + r11 + " for: " + r8);     // Catch: Exception -> L6
        if (r11 != 200) goto L11;
    L14:
        InputStream r12 = r3.getInputStream();     // Catch: Exception -> L6
        byte[] r13 = new byte[32768];     // Catch: Exception -> L6
        long r4 = 0;
    L15:
        int r5 = r12.read(r13);     // Catch: Exception -> L6
        if (r5 == (-1)) goto L29;
        if (Thread.currentThread().isInterrupted() == true) goto L27;
        if (f94977m == true) goto L27;
        if (i() == false) goto L24;
        r10.write(r13, 0, r5);     // Catch: Exception -> L6
        r4 = r4 + ((long) r5);     // Catch: Exception -> L6
        goto L15
    L24:
        r12.close();     // Catch: Exception -> L6
        r3.disconnect();     // Catch: Exception -> L6
        return false;
    L27:
        r12.close();     // Catch: Exception -> L6
        r3.disconnect();     // Catch: Exception -> L6
        return false;
    L29:
        r12.close();     // Catch: Exception -> L6
        r3.disconnect();     // Catch: Exception -> L6
        Log.d("DM_DEBUG", "Segment bytes written: " + r4);     // Catch: Exception -> L6
        return true;
    L11:
        if (r11 == 206) goto L14;
        Log.e("DM_DEBUG", "Chunk HTTP error: " + r11);     // Catch: Exception -> L6
        r3.disconnect();     // Catch: Exception -> L6
        return false;
    L6:
        e = move-exception;
        if (Thread.currentThread().isInterrupted() == false) goto L35;
    L39:
        Thread.currentThread().interrupt();
        return false;
    L35:
        if (f94977m == true) goto L39;
        Log.e("DM_DEBUG", "downloadVimeoSegment error: " + e.getMessage());
        return false;
    }

    private void m(String r8, String r9, File r10, File r11) {
        Log.d("DM_DEBUG", "Finalizing Vimeo download: " + r10.getAbsolutePath());
        Log.d("DM_DEBUG", "Final file size: " + r10.length() + " bytes");
        if (r10.exists() == true) goto L5;
    L52:
        Log.e("DM_DEBUG", "Video file missing or empty after all chunks!");
        WeakReference r12 = f94987w;
        if (r12 != null) goto L55;
    L57:
        H("failed");
        return;
    L55:
        if (r12.get() == null) goto L57;
        ((onDownloadFailExceptionListener) f94987w.get()).C0("Download file is empty.");
        goto L57
    L5:
        if (r10.length() == 0) goto L52;
        if (r11.exists() == false) goto L59;
        r11.delete();
    L59:
        new MediaScanner(LMvdApp.n().getApplicationContext()).scan(r10.getPath());     // Catch: Exception -> L12
    L61:
        String r13 = r8 + "." + r9;     // Catch: Exception -> L17
        DownloadQueuesNew r3 = DownloadQueuesNew.n(getApplicationContext());     // Catch: Exception -> L17
        CompletedVideos r4 = CompletedVideos.g(getApplicationContext());     // Catch: Exception -> L17
        if (r3 != null) goto L19;
        Log.e("DM_DEBUG", "Queues is null in finalizeVimeoDownload");     // Catch: Exception -> L17
        H("failed");     // Catch: Exception -> L17
        return;
    L19:
        DownloadProgressVideo r5 = r3.j(0);     // Catch: Exception -> L17
        if (r5 == null) goto L33;
        r5.f95023g = r10.getPath();     // Catch: Exception -> L17
        r5.f95024h = r13;     // Catch: Exception -> L17
        if (r5.f95028l == true) goto L26;
        DownloadVideo r14 = n(r5);     // Catch: Exception -> L17
        if (r4 == null) goto L28;
        r4.b(getApplicationContext(), r14);     // Catch: Exception -> L17
        r4.h(getApplicationContext());     // Catch: Exception -> L17
    L28:
        if (TextUtils.isEmpty(r5.f95026j) == true) goto L32;
        File r15 = new File(r5.f95026j);     // Catch: Exception -> L17
        if (r15.exists() == false) goto L32;
        r15.delete();     // Catch: Exception -> L17
    L32:
        r3.c(getApplicationContext(), 0);     // Catch: Exception -> L17
        Log.d("DM_DEBUG", "Queue entry removed, completed list updated");     // Catch: Exception -> L17
    L36:
        G(r10.getPath());     // Catch: Exception -> L17
        DownloadNotifier r16 = f94975k;     // Catch: Exception -> L17
        if (r16 == null) goto L39;
        r16.i();     // Catch: Exception -> L17
    L39:
        H(GraphResponse.SUCCESS_KEY);     // Catch: Exception -> L17
        DownloadQueuesNew r17 = DownloadQueuesNew.n(getApplicationContext());     // Catch: Exception -> L17
        if (r17 == null) goto L63;
        DownloadProgressVideo r18 = r17.h();     // Catch: Exception -> L17
        if (r18 != null) goto L44;
    L46:
        OnDownloadFinishedListener r19 = f94986v;     // Catch: Exception -> L17
        if (r19 == null) goto L65;
        r19.G(r10, r17);     // Catch: Exception -> L17
        return;
    L65:
        return;
    L44:
        if (f94986v != null) goto L46;
        Intent r20 = LMvdApp.n().m();     // Catch: Exception -> L17
        r20.putExtra("link", r18.f95019c);     // Catch: Exception -> L17
        r20.putExtra("name", r18.f95020d);     // Catch: Exception -> L17
        r20.putExtra("type", r18.f95018b);     // Catch: Exception -> L17
        r20.putExtra("size", r18.f95017a);     // Catch: Exception -> L17
        r20.putExtra("page", r18.f95021e);     // Catch: Exception -> L17
        r20.putExtra("chunked", r18.f95025i);     // Catch: Exception -> L17
        r20.putExtra("website", r18.f95022f);     // Catch: Exception -> L17
        r20.putExtra("position", 0);     // Catch: Exception -> L17
        this.f94991b = false;     // Catch: Exception -> L17
        onHandleIntent(r20);     // Catch: Exception -> L17
        return;
    L63:
        return;
    L26:
        E(r10);     // Catch: Exception -> L17
        goto L28
    L33:
        Log.w("DM_DEBUG", "No queue entry at position 0 — saving completed anyway");     // Catch: Exception -> L17
        if (r4 == null) goto L36;
        DownloadVideo r6 = new DownloadVideo();     // Catch: Exception -> L17
        r6.f95047d = r8;     // Catch: Exception -> L17
        r6.f95045b = r9;     // Catch: Exception -> L17
        r6.f95050g = r10.getPath();     // Catch: Exception -> L17
        r6.f95051h = r13;     // Catch: Exception -> L17
        r6.f95046c = r10.getPath();     // Catch: Exception -> L17
        r6.f95049f = "vimeo.com";     // Catch: Exception -> L17
        r4.b(getApplicationContext(), r6);     // Catch: Exception -> L17
        r4.h(getApplicationContext());     // Catch: Exception -> L17
    L17:
        e = move-exception;
        Log.e("DM_DEBUG", "finalizeVimeoDownload error: " + e.getMessage());
        H("failed");
        return;
    L12:
        e = move-exception;
        Log.e("DM_DEBUG", "MediaScanner error: " + e.getMessage());
        goto L61
    }

    private DownloadVideo n(DownloadProgressVideo r7) {
        DownloadVideo r3 = new DownloadVideo();
        long r4 = 0;
    L9:
        e = move-exception;
        Log.e("DM_DEBUG", "Error getting file size: " + e.getMessage());
    L11:
        r3.f95044a = String.valueOf(r4);
        r3.f95045b = r7.f95018b;
        r3.f95046c = r7.f95019c;
        r3.f95047d = r7.f95020d;
        r3.f95048e = r7.f95021e;
        r3.f95049f = r7.f95022f;
        r3.f95050g = r7.f95023g;
        r3.f95051h = r7.f95024h;
        r3.f95052i = r7.f95025i;
        r3.f95053j = r7.f95026j;
        r3.f95054k = r7.f95027k;
        return r3;
    L4:
        if (r7.f95023g == null) goto L11;
        File r5 = new File(r7.f95023g);     // Catch: Exception -> L9
        if (r5.exists() == false) goto L11;
        r4 = r5.length();     // Catch: Exception -> L9
        goto L11
    }

    public static String o() {
        File r3 = A();     // Catch: IOException -> L9 DownloadFailException -> L11
        if (r3.getAbsolutePath().endsWith("/") == true) goto L6;
        f94976l = r3.getAbsolutePath() + "/";     // Catch: IOException -> L9 DownloadFailException -> L11
    L7:
        return f94976l;
    L6:
        f94976l = r3.getAbsolutePath();     // Catch: IOException -> L9 DownloadFailException -> L11
    L9:
        MyLogsKt.a(new Throwable(" Error in creating folder"));
        new Handler(Looper.getMainLooper()).post(new b());
        return null;
    L11:
        MyLogsKt.a(new Throwable(" Error in creating folder"));
        new Handler(Looper.getMainLooper()).post(new a());
        return null;
    }

    public static long p() {
        if (f94973i == true) goto L9;
        File r3 = f94969e;
        if (r3 == null) goto L8;
        long r4 = r3.length();
        long r5 = r4 - f94970f;
        f94971g = r5;
        f94970f = r4;
        return r5;
    L8:
        return 0;
    L9:
        ByteArrayOutputStream r6 = f94974j;
        if (r6 == null) goto L13;
        long r7 = r6.size();
        long r8 = r7 - f94970f;
        f94971g = r8;
        f94970f = r7;
        return r8;
    L13:
        return 0;
    }

    private String q(Intent r4, long r5) {
        return r4.getStringExtra("link").replaceAll("FRAGMENT", "frag(" + (r5 + 1) + ")");
    }

    private String r(Intent r17, long r18) {
        String r4 = r17.getStringExtra("link");
        String r5 = r17.getStringExtra("website");
        InputStream r3 = new URL(r4).openConnection().getInputStream();     // Catch: IOException -> L28
        InputStreamReader r9 = new InputStreamReader(r3);     // Catch: IOException -> L28
        BufferedReader r10 = new BufferedReader(r9);     // Catch: IOException -> L28
        String r11 = null;
    L59:
        r11 = r10.readLine();     // Catch: IOException -> L12
        if (r11 == null) goto L21;
        if (r5.equals("twitter.com") == true) goto L15;
        if (r5.equals("myspace.com") == true) goto L15;
    L18:
        if (r5.equals("metacafe.com") == false) goto L59;
        if (r11.endsWith(".mp4") == false) goto L59;
    L15:
        if (r11.endsWith(".ts") == false) goto L18;
    L21:
        if (r11 == null) goto L26;
        long r12 = 1;
    L24:
        if (r12 >= (r18 + 1)) goto L26;
        r10.readLine();     // Catch: IOException -> L12
        r11 = r10.readLine();     // Catch: IOException -> L12
        r12 = r12 + 1;     // Catch: IOException -> L12
    L26:
        r10.close();     // Catch: IOException -> L12
        r9.close();     // Catch: IOException -> L12
        r3.close();     // Catch: IOException -> L12
    L31:
        if (r11 == null) goto L56;
        r5.getClass();
        byte r13 = -1;
        switch(r5.hashCode()) {
            case -1830313082: goto L44;
            case -1557529491: goto L40;
            case -820506955: goto L36;
            default: goto L48;
        };
    L36:
        if (r5.equals("metacafe.com") == false) goto L48;
        r13 = 2;
        goto L48
    L40:
        if (r5.equals("myspace.com") == false) goto L48;
        r13 = 1;
        goto L48
    L44:
        if (r5.equals("twitter.com") == false) goto L48;
        r13 = 0;
    L48:
        switch(r13) {
            case 0: goto L54;
            case 1: goto L52;
            case 2: goto L50;
            default: goto L49;
        };
    L49:
        return null;
    L50:
        String r6 = r4.substring(0, r4.lastIndexOf("/") + 1);
        Log.i("loremarTest", "downloading chunk " + (r18 + 1) + ": " + r6 + r11);
        return r6 + r11;
    L52:
        String r7 = r4.substring(0, r4.lastIndexOf("/") + 1);
        Log.i("loremarTest", "downloading chunk " + (r18 + 1) + ": " + r7 + r11);
        return r7 + r11;
    L54:
        Log.i("loremarTest", "downloading chunk " + (r18 + 1) + ": https://video.twimg.com" + r11);
        return "https://video.twimg.com" + r11;
    L56:
        return null;
    L12:
        e = e;
    L30:
        e.printStackTrace();
    L28:
        e = e;
        r11 = null;
        goto L30
    }

    public static DownloadNotifier s() {
        return f94975k;
    }

    public static long t() {
        if (f94973i == false) goto L5;
        return 0;
    L5:
        if (f94969e != null) goto L7;
        return 0;
    L7:
        return ((f94972h - f94970f) / f94971g) * 1000;
    }

    private void u(Intent r28) {
        String r8 = "vimeo.com";
        f94977m = false;
        String r4 = r28.getStringExtra("name");     // Catch: Exception -> L10 DownloadFailException -> L111 IOException -> L130
        String r5 = r28.getStringExtra("type");     // Catch: Exception -> L10 DownloadFailException -> L111 IOException -> L130
        File r6 = A();     // Catch: Exception -> L10 DownloadFailException -> L111 IOException -> L130
        if (r6 == null) goto L137;
        if (r6.getAbsolutePath().endsWith("/") == false) goto L181;
        f94976l = r6.getAbsolutePath();     // Catch: Exception -> L10 DownloadFailException -> L111 IOException -> L130
    L18:
        if (r6.exists() == false) goto L20;
    L26:
        f94975k.j();     // Catch: Exception -> L10 DownloadFailException -> L111 IOException -> L130
        File r3 = new File(getCacheDir(), r4 + ".dat");     // Catch: Exception -> L10 DownloadFailException -> L111 IOException -> L130
        File r14 = new File(r6, r4 + "." + r5);     // Catch: Exception -> L10 DownloadFailException -> L111 IOException -> L130
        if (r3.exists() == false) goto L36;
        FileInputStream r7 = new FileInputStream(r3);     // Catch: Exception -> L10 DownloadFailException -> L12 IOException -> L14
        long r17 = 0;
        DataInputStream r15 = new DataInputStream(r7);     // Catch: Exception -> L10 DownloadFailException -> L12 IOException -> L14
        long r19 = r15.readLong();     // Catch: Exception -> L10 DownloadFailException -> L12 IOException -> L14
        r15.close();     // Catch: Exception -> L10 DownloadFailException -> L12 IOException -> L14
        r7.close();     // Catch: Exception -> L10 DownloadFailException -> L12 IOException -> L14
        if (r14.exists() == true) goto L47;
        if (r14.createNewFile() == true) goto L47;
        throw new DownloadFailException("Can't create file for download.");     // Catch: Exception -> L10 DownloadFailException -> L12 IOException -> L14
    L47:
        if (r14.exists() == true) goto L49;
        return;
    L49:
        if (r3.exists() == false) goto L192;
        File r16 = r14;
        long r13 = r19;
    L51:
        f94970f = r17;     // Catch: Exception -> L10 DownloadFailException -> L111 IOException -> L130
        String r9 = r28.getStringExtra("website");     // Catch: Exception -> L10 DownloadFailException -> L111 IOException -> L130
        switch(r9.hashCode()) {
            case -1830313082: goto L67;
            case -1557529491: goto L63;
            case -820506955: goto L60;
            case -159567326: goto L57;
            case 729407191: goto L55;
            default: goto L53;
        };
    L53:
        File r10 = r3;
        String r11 = r4;
        String r12 = r5;
        File r18 = r16;
    L71:
        String r20 = null;
    L72:
        if (r20 == null) goto L73;
        f94974j = new ByteArrayOutputStream();     // Catch: Exception -> L10 DownloadFailException -> L111 IOException -> L130
        r28.getStringExtra("website");     // Catch: Exception -> L10 DownloadFailException -> L111 FileNotFoundException -> L115 IOException -> L116
        String r110 = r28.getStringExtra("referer");     // Catch: Exception -> L10 DownloadFailException -> L111 FileNotFoundException -> L115 IOException -> L116
        long r111 = r13;
        HttpURLConnection r112 = (HttpURLConnection) new URL(r20).openConnection();     // Catch: Exception -> L10 DownloadFailException -> L111 IOException -> L113 FileNotFoundException -> L115
        String r21 = r8;
        r112.setRequestProperty("User-Agent", "Mozilla/5.0 (Linux; Android 10; Mobile) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Mobile Safari/537.36");     // Catch: Exception -> L83 DownloadFailException -> L85 IOException -> L87 FileNotFoundException -> L169
        if (TextUtils.isEmpty(r110) == true) goto L89;
        r112.setRequestProperty("Referer", r110);     // Catch: Exception -> L83 DownloadFailException -> L85 IOException -> L87 FileNotFoundException -> L169
        r112.setRequestProperty("Origin", "https://player.vimeo.com");     // Catch: Exception -> L83 DownloadFailException -> L85 IOException -> L87 FileNotFoundException -> L169
    L89:
        r112.setConnectTimeout(15000);     // Catch: Exception -> L83 DownloadFailException -> L85 IOException -> L87 FileNotFoundException -> L169
        r112.setReadTimeout(30000);     // Catch: Exception -> L83 DownloadFailException -> L85 IOException -> L87 FileNotFoundException -> L169
        r112.connect();     // Catch: Exception -> L83 DownloadFailException -> L85 IOException -> L87 FileNotFoundException -> L169
        int r22 = r112.getResponseCode();     // Catch: Exception -> L83 DownloadFailException -> L85 IOException -> L87 FileNotFoundException -> L169
        Log.d("DM_DEBUG", "Chunk response: " + r22 + " for: " + r20);     // Catch: Exception -> L83 DownloadFailException -> L85 IOException -> L87 FileNotFoundException -> L169
        if (r22 != 200) goto L92;
    L98:
        InputStream r23 = r112.getInputStream();     // Catch: Exception -> L83 DownloadFailException -> L85 IOException -> L87 FileNotFoundException -> L169
        ReadableByteChannel r113 = Channels.newChannel(r23);     // Catch: Exception -> L83 DownloadFailException -> L85 IOException -> L87 FileNotFoundException -> L169
        WritableByteChannel r114 = Channels.newChannel(f94974j);     // Catch: Exception -> L83 DownloadFailException -> L85 IOException -> L87 FileNotFoundException -> L169
    L100:
        if (i() == false) goto L194;
        InputStream r24 = r23;
        ByteBuffer r25 = ByteBuffer.allocateDirect(1024);     // Catch: Exception -> L83 DownloadFailException -> L85 IOException -> L87 FileNotFoundException -> L169
        HttpURLConnection r26 = r112;
        ReadableByteChannel r27 = r113;
        if (r113.read(r25) == (-1)) goto L105;
        r25.flip();     // Catch: Exception -> L83 DownloadFailException -> L85 IOException -> L87 FileNotFoundException -> L169
        r114.write(r25);     // Catch: Exception -> L83 DownloadFailException -> L85 IOException -> L87 FileNotFoundException -> L169
        r112 = r26;
        r23 = r24;
        r113 = r27;
        goto L100
    L105:
        FileOutputStream r29 = new FileOutputStream(r18, true);     // Catch: Exception -> L83 DownloadFailException -> L85 IOException -> L87 FileNotFoundException -> L169
        r29.write(f94974j.toByteArray());     // Catch: Exception -> L83 DownloadFailException -> L85 IOException -> L87 FileNotFoundException -> L169
        r29.flush();     // Catch: Exception -> L83 DownloadFailException -> L85 IOException -> L87 FileNotFoundException -> L169
        r29.close();     // Catch: Exception -> L83 DownloadFailException -> L85 IOException -> L87 FileNotFoundException -> L169
        FileOutputStream r30 = new FileOutputStream(r10, false);     // Catch: Exception -> L83 DownloadFailException -> L85 IOException -> L87 FileNotFoundException -> L169
        DataOutputStream r115 = new DataOutputStream(r30);     // Catch: Exception -> L83 DownloadFailException -> L85 IOException -> L87 FileNotFoundException -> L169
        long r116 = r111 + 1;
        r115.writeLong(r116);     // Catch: Exception -> L83 DownloadFailException -> L85 IOException -> L109 FileNotFoundException -> L169
        r115.close();     // Catch: Exception -> L83 DownloadFailException -> L85 IOException -> L109 FileNotFoundException -> L169
        r30.close();     // Catch: Exception -> L83 DownloadFailException -> L85 IOException -> L109 FileNotFoundException -> L169
        Log.i("DM_DEBUG", "Downloaded chunk " + r116 + ": " + r20);     // Catch: Exception -> L83 DownloadFailException -> L85 IOException -> L109 FileNotFoundException -> L169
        r27.close();     // Catch: Exception -> L83 DownloadFailException -> L85 IOException -> L109 FileNotFoundException -> L169
        r24.close();     // Catch: Exception -> L83 DownloadFailException -> L85 IOException -> L109 FileNotFoundException -> L169
        f94974j.close();     // Catch: Exception -> L83 DownloadFailException -> L85 IOException -> L109 FileNotFoundException -> L169
        r26.disconnect();     // Catch: Exception -> L83 DownloadFailException -> L85 IOException -> L109 FileNotFoundException -> L169
        r13 = r116;
    L128:
        r16 = r18;
        r8 = r21;
        r5 = r12;
        r4 = r11;
        r3 = r10;
    L109:
        e = e;
        r13 = r116;
    L118:
        StringWriter r31 = new StringWriter();     // Catch: Exception -> L83 DownloadFailException -> L85 IOException -> L125
        e.printStackTrace(new PrintWriter(r31));     // Catch: Exception -> L83 DownloadFailException -> L85 IOException -> L125
        Log.e("loremarTest", r31.toString());     // Catch: Exception -> L83 DownloadFailException -> L85 IOException -> L125
        if (f94985u == true) goto L128;
        WeakReference r32 = f94987w;     // Catch: Exception -> L83 DownloadFailException -> L85 IOException -> L125
        if (r32 != null) goto L123;
    L127:
        H("failed");     // Catch: Exception -> L83 DownloadFailException -> L85 IOException -> L125
        return;
    L123:
        if (r32.get() == null) goto L127;
        ((onDownloadFailExceptionListener) f94987w.get()).C0(r31.toString());     // Catch: Exception -> L83 DownloadFailException -> L85 IOException -> L125
        goto L127
    L194:
        return;
    L92:
        if (r22 == 206) goto L98;
        Log.e("DM_DEBUG", "Chunk HTTP error: " + r22);     // Catch: Exception -> L83 DownloadFailException -> L85 IOException -> L87 FileNotFoundException -> L169
        if (r22 != 403) goto L97;
        ((onDownloadFailExceptionListener) f94987w.get()).C0("Vimeo session expired. Please retry.");     // Catch: Exception -> L83 DownloadFailException -> L85 IOException -> L87 FileNotFoundException -> L169
        H("failed");     // Catch: Exception -> L83 DownloadFailException -> L85 IOException -> L87 FileNotFoundException -> L169
        goto L129
    L204:
        return;
    L97:
        r13 = r111;
    L87:
        e = e;
    L88:
        r13 = r111;
        goto L118
    L113:
        e = e;
        r21 = r8;
    L116:
        e = e;
        r21 = r8;
    L129:
        j(r11 + "." + r12, r18);     // Catch: Exception -> L83 DownloadFailException -> L85 IOException -> L125
        return;
    L73:
        r10.delete();     // Catch: Exception -> L10 DownloadFailException -> L12 IOException -> L14
        j(r11 + "." + r12, r18);     // Catch: Exception -> L10 DownloadFailException -> L12 IOException -> L14
        return;
    L57:
        r10 = r3;
        r11 = r4;
        r12 = r5;
        r18 = r16;
        if (r9.equals("dailymotion.com") == false) goto L71;
        r20 = q(r28, r13);     // Catch: Exception -> L10 DownloadFailException -> L12 IOException -> L14
        goto L72
    L60:
        r10 = r3;
        r11 = r4;
        r12 = r5;
        r18 = r16;
        if (r9.equals("metacafe.com") == false) goto L71;
        r20 = r(r28, r13);     // Catch: Exception -> L10 DownloadFailException -> L12 IOException -> L14
        goto L72
    L63:
        r10 = r3;
        r11 = r4;
        r12 = r5;
        r18 = r16;
        if (r9.equals("myspace.com") == false) goto L71;
        r20 = r(r28, r13);     // Catch: Exception -> L10 DownloadFailException -> L12 IOException -> L14
        goto L72
    L67:
        r10 = r3;
        r11 = r4;
        r12 = r5;
        r18 = r16;
        if (r9.equals("twitter.com") == false) goto L71;
        r20 = r(r28, r13);     // Catch: Exception -> L10 DownloadFailException -> L12 IOException -> L14
        goto L72
    L55:
        if (r9.equals(r8) == false) goto L53;
        v(r28, r4, r5, r16, r3);     // Catch: Exception -> L10 DownloadFailException -> L12 IOException -> L14
        return;
    L192:
        return;
    L36:
        r17 = 0;
        if (r14.exists() == false) goto L42;
        j(r4 + "." + r5, r14);     // Catch: Exception -> L10 DownloadFailException -> L12 IOException -> L14
    L45:
        r19 = 0;
        goto L47
    L42:
        if (r14.createNewFile() == false) goto L135;
        if (r3.createNewFile() == true) goto L45;
        throw new DownloadFailException("Can't create progress file.");     // Catch: Exception -> L83 DownloadFailException -> L85 IOException -> L125
    L135:
        throw new DownloadFailException("Can't create file for download.");     // Catch: Exception -> L83 DownloadFailException -> L85 IOException -> L125
    L20:
        if (r6.mkdir() == true) goto L26;
        if (r6.createNewFile() == true) goto L26;
        Log.e("loremarTest", "Can't create Download directory.");     // Catch: Exception -> L10 DownloadFailException -> L12 IOException -> L14
        ((onDownloadFailExceptionListener) f94987w.get()).C0("Can't create Download directory.");     // Catch: Exception -> L10 DownloadFailException -> L12 IOException -> L14
        H("failed");     // Catch: Exception -> L10 DownloadFailException -> L12 IOException -> L14
        return;
    L181:
        f94976l = r6.getAbsolutePath() + "/";     // Catch: Exception -> L10 DownloadFailException -> L12 IOException -> L14
    L14:
        e = e;
        String r33 = "vimeo.com";
    L158:
        StringWriter r34 = new StringWriter();
        e.printStackTrace(new PrintWriter(r34));
        Log.e("loremarTest", r34.toString());
        if (f94985u == true) goto L201;
        WeakReference r35 = f94987w;
        if (r35 != null) goto L163;
    L167:
        H("failed");
        return;
    L163:
        if (r35.get() == null) goto L167;
        if (r33.equals(r28.getStringExtra("website")) == true) goto L167;
        ((onDownloadFailExceptionListener) f94987w.get()).C0(r34.toString());
        goto L167
    L201:
        return;
    L12:
        e = e;
        String r36 = "vimeo.com";
    L148:
        Log.e("loremarTest", e.getMessage());
        if (f94985u == true) goto L199;
        WeakReference r37 = f94987w;
        if (r37 != null) goto L153;
    L157:
        H("failed");
        return;
    L153:
        if (r37.get() == null) goto L157;
        if (r36.equals(r28.getStringExtra("website")) == true) goto L157;
        ((onDownloadFailExceptionListener) f94987w.get()).C0(e.getMessage());
        goto L157
    L199:
        return;
    L137:
        throw new DownloadFailException("File returned by prepareTargetDirectory() is null... IMPOSSIBLE!");     // Catch: Exception -> L83 DownloadFailException -> L85 IOException -> L125
    L125:
        e = e;
    L126:
        r33 = r21;
    L85:
        e = e;
    L86:
        r36 = r21;
    L83:
        e = e;
    L138:
        StringWriter r38 = new StringWriter();
        e.printStackTrace(new PrintWriter(r38));
        Log.e("loremarTest", r38.toString());
        if (f94985u == true) goto L197;
        WeakReference r39 = f94987w;
        if (r39 != null) goto L143;
    L147:
        H("failed");
        return;
    L143:
        if (r39.get() == null) goto L147;
        if ("vimeo.com".equals(r28.getStringExtra("website")) == true) goto L147;
        ((onDownloadFailExceptionListener) f94987w.get()).C0(r38.toString());
        goto L147
    L197:
        return;
    L130:
        e = e;
        String r210 = r8;
    L10:
        e = e;
    L111:
        e = e;
        String r211 = r8;
        goto L86
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void v(Intent r21, String r22, String r23, File r24, File r25) {
        if (r24 != null) goto L110;
    L9:
        if (r25 != null) goto L11;
    L15:
        f94980p = 0;
        f94981q = 0;
        f94982r = 0;
        f94977m = false;
        String r3 = r21.getStringExtra("link");
        String r14 = r21.getStringExtra("audio_link");
        String r4 = r21.getStringExtra("referer");
        boolean r5 = TextUtils.isEmpty(r14);
        StringBuilder r6 = new StringBuilder();
        r6.append("handleVimeoHlsDownload hasAudio=");
        r6.append(!r5);
        r6.append(" video=");
        r6.append(r3);
        r6.append(" audio=");
        r6.append(r14);
        Log.d("DM_DEBUG", r6.toString());
        DownloadNotifier r7 = f94975k;
        if (r7 == null) goto L118;
        r7.j();
    L118:
        if (r5 == true) goto L23;
        File r8 = new File(r24.getParent(), r22 + "_vtmp.mp4");     // Catch: Exception -> L25
        String r9 = r24.getParent();     // Catch: Exception -> L25
        StringBuilder r10 = new StringBuilder();     // Catch: Exception -> L25
        r10.append(r22);     // Catch: Exception -> L25
        r10.append("_atmp.mp4");     // Catch: Exception -> L28
        File r13 = new File(r9, r10.toString());     // Catch: Exception -> L28
        File r11 = new File(r24.getParent(), r22 + "_vtmp.mp4.prog");     // Catch: Exception -> L28
        File r12 = new File(r24.getParent(), r22 + "_atmp.mp4.prog");     // Catch: Exception -> L28
        if (i() == true) goto L36;
    L121:
        return;
    L36:
        boolean r15 = k(r3, r4, "Mozilla/5.0 (Linux; Android 10; Mobile) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Mobile Safari/537.36", r8, "video");     // Catch: Exception -> L25
        Log.e("DM_DEBUG", "videoOk=" + r15 + " stop=" + f94977m);     // Catch: Exception -> L28
        if (r15 == true) goto L51;
        Log.e("DM_DEBUG", "Download failed — deleting partial files");     // Catch: Exception -> L28
    L43:
        e = move-exception;
        Log.e("DM_DEBUG", "Error deleting on failure: " + e.getMessage());     // Catch: Exception -> L28
        goto L121
    L41:
        if (r24.exists() == false) goto L45;
        r24.delete();     // Catch: Exception -> L43
    L45:
        if (r25 == null) goto L121;
        if (r25.exists() == false) goto L121;
        r25.delete();     // Catch: Exception -> L43
    L51:
        Log.d("DM_DEBUG", "Starting mux fix for seek issue");     // Catch: Exception -> L28
        f94983s = true;     // Catch: Exception -> L28
        File r16 = new File(r24.getParent(), "final_" + r24.getName());     // Catch: Exception -> L57
        if (Mp4Muxer.a(r24, r24, r16) == true) goto L55;
    L59:
        Log.e("DM_DEBUG", "Mux failed — keeping original");     // Catch: Exception -> L57
    L112:
    L62:
        f94983s = false;     // Catch: Exception -> L28
        if (f94977m == false) goto L67;
        Log.d("DM_DEBUG", "Stop during mux — aborting");     // Catch: Exception -> L28
        DownloadNotifier r17 = f94975k;     // Catch: Exception -> L28
        if (r17 == null) goto L121;
        r17.h();     // Catch: Exception -> L28
        f94975k = null;     // Catch: Exception -> L28
        goto L121
    L67:
        Log.d("DM_DEBUG", "Video track done: " + r8.length() + " bytes");     // Catch: Exception -> L28
        if (i() == false) goto L121;
        if (k(r14, r4, "Mozilla/5.0 (Linux; Android 10; Mobile) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Mobile Safari/537.36", r13, "audio") == false) goto L75;
        Log.d("DM_DEBUG", "Audio track done: " + r13.length() + " bytes");     // Catch: Exception -> L25
        f94980p = r8.length();     // Catch: Exception -> L25
        f94981q = 95;     // Catch: Exception -> L25
        f94982r = 100;     // Catch: Exception -> L25
        DownloadNotifier r18 = f94975k;     // Catch: Exception -> L25
        if (r18 == null) goto L87;
        r18.j();     // Catch: Exception -> L25
    L87:
        if (i() == false) goto L124;
        Log.d("DM_DEBUG", "Starting mux...");     // Catch: Exception -> L25
        boolean r19 = Mp4Muxer.a(r8, r13, r24);     // Catch: Exception -> L25
        r8.delete();     // Catch: Exception -> L25
        r13.delete();     // Catch: Exception -> L25
        f94983s = false;     // Catch: Exception -> L25
        if (f94977m == false) goto L94;
        Log.d("DM_DEBUG", "Stop during final mux — aborting");     // Catch: Exception -> L25
        DownloadNotifier r20 = f94975k;     // Catch: Exception -> L25
        if (r20 == null) goto L125;
        r20.h();     // Catch: Exception -> L25
        f94975k = null;     // Catch: Exception -> L25
        return;
    L125:
        return;
    L94:
        if (r19 == true) goto L101;
        Log.e("DM_DEBUG", "Mux failed — output size: " + r24.length());     // Catch: Exception -> L25
        WeakReference r26 = f94987w;     // Catch: Exception -> L25
        if (r26 != null) goto L98;
    L100:
        H("failed");     // Catch: Exception -> L25
        return;
    L98:
        if (r26.get() == null) goto L100;
        ((onDownloadFailExceptionListener) f94987w.get()).C0("Vimeo mux failed.");     // Catch: Exception -> L25
        goto L100
    L101:
        Log.d("DM_DEBUG", "Mux OK. Final size: " + r24.length());     // Catch: Exception -> L25
        m(r22, r23, r24, r25);     // Catch: Exception -> L25
        return;
    L124:
        return;
    L75:
        if (f94977m == false) goto L77;
    L82:
        Log.d("DM_DEBUG", "Audio track stopped by user — NOT restarting");     // Catch: Exception -> L25
        r8.delete();     // Catch: Exception -> L25
        r13.delete();     // Catch: Exception -> L25
        return;
    L77:
        if (f94985u == true) goto L82;
        if (Thread.currentThread().isInterrupted() == true) goto L82;
        Log.w("DM_DEBUG", "Audio track failed — wiping progress, restarting");     // Catch: Exception -> L25
        r8.delete();     // Catch: Exception -> L25
        r11.delete();     // Catch: Exception -> L25
        r13.delete();     // Catch: Exception -> L25
        r12.delete();     // Catch: Exception -> L25
        v(r21, r22, r23, r24, r25);     // Catch: Exception -> L25
        return;
    L55:
        if (r16.exists() == false) goto L59;
        Log.d("DM_DEBUG", "Mux success → replacing original file");     // Catch: Exception -> L57
        r24.delete();     // Catch: Exception -> L57
        r16.renameTo(r24);     // Catch: Exception -> L57
    L57:
        e = move-exception;
        Log.e("DM_DEBUG", "Mux exception: " + e.getMessage());     // Catch: Exception -> L28
    L28:
        e = e;
        DownloadManager r27 = this;
    L103:
        Log.e("DM_DEBUG", "handleVimeoHlsDownload error: " + e.getMessage());
        WeakReference r28 = f94987w;
        if (r28 != null) goto L106;
    L108:
        r27.H("failed");
        return;
    L106:
        if (r28.get() == null) goto L108;
        ((onDownloadFailExceptionListener) f94987w.get()).C0(e.getMessage());
        goto L108
    L23:
        if (k(r3, r4, "Mozilla/5.0 (Linux; Android 10; Mobile) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Mobile Safari/537.36", r24, "video") == true) goto L27;
        Log.e("DM_DEBUG", "Combined track download failed");     // Catch: Exception -> L25
        H("failed");     // Catch: Exception -> L25
        return;
    L27:
        Log.d("DM_DEBUG", "Combined track done. Size: " + r24.length());     // Catch: Exception -> L25
        m(r22, r23, r24, r25);     // Catch: Exception -> L25
        return;
    L25:
        e = e;
        r27 = r7;
        goto L103
    L11:
        if (r25.exists() == false) goto L15;
        Log.d("DM_DEBUG", "Deleting old progress file");     // Catch: Exception -> L7
        r25.delete();     // Catch: Exception -> L7
    L7:
        e = move-exception;
        Log.e("DM_DEBUG", "Error deleting old files: " + e.getMessage());
        goto L15
    L110:
        if (r24.exists() == false) goto L9;
        Log.d("DM_DEBUG", "Deleting old video file");     // Catch: Exception -> L7
        r24.delete();     // Catch: Exception -> L7
        goto L9
    }

    public static boolean w() {
        return f94977m;
    }

    private void x() {
        WeakReference r3 = f94987w;     // Catch: Throwable -> L9
        if (r3 == null) goto L7;
        if (r3.get() == null) goto L7;
        ((onDownloadFailExceptionListener) f94987w.get()).C0("Download is not supported for this website");     // Catch: Throwable -> L9
    L7:
        H("failed");
    }

    private void y(String r3, int r4, int r5, long r6) {
        f94980p = r6;
        f94981q = r4;
        f94982r = r5;
        Log.d("DM_DEBUG", r3 + " progress: " + r4 + "/" + r5 + " bytes=" + r6);
    }

    public static void z() {
        Log.d("DM_DEBUG", "pause() called");
        if (f94983s == false) goto L5;
        return;
    L5:
        f94984t = true;
    }

    public void G(String r3) {
        Intent r4 = new Intent();
        r4.setAction("com.video.download.finished_action");
        r4.putExtra(AndroidStaticDeviceInfoDataSource.ENVIRONMENT_VARIABLE_PATH, r3);
        sendBroadcast(r4);
    }

    @Override // android.app.IntentService, android.app.Service
    public void onDestroy() {
        f94969e = null;
        super.onDestroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v16, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v17, types: [android.content.Context, marabillas.loremar.lmvideodownloader.download_feature.DownloadManager] */
    /* JADX WARN: Type inference failed for: r2v20, types: [marabillas.loremar.lmvideodownloader.download_feature.DownloadManager] */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v6, types: [marabillas.loremar.lmvideodownloader.download_feature.DownloadManager] */
    /* JADX WARN: Type inference failed for: r2v7, types: [marabillas.loremar.lmvideodownloader.download_feature.DownloadManager] */
    /* JADX WARN: Type inference failed for: r2v8, types: [marabillas.loremar.lmvideodownloader.download_feature.DownloadManager] */
    /* JADX WARN: Type inference failed for: r2v9 */
    @Override // android.app.IntentService
    protected void onHandleIntent(Intent r28) {
        String r3 = "/";
        String r9 = "user_agent";
        String r10 = "failed";
        f94977m = false;
        f94985u = false;
        f94984t = false;
        DownloadNotifier r12 = f94975k;
        if (r12 == null) goto L5;
        r12.h();
        f94975k = null;
    L5:
        f94978n = Thread.currentThread();
        f94975k = new DownloadNotifier(r28);
        DownloadStartListener r13 = f94979o;
        if (r13 == null) goto L8;
        r13.F();
    L8:
        if (r28 != null) goto L10;
    L17:
        DownloadManager r4 = this;
    L182:
        if (r4.f94991b == false) goto L184;
        FirebaseAnalyticsUtils.B(r4.getApplicationContext(), "video_download_start");
        return;
    L184:
        r4.f94991b = true;
        return;
    L10:
        if (DownloaderPolicy.m(r28.getStringExtra("page"), r28.getStringExtra("link")) == false) goto L200;
        Log.e("DM_DEBUG", "Download blocked by policy: " + r28.getStringExtra("link"));
        x();
        return;
    L200:
        f94973i = r28.getBooleanExtra("chunked", false);     // Catch: Throwable -> L186
    L15:
        if (f94973i == false) goto L18;
        f94969e = null;
        f94970f = 0;
        f94971g = 0;
        f94972h = 0;
        f94980p = 0;
        f94981q = 0;
        f94982r = 0;
        u(r28);
        goto L17
    L18:
        f94970f = 0;
        String r14 = r28.getStringExtra("size");     // Catch: Exception -> L190 DownloadFailException -> L22 IOException -> L24 FileNotFoundException -> L26
        this.f94992c = r28.getIntExtra("position", 0);     // Catch: Exception -> L190 DownloadFailException -> L22 IOException -> L24 FileNotFoundException -> L26
        f94972h = 0;     // Catch: Exception -> L190 DownloadFailException -> L22 IOException -> L24 FileNotFoundException -> L26
        if (TextUtils.isEmpty(r14) == true) goto L28;
        f94972h = Long.parseLong(r14);     // Catch: Exception -> L190 DownloadFailException -> L22 IOException -> L24 FileNotFoundException -> L26
    L28:
        String r15 = r28.getStringExtra("link");     // Catch: Exception -> L190 DownloadFailException -> L22 IOException -> L24 FileNotFoundException -> L26
        String r16 = r28.getStringExtra("audio_url");     // Catch: Exception -> L190 DownloadFailException -> L22 IOException -> L24 FileNotFoundException -> L26
        if (r15 != null) goto L31;
    L33:
        this.f94990a = r28.getStringExtra("type");     // Catch: Exception -> L190 DownloadFailException -> L22 IOException -> L24 FileNotFoundException -> L26
        String r11 = r28.getStringExtra("name") + "." + this.f94990a;     // Catch: Exception -> L190 DownloadFailException -> L22 IOException -> L24 FileNotFoundException -> L26
        URLConnection r17 = new URL(r15).openConnection();     // Catch: Exception -> L190 DownloadFailException -> L22 IOException -> L24 FileNotFoundException -> L26
        String r5 = r28.getStringExtra("user_agent");     // Catch: Throwable -> L61
        String r22 = r16;
        String r18 = r28.getStringExtra("referer");     // Catch: Throwable -> L60
        String r23 = r11;
        String r19 = CookieManager.getInstance().getCookie(r15);     // Catch: Throwable -> L58
        StringBuilder r6 = new StringBuilder();     // Catch: Throwable -> L58
        r10 = "failed";
        r6.append("URL: ");     // Catch: Throwable -> L46
        r6.append(r15);     // Catch: Throwable -> L46
        Log.d("DM_DEBUG", r6.toString());     // Catch: Throwable -> L46
        Log.d("DM_DEBUG", "UA: " + r28.getStringExtra("user_agent"));     // Catch: Throwable -> L46
        Log.d("DM_DEBUG", "Referer: " + r28.getStringExtra("referer"));     // Catch: Throwable -> L46
        if (f94972h > 0) goto L47;
        String r110 = "referer";
        r9 = "user_agent";
        long r8 = r17.getContentLength();     // Catch: Throwable -> L46
        f94972h = r8;     // Catch: Throwable -> L187
        r28.putExtra("size", String.valueOf(r8));     // Catch: Throwable -> L187
    L49:
        if (TextUtils.isEmpty(r5) == true) goto L52;
        r17.setRequestProperty("User-Agent", r5);     // Catch: Throwable -> L187
    L52:
        if (TextUtils.isEmpty(r18) == true) goto L55;
        r17.setRequestProperty("Referer", r18);     // Catch: Throwable -> L187
        r17.setRequestProperty("Accept", "*/*");     // Catch: Throwable -> L187
    L55:
        if (TextUtils.isEmpty(r19) == true) goto L208;
        r17.setRequestProperty("Cookie", r19);     // Catch: Throwable -> L187
    L208:
        File r7 = A();     // Catch: Exception -> L65 DownloadFailException -> L66 IOException -> L68 FileNotFoundException -> L70
        if (r7.getAbsolutePath().endsWith("/") == true) goto L72;
        f94976l = r7.getAbsolutePath() + "/";     // Catch: Exception -> L65 DownloadFailException -> L66 IOException -> L68 FileNotFoundException -> L70
    L73:
        r4 = r7.exists();     // Catch: Exception -> L65 DownloadFailException -> L66 IOException -> L68 FileNotFoundException -> L70
        if (r4 == 0) goto L76;
    L79:
        r4 = this;
        DownloadNotifier r20 = f94975k;     // Catch: DownloadFailException -> L83 IOException -> L85 FileNotFoundException -> L87 Exception -> L188
        r20.f95000b = f94972h;     // Catch: DownloadFailException -> L83 IOException -> L85 FileNotFoundException -> L87 Exception -> L188
        r20.j();     // Catch: DownloadFailException -> L83 IOException -> L85 FileNotFoundException -> L87 Exception -> L188
        String r21 = r23;
        File r24 = new File(r7, r21);     // Catch: DownloadFailException -> L83 IOException -> L85 FileNotFoundException -> L87 Exception -> L188
        f94969e = r24;     // Catch: DownloadFailException -> L83 IOException -> L85 FileNotFoundException -> L87 Exception -> L188
        if (r17 == null) goto L182;
        if (r24.exists() == false) goto L97;
        f94970f = f94969e.length();     // Catch: DownloadFailException -> L83 IOException -> L85 FileNotFoundException -> L87 Exception -> L188
        StringBuilder r25 = new StringBuilder();     // Catch: DownloadFailException -> L83 IOException -> L85 FileNotFoundException -> L87 Exception -> L188
        r25.append("bytes=");     // Catch: DownloadFailException -> L83 IOException -> L85 FileNotFoundException -> L87 Exception -> L188
        String r111 = r110;
        r25.append(f94969e.length());     // Catch: DownloadFailException -> L83 IOException -> L85 FileNotFoundException -> L87 Exception -> L188
        r25.append("-");     // Catch: DownloadFailException -> L83 IOException -> L85 FileNotFoundException -> L87 Exception -> L188
        r17.setRequestProperty("Range", r25.toString());     // Catch: DownloadFailException -> L83 IOException -> L85 FileNotFoundException -> L87 Exception -> L188
        r17.connect();     // Catch: DownloadFailException -> L83 IOException -> L85 FileNotFoundException -> L87 Exception -> L188
        Log.d("DM_DEBUG", "Response1 Code: " + ((HttpURLConnection) r17).getResponseCode());     // Catch: DownloadFailException -> L83 IOException -> L85 FileNotFoundException -> L87 Exception -> L188
        Log.d("DM_DEBUG", "Content-1Type: " + r17.getContentType());     // Catch: DownloadFailException -> L83 IOException -> L85 FileNotFoundException -> L87 Exception -> L188
        Log.d("DM_DEBUG", "Content-1Length: " + r17.getContentLength());     // Catch: DownloadFailException -> L83 IOException -> L85 FileNotFoundException -> L87 Exception -> L188
        int r26 = ((HttpURLConnection) r17).getResponseCode();     // Catch: DownloadFailException -> L83 IOException -> L85 FileNotFoundException -> L87 Exception -> L188
        Log.d("DM_DEBUG", "Resume response code: " + r26);     // Catch: DownloadFailException -> L83 IOException -> L85 FileNotFoundException -> L87 Exception -> L188
        if (r26 != 206) goto L96;
        FileOutputStream r27 = new FileOutputStream(f94969e.getAbsolutePath(), true);     // Catch: DownloadFailException -> L83 IOException -> L85 FileNotFoundException -> L87 Exception -> L188
    L103:
        if (r27 == null) goto L182;
        File r29 = f94969e;     // Catch: DownloadFailException -> L83 IOException -> L85 FileNotFoundException -> L87 Exception -> L188
        if (r29 == null) goto L182;
        if (r29.exists() == false) goto L182;
        if (r17.getURL() != null) goto L111;
    L115:
        InputStream r30 = r17.getInputStream();     // Catch: DownloadFailException -> L83 IOException -> L85 FileNotFoundException -> L87 Exception -> L188
        byte[] r31 = new byte[8192];     // Catch: DownloadFailException -> L83 IOException -> L85 FileNotFoundException -> L87 Exception -> L188
    L116:
        int r112 = r30.read(r31);     // Catch: DownloadFailException -> L83 IOException -> L85 FileNotFoundException -> L87 Exception -> L188
        if (r112 == (-1)) goto L123;
        if (i() == false) goto L215;
        r27.write(r31, 0, r112);     // Catch: DownloadFailException -> L83 IOException -> L85 FileNotFoundException -> L87 Exception -> L188
        goto L116
    L215:
        return;
    L123:
        if (TextUtils.isEmpty(r22) == true) goto L153;
        Log.d("DM_DEBUG", "Downloading audio...");     // Catch: DownloadFailException -> L83 IOException -> L85 FileNotFoundException -> L87 Exception -> L188
        File r32 = new File(f94976l, r21 + "_audio.aac");     // Catch: DownloadFailException -> L83 IOException -> L85 FileNotFoundException -> L87 Exception -> L188
        String r113 = r22;
        HttpURLConnection r33 = (HttpURLConnection) new URL(r113).openConnection();     // Catch: Exception -> L128
        String r114 = r28.getStringExtra(r9);     // Catch: Exception -> L128
        String r34 = r28.getStringExtra(r111);     // Catch: Exception -> L128
        if (TextUtils.isEmpty(r114) == true) goto L131;
        r33.setRequestProperty("User-Agent", r114);     // Catch: Exception -> L128
    L131:
        if (TextUtils.isEmpty(r34) == true) goto L133;
        r33.setRequestProperty("Referer", r34);     // Catch: Exception -> L128
    L133:
        String r35 = CookieManager.getInstance().getCookie(r113);     // Catch: Exception -> L128
        if (TextUtils.isEmpty(r35) == true) goto L136;
        r33.setRequestProperty("Cookie", r35);     // Catch: Exception -> L128
    L136:
        r33.connect();     // Catch: Exception -> L128
        InputStream r36 = r33.getInputStream();     // Catch: Exception -> L128
        FileOutputStream r37 = new FileOutputStream(r32);     // Catch: Exception -> L128
    L137:
        int r38 = r36.read(r31);     // Catch: Exception -> L128
        if (r38 == (-1)) goto L140;
        r37.write(r31, 0, r38);     // Catch: Exception -> L128
        goto L137
    L140:
        r37.flush();     // Catch: Exception -> L128
        r37.close();     // Catch: Exception -> L128
        r36.close();     // Catch: Exception -> L128
        Log.d("DM_DEBUG", "Audio downloaded");     // Catch: Exception -> L128
        Log.d("DM_DEBUG", "Audio file size: " + r32.length());     // Catch: Exception -> L128
        f94983s = true;     // Catch: Exception -> L128
        File r39 = new File(f94969e.getParent(), "final_" + f94969e.getName());     // Catch: Exception -> L128
        boolean r40 = Mp4Muxer.a(f94969e, r32, r39);     // Catch: Exception -> L128
        f94983s = false;     // Catch: Exception -> L128
        if (f94977m == false) goto L145;
        Log.d("DM_DEBUG", "Stop was requested during mux — aborting after mux");     // Catch: Exception -> L128
        DownloadNotifier r41 = f94975k;     // Catch: Exception -> L128
        if (r41 == null) goto L216;
        r41.h();     // Catch: Exception -> L128
        f94975k = null;     // Catch: Exception -> L128
        return;
    L216:
        return;
    L145:
        Log.d("DM_DEBUG", "Mux result: " + r40 + " | final size: " + r39.length());     // Catch: Exception -> L128
        if (r40 == true) goto L148;
    L150:
        f94983s = false;     // Catch: Exception -> L128
        Log.d("DM_DEBUG", "Mux result: " + r40);     // Catch: Exception -> L128
        r32.delete();     // Catch: Exception -> L128
    L154:
        MediaScanner r42 = new MediaScanner(LMvdApp.n().getApplicationContext());     // Catch: DownloadFailException -> L83 IOException -> L85 FileNotFoundException -> L87 Exception -> L188
        File r43 = f94969e;     // Catch: DownloadFailException -> L83 IOException -> L85 FileNotFoundException -> L87 Exception -> L188
        if (r43 == null) goto L157;
        r42.scan(r43.getPath());     // Catch: DownloadFailException -> L83 IOException -> L85 FileNotFoundException -> L87 Exception -> L188
    L157:
        r4.j(r21, f94969e);     // Catch: DownloadFailException -> L83 IOException -> L85 FileNotFoundException -> L87 Exception -> L188
        r4.H(GraphResponse.SUCCESS_KEY);     // Catch: DownloadFailException -> L83 IOException -> L85 FileNotFoundException -> L87 Exception -> L188
        FirebaseAnalyticsUtils.y(r4.getApplicationContext(), "DOWNLOADS", "DOWNLOADED_VIDEO", "YES");     // Catch: DownloadFailException -> L83 IOException -> L85 FileNotFoundException -> L87 Exception -> L188
        goto L182
    L148:
        if (r39.exists() == false) goto L150;
        f94969e.delete();     // Catch: Exception -> L128
        r39.renameTo(f94969e);     // Catch: Exception -> L128
    L128:
        e = move-exception;
        Log.e("DM_DEBUG", "Audio download failed", e);     // Catch: DownloadFailException -> L83 IOException -> L85 FileNotFoundException -> L87 Exception -> L188
        goto L154
    L153:
        Log.d("DM_DEBUG", "audio url empty..." + r22);     // Catch: DownloadFailException -> L83 IOException -> L85 FileNotFoundException -> L87 Exception -> L188
        goto L154
    L111:
        if (DownloaderPolicy.l(r17.getURL().toString()) == false) goto L115;
        Log.e("DM_DEBUG", "Download redirect blocked: " + r17.getURL());     // Catch: DownloadFailException -> L83 IOException -> L85 FileNotFoundException -> L87 Exception -> L188
        r27.close();     // Catch: Throwable -> L189
    L114:
        r4.x();     // Catch: DownloadFailException -> L83 IOException -> L85 FileNotFoundException -> L87 Exception -> L188
        return;
    L96:
        f94970f = 0;     // Catch: DownloadFailException -> L83 IOException -> L85 FileNotFoundException -> L87 Exception -> L188
        r27 = new FileOutputStream(f94969e.getAbsolutePath(), false);     // Catch: DownloadFailException -> L83 IOException -> L85 FileNotFoundException -> L87 Exception -> L188
        goto L103
    L97:
        r111 = r110;
        f94970f = 0;     // Catch: DownloadFailException -> L83 IOException -> L85 FileNotFoundException -> L87 Exception -> L188
        r17.connect();     // Catch: DownloadFailException -> L83 IOException -> L85 FileNotFoundException -> L87 Exception -> L188
        Log.d("DM_DEBUG", "Response Code: " + ((HttpURLConnection) r17).getResponseCode());     // Catch: DownloadFailException -> L83 IOException -> L85 FileNotFoundException -> L87 Exception -> L188
        Log.d("DM_DEBUG", "Content-Type: " + r17.getContentType());     // Catch: DownloadFailException -> L83 IOException -> L85 FileNotFoundException -> L87 Exception -> L188
        Log.d("DM_DEBUG", "Content-Length: " + r17.getContentLength());     // Catch: DownloadFailException -> L83 IOException -> L85 FileNotFoundException -> L87 Exception -> L188
        File r44 = f94969e;     // Catch: DownloadFailException -> L83 IOException -> L85 FileNotFoundException -> L87 Exception -> L188
        if (r44 != null) goto L100;
    L102:
        r27 = null;
        goto L103
    L100:
        if (r44.createNewFile() == false) goto L102;
        r27 = new FileOutputStream(f94969e.getAbsolutePath(), false);     // Catch: DownloadFailException -> L83 IOException -> L85 FileNotFoundException -> L87 Exception -> L188
        goto L103
    L76:
        if (r7.mkdir() == true) goto L79;
        if (r7.createNewFile() == true) goto L79;
        ((onDownloadFailExceptionListener) f94987w.get()).C0("Can't create Download directory.");     // Catch: Exception -> L65 DownloadFailException -> L66 IOException -> L68 FileNotFoundException -> L70
        r4 = this;
        r4.H(r10);     // Catch: DownloadFailException -> L83 IOException -> L85 FileNotFoundException -> L87 Exception -> L188
        goto L182
    L87:
        e = e;
        r4 = r4;
    L175:
        WeakReference r45 = f94987w;
        if (r45 != null) goto L178;
    L180:
        r4.H(r3);
        goto L182
    L178:
        if (r45.get() == null) goto L180;
        ((onDownloadFailExceptionListener) f94987w.get()).C0(e.toString());
    L85:
        e = e;
        r4 = r4;
    L168:
        if (f94985u == true) goto L182;
        WeakReference r46 = f94987w;
        if (r46 != null) goto L172;
    L174:
        r4.H(r3);
        goto L182
    L172:
        if (r46.get() == null) goto L174;
        ((onDownloadFailExceptionListener) f94987w.get()).C0(e.toString());
    L83:
        e = e;
        r4 = r4;
    L160:
        if (f94985u == true) goto L182;
        WeakReference r47 = f94987w;
        if (r47 != null) goto L164;
    L166:
        r4.H(r3);
        goto L182
    L164:
        if (r47.get() == null) goto L166;
        ((onDownloadFailExceptionListener) f94987w.get()).C0(e.getMessage());
        goto L166
    L72:
        f94976l = r7.getAbsolutePath();     // Catch: Exception -> L65 DownloadFailException -> L66 IOException -> L68 FileNotFoundException -> L70
    L70:
        e = e;
        r4 = this;
        r3 = r10;
    L68:
        e = e;
        r4 = this;
        r3 = r10;
    L66:
        e = e;
        r4 = this;
        r3 = r10;
    L65:
        r4 = this;
        goto L182
    L47:
        r110 = "referer";
        r9 = "user_agent";
    L46:
        r110 = "referer";
        r9 = "user_agent";
    L59:
        r110 = "referer";
    L60:
        r23 = r11;
    L61:
        r23 = r11;
        r22 = r16;
        goto L59
    L31:
        if (r15.contains("range=") == false) goto L33;
        Log.e("DM_DEBUG", "Blocked range URL in DownloadManager: " + r15);     // Catch: Exception -> L190 DownloadFailException -> L22 IOException -> L24 FileNotFoundException -> L26
        H("failed");     // Catch: Exception -> L190 DownloadFailException -> L22 IOException -> L24 FileNotFoundException -> L26
        return;
    L26:
        e = e;
        r4 = this;
        r3 = "failed";
    L24:
        e = e;
        r4 = this;
        r3 = "failed";
    L22:
        e = e;
        r4 = this;
        r3 = "failed";
        goto L160
    }
}
