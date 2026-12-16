package androidx.browser.browseractions;

import android.content.ClipData;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import android.util.Log;
import androidx.annotation.RestrictTo;
import androidx.annotation.UiThread;
import androidx.concurrent.futures.ResolvableFuture;
import androidx.core.content.FileProvider;
import androidx.core.util.AtomicFile;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
@Deprecated
public final class BrowserServiceFileProvider extends FileProvider {
    private static final String AUTHORITY_SUFFIX = ".image_provider";
    private static final String CLIP_DATA_LABEL = "image_provider_uris";
    private static final String CONTENT_SCHEME = "content";
    private static final String FILE_EXTENSION = ".png";
    private static final String FILE_SUB_DIR = "image_provider";
    private static final String FILE_SUB_DIR_NAME = "image_provider_images/";
    private static final String LAST_CLEANUP_TIME_KEY = "last_cleanup_time";
    private static final String TAG = "BrowserServiceFP";
    static Object sFileCleanupLock;

    private static class FileCleanupTask extends AsyncTask<Void, Void, Void> {
        private static final long CLEANUP_REQUIRED_TIME_SPAN = 0;
        private static final long DELETION_FAILED_REATTEMPT_DURATION = 0;
        private static final long IMAGE_RETENTION_DURATION = 0;
        private final Context mAppContext;

        static {
            TimeUnit r3 = TimeUnit.DAYS;
            IMAGE_RETENTION_DURATION = r3.toMillis(7);
            CLEANUP_REQUIRED_TIME_SPAN = r3.toMillis(7);
            DELETION_FAILED_REATTEMPT_DURATION = r3.toMillis(1);
        }

        FileCleanupTask(Context r3) {
            this.mAppContext = r3.getApplicationContext();
        }

        private static boolean isImageFile(File r3) {
            return r3.getName().endsWith("..png");
        }

        private static boolean shouldCleanUp(SharedPreferences r6) {
            long r3 = r6.getLong(BrowserServiceFileProvider.LAST_CLEANUP_TIME_KEY, System.currentTimeMillis());
            if (System.currentTimeMillis() <= (r3 + CLEANUP_REQUIRED_TIME_SPAN)) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // android.os.AsyncTask
        protected /* bridge */ /* synthetic */ Void doInBackground(Void[] r3) {
            return doInBackground2(r3);
        }

        /* JADX INFO: renamed from: doInBackground, reason: avoid collision after fix types in other method */
        protected Void doInBackground2(Void... r13) {
            SharedPreferences r14 = this.mAppContext.getSharedPreferences(this.mAppContext.getPackageName() + BrowserServiceFileProvider.AUTHORITY_SUFFIX, 0);
            if (shouldCleanUp(r14) == true) goto L5;
            return null;
        L5:
            Object r3 = BrowserServiceFileProvider.sFileCleanupLock;
            monitor-enter(r3);
            File r4 = new File(this.mAppContext.getFilesDir(), BrowserServiceFileProvider.FILE_SUB_DIR);     // Catch: Throwable -> L11
            if (r4.exists() == true) goto L13;
            monitor-exit(r3);     // Catch: Throwable -> L11
            return null;
        L13:
            File[] r5 = r4.listFiles();     // Catch: Throwable -> L11
            long r6 = System.currentTimeMillis() - IMAGE_RETENTION_DURATION;     // Catch: Throwable -> L11
            int r7 = r5.length;     // Catch: Throwable -> L11
            boolean r8 = true;
            int r9 = 0;
        L14:
            if (r9 >= r7) goto L24;
            File r10 = r5[r9];     // Catch: Throwable -> L11
            if (isImageFile(r10) == true) goto L19;
        L23:
            r9 = r9 + 1;     // Catch: Throwable -> L11
            goto L14
        L19:
            if (r10.lastModified() >= r6) goto L23;
            if (r10.delete() == true) goto L23;
            Log.e(BrowserServiceFileProvider.TAG, "Fail to delete image: " + r10.getAbsoluteFile());     // Catch: Throwable -> L11
            r8 = false;
            goto L23
        L24:
            if (r8 == false) goto L26;
            long r11 = System.currentTimeMillis();     // Catch: Throwable -> L11
        L27:
            SharedPreferences.Editor r15 = r14.edit();     // Catch: Throwable -> L11
            r15.putLong(BrowserServiceFileProvider.LAST_CLEANUP_TIME_KEY, r11);     // Catch: Throwable -> L11
            r15.apply();     // Catch: Throwable -> L11
            monitor-exit(r3);     // Catch: Throwable -> L11
            return null;
        L26:
            r11 = (System.currentTimeMillis() - CLEANUP_REQUIRED_TIME_SPAN) + DELETION_FAILED_REATTEMPT_DURATION;     // Catch: Throwable -> L11
        L11:
            th = move-exception;
            throw th;
        }
    }

    private static class FileSaveTask extends AsyncTask<String, Void, Void> {
        private final Context mAppContext;
        private final Bitmap mBitmap;
        private final Uri mFileUri;
        private final String mFilename;
        private final ResolvableFuture<Uri> mResultFuture;

        FileSaveTask(Context r3, String r4, Bitmap r5, Uri r6, ResolvableFuture<Uri> r7) {
            this.mAppContext = r3.getApplicationContext();
            this.mFilename = r4;
            this.mBitmap = r5;
            this.mFileUri = r6;
            this.mResultFuture = r7;
        }

        private void saveFileBlocking(File r5) {
            AtomicFile r3 = new AtomicFile(r5);
            FileOutputStream r6 = r3.startWrite();     // Catch: IOException -> L8
            this.mBitmap.compress(Bitmap.CompressFormat.PNG, 100, r6);     // Catch: IOException -> L6
            r6.close();     // Catch: IOException -> L6
            r3.finishWrite(r6);     // Catch: IOException -> L6
            this.mResultFuture.set(this.mFileUri);     // Catch: IOException -> L6
            return;
        L6:
            e = e;
        L10:
            r3.failWrite(r6);
            this.mResultFuture.setException(e);
            return;
        L8:
            e = e;
            r6 = null;
            goto L10
        }

        private void saveFileIfNeededBlocking() {
            File r3 = new File(this.mAppContext.getFilesDir(), BrowserServiceFileProvider.FILE_SUB_DIR);
            Object r4 = BrowserServiceFileProvider.sFileCleanupLock;
            monitor-enter(r4);
        L11:
            th = move-exception;
            throw th;
        L5:
            if (r3.exists() == false) goto L7;
        L13:
            File r5 = new File(r3, this.mFilename + BrowserServiceFileProvider.FILE_EXTENSION);     // Catch: Throwable -> L11
            if (r5.exists() == false) goto L16;
            this.mResultFuture.set(this.mFileUri);     // Catch: Throwable -> L11
        L17:
            r5.setLastModified(System.currentTimeMillis());     // Catch: Throwable -> L11
            monitor-exit(r4);     // Catch: Throwable -> L11
            return;
        L16:
            saveFileBlocking(r5);     // Catch: Throwable -> L11
            goto L17
        L7:
            if (r3.mkdir() == true) goto L13;
            this.mResultFuture.setException(new IOException("Could not create file directory."));     // Catch: Throwable -> L11
            monitor-exit(r4);     // Catch: Throwable -> L11
        }

        @Override // android.os.AsyncTask
        protected /* bridge */ /* synthetic */ Void doInBackground(String[] r3) {
            return doInBackground2(r3);
        }

        @Override // android.os.AsyncTask
        protected /* bridge */ /* synthetic */ void onPostExecute(Void r3) {
            onPostExecute2(r3);
        }

        /* JADX INFO: renamed from: doInBackground, reason: avoid collision after fix types in other method */
        protected Void doInBackground2(String... r3) {
            saveFileIfNeededBlocking();
            return null;
        }

        /* JADX INFO: renamed from: onPostExecute, reason: avoid collision after fix types in other method */
        protected void onPostExecute2(Void r3) {
            Executor r4 = AsyncTask.SERIAL_EXECUTOR;
            new FileCleanupTask(this.mAppContext).executeOnExecutor(r4, new Void[0]);
        }
    }

    static {
        sFileCleanupLock = new Object();
    }

    public BrowserServiceFileProvider() {
    }

    private static Uri generateUri(Context r3, String r4) {
        return new Uri.Builder().scheme("content").authority(r3.getPackageName() + AUTHORITY_SUFFIX).path(FILE_SUB_DIR_NAME + r4 + FILE_EXTENSION).build();
    }

    public static void grantReadPermission(Intent r3, List<Uri> r4, Context r5) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (r4.size() == 0) goto L14;
        ContentResolver r6 = r5.getContentResolver();
        int r7 = 1;
        r3.addFlags(1);
        ClipData r8 = ClipData.newUri(r6, CLIP_DATA_LABEL, r4.get(0));
    L8:
        if (r7 >= r4.size()) goto L10;
        r8.addItem(new ClipData.Item(r4.get(r7)));
        r7 = r7 + 1;
        goto L8
    L10:
        r3.setClipData(r8);
        return;
    }

    public static ListenableFuture<Bitmap> loadBitmap(final ContentResolver r3, final Uri r4) {
        final ResolvableFuture r5 = ResolvableFuture.create();
        AsyncTask.THREAD_POOL_EXECUTOR.execute(new AnonymousClass1(r3, r4, r5));
        return r5;
    }

    @UiThread
    public static ResolvableFuture<Uri> saveBitmap(Context r7, Bitmap r8, String r9, int r10) {
        String r3 = r9 + "_" + Integer.toString(r10);
        Uri r5 = generateUri(r7, r3);
        ResolvableFuture<Uri> r6 = ResolvableFuture.create();
        new FileSaveTask(r7, r3, r8, r5, r6).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new String[0]);
        return r6;
    }
}
