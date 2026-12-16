package androidx.webkit;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import android.webkit.WebResourceResponse;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import androidx.core.util.Pair;
import androidx.webkit.internal.AssetHelper;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class WebViewAssetLoader {
    private static final Map<String, String> CACHE_CONTROL_HEADER = null;
    public static final String DEFAULT_DOMAIN = "appassets.androidplatform.net";
    private static final String TAG = "WebViewAssetLoader";
    private final List<PathMatcher> mMatchers;

    public static final class AssetsPathHandler implements PathHandler {
        private final AssetHelper mAssetHelper;

        public AssetsPathHandler(Context r3) {
            this.mAssetHelper = new AssetHelper(r3);
        }

        @Override // androidx.webkit.WebViewAssetLoader.PathHandler
        @WorkerThread
        public WebResourceResponse handle(String r9) {
            return new WebResourceResponse(AssetHelper.guessMimeType(r9), null, 200, "OK", WebViewAssetLoader.a(), this.mAssetHelper.openAsset(r9));
        L4:
            e = move-exception;
            Log.e(WebViewAssetLoader.TAG, "Error opening asset path: " + r9, e);
            return new WebResourceResponse(null, null, null);
        }

        @VisibleForTesting
        AssetsPathHandler(AssetHelper r3) {
            this.mAssetHelper = r3;
        }
    }

    public static final class Builder {
        private String mDomain;
        private final List<Pair<String, PathHandler>> mHandlerList;
        private boolean mHttpAllowed;

        public Builder() {
            this.mDomain = WebViewAssetLoader.DEFAULT_DOMAIN;
            this.mHandlerList = new ArrayList();
        }

        public Builder addPathHandler(String r3, PathHandler r4) {
            this.mHandlerList.add(Pair.create(r3, r4));
            return this;
        }

        public WebViewAssetLoader build() {
            ArrayList r3 = new ArrayList();
            Iterator<Pair<String, PathHandler>> r4 = this.mHandlerList.iterator();
        L4:
            if (r4.hasNext() == false) goto L7;
            Pair<String, PathHandler> r5 = r4.next();
            String r6 = r5.first;
            PathHandler r7 = r5.second;
            r3.add(new PathMatcher(this.mDomain, r6, this.mHttpAllowed, r7));
            goto L4
        L7:
            return new WebViewAssetLoader(r3);
        }

        public Builder setDomain(String r3) {
            this.mDomain = r3;
            return this;
        }

        public Builder setHttpAllowed(boolean r3) {
            this.mHttpAllowed = r3;
            return this;
        }
    }

    public static final class InternalStoragePathHandler implements PathHandler {
        private static final String[] FORBIDDEN_DATA_DIRS = null;
        private final File mDirectory;

        static {
            FORBIDDEN_DATA_DIRS = new String[]{"app_webview/", "databases/", "lib/", "shared_prefs/", "code_cache/"};
        }

        public InternalStoragePathHandler(Context r4, File r5) {
            this.mDirectory = new File(AssetHelper.getCanonicalDirPath(r5));     // Catch: IOException -> L8
            if (isAllowedInternalStorageDir(r4) == false) goto L7;
            return;
        L7:
            throw new IllegalArgumentException("The given directory \"" + r5 + "\" doesn't exist under an allowed app internal storage directory");     // Catch: IOException -> L8
        L8:
            e = move-exception;
            throw new IllegalArgumentException("Failed to resolve the canonical path for the given directory: " + r5.getPath(), e);
        }

        private boolean isAllowedInternalStorageDir(Context r8) throws IOException {
            String r3 = AssetHelper.getCanonicalDirPath(this.mDirectory);
            String r4 = AssetHelper.getCanonicalDirPath(r8.getCacheDir());
            String r9 = AssetHelper.getCanonicalDirPath(AssetHelper.getDataDir(r8));
            if (r3.startsWith(r4) == true) goto L8;
            if (r3.startsWith(r9) == true) goto L8;
            return false;
        L8:
            if (r3.equals(r4) == false) goto L10;
        L20:
            return false;
        L10:
            if (r3.equals(r9) == true) goto L20;
            String[] r5 = FORBIDDEN_DATA_DIRS;
            int r6 = r5.length;
            int r7 = 0;
        L13:
            if (r7 >= r6) goto L18;
            if (r3.startsWith(r9 + r5[r7]) == true) goto L16;
            r7 = r7 + 1;
            goto L13
        L16:
            return false;
        L18:
            return true;
        }

        @Override // androidx.webkit.WebViewAssetLoader.PathHandler
        @WorkerThread
        public WebResourceResponse handle(String r10) {
            File r3 = AssetHelper.getCanonicalFileIfChild(this.mDirectory, r10);     // Catch: IOException -> L7
            if (r3 != null) goto L6;
            Log.e(WebViewAssetLoader.TAG, String.format("The requested file: %s is outside the mounted directory: %s", new Object[]{r10, this.mDirectory}));     // Catch: IOException -> L7
        L13:
            return new WebResourceResponse(null, null, null);
        L6:
            return new WebResourceResponse(AssetHelper.guessMimeType(r10), null, 200, "OK", WebViewAssetLoader.a(), AssetHelper.openFile(r3));
        L7:
            e = move-exception;
            Log.e(WebViewAssetLoader.TAG, "Error opening the requested path: " + r10, e);
            goto L13
        }
    }

    public interface PathHandler {
        @WorkerThread
        WebResourceResponse handle(String r3);
    }

    @VisibleForTesting
    static class PathMatcher {
        static final String HTTPS_SCHEME = "https";
        static final String HTTP_SCHEME = "http";
        final String mAuthority;
        final PathHandler mHandler;
        final boolean mHttpEnabled;
        final String mPath;

        PathMatcher(String r3, String r4, boolean r5, PathHandler r6) {
            if (r4.isEmpty() == true) goto L13;
            if (r4.charAt(0) != '/') goto L13;
            if (r4.endsWith("/") == false) goto L11;
            this.mAuthority = r3;
            this.mPath = r4;
            this.mHttpEnabled = r5;
            this.mHandler = r6;
            return;
        L11:
            throw new IllegalArgumentException("Path should end with a slash '/'");
        L13:
            throw new IllegalArgumentException("Path should start with a slash '/'.");
        }

        @WorkerThread
        public String getSuffixPath(String r3) {
            return r3.replaceFirst(this.mPath, "");
        }

        @WorkerThread
        public PathHandler match(Uri r4) {
            if (r4.getScheme().equals("http") == false) goto L8;
            if (this.mHttpEnabled == true) goto L8;
            return null;
        L8:
            if (r4.getScheme().equals("http") == true) goto L13;
            if (r4.getScheme().equals("https") == true) goto L13;
            return null;
        L13:
            if (r4.getAuthority().equals(this.mAuthority) == true) goto L16;
            return null;
        L16:
            if (r4.getPath().startsWith(this.mPath) == true) goto L19;
            return null;
        L19:
            return this.mHandler;
        }
    }

    public static final class ResourcesPathHandler implements PathHandler {
        private final AssetHelper mAssetHelper;

        public ResourcesPathHandler(Context r3) {
            this.mAssetHelper = new AssetHelper(r3);
        }

        @Override // androidx.webkit.WebViewAssetLoader.PathHandler
        @WorkerThread
        public WebResourceResponse handle(String r10) {
            return new WebResourceResponse(AssetHelper.guessMimeType(r10), null, 200, "OK", WebViewAssetLoader.a(), this.mAssetHelper.openResource(r10));
        L7:
            e = move-exception;
            Log.e(WebViewAssetLoader.TAG, "Resource not found from the path: " + r10, e);
        L12:
            return new WebResourceResponse(null, null, null);
        L5:
            e = move-exception;
            Log.e(WebViewAssetLoader.TAG, "Error opening resource from the path: " + r10, e);
            goto L12
        }

        @VisibleForTesting
        ResourcesPathHandler(AssetHelper r3) {
            this.mAssetHelper = r3;
        }
    }

    static {
        CACHE_CONTROL_HEADER = n.a("Cache-Control", "private, max-age=31536000");
    }

    WebViewAssetLoader(List<PathMatcher> r3) {
        this.mMatchers = r3;
    }

    static /* bridge */ /* synthetic */ Map a() {
        return CACHE_CONTROL_HEADER;
    }

    @WorkerThread
    public WebResourceResponse shouldInterceptRequest(Uri r5) {
        Iterator<PathMatcher> r3 = this.mMatchers.iterator();
    L4:
        if (r3.hasNext() == false) goto L12;
        PathMatcher r4 = r3.next();
        PathHandler r6 = r4.match(r5);
        if (r6 == null) goto L4;
        WebResourceResponse r7 = r6.handle(r4.getSuffixPath(r5.getPath()));
        if (r7 == null) goto L4;
        return r7;
    L12:
        return null;
    }
}
