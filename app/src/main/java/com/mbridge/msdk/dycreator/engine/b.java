package com.mbridge.msdk.dycreator.engine;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.Xml;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.view.ViewCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.mbridge.msdk.dycreator.baseview.GradientOrientationUtils;
import com.mbridge.msdk.dycreator.utils.e;
import com.mbridge.msdk.dycreator.utils.g;
import com.mbridge.msdk.foundation.tools.i0;
import com.mbridge.msdk.foundation.tools.q0;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.SoftReference;
import java.lang.reflect.Field;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile b f53252g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SoftReference<HashMap<String, c>> f53253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SoftReference<HashMap<String, String>> f53254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SoftReference<HashMap<String, c>> f53255c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f53256d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f53257e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Context f53258f;

    private b() {
    }

    public static b a() {
        if (f53252g != null) goto L16;
        monitor-enter(b.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (f53252g != null) goto L11;
        f53252g = new b();     // Catch: Throwable -> L9
    L11:
        monitor-exit(b.class);     // Catch: Throwable -> L9
    L16:
        return f53252g;
    }

    public HashMap b() {
        SoftReference<HashMap<String, c>> r3 = this.f53253a;
        if (r3 != null) goto L5;
    L6:
        HashMap r4 = new HashMap(45);
        r4.put("layout_width", c.f53261b);
        r4.put("layout_height", c.f53263c);
        r4.put("orientation", c.f53265d);
        r4.put("layout_centerHorizontal", c.f53267e);
        r4.put("layout_centerVertical", c.f53269f);
        c r5 = c.f53281l;
        r4.put("layout_marginLeft", r5);
        c r6 = c.f53283m;
        r4.put("layout_marginRight", r6);
        r4.put("layout_margin", c.f53290q);
        r4.put("layout_gravity", c.f53291r);
        r4.put("layout_alignParentRight", c.f53292s);
        r4.put("layout_weight", c.f53297x);
        r4.put("contentDescription", c.W);
        r4.put("gravity", c.U);
        r4.put("id", c.f53259a);
        r4.put("layout_below", c.f53271g);
        r4.put("layout_above", c.f53273h);
        r4.put("layout_toLeftOf", c.f53277j);
        r4.put("layout_toRightOf", c.f53275i);
        r4.put("layout_toEndOf", c.f53279k);
        r4.put("background", c.Q);
        r4.put("layout_marginTop", c.f53285n);
        r4.put("layout_marginBottom", c.f53287o);
        r4.put("layout_marginLeft", r5);
        r4.put("layout_marginRight", r6);
        r4.put("layout_alignParentBottom", c.f53294u);
        r4.put("layout_alignParentTop", c.f53295v);
        r4.put("layout_alignParentLeft", c.f53293t);
        r4.put("layout_alignWithParentIfMissing", c.f53296w);
        r4.put("layout_alignTop", c.f53266d0);
        r4.put("layout_alignBottom", c.f53264c0);
        r4.put("layout_alignLeft", c.f53270f0);
        r4.put("layout_alignRight", c.f53272g0);
        r4.put("layout_centerInParent", c.f53268e0);
        r4.put("layout_alignParentEnd", c.f53298y);
        this.f53253a = new SoftReference(r4);
    L8:
        return this.f53253a.get();
    L5:
        if (r3.get() != null) goto L8;
        goto L6
    }

    public HashMap<String, c> c() {
        SoftReference<HashMap<String, c>> r3 = this.f53255c;
        if (r3 != null) goto L5;
    L6:
        HashMap r4 = new HashMap(55);
        r4.put("id", c.f53259a);
        r4.put("text", c.G);
        r4.put("ellipsize", c.H);
        r4.put("singleLine", c.I);
        r4.put("lines", c.K);
        r4.put("maxLength", c.J);
        r4.put("drawableLeft", c.f53260a0);
        r4.put("drawablePadding", c.f53262b0);
        r4.put("fadingEdge", c.L);
        r4.put("scrollHorizontally", c.M);
        r4.put("textColor", c.N);
        r4.put("textSize", c.O);
        r4.put("visibility", c.P);
        c r5 = c.Q;
        r4.put("background", r5);
        r4.put("textStyle", c.R);
        r4.put("style", c.S);
        r4.put("layout_width", c.f53261b);
        r4.put("layout_height", c.f53263c);
        r4.put("layout_below", c.f53271g);
        r4.put("layout_centerInParent", c.f53268e0);
        r4.put("contentDescription", c.W);
        r4.put("src", c.T);
        r4.put("gravity", c.U);
        r4.put("orientation", c.f53265d);
        r4.put("numColumns", c.V);
        r4.put("verticalSpacing", c.E);
        r4.put("horizontalSpacing", c.F);
        r4.put("background", r5);
        r4.put("layout_marginBottom", c.f53287o);
        r4.put("scaleType", c.X);
        r4.put(ViewHierarchyConstants.TAG_KEY, c.Y);
        r4.put("layout_gravity", c.f53291r);
        r4.put("parent_view", c.Z);
        r4.put("padding", c.f53274h0);
        r4.put("paddingTop", c.f53276i0);
        r4.put("paddingBottom", c.f53278j0);
        r4.put("paddingLeft", c.f53280k0);
        r4.put("paddingRight", c.f53282l0);
        r4.put("divider", c.f53299z);
        r4.put("scrollbars", c.A);
        r4.put("listSelector", c.B);
        this.f53255c = new SoftReference(r4);
    L8:
        return this.f53255c.get();
    L5:
        if (r3.get() != null) goto L8;
        goto L6
    }

    public int d(String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return ViewCompat.MEASURED_STATE_MASK;
    L5:
        if (r4.startsWith("#") == false) goto L17;
        int r3 = r4.length();
        if (r3 != 7) goto L11;
        return (int) Long.decode(r4.replace("#", "#FF")).longValue();
    L11:
        if (r3 == 9) goto L13;
        g.a("返回白色背景");
        return -1;
    L13:
        return (int) Long.decode(r4).longValue();
    L17:
        if (r4.startsWith("@color/") == false) goto L22;
        String r5 = r4.substring(7);
        return com.mbridge.msdk.foundation.controller.c.n().d().getColor(i0.a(com.mbridge.msdk.foundation.controller.c.n().d(), r5, "color"));
    L22:
        return ViewCompat.MEASURED_STATE_MASK;
    }

    public View e(String r4) {
        if (this.f53258f != null) goto L9;
    L8:
        return null;
    L9:
        a r3 = new a(this.f53258f);     // Catch: Exception -> L6
        new String();     // Catch: Exception -> L6
        g.a(r4.toString());     // Catch: Exception -> L6
        return r3.a(r4, null);
    L6:
        e = move-exception;
        q0.b("MBResource", e.getMessage());
        goto L8
    }

    public String f(String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return null;
    L5:
        if (r4.startsWith("@") == true) goto L7;
        return r4;
    L7:
        SoftReference<HashMap<String, String>> r3 = this.f53254b;
        if (r3 != null) goto L10;
    L11:
        this.f53254b = new SoftReference(d());
    L12:
        String r5 = r4.substring(8);
        if (this.f53254b.get() != null) goto L15;
        return null;
    L15:
        if (this.f53254b.get().size() <= 0) goto L29;
        String r6 = this.f53254b.get().get(r5);
        if (TextUtils.isEmpty(r6) == true) goto L25;
        return r6;
    L25:
        return com.mbridge.msdk.foundation.controller.c.n().d().getString(i0.a(com.mbridge.msdk.foundation.controller.c.n().d(), r5, TypedValues.Custom.S_STRING));
    L21:
        e = move-exception;
        q0.b("MBResource", e.getMessage());
        return null;
    L29:
        return null;
    L10:
        if (r3.get() != null) goto L12;
        goto L11
    }

    public void a(Context r3, String r4) {
    L5:
        e = move-exception;
        q0.b("MBResource", e.getMessage());
        return;
    L3:
        if (g.f53325a == false) goto L7;
        this.f53256d = r3.getFilesDir().toString();     // Catch: Exception -> L5
    L10:
        if (e.a(r3).heightPixels > 320) goto L12;
        this.f53257e = "/drawable-mdpi/";     // Catch: Exception -> L5
    L16:
        this.f53258f = r3;     // Catch: Exception -> L5
        com.mbridge.msdk.dycreator.utils.b.f53322a = a().d();     // Catch: Exception -> L5
        return;
    L12:
        if (g.f53325a == false) goto L14;
        this.f53257e = "/drawable-mdpi/";     // Catch: Exception -> L5
        goto L16
    L14:
        this.f53257e = "/drawable-hdpi/";     // Catch: Exception -> L5
        goto L16
    L7:
        this.f53256d = r4;     // Catch: Exception -> L5
        goto L10
    }

    public HashMap<String, String> d() {
        InputStream r3 = this.f53258f.getAssets().open("rv_binddatas.xml");     // Catch: IOException -> L5
    L7:
        XmlPullParser r4 = Xml.newPullParser();
        r4.setInput(r3, "utf-8");     // Catch: Exception -> L16
        HashMap<String, String> r5 = new HashMap();     // Catch: Exception -> L16
        int r6 = r4.getEventType();     // Catch: Exception -> L16
    L10:
        if (r6 == 1) goto L20;
        if (r6 != 2) goto L18;
        if (TypedValues.Custom.S_STRING.equals(r4.getName()) == false) goto L18;
        r5.put(r4.getAttributeValue(0), r4.nextText());     // Catch: Exception -> L16
    L18:
        r6 = r4.next();     // Catch: Exception -> L16
        goto L10
    L20:
        return r5;
    L16:
        e = move-exception;
        e.printStackTrace();
        return null;
    L5:
        e = move-exception;
        e.printStackTrace();
        r3 = null;
        goto L7
    }

    public void a(Context r4) {
    L8:
        e = move-exception;
        q0.b("MBResource", e.getMessage());
        return;
    L4:
        if (e.a(r4).heightPixels > 320) goto L6;
        this.f53257e = "/drawable-mdpi/";     // Catch: Exception -> L8
    L12:
        this.f53258f = r4;     // Catch: Exception -> L8
        com.mbridge.msdk.dycreator.utils.b.f53322a = a().d();     // Catch: Exception -> L8
        return;
    L6:
        if (g.f53325a == false) goto L10;
        this.f53257e = "/drawable-mdpi/";     // Catch: Exception -> L8
        goto L12
    L10:
        this.f53257e = "/drawable-hdpi/";     // Catch: Exception -> L8
        goto L12
    }

    public GradientDrawable a(String[] r5) {
        GradientDrawable r3 = new GradientDrawable(GradientOrientationUtils.getOrientation(r5[2]), new int[]{Color.parseColor(r5[0]), Color.parseColor(r5[1])});     // Catch: Exception -> L5
        r3.setGradientType(0);     // Catch: Exception -> L5
        return r3;
    L5:
        e = move-exception;
        q0.b("MBResource", e.getMessage());
        return null;
    }

    public int a(String r6) {
        return Integer.parseInt(r6);
    L4:
        int r3 = r6.indexOf("d");
        int r4 = r6.indexOf(CmcdData.STREAMING_FORMAT_SS);
        if (r3 != (-1)) goto L8;
        r3 = r4;
    L8:
        int r5 = Integer.parseInt(r6.substring(0, r3));
        if (r6.contains("d") == true) goto L11;
        r6.contains(CmcdData.STREAMING_FORMAT_SS);
        return r5;
    L11:
        return e.a(this.f53258f, r5);
    }

    public int b(String r6) {
        String[] r7 = r6.toUpperCase().split("\\|");
        int r3 = 48;
        Class<?> r4 = Class.forName("android.view.Gravity");     // Catch: Exception -> L8
        int r5 = 0;
    L5:
        if (r5 >= r7.length) goto L10;
        r3 = r4.getField(r7[r5]).getInt(null);     // Catch: Exception -> L8
        r5 = r5 + 1;
        goto L5
    L10:
        return r3;
    L8:
        e = move-exception;
        e.printStackTrace();
        return 48;
    }

    public void a(String r4, ImageView r5) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (r4.startsWith("@drawable/") == false) goto L19;
        Context r3 = this.f53258f;
        if (r3 == null) goto L20;
        Resources r6 = r3.getResources();     // Catch: Exception -> L10
        String r7 = com.mbridge.msdk.foundation.controller.c.n().i();     // Catch: Exception -> L10
        if (TextUtils.isEmpty(r7) == false) goto L12;
        r7 = this.f53258f.getPackageName();     // Catch: Exception -> L10
    L12:
        r5.setImageResource(r6.getIdentifier(r4, "drawable", r7));     // Catch: Exception -> L10
        return;
    L10:
        e = move-exception;
        q0.b("MBResource", e.getMessage());
        return;
    L20:
        return;
    }

    public int c(String r5) {
        if (this.f53258f == null) goto L16;
        String r3 = com.mbridge.msdk.foundation.controller.c.n().i();
        if (TextUtils.isEmpty(r3) == false) goto L7;
        r3 = this.f53258f.getPackageName();
    L7:
        StringBuilder r4 = new StringBuilder();
        r4.append(r3);
        r4.append(".R$");
        String[] r6 = r5.split("\\.");
        r4.append(r6[1]);
        Class<?> r7 = Class.forName(r4.toString());     // Catch: Exception -> L10
        Object r8 = r7.newInstance();     // Catch: Exception -> L10
        Field r9 = r7.getDeclaredField(r6[2]);     // Catch: Exception -> L10
        r9.setAccessible(true);     // Catch: Exception -> L10
        return ((Integer) r9.get(r8)).intValue();
    L10:
        e = move-exception;
        e.printStackTrace();
        return 0;
    L16:
        return 0;
    }
}
