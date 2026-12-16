package androidx.core.content;

import android.annotation.SuppressLint;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.content.res.XmlResourceParser;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import androidx.annotation.CallSuper;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.XmlRes;
import androidx.core.util.ObjectsCompat;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class FileProvider extends ContentProvider {
    private static final String ATTR_NAME = "name";
    private static final String ATTR_PATH = "path";
    private static final String[] COLUMNS = null;
    private static final File DEVICE_ROOT = null;
    private static final String DISPLAYNAME_FIELD = "displayName";
    private static final String META_DATA_FILE_PROVIDER_PATHS = "android.support.FILE_PROVIDER_PATHS";
    private static final String TAG_CACHE_PATH = "cache-path";
    private static final String TAG_EXTERNAL = "external-path";
    private static final String TAG_EXTERNAL_CACHE = "external-cache-path";
    private static final String TAG_EXTERNAL_FILES = "external-files-path";
    private static final String TAG_EXTERNAL_MEDIA = "external-media-path";
    private static final String TAG_FILES_PATH = "files-path";
    private static final String TAG_ROOT_PATH = "root-path";

    @GuardedBy("sCache")
    private static final HashMap<String, PathStrategy> sCache = null;

    @GuardedBy("mLock")
    private String mAuthority;

    @Nullable
    @GuardedBy("mLock")
    private PathStrategy mLocalPathStrategy;

    @NonNull
    private final Object mLock;
    private final int mResourceId;

    @RequiresApi(21)
    static class Api21Impl {
        private Api21Impl() {
        }

        static File[] getExternalMediaDirs(Context r3) {
            return r3.getExternalMediaDirs();
        }
    }

    interface PathStrategy {
        File getFileForUri(Uri r3);

        Uri getUriForFile(File r3);
    }

    static class SimplePathStrategy implements PathStrategy {
        private final String mAuthority;
        private final HashMap<String, File> mRoots;

        SimplePathStrategy(String r3) {
            this.mRoots = new HashMap();
            this.mAuthority = r3;
        }

        private boolean belongsToRoot(@NonNull String r3, @NonNull String r4) {
            String r5 = FileProvider.access$000(r3);
            String r6 = FileProvider.access$000(r4);
            if (r5.equals(r6) == false) goto L5;
            return true;
        L5:
            if (r5.startsWith(r6 + '/') == true) goto L11;
            return false;
        L11:
            return true;
        }

        void addRoot(String r4, File r5) {
            if (TextUtils.isEmpty(r4) == true) goto L11;
            this.mRoots.put(r4, r5.getCanonicalFile());
            return;
        L7:
            e = move-exception;
            throw new IllegalArgumentException("Failed to resolve canonical path for " + r5, e);
        L11:
            throw new IllegalArgumentException("Name must not be empty");
        }

        @Override // androidx.core.content.FileProvider.PathStrategy
        public File getFileForUri(Uri r5) {
            String r3 = r5.getEncodedPath();
            int r4 = r3.indexOf(47, 1);
            String r6 = Uri.decode(r3.substring(1, r4));
            String r7 = Uri.decode(r3.substring(r4 + 1));
            File r8 = this.mRoots.get(r6);
            if (r8 == null) goto L14;
            File r9 = new File(r8, r7);
            File r10 = r9.getCanonicalFile();     // Catch: IOException -> L11
            if (belongsToRoot(r10.getPath(), r8.getPath()) == false) goto L10;
            return r10;
        L10:
            throw new SecurityException("Resolved path jumped beyond configured root");
        L12:
            throw new IllegalArgumentException("Failed to resolve canonical path for " + r9);
        L14:
            throw new IllegalArgumentException("Unable to find configured root for " + r5);
        }

        @Override // androidx.core.content.FileProvider.PathStrategy
        public Uri getUriForFile(File r6) {
            String r7 = r6.getCanonicalPath();     // Catch: IOException -> L21
            Iterator<Map.Entry<String, File>> r3 = this.mRoots.entrySet().iterator();
            Map.Entry<String, File> r4 = null;
        L5:
            if (r3.hasNext() == false) goto L12;
            Map.Entry<String, File> r5 = r3.next();
            String r8 = r5.getValue().getPath();
            if (belongsToRoot(r7, r8) == false) goto L5;
            if (r4 == null) goto L11;
            if (r8.length() <= r4.getValue().getPath().length()) goto L5;
        L11:
            r4 = r5;
            goto L5
        L12:
            if (r4 == null) goto L20;
            String r9 = r4.getValue().getPath();
            if (r9.endsWith("/") == false) goto L16;
            String r10 = r7.substring(r9.length());
        L18:
            return new Uri.Builder().scheme(HandleInvocationsFromAdViewer.KEY_PRIVACY_UPDATE_CONTENT).authority(this.mAuthority).encodedPath(Uri.encode(r4.getKey()) + '/' + Uri.encode(r10, "/")).build();
        L16:
            r10 = r7.substring(r9.length() + 1);
            goto L18
        L20:
            throw new IllegalArgumentException("Failed to find configured root that contains " + r7);
        L22:
            throw new IllegalArgumentException("Failed to resolve canonical path for " + r6);
        }
    }

    static {
        COLUMNS = new String[]{"_display_name", "_size"};
        DEVICE_ROOT = new File("/");
        sCache = new HashMap();
    }

    public FileProvider() {
        this(0);
    }

    static /* synthetic */ String access$000(String r3) {
        return removeTrailingSlash(r3);
    }

    private static File buildPath(File r4, String... r5) {
        int r3 = r5.length;
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L8;
        String r7 = r5[r6];
        if (r7 == null) goto L7;
        r4 = new File(r4, r7);
    L7:
        r6 = r6 + 1;
        goto L3
    L8:
        return r4;
    }

    private static String[] copyOf(String[] r3, int r4) {
        String[] r5 = new String[r4];
        System.arraycopy(r3, 0, r5, 0, r4);
        return r5;
    }

    @VisibleForTesting
    static XmlResourceParser getFileProviderPathsMetaData(Context r3, String r4, @Nullable ProviderInfo r5, int r6) {
        if (r5 == null) goto L13;
        if (r5.metaData != null) goto L7;
        if (r6 == 0) goto L7;
        Bundle r7 = new Bundle(1);
        r5.metaData = r7;
        r7.putInt(META_DATA_FILE_PROVIDER_PATHS, r6);
    L7:
        XmlResourceParser r8 = r5.loadXmlMetaData(r3.getPackageManager(), META_DATA_FILE_PROVIDER_PATHS);
        if (r8 == null) goto L11;
        return r8;
    L11:
        throw new IllegalArgumentException("Missing android.support.FILE_PROVIDER_PATHS meta-data");
    L13:
        throw new IllegalArgumentException("Couldn't find meta-data for provider with authority " + r4);
    }

    @NonNull
    private PathStrategy getLocalPathStrategy() {
        Object r3 = this.mLock;
        monitor-enter(r3);
        ObjectsCompat.requireNonNull(this.mAuthority, "mAuthority is null. Did you override attachInfo and did not call super.attachInfo()?");     // Catch: Throwable -> L7
        if (this.mLocalPathStrategy != null) goto L9;
        this.mLocalPathStrategy = getPathStrategy(getContext(), this.mAuthority, this.mResourceId);     // Catch: Throwable -> L7
    L9:
        PathStrategy r4 = this.mLocalPathStrategy;     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    private static PathStrategy getPathStrategy(Context r3, String r4, int r5) {
        HashMap<String, PathStrategy> r6 = sCache;
        monitor-enter(r6);
        PathStrategy r7 = r6.get(r4);     // Catch: Throwable -> L8
        if (r7 == null) goto L21;
    L16:
        monitor-exit(r6);     // Catch: Throwable -> L8
        return r7;
    L21:
        r7 = parsePathStrategy(r3, r4, r5);     // Catch: Throwable -> L8 XmlPullParserException -> L10 IOException -> L13
        r6.put(r4, r7);     // Catch: Throwable -> L8
        goto L16
    L13:
        e = move-exception;
        throw new IllegalArgumentException("Failed to parse android.support.FILE_PROVIDER_PATHS meta-data", e);     // Catch: Throwable -> L8
    L10:
        e = move-exception;
        throw new IllegalArgumentException("Failed to parse android.support.FILE_PROVIDER_PATHS meta-data", e);     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        throw th;
    }

    public static Uri getUriForFile(@NonNull Context r3, @NonNull String r4, @NonNull File r5) {
        return getPathStrategy(r3, r4, 0).getUriForFile(r5);
    }

    private static int modeToMode(String r3) {
        if ("r".equals(r3) == false) goto L7;
        return 268435456;
    L7:
        if ("w".equals(r3) == false) goto L9;
        return 738197504;
    L9:
        if ("wt".equals(r3) == false) goto L12;
        return 738197504;
    L12:
        if ("wa".equals(r3) == false) goto L16;
        return 704643072;
    L16:
        if ("rw".equals(r3) == false) goto L20;
        return 939524096;
    L20:
        if ("rwt".equals(r3) == false) goto L24;
        return 1006632960;
    L24:
        throw new IllegalArgumentException("Invalid mode: " + r3);
    }

    private static PathStrategy parsePathStrategy(Context r6, String r7, int r8) throws IOException, XmlPullParserException {
        SimplePathStrategy r3 = new SimplePathStrategy(r7);
        XmlResourceParser r9 = getFileProviderPathsMetaData(r6, r7, r6.getPackageManager().resolveContentProvider(r7, 128), r8);
    L3:
        int r10 = r9.next();
        if (r10 == 1) goto L36;
        if (r10 != 2) goto L3;
        String r11 = r9.getName();
        File r4 = null;
        String r5 = r9.getAttributeValue(null, "name");
        String r12 = r9.getAttributeValue(null, "path");
        if (TAG_ROOT_PATH.equals(r11) == false) goto L11;
        r4 = DEVICE_ROOT;
    L34:
        if (r4 == null) goto L3;
        r3.addRoot(r5, buildPath(r4, new String[]{r12}));
        goto L3
    L11:
        if (TAG_FILES_PATH.equals(r11) == false) goto L14;
        r4 = r6.getFilesDir();
        goto L34
    L14:
        if (TAG_CACHE_PATH.equals(r11) == false) goto L17;
        r4 = r6.getCacheDir();
        goto L34
    L17:
        if (TAG_EXTERNAL.equals(r11) == false) goto L20;
        r4 = Environment.getExternalStorageDirectory();
        goto L34
    L20:
        if (TAG_EXTERNAL_FILES.equals(r11) == false) goto L25;
        File[] r13 = ContextCompat.getExternalFilesDirs(r6, null);
        if (r13.length <= 0) goto L34;
        r4 = r13[0];
        goto L34
    L25:
        if (TAG_EXTERNAL_CACHE.equals(r11) == false) goto L30;
        File[] r14 = ContextCompat.getExternalCacheDirs(r6);
        if (r14.length <= 0) goto L34;
        r4 = r14[0];
        goto L34
    L30:
        if (TAG_EXTERNAL_MEDIA.equals(r11) == false) goto L34;
        File[] r15 = Api21Impl.getExternalMediaDirs(r6);
        if (r15.length <= 0) goto L34;
        r4 = r15[0];
        goto L34
    L36:
        return r3;
    }

    @NonNull
    private static String removeTrailingSlash(@NonNull String r3) {
        if (r3.length() > 0) goto L5;
        return r3;
    L5:
        if (r3.charAt(r3.length() - 1) == '/') goto L7;
        return r3;
    L7:
        return r3.substring(0, r3.length() - 1);
    }

    @Override // android.content.ContentProvider
    @CallSuper
    public void attachInfo(@NonNull Context r3, @NonNull ProviderInfo r4) {
        super.attachInfo(r3, r4);
        if (r4.exported == true) goto L24;
        if (r4.grantUriPermissions == false) goto L22;
        String r5 = r4.authority.split(";")[0];
        Object r6 = this.mLock;
        monitor-enter(r6);
        this.mAuthority = r5;     // Catch: Throwable -> L18
        monitor-exit(r6);     // Catch: Throwable -> L18
        HashMap<String, PathStrategy> r7 = sCache;
        monitor-enter(r7);
        r7.remove(r5);     // Catch: Throwable -> L15
        monitor-exit(r7);     // Catch: Throwable -> L15
        return;
    L15:
        th = move-exception;
        throw th;
    L18:
        th = move-exception;
        throw th;
    L22:
        throw new SecurityException("Provider must grant uri permissions");
    L24:
        throw new SecurityException("Provider must not be exported");
    }

    @Override // android.content.ContentProvider
    public int delete(@NonNull Uri r3, @Nullable String r4, @Nullable String[] r5) {
        return getLocalPathStrategy().getFileForUri(r3).delete() ? 1 : 0;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public String getType(@NonNull Uri r3) {
        File r4 = getLocalPathStrategy().getFileForUri(r3);
        int r5 = r4.getName().lastIndexOf(46);
        if (r5 < 0) goto L7;
        String r6 = r4.getName().substring(r5 + 1);
        String r7 = MimeTypeMap.getSingleton().getMimeTypeFromExtension(r6);
        if (r7 == null) goto L9;
        return r7;
    L9:
        return "application/octet-stream";
    L7:
        return "application/octet-stream";
    }

    @Override // android.content.ContentProvider
    @Nullable
    public String getTypeAnonymous(@NonNull Uri r3) {
        return "application/octet-stream";
    }

    @Override // android.content.ContentProvider
    public Uri insert(@NonNull Uri r3, @NonNull ContentValues r4) {
        throw new UnsupportedOperationException("No external inserts");
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    @SuppressLint({"UnknownNullness"})
    public ParcelFileDescriptor openFile(@NonNull Uri r3, @NonNull String r4) throws FileNotFoundException {
        return ParcelFileDescriptor.open(getLocalPathStrategy().getFileForUri(r3), modeToMode(r4));
    }

    @Override // android.content.ContentProvider
    @NonNull
    public Cursor query(@NonNull Uri r7, @Nullable String[] r8, @Nullable String r9, @Nullable String[] r10, @Nullable String r11) {
        File r12 = getLocalPathStrategy().getFileForUri(r7);
        String r13 = r7.getQueryParameter(DISPLAYNAME_FIELD);
        if (r8 != null) goto L5;
        r8 = COLUMNS;
    L5:
        String[] r14 = new String[r8.length];
        Object[] r15 = new Object[r8.length];
        int r3 = r8.length;
        int r4 = 0;
        int r5 = 0;
    L6:
        if (r4 >= r3) goto L19;
        String r6 = r8[r4];
        if ("_display_name".equals(r6) == false) goto L16;
        r14[r5] = "_display_name";
        int r16 = r5 + 1;
        if (r13 != null) goto L12;
        String r17 = r12.getName();
    L13:
        r15[r5] = r17;
    L14:
        r5 = r16;
    L18:
        r4 = r4 + 1;
        goto L6
    L12:
        r17 = r13;
        goto L13
    L16:
        if ("_size".equals(r6) == false) goto L18;
        r14[r5] = "_size";
        r16 = r5 + 1;
        r15[r5] = Long.valueOf(r12.length());
        goto L14
    L19:
        String[] r18 = copyOf(r14, r5);
        Object[] r19 = copyOf(r15, r5);
        MatrixCursor r20 = new MatrixCursor(r18, 1);
        r20.addRow(r19);
        return r20;
    }

    @Override // android.content.ContentProvider
    public int update(@NonNull Uri r3, @NonNull ContentValues r4, @Nullable String r5, @Nullable String[] r6) {
        throw new UnsupportedOperationException("No external updates");
    }

    protected FileProvider(@XmlRes int r3) {
        this.mLock = new Object();
        this.mResourceId = r3;
    }

    private static Object[] copyOf(Object[] r3, int r4) {
        Object[] r5 = new Object[r4];
        System.arraycopy(r3, 0, r5, 0, r4);
        return r5;
    }

    @NonNull
    @SuppressLint({"StreamFiles"})
    public static Uri getUriForFile(@NonNull Context r3, @NonNull String r4, @NonNull File r5, @NonNull String r6) {
        return getUriForFile(r3, r4, r5).buildUpon().appendQueryParameter(DISPLAYNAME_FIELD, r6).build();
    }
}
