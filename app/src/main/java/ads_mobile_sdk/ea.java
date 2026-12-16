package ads_mobile_sdk;

import android.webkit.WebView;
import com.mbridge.msdk.MBridgeConstans;
import com.rocks.smartplaylist.data.SmartPlaylistEntity;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class ea {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d94 f3564b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3565c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f3566d;

    public ea(String r3) {
        a();
        this.f3563a = r3;
        this.f3564b = new d94(null);
    }

    public final void a() {
        this.f3566d = System.nanoTime();
        this.f3565c = 1;
    }

    public void b() {
        this.f3564b.clear();
    }

    public void c() {
    }

    public static JSONArray a(List r6) {
        JSONArray r3 = new JSONArray();
        Iterator r7 = r6.iterator();
    L4:
        if (r7.hasNext() == false) goto L9;
        ((eu0) ((xo) r7.next())).getClass();
        Iterator r4 = Collections.singletonList("1.0").iterator();
    L7:
        if (r4.hasNext() == false) goto L4;
        String r5 = (String) r4.next();
        JSONObject r8 = new JSONObject();
        r8.put("mechanism", "FireTVFOSDAT");
        r8.put("executionEnvironment", SmartPlaylistEntity.ORIGIN_NATIVE);
        r8.put("version", r5);
        r3.put(r8);
        goto L7
    L9:
        return r3;
    }

    public void a(ca r3, aa r4) {
        a(r3, r4, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(ca r6, aa r7, JSONObject r8) {
        String r9 = r6.f1855g;
        JSONObject r3 = new JSONObject();
        yh2.a(r3, "environment", MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        yh2.a(r3, "adSessionType", r7.f238h);
        yh2.a(r3, "deviceInfo", ch2.a());
        yh2.a(r3, "deviceCategory", so0.a(bh2.a()));
        JSONArray r4 = new JSONArray();
        r4.put("clid");
        r4.put("vlid");
        yh2.a(r3, "supports", r4);
        JSONObject r5 = new JSONObject();
        yh2.a(r5, HandleInvocationsFromAdViewer.KEY_OM_PARTNER, r7.f231a.f8761a);
        yh2.a(r5, HandleInvocationsFromAdViewer.KEY_OM_PARTNER_VERSION, r7.f231a.f8762b);
        yh2.a(r3, "omidNativeInfo", r5);
        JSONObject r10 = new JSONObject();
        yh2.a(r10, "libraryVersion", "1.6.9-google_20260729");
        yh2.a(r10, "appId", pk1.f12427b.f12428a.getApplicationContext().getPackageName());
        yh2.a(r3, MBridgeConstans.DYNAMIC_VIEW_WX_APP, r10);
        String r11 = r7.f237g;
        if (r11 == null) goto L5;
        yh2.a(r3, "contentUrl", r11);
    L5:
        String r12 = r7.f236f;
        if (r12 == null) goto L8;
        yh2.a(r3, "customReferenceData", r12);
    L8:
        JSONObject r13 = new JSONObject();
        Iterator r14 = Collections.unmodifiableList(r7.f233c).iterator();
        if (r14.hasNext() == true) goto L12;
        zg2.f19897a.a((WebView) this.f3564b.get(), "startSession", new Object[]{r9, r3, r13, r8});
        return;
    L12:
        r14.next().getClass();
        throw new ClassCastException();
    }

    public final void a(WebView r3) {
        this.f3564b = new d94(r3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(z9 r7) {
        zg2 r3 = zg2.f19897a;
        WebView r4 = (WebView) this.f3564b.get();
        String r5 = this.f3563a;
        JSONObject r6 = new JSONObject();
        yh2.a(r6, "impressionOwner", r7.f19751a);
        yh2.a(r6, "mediaEventsOwner", r7.f19752b);
        yh2.a(r6, "creativeType", r7.f19754d);
        yh2.a(r6, "impressionType", r7.f19755e);
        yh2.a(r6, "isolateVerificationScripts", Boolean.valueOf(r7.f19753c));
        r3.a(r4, "init", new Object[]{r6, r5});
    }
}
