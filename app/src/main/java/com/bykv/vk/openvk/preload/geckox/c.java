package com.bykv.vk.openvk.preload.geckox;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.vk.openvk.preload.geckox.model.CheckRequestBodyModel;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bykv.vk.openvk.preload.geckox.net.INetWork;
import com.bykv.vk.openvk.preload.geckox.statistic.IStatisticMonitor;
import java.io.File;
import java.io.InputStream;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static File f25732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Context f25733b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f25734c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Set<String> f25735g = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Map.Entry<String, JSONObject> f25736d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Map.Entry<String, JSONObject> f25737e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private INetWork f25738f;

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static c f25739a;

        static {
            f25739a = new c(0);
        }

        static /* synthetic */ c a() {
            return f25739a;
        }
    }

    static {
        f25735g = new HashSet(Arrays.asList(new String[]{"js", "css", "html", "ico", "jpeg", "jpg", "png", "gif", "woff", "svg", "ttf", "woff2", "webp", "otf", "sfnt"}));
    }

    /* synthetic */ c(byte r3) {
        this();
    }

    public static c a(Context r3) {
        f25733b = r3;
        if (f25732a != null) goto L6;
        f25732a = new File(f25733b.getCacheDir() + File.separator + "gecko");
    L6:
        return a.a();
    }

    private static String b(String r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        int r4 = r3.indexOf("?");
        if (r4 != (-1)) goto L9;
        return r3;
    L9:
        return r3.substring(0, r4);
    }

    private void c(String r3) {
        if (this.f25738f != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r3) == true) goto L12;
        this.f25738f.syncDoGet(r3);     // Catch: Throwable -> L8
        return;
    L12:
        return;
    }

    private c() {
    }

    public static com.bykv.vk.openvk.preload.falconx.loader.a b() {
        return new com.bykv.vk.openvk.preload.falconx.loader.a(f25733b, "f36c832c8dbb162c49b46a7a6dd47fbd", f25732a);
    L4:
        return null;
    }

    public static c a() {
        return a.a();
    }

    public static void a(String r3) {
        f25734c = r3;
    }

    public final void a(String r5, IStatisticMonitor r6, Set<String> r7, INetWork r8) {
        if (TextUtils.isEmpty(r5) == false) goto L5;
        return;
    L5:
        b r9 = new b(new b.a(f25733b).b(new String[]{"f36c832c8dbb162c49b46a7a6dd47fbd"}).a(new String[]{"f36c832c8dbb162c49b46a7a6dd47fbd"}).b().b(r5).a("9999999.0.0").a(new com.bykv.vk.openvk.preload.geckox.a.a.a.C0029a().a().a(com.bykv.vk.openvk.preload.geckox.a.a.b.f25673b).b()).a(f25732a).a().c(f25734c).a(r6).a(r8).a(SystemClock.elapsedRealtime()), (byte) 0);
        this.f25738f = r8;
        com.bykv.vk.openvk.preload.geckox.a r10 = com.bykv.vk.openvk.preload.geckox.a.a(r9);
        HashMap r11 = new HashMap();
        LinkedList r12 = new LinkedList();
        Iterator<String> r13 = r7.iterator();
    L7:
        if (r13.hasNext() == false) goto L9;
        r12.add(new CheckRequestBodyModel.TargetChannel(r13.next()));
        goto L7
    L9:
        r11.put("f36c832c8dbb162c49b46a7a6dd47fbd", r12);
        r10.a(r11);
    }

    private JSONObject a(String r6, String r7) {
        if (r6 == null) goto L34;
        if (r7 == null) goto L34;
        Map.Entry<String, JSONObject> r3 = this.f25736d;     // Catch: Throwable -> L35
        if (r3 != null) goto L10;
    L11:
        String r4 = com.bykv.vk.openvk.preload.geckox.utils.b.a(new com.bykv.vk.openvk.preload.falconx.loader.a(f25733b, "f36c832c8dbb162c49b46a7a6dd47fbd", f25732a).getInputStream(r6 + "/manifest.json"));     // Catch: Throwable -> L35
        if (TextUtils.isEmpty(r4) == false) goto L14;
        return null;
    L14:
        this.f25736d = new AbstractMap.SimpleEntry(r6, new JSONObject(r4));     // Catch: Throwable -> L35
    L15:
        Map.Entry<String, JSONObject> r5 = this.f25737e;     // Catch: Throwable -> L35
        if (r5 != null) goto L18;
    L19:
        String r8 = com.bykv.vk.openvk.preload.geckox.utils.b.a(new com.bykv.vk.openvk.preload.falconx.loader.a(f25733b, "f36c832c8dbb162c49b46a7a6dd47fbd", f25732a).getInputStream(r6 + "/md5_url_map.json"));     // Catch: Throwable -> L35
        if (TextUtils.isEmpty(r8) == false) goto L22;
        return null;
    L22:
        this.f25737e = new AbstractMap.SimpleEntry(r6, new JSONObject(r8));     // Catch: Throwable -> L35
    L23:
        JSONObject r9 = this.f25736d.getValue();     // Catch: Throwable -> L35
        JSONObject r10 = this.f25737e.getValue();     // Catch: Throwable -> L35
        String r11 = a(r7, r10);     // Catch: Throwable -> L35
        if (r9.has(r11) == false) goto L27;
        JSONObject r12 = r9.getJSONObject(r11);     // Catch: Throwable -> L35
        a(r9, r11, r7);     // Catch: Throwable -> L35
        return r12;
    L27:
        String r13 = b(r7);     // Catch: Throwable -> L35
        if (r13 != null) goto L30;
        return null;
    L30:
        String r14 = a(r13, r10);     // Catch: Throwable -> L35
        if (r9.has(r14) == false) goto L34;
        JSONObject r15 = r9.getJSONObject(r14);     // Catch: Throwable -> L35
        a(r9, r14, r7);     // Catch: Throwable -> L35
        return r15;
    L18:
        if (r6.equals(r5.getKey()) == true) goto L23;
    L10:
        if (r6.equals(r3.getKey()) == true) goto L15;
    L34:
        return null;
    }

    private static String a(String r3, JSONObject r4) {
        return r4.getJSONObject(r3).getString("md5");
    L4:
        return "";
    }

    private void a(JSONObject r4, String r5, String r6) {
        if ("once".equals(r4.getJSONObject(r5).optJSONObject("cacheStrategy").optString("hitStrategy")) == false) goto L9;
        r4.remove(r5);     // Catch: Throwable -> L6
        c(r6);     // Catch: Throwable -> L6
        return;
    L9:
        return;
    }

    public static void a(ILoader r3) {
        if (r3 == null) goto L8;
        r3.release();     // Catch: Throwable -> L5
        return;
    L9:
        return;
    }

    public final WebResourceResponseModel a(ILoader r8, String r9, String r10) {
        if (r8 != null) goto L7;
        return new WebResourceResponseModel(-1, null);
    L7:
        if (TextUtils.isEmpty(r10) == false) goto L10;
    L66:
        return new WebResourceResponseModel(1, null);
    L10:
        if (r10.matches("^https?:\\/\\/www\\.google-analytics\\.com/(?:ga|urchin|analytics)\\.js") == true) goto L66;
        if (r10.matches("^https?:\\/\\/www\\.googletagmanager\\.com\\/(gtag\\/js|gtm\\.js)") == true) goto L66;
        if (r10.matches("^https?:\\/\\/analytics\\.tiktok\\.com\\/i18n\\/pixel") == true) goto L66;
        if (r10.matches("https?:\\/\\/connect\\.facebook\\.net\\/(.*)\\/fbevents\\.js") == true) goto L66;
        if (r10.matches("https?:\\/\\/mc\\.yandex\\.ru\\/") == true) goto L66;
        if (r10.contains("jsonp") == true) goto L66;
        if (r10.contains("Callback") == true) goto L66;
        if (r10.contains("analytics.tiktok.com/i18n/pixel") == true) goto L66;
        if (r10.contains("google-analytics.com/analytics") == true) goto L66;
        if (r10.contains("connect.facebook.net") == true) goto L66;
        JSONObject r3 = a(r9, r10);     // Catch: Throwable -> L67
        Set<String> r5 = f25735g;     // Catch: Throwable -> L67
        String r11 = b(r10);     // Catch: Throwable -> L67
        int r6 = r11.lastIndexOf(".");     // Catch: Throwable -> L67
        if (r6 != (-1)) goto L33;
        String r12 = "";
    L35:
        if (r5.contains(r12) == false) goto L37;
        int r13 = 2;
    L38:
        if (r3 == null) goto L40;
        String r4 = r3.optString("fileName", null);     // Catch: Throwable -> L67
        if (r4 != null) goto L46;
        return new WebResourceResponseModel(r13, null);
    L46:
        if (r3.has("respHeader") == false) goto L48;
        JSONObject r7 = r3.getJSONObject("respHeader");     // Catch: Throwable -> L67
    L49:
        if (r7 == null) goto L51;
        String r14 = r9 + File.separator + r4;     // Catch: Throwable -> L67
        if (r8.exist(r14) == true) goto L55;
        InputStream r15 = null;
    L56:
        if (r15 == null) goto L58;
        HashMap r16 = new HashMap();     // Catch: Throwable -> L67
        Iterator<String> r17 = r7.keys();     // Catch: Throwable -> L67
    L61:
        if (r17.hasNext() == false) goto L64;
        String r18 = r17.next();     // Catch: Throwable -> L67
        r16.put(r18, r7.getString(r18));     // Catch: Throwable -> L67
        goto L61
    L64:
        return new WebResourceResponseModel(r13, com.bykv.vk.openvk.preload.falconx.a.a.a(r15, r16));
    L58:
        return new WebResourceResponseModel(r13, null);
    L55:
        r15 = r8.getInputStream(r14);     // Catch: Throwable -> L67
        goto L56
    L51:
        return new WebResourceResponseModel(r13, null);
    L48:
        r7 = null;
        goto L49
    L40:
        return new WebResourceResponseModel(r13, null);
    L37:
        r13 = -1;
        goto L38
    L33:
        r12 = r11.substring(r6 + 1);     // Catch: Throwable -> L67
        goto L35
    L68:
        return new WebResourceResponseModel(-1, null);
    }

    public static int a(ILoader r4, String r5) {
        if (r4 != null) goto L5;
        return 0;
    L5:
        if (r5 != null) goto L10;
        return 0;
    L10:
        return new com.bykv.vk.openvk.preload.falconx.loader.a(f25733b, "f36c832c8dbb162c49b46a7a6dd47fbd", f25732a).a(r5 + File.separator);
    L9:
        return 0;
    }
}
