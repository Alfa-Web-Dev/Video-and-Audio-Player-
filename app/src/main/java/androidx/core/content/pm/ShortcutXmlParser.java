package androidx.core.content.pm;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.content.res.XmlResourceParser;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class ShortcutXmlParser {
    private static final String ATTR_SHORTCUT_ID = "shortcutId";
    private static final Object GET_INSTANCE_LOCK = null;
    private static final String META_DATA_APP_SHORTCUTS = "android.app.shortcuts";
    private static final String TAG = "ShortcutXmlParser";
    private static final String TAG_SHORTCUT = "shortcut";
    private static volatile ArrayList<String> sShortcutIds;

    static {
        GET_INSTANCE_LOCK = new Object();
    }

    private ShortcutXmlParser() {
    }

    private static String getAttributeValue(XmlPullParser r3, String r4) {
        String r5 = r3.getAttributeValue("http://schemas.android.com/apk/res/android", r4);
        if (r5 == null) goto L5;
        return r5;
    L5:
        return r3.getAttributeValue(null, r4);
    }

    @NonNull
    @WorkerThread
    public static List<String> getShortcutIds(@NonNull Context r3) {
        if (sShortcutIds != null) goto L16;
        Object r4 = GET_INSTANCE_LOCK;
        monitor-enter(r4);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (sShortcutIds != null) goto L11;
        sShortcutIds = new ArrayList();     // Catch: Throwable -> L9
        sShortcutIds.addAll(parseShortcutIds(r3));     // Catch: Throwable -> L9
    L11:
        monitor-exit(r4);     // Catch: Throwable -> L9
    L16:
        return sShortcutIds;
    }

    @NonNull
    private static XmlResourceParser getXmlResourceParser(Context r3, ActivityInfo r4) {
        XmlResourceParser r5 = r4.loadXmlMetaData(r3.getPackageManager(), META_DATA_APP_SHORTCUTS);
        if (r5 == null) goto L6;
        return r5;
    L6:
        throw new IllegalArgumentException("Failed to open android.app.shortcuts meta-data resource of " + r4.name);
    }

    @NonNull
    private static Set<String> parseShortcutIds(@NonNull Context r5) {
        HashSet r3 = new HashSet();
        Intent r4 = new Intent("android.intent.action.MAIN");
        r4.addCategory("android.intent.category.LAUNCHER");
        r4.setPackage(r5.getPackageName());
        List<ResolveInfo> r6 = r5.getPackageManager().queryIntentActivities(r4, 128);
        if (r6 != null) goto L5;
    L29:
        return r3;
    L5:
        if (r6.size() == 0) goto L29;
        Iterator<ResolveInfo> r7 = r6.iterator();     // Catch: Exception -> L19
    L9:
        if (r7.hasNext() == false) goto L29;
        ActivityInfo r8 = r7.next().activityInfo;     // Catch: Exception -> L19
        Bundle r9 = r8.metaData;     // Catch: Exception -> L19
        if (r9 == null) goto L9;
        if (r9.containsKey(META_DATA_APP_SHORTCUTS) == false) goto L9;
        XmlResourceParser r10 = getXmlResourceParser(r5, r8);     // Catch: Exception -> L19
        r3.addAll(parseShortcutIds(r10));     // Catch: Throwable -> L21
        if (r10 == null) goto L9;
        r10.close();     // Catch: Exception -> L19
        goto L9
    L21:
        th = move-exception;
        if (r10 != null) goto L30;
    L27:
        throw th;     // Catch: Exception -> L19
    L30:
        r10.close();     // Catch: Throwable -> L25
    L25:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Exception -> L19
    L19:
        e = move-exception;
        Log.e(TAG, "Failed to parse the Xml resource: ", e);
        goto L29
    }

    @NonNull
    @VisibleForTesting
    public static List<String> parseShortcutIds(@NonNull XmlPullParser r6) throws IOException, XmlPullParserException {
        ArrayList r3 = new ArrayList(1);
    L3:
        int r4 = r6.next();
        if (r4 == 1) goto L18;
        if (r4 == 3) goto L8;
    L9:
        int r5 = r6.getDepth();
        String r7 = r6.getName();
        if (r4 != 2) goto L3;
        if (r5 != 2) goto L3;
        if (TAG_SHORTCUT.equals(r7) == false) goto L3;
        String r8 = getAttributeValue(r6, ATTR_SHORTCUT_ID);
        if (r8 == null) goto L3;
        r3.add(r8);
        goto L3
    L8:
        if (r6.getDepth() > 0) goto L9;
    L18:
        return r3;
    }
}
