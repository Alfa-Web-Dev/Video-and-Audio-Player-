package com.mbridge.msdk.config.dynamic;

import android.content.Context;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.InflateException;
import android.view.View;
import android.view.ViewGroup;
import com.mbridge.msdk.foundation.tools.q0;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Class<?>[] f52514d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final HashMap<String, Constructor<?>> f52515e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f52516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.mbridge.msdk.config.dynamic.binddata.wrapper.a f52517b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object[] f52518c;

    static {
        f52514d = new Class[]{Context.class, AttributeSet.class};
        f52515e = new HashMap();
    }

    public b(Context r3, com.mbridge.msdk.config.dynamic.binddata.wrapper.a r4) {
        this.f52518c = new Object[2];
        this.f52516a = r3;
        this.f52517b = r4;
    }

    private void b(XmlPullParser r3, View r4, AttributeSet r5) throws XmlPullParserException, IOException {
        if ((r4 instanceof ViewGroup) == false) goto L36;
        int r6 = r5.getAttributeResourceValue(null, "layout", 0);
        if (r6 != 0) goto L40;
        String r7 = r5.getAttributeValue(null, "layout");
        if (r7 != null) goto L11;
        throw new InflateException("You must specify a layout in the include tag: <include layout=\"@layout/layoutID\" />");
    L11:
        throw new InflateException("You must specify a valid layout reference. The layout ID " + r7 + " is not valid.");
    L40:
        XmlResourceParser r8 = this.f52516a.getResources().getLayout(r6);     // Catch: Exception -> L23
        AttributeSet r9 = Xml.asAttributeSet(r8);     // Catch: Throwable -> L19
        if (r8.next() != 2) goto L26;
        if ("merge".equals(r8.getName()) == false) goto L21;
        a(r8, r4, r9);     // Catch: Throwable -> L19
    L21:
        r8.close();     // Catch: Exception -> L23
        return;
    L26:
        throw new InflateException(r8.getPositionDescription() + ": No start tag found!");     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        if (r8 != null) goto L37;
    L32:
        throw th;     // Catch: Exception -> L23
    L37:
        r8.close();     // Catch: Throwable -> L30
    L30:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Exception -> L23
    L23:
        e = move-exception;
        throw new InflateException(e);
    L36:
        throw new InflateException("<include /> can only be used inside of a ViewGroup");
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

    public View a(String r3, ViewGroup r4, boolean r5) {
        return a(a(r3), r4, r5);
    }

    public XmlPullParser a(String r4) {
        XmlPullParser r3 = Xml.newPullParser();
        r3.setInput(new FileInputStream(r4), "utf-8");     // Catch: Exception -> L5
        return r3;
    L5:
        e = move-exception;
        q0.b("ComponentLayoutInflate", e.getMessage(), e);
        return r3;
    }

    private View a(XmlPullParser r7, ViewGroup r8, boolean r9) {
        Object[] r3 = this.f52518c;
        monitor-enter(r3);
        AttributeSet r4 = Xml.asAttributeSet(r7);     // Catch: Throwable -> L12
        this.f52518c[0] = this.f52516a;     // Catch: Throwable -> L12
    L14:
        e = move-exception;
        throw new InflateException(r7.getPositionDescription() + ": " + e.getMessage(), e);     // Catch: Throwable -> L12
    L16:
        e = move-exception;
        throw new InflateException(e.getMessage(), e);     // Catch: Throwable -> L12
    L6:
        if (r7.next() != 2) goto L24;
        String r5 = r7.getName();     // Catch: Throwable -> L12 IOException -> L14 XmlPullParserException -> L16
        q0.d("ComponentLayoutInflate", "********Creating root view: " + r5);     // Catch: Throwable -> L12 IOException -> L14 XmlPullParserException -> L16
        if ("merge".equals(r5) == false) goto L20;
        if (r8 == null) goto L19;
        if (r9 == false) goto L19;
        a(r7, r8, r4);     // Catch: Throwable -> L12 IOException -> L14 XmlPullParserException -> L16
        View r10 = r8;
    L21:
        monitor-exit(r3);     // Catch: Throwable -> L12
        return r10;
    L19:
        throw new InflateException("<merge /> can be used only with a valid ViewGroup root and attachToRoot=true");     // Catch: Throwable -> L12 IOException -> L14 XmlPullParserException -> L16
    L20:
        View r11 = a(r5, r4, r8);     // Catch: Throwable -> L12 IOException -> L14 XmlPullParserException -> L16
        a(r7, r11, r4);     // Catch: Throwable -> L12 IOException -> L14 XmlPullParserException -> L16
        r10 = r11;
        goto L21
    L24:
        throw new InflateException(r7.getPositionDescription() + ": No start tag found!");     // Catch: Throwable -> L12 IOException -> L14 XmlPullParserException -> L16
    L12:
        th = move-exception;
        throw th;
    }

    private View a(String r4, AttributeSet r5, ViewGroup r6) {
        /*  JADX ERROR: Simple mode code generation failed
            java.lang.IndexOutOfBoundsException: Index 0 out of bounds for length 0
            	at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
            	at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
            	at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
            	at java.base/java.util.Objects.checkIndex(Objects.java:385)
            	at java.base/java.util.ArrayList.get(ArrayList.java:427)
            	at jadx.core.codegen.MethodGen.generateSimpleCode(MethodGen.java:354)
            	at jadx.core.codegen.MethodGen.addSimpleMethodCode(MethodGen.java:316)
            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:279)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
            */
        /*
            this = this;
            java.lang.String r0 = "view"
            boolean r0 = r4.equals(r0)
            r1 = 0
            if (r0 == 0) goto Lf
            java.lang.String r4 = "class"
            java.lang.String r4 = r5.getAttributeValue(r1, r4)
        Lf:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = "******** Creating view: "
            r0.append(r2)
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            java.lang.String r2 = "ComponentLayoutInflate"
            com.mbridge.msdk.foundation.tools.q0.d(r2, r0)
            r0 = 46
            int r0 = r4.indexOf(r0)     // Catch: java.lang.Exception -> L31 android.view.InflateException -> L33
            r2 = -1
            if (r2 != r0) goto L35
            java.lang.String r1 = "com.mbridge.msdk.config.dynamic.baseview.Component"
            goto L35
        L31:
            r6 = move-exception
            goto L3f
        L33:
            r4 = move-exception
            goto L5d
        L35:
            android.view.View r0 = r3.a(r4, r1, r5)     // Catch: java.lang.Exception -> L31 android.view.InflateException -> L33
            com.mbridge.msdk.config.dynamic.binddata.wrapper.a r1 = r3.f52517b     // Catch: java.lang.Exception -> L31 android.view.InflateException -> L33
            com.mbridge.msdk.config.dynamic.utils.a.a(r0, r5, r6, r1)     // Catch: java.lang.Exception -> L31 android.view.InflateException -> L33
            return r0
        L3f:
            android.view.InflateException r0 = new android.view.InflateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r5 = r5.getPositionDescription()
            r1.append(r5)
            java.lang.String r5 = ": Error inflating class "
            r1.append(r5)
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            r0.<init>(r4, r6)
            throw r0
        L5d:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.config.dynamic.b.a(java.lang.String, android.util.AttributeSet, android.view.ViewGroup):android.view.View");
    }

    public final View a(String r5, String r6, AttributeSet r7) throws ClassNotFoundException, InflateException {
        HashMap<String, Constructor<?>> r3 = f52515e;
        Constructor<?> r4 = r3.get(r5);
        if (r6 == null) goto L5;
        String r8 = r6 + r5;
    L6:
        Class<?> r9 = null;
        if (r4 != null) goto L15;
        r9 = this.f52516a.getClassLoader().loadClass(r8);     // Catch: Exception -> L9 ClassNotFoundException -> L11 NoSuchMethodException -> L13
        r4 = r9.getConstructor(f52514d);     // Catch: Exception -> L9 ClassNotFoundException -> L11 NoSuchMethodException -> L13
        r3.put(r5, r4);     // Catch: Exception -> L9 ClassNotFoundException -> L11 NoSuchMethodException -> L13
    L16:
        Object[] r10 = this.f52518c;     // Catch: Exception -> L9 ClassNotFoundException -> L11 NoSuchMethodException -> L13
        r10[1] = r7;     // Catch: Exception -> L9 ClassNotFoundException -> L11 NoSuchMethodException -> L13
        return (View) r4.newInstance(r10);
    L15:
        r9 = this.f52516a.getClassLoader().loadClass(r8);     // Catch: Exception -> L9 ClassNotFoundException -> L11 NoSuchMethodException -> L13
    L11:
        e = move-exception;
        throw e;
    L13:
        e = move-exception;
        throw new InflateException(r7.getPositionDescription() + ": Error inflating class " + r8, e);
    L9:
        e = move-exception;
        StringBuilder r11 = new StringBuilder();
        r11.append(r7.getPositionDescription());
        r11.append(": Error inflating class ");
        if (r9 != null) goto L21;
        String r12 = "<unknown>";
    L22:
        r11.append(r12);
        throw new InflateException(r11.toString(), e);
    L21:
        r12 = r9.getName();
        goto L22
    L5:
        r8 = r5;
        goto L6
    }

    private void a(XmlPullParser r4, View r5, AttributeSet r6) throws XmlPullParserException, IOException {
        int r3 = r4.getDepth();
    L3:
        int r7 = r4.next();
        if (r7 != 3) goto L8;
        if (r4.getDepth() > r3) goto L8;
        return;
    L8:
        if (r7 == 1) goto L42;
        if (r7 != 2) goto L3;
        String r8 = r4.getName();
        if ("requestFocus".equals(r8) == true) goto L14;
        if ("include".equals(r8) == true) goto L18;
        if ("merge".equals(r8) == true) goto L26;
        a(r4, a(r8, r6, (ViewGroup) r5), r6);
        goto L3
    L26:
        throw new InflateException("<merge /> must be the root element");
    L18:
        if (r4.getDepth() == 0) goto L21;
        b(r4, r5, r6);
        goto L3
    L21:
        throw new InflateException("<include /> cannot be the root element");
    L14:
        r5.requestFocus();
        goto L3
    }
}
