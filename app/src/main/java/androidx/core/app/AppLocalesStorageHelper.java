package androidx.core.app;

import android.content.Context;
import android.util.Log;
import android.util.Xml;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlSerializer;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class AppLocalesStorageHelper {
    static final String APPLICATION_LOCALES_RECORD_FILE = "androidx.appcompat.app.AppCompatDelegate.application_locales_record_file";
    static final boolean DEBUG = false;
    static final String LOCALE_RECORD_ATTRIBUTE_TAG = "application_locales";
    static final String LOCALE_RECORD_FILE_TAG = "locales";
    static final String TAG = "AppLocalesStorageHelper";
    private static final Object sAppLocaleStorageSync = null;

    static {
        sAppLocaleStorageSync = new Object();
    }

    private AppLocalesStorageHelper() {
    }

    public static void persistLocales(@NonNull Context r5, @NonNull String r6) {
        Object r3 = sAppLocaleStorageSync;
        monitor-enter(r3);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (r6.equals("") == false) goto L44;
        r5.deleteFile(APPLICATION_LOCALES_RECORD_FILE);     // Catch: Throwable -> L9
        monitor-exit(r3);     // Catch: Throwable -> L9
        return;
    L44:
        FileOutputStream r7 = r5.openFileOutput(APPLICATION_LOCALES_RECORD_FILE, 0);     // Catch: Throwable -> L9 FileNotFoundException -> L29
        XmlSerializer r4 = Xml.newSerializer();     // Catch: Throwable -> L9
        r4.setOutput(r7, null);     // Catch: Throwable -> L18 Exception -> L20
        r4.startDocument("UTF-8", Boolean.TRUE);     // Catch: Throwable -> L18 Exception -> L20
        r4.startTag(null, LOCALE_RECORD_FILE_TAG);     // Catch: Throwable -> L18 Exception -> L20
        r4.attribute(null, LOCALE_RECORD_ATTRIBUTE_TAG, r6);     // Catch: Throwable -> L18 Exception -> L20
        r4.endTag(null, LOCALE_RECORD_FILE_TAG);     // Catch: Throwable -> L18 Exception -> L20
        r4.endDocument();     // Catch: Throwable -> L18 Exception -> L20
        if (r7 != null) goto L42;
    L24:
        monitor-exit(r3);     // Catch: Throwable -> L9
        return;
    L42:
        r7.close();     // Catch: Throwable -> L9 IOException -> L34
        goto L24
    L18:
        th = move-exception;
        if (r7 != null) goto L40;
    L28:
        throw th;     // Catch: Throwable -> L9
    L40:
        r7.close();     // Catch: Throwable -> L9 IOException -> L35
    L20:
        e = move-exception;
        Log.w(TAG, "Storing App Locales : Failed to persist app-locales in storage ", e);     // Catch: Throwable -> L18
        if (r7 == null) goto L24;
    L29:
        Log.w(TAG, String.format("Storing App Locales : FileNotFoundException: Cannot open file %s for writing ", new Object[]{APPLICATION_LOCALES_RECORD_FILE}));     // Catch: Throwable -> L9
    }

    @NonNull
    public static String readLocales(@NonNull Context r8) {
        Object r3 = sAppLocaleStorageSync;
        monitor-enter(r3);
        String r4 = "";
        FileInputStream r5 = r8.openFileInput(APPLICATION_LOCALES_RECORD_FILE);     // Catch: Throwable -> L26 FileNotFoundException -> L40
        XmlPullParser r6 = Xml.newPullParser();     // Catch: Throwable -> L14 Throwable -> L28
        r6.setInput(r5, "UTF-8");     // Catch: Throwable -> L14 Throwable -> L28
        int r7 = r6.getDepth();     // Catch: Throwable -> L14 Throwable -> L28
    L7:
        int r9 = r6.next();     // Catch: Throwable -> L14 Throwable -> L28
        if (r9 == 1) goto L23;
        if (r9 == 3) goto L12;
    L16:
        if (r9 == 3) goto L7;
        if (r9 == 4) goto L7;
        if (r6.getName().equals(LOCALE_RECORD_FILE_TAG) == false) goto L7;
        r4 = r6.getAttributeValue(null, LOCALE_RECORD_ATTRIBUTE_TAG);     // Catch: Throwable -> L14 Throwable -> L28
    L12:
        if (r6.getDepth() > r7) goto L16;
    L23:
        if (r5 == null) goto L32;
    L48:
        r5.close();     // Catch: Throwable -> L26 IOException -> L44
    L32:
        if (r4.isEmpty() == false) goto L35;
        r8.deleteFile(APPLICATION_LOCALES_RECORD_FILE);     // Catch: Throwable -> L26
    L35:
        monitor-exit(r3);     // Catch: Throwable -> L26
        return r4;
    L14:
        th = move-exception;
        if (r5 != null) goto L46;
    L39:
        throw th;     // Catch: Throwable -> L26
    L46:
        r5.close();     // Catch: Throwable -> L26 IOException -> L45
    L28:
        Log.w(TAG, "Reading app Locales : Unable to parse through file :androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");     // Catch: Throwable -> L14
        if (r5 == null) goto L32;
    L26:
        th = move-exception;
        throw th;
    L41:
        return "";
    }
}
