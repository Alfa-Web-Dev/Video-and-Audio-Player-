package com.google.android.play.core.splitinstall;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.os.Bundle;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class zzs {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.android.play.core.splitinstall.internal.zzu f34922c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f34923d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f34924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f34925b;

    static {
        f34922c = new com.google.android.play.core.splitinstall.internal.zzu("SplitInstallInfoProvider");
    }

    zzs(Context r3) {
        this.f34924a = r3;
        this.f34925b = r3.getPackageName();
    }

    public static String b(String r3) {
        if (r3.startsWith("config.") == false) goto L7;
        return "";
    L7:
        return r3.split("\\.config\\.", 2)[0];
    }

    public static boolean e(String r3) {
        if (r3.startsWith("config.") == false) goto L5;
        return true;
    L5:
        if (r3.contains(".config.") == true) goto L11;
        return false;
    L11:
        return true;
    }

    public static final Set f(PackageInfo r3) {
        HashSet r4 = new HashSet();
        Iterator r5 = h(r3).iterator();
    L4:
        if (r5.hasNext() == false) goto L8;
        String r6 = (String) r5.next();
        if (e(r6) == true) goto L4;
        r4.add(r6);
        goto L4
    L8:
        return r4;
    }

    private final PackageInfo g() {
        return this.f34924a.getPackageManager().getPackageInfo(this.f34925b, 128);
    L4:
        f34922c.b("App is not found in PackageManager", new Object[0]);
        return null;
    }

    private static final Set h(PackageInfo r5) {
        Bundle r3 = r5.applicationInfo.metaData;
        HashSet r4 = new HashSet();
        if (r3 == null) goto L12;
        String r6 = r3.getString("com.android.dynamic.apk.fused.modules");
        if (r6 != null) goto L8;
    L11:
        f34922c.a("App has no fused modules.", new Object[0]);
        goto L12
    L8:
        if (r6.isEmpty() == true) goto L11;
        Collections.addAll(r4, r6.split(",", -1));
        r4.remove("");
        r4.remove(TtmlNode.RUBY_BASE);
    L12:
        String[] r7 = r5.splitNames;
        if (r7 == null) goto L15;
        f34922c.a("Adding splits from package manager: %s", new Object[]{Arrays.toString(r7)});
        Collections.addAll(r4, r7);
    L16:
        zzq r8 = zzr.a();
        if (r8 == null) goto L19;
        r4.addAll(r8.zza());
    L19:
        return r4;
    L15:
        f34922c.a("No splits are found or app cannot be found in package manager.", new Object[0]);
        goto L16
    }

    public final zzk a(Bundle r4) {
        if (r4 != null) goto L6;
        f34922c.e("No metadata found in Context.", new Object[0]);
        return null;
    L6:
        int r5 = r4.getInt("com.android.vending.splits");
        if (r5 != 0) goto L17;
        f34922c.e("No metadata found in AndroidManifest.", new Object[0]);
        return null;
    L17:
        XmlResourceParser r6 = this.f34924a.getResources().getXml(r5);     // Catch: Resources.NotFoundException -> L15
        zzk r7 = zzbg.a(r6, new zzi());
        if (r7 != null) goto L14;
        f34922c.e("Can't parse languages metadata.", new Object[0]);
    L14:
        return r7;
    L15:
        f34922c.e("Resource with languages metadata doesn't exist.", new Object[0]);
        return null;
    }

    public final Set c() {
        PackageInfo r3 = g();
        if (r3 == null) goto L10;
        if (r3.applicationInfo == null) goto L10;
        return f(r3);
    L10:
        return new HashSet();
    }

    public final Set d() {
        PackageInfo r3 = g();
        HashSet r4 = null;
        if (r3 == null) goto L16;
        ApplicationInfo r5 = r3.applicationInfo;
        if (r5 == null) goto L16;
        zzk r6 = a(r5.metaData);
        if (r6 != null) goto L10;
        return null;
    L10:
        r4 = new HashSet();
        Set r7 = h(r3);
        r7.add("");
        Set r8 = f(r3);
        r8.add("");
        Iterator r9 = r6.a(r8).entrySet().iterator();
    L12:
        if (r9.hasNext() == false) goto L16;
        Map.Entry r10 = (Map.Entry) r9.next();
        if (r7.containsAll((Collection) r10.getValue()) == false) goto L12;
        r4.add((String) r10.getKey());
    L16:
        return r4;
    }
}
