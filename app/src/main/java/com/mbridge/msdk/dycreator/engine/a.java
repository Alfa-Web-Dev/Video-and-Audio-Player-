package com.mbridge.msdk.dycreator.engine;

import android.content.Context;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.InflateException;
import android.view.View;
import android.view.ViewGroup;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Class[] f53245e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final HashMap<String, Constructor> f53246f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static String f53247g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f53248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Context f53249b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object[] f53250c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f53251d;

    static {
        f53245e = new Class[]{Context.class, AttributeSet.class};
        f53246f = new HashMap();
        f53247g = "com.mbridge.msdk.dycreator.baseview.MB";
    }

    public a(Context r3) {
        this.f53248a = true;
        this.f53250c = new Object[2];
        this.f53249b = r3;
    }

    public Context a() {
        return this.f53249b;
    }

    protected View b(String r3, AttributeSet r4) throws ClassNotFoundException {
        if (r3.equals("MBStarLevelLayoutView") == true) goto L10;
        if (r3.equals("LuckPan") == true) goto L10;
        return a(r3, f53247g, r4);
    L10:
        return a(r3, "", r4);
    }

    public View a(String r3, ViewGroup r4) {
        if (r4 == null) goto L4;
        boolean r5 = true;
    L6:
        return a(r3, r4, r5);
    L4:
        r5 = false;
        goto L6
    }

    public View a(String r4, ViewGroup r5, boolean r6) {
        this.f53251d = System.currentTimeMillis();
        System.out.println("INFLATING from resource: " + r4);
        return a(a(r4), r5, r6);
    }

    private void b(XmlPullParser r5, View r6, AttributeSet r7) throws XmlPullParserException, IOException {
        int r3 = r5.getDepth();
    L3:
        int r4 = r5.next();
        if (r4 != 3) goto L8;
        if (r5.getDepth() > r3) goto L8;
        return;
    L8:
        if (r4 == 1) goto L42;
        if (r4 != 2) goto L3;
        String r8 = r5.getName();
        if ("requestFocus".equals(r8) == true) goto L14;
        if ("include".equals(r8) == true) goto L18;
        if ("merge".equals(r8) == true) goto L26;
        View r9 = a(r8, r7);
        ViewGroup r10 = (ViewGroup) r6;
        ViewGroup.LayoutParams r11 = r10.generateLayoutParams(r7);
        b(r5, r9, r7);
        r10.addView(r9, r11);
        goto L3
    L26:
        throw new InflateException("<merge /> must be the root element");
    L18:
        if (r5.getDepth() == 0) goto L21;
        a(r5, r6, r7);
        goto L3
    L21:
        throw new InflateException("<include /> cannot be the root element");
    L14:
        a(r5, r6);
        goto L3
    }

    public XmlPullParser a(String r3) {
        XmlPullParser r4 = Xml.newPullParser();
        r4.setInput(new FileInputStream(r3), "utf-8");     // Catch: Exception -> L5
        return r4;
    L5:
        e = move-exception;
        e.printStackTrace();
        return r4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [android.view.View, android.view.ViewGroup, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [android.view.View] */
    public View a(XmlPullParser r7, ViewGroup r8, boolean r9) {
        Object[] r3 = this.f53250c;
        monitor-enter(r3);
        AttributeSet r4 = Xml.asAttributeSet(r7);     // Catch: Throwable -> L16
        this.f53250c[0] = this.f53249b;     // Catch: Throwable -> L16
    L48:
        int r5 = r7.next();     // Catch: Throwable -> L16 IOException -> L18 XmlPullParserException -> L20
        if (r5 == 2) goto L10;
        if (r5 != 1) goto L48;
    L10:
        if (r5 != 2) goto L40;
        String r6 = r7.getName();     // Catch: Throwable -> L16 IOException -> L18 XmlPullParserException -> L20
        System.out.println("**************************");     // Catch: Throwable -> L16 IOException -> L18 XmlPullParserException -> L20
        System.out.println("Creating root view: " + r6);     // Catch: Throwable -> L16 IOException -> L18 XmlPullParserException -> L20
        System.out.println("**************************");     // Catch: Throwable -> L16 IOException -> L18 XmlPullParserException -> L20
        if ("merge".equals(r6) == false) goto L24;
        if (r8 == 0) goto L23;
        if (r9 == false) goto L23;
        b(r7, r8, r4);     // Catch: Throwable -> L16 IOException -> L18 XmlPullParserException -> L20
    L37:
        monitor-exit(r3);     // Catch: Throwable -> L16
        return r8;
    L23:
        throw new InflateException("<merge /> can be used only with a valid ViewGroup root and attachToRoot=true");     // Catch: Throwable -> L16 IOException -> L18 XmlPullParserException -> L20
    L24:
        View r10 = a(r6, r4);     // Catch: Throwable -> L16 IOException -> L18 XmlPullParserException -> L20
        if (r8 == 0) goto L29;
        System.out.println("Creating params from root: " + r8);     // Catch: Throwable -> L16 IOException -> L18 XmlPullParserException -> L20
        ViewGroup.LayoutParams r11 = r8.generateLayoutParams(r4);     // Catch: Throwable -> L16 IOException -> L18 XmlPullParserException -> L20
        if (r9 == true) goto L30;
        r10.setLayoutParams(r11);     // Catch: Throwable -> L16 IOException -> L18 XmlPullParserException -> L20
    L30:
        System.out.println("-----> start inflating children");     // Catch: Throwable -> L16 IOException -> L18 XmlPullParserException -> L20
        b(r7, r10, r4);     // Catch: Throwable -> L16 IOException -> L18 XmlPullParserException -> L20
        System.out.println("-----> done inflating children");     // Catch: Throwable -> L16 IOException -> L18 XmlPullParserException -> L20
        if (r8 == 0) goto L34;
        if (r9 == false) goto L34;
        r8.addView(r10, r11);     // Catch: Throwable -> L16 IOException -> L18 XmlPullParserException -> L20
    L34:
        if (r8 == 0) goto L36;
        if (r9 == true) goto L37;
    L36:
        r8 = r10;
        goto L37
    L29:
        r11 = null;
        goto L30
    L40:
        throw new InflateException(r7.getPositionDescription() + ": No start tag found!");     // Catch: Throwable -> L16 IOException -> L18 XmlPullParserException -> L20
    L18:
        e = move-exception;
        InflateException r12 = new InflateException(r7.getPositionDescription() + ": " + e.getMessage());     // Catch: Throwable -> L16
        r12.initCause(e);     // Catch: Throwable -> L16
        throw r12;     // Catch: Throwable -> L16
    L20:
        e = move-exception;
        InflateException r13 = new InflateException(e.getMessage());     // Catch: Throwable -> L16
        r13.initCause(e);     // Catch: Throwable -> L16
        throw r13;     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        throw th;
    }

    public final View a(String r6, String r7, AttributeSet r8) throws ClassNotFoundException, InflateException {
        HashMap<String, Constructor> r3 = f53246f;
        Constructor<?> r4 = r3.get(r6);
        Class<?> r5 = null;
        if (r4 == null) goto L29;
    L15:
        Object[] r9 = this.f53250c;     // Catch: Exception -> L7 ClassNotFoundException -> L9 NoSuchMethodException -> L11
        r9[1] = r8;     // Catch: Exception -> L7 ClassNotFoundException -> L9 NoSuchMethodException -> L11
        return (View) r4.newInstance(r9);
    L9:
        e = move-exception;
        throw e;
    L11:
        e = move-exception;
        StringBuilder r10 = new StringBuilder();
        r10.append(r8.getPositionDescription());
        r10.append(": Error inflating class ");
        if (r7 == null) goto L27;
        r6 = r7 + r6;
    L27:
        r10.append(r6);
        InflateException r11 = new InflateException(r10.toString());
        r11.initCause(e);
        throw r11;
    L7:
        e = move-exception;
        StringBuilder r12 = new StringBuilder();
        r12.append(r8.getPositionDescription());
        r12.append(": Error inflating class ");
        if (r5 != null) goto L20;
        String r13 = "<unknown>";
    L21:
        r12.append(r13);
        InflateException r14 = new InflateException(r12.toString());
        r14.initCause(e);
        throw r14;
    L20:
        r13 = r5.getName();
        goto L21
    L29:
        ClassLoader r15 = this.f53249b.getClassLoader();     // Catch: Exception -> L7 ClassNotFoundException -> L9 NoSuchMethodException -> L11
        if (r7 == null) goto L13;
        String r16 = r7 + r6;     // Catch: Exception -> L7 ClassNotFoundException -> L9 NoSuchMethodException -> L11
    L14:
        r5 = r15.loadClass(r16);     // Catch: Exception -> L7 ClassNotFoundException -> L9 NoSuchMethodException -> L11
        r4 = r5.getConstructor(f53245e);     // Catch: Exception -> L7 ClassNotFoundException -> L9 NoSuchMethodException -> L11
        r3.put(r6, r4);     // Catch: Exception -> L7 ClassNotFoundException -> L9 NoSuchMethodException -> L11
        goto L15
    L13:
        r16 = r6;
        goto L14
    }

    View a(String r6, AttributeSet r7) {
        if (r6.equals("view") == false) goto L5;
        r6 = r7.getAttributeValue(null, "class");
    L5:
        System.out.println("******** Creating view: " + r6);
    L13:
        e = move-exception;
        throw e;
    L11:
        e = move-exception;
        InflateException r3 = new InflateException(r7.getPositionDescription() + ": Error inflating class " + r6);
        r3.initCause(e);
        throw r3;
    L9:
        e = move-exception;
        InflateException r4 = new InflateException(r7.getPositionDescription() + ": Error inflating class " + r6);
        r4.initCause(e);
        throw r4;
    L7:
        if ((-1) != r6.indexOf(46)) goto L15;
        View r5 = b(r6, r7);     // Catch: Exception -> L9 ClassNotFoundException -> L11 InflateException -> L13
    L16:
        System.out.println("Created view is: " + r5);     // Catch: Exception -> L9 ClassNotFoundException -> L11 InflateException -> L13
        return r5;
    L15:
        r5 = a(r6, null, r7);     // Catch: Exception -> L9 ClassNotFoundException -> L11 InflateException -> L13
        goto L16
    }

    private void a(XmlPullParser r3, View r4) throws XmlPullParserException, IOException {
        r4.requestFocus();
        int r5 = r3.getDepth();
    L3:
        int r6 = r3.next();
        if (r6 != 3) goto L8;
        if (r3.getDepth() > r5) goto L8;
        return;
    L8:
        if (r6 != 1) goto L3;
    }

    private void a(XmlPullParser r6, View r7, AttributeSet r8) throws XmlPullParserException, IOException {
        if ((r7 instanceof ViewGroup) == false) goto L48;
        int r3 = r8.getAttributeResourceValue(null, "layout", 0);
        if (r3 != 0) goto L12;
        String r9 = r8.getAttributeValue(null, "layout");
        if (r9 != null) goto L11;
        throw new InflateException("You must specifiy a layout in the include tag: <include layout=\"@layout/layoutID\" />");
    L11:
        throw new InflateException("You must specifiy a valid layout reference. The layout ID " + r9 + " is not valid.");
    L12:
        XmlResourceParser r4 = a().getResources().getLayout(r3);
        AttributeSet r5 = Xml.asAttributeSet(r4);     // Catch: Throwable -> L22
    L14:
        int r10 = r4.next();     // Catch: Throwable -> L22
        if (r10 == 2) goto L18;
        if (r10 != 1) goto L14;
    L18:
        if (r10 != 2) goto L44;
        String r11 = r4.getName();     // Catch: Throwable -> L22
        if ("merge".equals(r11) == false) goto L24;
        b(r4, r7, r5);     // Catch: Throwable -> L22
    L34:
        r4.close();
        int r12 = r6.getDepth();
    L35:
        int r13 = r6.next();
        if (r13 != 3) goto L39;
        if (r6.getDepth() > r12) goto L39;
        return;
    L39:
        if (r13 != 1) goto L35;
        return;
    L24:
        View r14 = a(r11, r5);     // Catch: Throwable -> L22
        ViewGroup r15 = (ViewGroup) r7;     // Catch: Throwable -> L22
        ViewGroup.LayoutParams r16 = r15.generateLayoutParams(r8);     // Catch: Throwable -> L28 RuntimeException -> L30
        if (r16 != null) goto L32;
    L33:
        b(r4, r14, r5);     // Catch: Throwable -> L22
        r15.addView(r14);     // Catch: Throwable -> L22
    L32:
        r14.setLayoutParams(r16);     // Catch: Throwable -> L22
        goto L33
    L30:
        r16 = r15.generateLayoutParams(r5);     // Catch: Throwable -> L28
        if (r16 == null) goto L33;
    L28:
        th = move-exception;
        throw th;     // Catch: Throwable -> L22
    L44:
        throw new InflateException(r4.getPositionDescription() + ": No start tag found!");     // Catch: Throwable -> L22
    L22:
        th = move-exception;
        r4.close();
        throw th;
    L48:
        throw new InflateException("<include /> can only be used inside of a ViewGroup");
    }
}
