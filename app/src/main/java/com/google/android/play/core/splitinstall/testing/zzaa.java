package com.google.android.play.core.splitinstall.testing;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes4.dex */
public final class zzaa {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.android.play.core.splitinstall.internal.zzu f34785c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final XmlPullParser f34786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zzu f34787b;

    static {
        f34785c = new com.google.android.play.core.splitinstall.internal.zzu("LocalTestingConfigParser");
    }

    zzaa(XmlPullParser r3) {
        this.f34786a = r3;
        this.f34787b = zzv.c();
    }

    public static zzv a(File r5) {
        File r3 = new File(r5, "local_testing_config.xml");
        if (r3.exists() == false) goto L5;
        FileReader r6 = new FileReader(r3);     // Catch: Throwable -> L10 XmlPullParserException -> L12 IOException -> L14
        XmlPullParser r4 = XmlPullParserFactory.newInstance().newPullParser();     // Catch: Throwable -> L16
        r4.setInput(r6);     // Catch: Throwable -> L16
        final zzaa r7 = new zzaa(r4);     // Catch: Throwable -> L16
        r7.e("local-testing-config", new zzy(r7));     // Catch: Throwable -> L16
        zzv r8 = r7.f34787b.e();     // Catch: Throwable -> L16
        r6.close();     // Catch: Throwable -> L10 XmlPullParserException -> L12 IOException -> L14
        return r8;
    L16:
        th = move-exception;
        r6.close();     // Catch: Throwable -> L19
    L21:
        throw th;     // Catch: Throwable -> L10 XmlPullParserException -> L12 IOException -> L14
    L19:
        th = move-exception;
        Throwable.class.getDeclaredMethod("addSuppressed", new Class[]{Throwable.class}).invoke(th, new Object[]{th});     // Catch: Exception -> L24
    L10:
        e = move-exception;
        f34785c.e("%s can not be parsed, using default. Error: %s", new Object[]{"local_testing_config.xml", e.getMessage()});
        return zzv.f34833a;
    L5:
        return zzv.f34833a;
    }

    public static /* synthetic */ void b(final zzaa r3) {
        int r4 = 0;
    L4:
        if (r4 >= r3.f34786a.getAttributeCount()) goto L9;
        if ("defaultErrorCode".equals(r3.f34786a.getAttributeName(r4)) == false) goto L8;
        r3.f34787b.a(com.google.android.play.core.splitinstall.model.zza.a(r3.f34786a.getAttributeValue(r4)));
    L8:
        r4 = r4 + 1;
        goto L4
    L9:
        r3.e("split-install-error", new zzw(r3));
    }

    public static /* synthetic */ void c(zzaa r6) {
        int r3 = 0;
        String r4 = null;
        String r5 = null;
    L4:
        if (r3 >= r6.f34786a.getAttributeCount()) goto L12;
        if ("module".equals(r6.f34786a.getAttributeName(r3)) == false) goto L9;
        r4 = r6.f34786a.getAttributeValue(r3);
    L9:
        if ("errorCode".equals(r6.f34786a.getAttributeName(r3)) == false) goto L11;
        r5 = r6.f34786a.getAttributeValue(r3);
    L11:
        r3 = r3 + 1;
        goto L4
    L12:
        if (r4 == null) goto L19;
        if (r5 == null) goto L19;
        r6.f34787b.d().put(r4, Integer.valueOf(com.google.android.play.core.splitinstall.model.zza.a(r5)));
    L16:
        if (r6.f34786a.next() != 3) goto L16;
        return;
    L19:
        throw new XmlPullParserException(String.format("'%s' element does not contain 'module'/'errorCode' attributes.", new Object[]{"split-install-error"}), r6.f34786a, null);
    }

    private final void e(String r3, zzz r4) {
    L2:
        int r5 = this.f34786a.next();
        if (r5 == 3) goto L14;
        if (r5 == 1) goto L22;
        if (this.f34786a.getEventType() != 2) goto L2;
        if (this.f34786a.getName().equals(r3) == false) goto L13;
        r4.zza();
        goto L2
    L13:
        throw new XmlPullParserException(String.format("Expected '%s' tag but found '%s'.", new Object[]{r3, this.f34786a.getName()}), this.f34786a, null);
    L22:
        return;
    }

    final /* synthetic */ void d() {
        e("split-install-errors", new zzx(this));
    }
}
