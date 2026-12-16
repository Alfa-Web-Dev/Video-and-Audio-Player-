package com.squareup.picasso;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.StatFs;
import android.provider.Settings;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Log;
import androidx.media3.datasource.cache.CacheDataSink;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.ThreadFactory;
import okio.BufferedSource;
import okio.ByteString;
import org.jaudiotagger.audio.wav.WavRIFFHeader;

/* JADX INFO: loaded from: classes6.dex */
final class Utils {
    private static final int KEY_PADDING = 50;
    static final char KEY_SEPARATOR = '\n';
    static final StringBuilder MAIN_THREAD_KEY_BUILDER = null;
    private static final int MAX_DISK_CACHE_SIZE = 52428800;
    private static final int MIN_DISK_CACHE_SIZE = 5242880;
    static final String OWNER_DISPATCHER = "Dispatcher";
    static final String OWNER_HUNTER = "Hunter";
    static final String OWNER_MAIN = "Main";
    private static final String PICASSO_CACHE = "picasso-cache";
    static final String THREAD_IDLE_NAME = "Picasso-Idle";
    static final int THREAD_LEAK_CLEANING_MS = 1000;
    static final String THREAD_PREFIX = "Picasso-";
    static final String VERB_BATCHED = "batched";
    static final String VERB_CANCELED = "canceled";
    static final String VERB_CHANGED = "changed";
    static final String VERB_COMPLETED = "completed";
    static final String VERB_CREATED = "created";
    static final String VERB_DECODED = "decoded";
    static final String VERB_DELIVERED = "delivered";
    static final String VERB_ENQUEUED = "enqueued";
    static final String VERB_ERRORED = "errored";
    static final String VERB_EXECUTING = "executing";
    static final String VERB_IGNORED = "ignored";
    static final String VERB_JOINED = "joined";
    static final String VERB_PAUSED = "paused";
    static final String VERB_REMOVED = "removed";
    static final String VERB_REPLAYING = "replaying";
    static final String VERB_RESUMED = "resumed";
    static final String VERB_RETRYING = "retrying";
    static final String VERB_TRANSFORMED = "transformed";
    private static final ByteString WEBP_FILE_HEADER_RIFF = null;
    private static final ByteString WEBP_FILE_HEADER_WEBP = null;

    private static class PicassoThread extends Thread {
        PicassoThread(Runnable r3) {
            super(r3);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Process.setThreadPriority(10);
            super.run();
        }
    }

    static class PicassoThreadFactory implements ThreadFactory {
        PicassoThreadFactory() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable r3) {
            return new PicassoThread(r3);
        }
    }

    static {
        MAIN_THREAD_KEY_BUILDER = new StringBuilder();
        WEBP_FILE_HEADER_RIFF = ByteString.k(WavRIFFHeader.RIFF_SIGNATURE);
        WEBP_FILE_HEADER_WEBP = ByteString.k("WEBP");
    }

    private Utils() {
    }

    @TargetApi(18)
    static long calculateDiskCacheSize(File r7) {
        StatFs r3 = new StatFs(r7.getAbsolutePath());     // Catch: IllegalArgumentException -> L5
        long r4 = (r3.getBlockCountLong() * r3.getBlockSizeLong()) / 50;     // Catch: IllegalArgumentException -> L5
    L7:
        return Math.max(Math.min(r4, 52428800), CacheDataSink.DEFAULT_FRAGMENT_SIZE);
    L5:
        r4 = 5242880;
        goto L7
    }

    static int calculateMemoryCacheSize(Context r4) {
        ActivityManager r3 = (ActivityManager) getService(r4, "activity");
        if ((r4.getApplicationInfo().flags & 1048576) == 0) goto L5;
        int r5 = r3.getLargeMemoryClass();
    L7:
        return (int) ((((long) r5) * PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) / 7);
    L5:
        r5 = r3.getMemoryClass();
        goto L7
    }

    static void checkMain() {
        if (isMain() == false) goto L6;
        return;
    L6:
        throw new IllegalStateException("Method call should happen from the main thread.");
    }

    static void checkNotMain() {
        if (isMain() == true) goto L6;
        return;
    L6:
        throw new IllegalStateException("Method call should not happen from the main thread.");
    }

    static <T> T checkNotNull(T r3, String r4) {
        if (r3 == null) goto L5;
        return r3;
    L5:
        throw new NullPointerException(r4);
    }

    static File createDefaultCacheDir(Context r3) {
        File r4 = new File(r3.getApplicationContext().getCacheDir(), PICASSO_CACHE);
        if (r4.exists() == true) goto L5;
        r4.mkdirs();
    L5:
        return r4;
    }

    static String createKey(Request r3) {
        StringBuilder r4 = MAIN_THREAD_KEY_BUILDER;
        String r5 = createKey(r3, r4);
        r4.setLength(0);
        return r5;
    }

    static void flushStackLocalLeaks(final Looper r3) {
        Handler r4 = new AnonymousClass1(r3);
        r4.sendMessageDelayed(r4.obtainMessage(), 1000);
    }

    static int getBitmapBytes(Bitmap r3) {
        int r4 = r3.getAllocationByteCount();
        if (r4 < 0) goto L6;
        return r4;
    L6:
        throw new IllegalStateException("Negative size: " + r3);
    }

    static String getLogIdsForHunter(BitmapHunter r3) {
        return getLogIdsForHunter(r3, "");
    }

    static int getResourceId(Resources r6, Request r7) throws FileNotFoundException {
        int r3 = r7.resourceId;
        if (r3 != 0) goto L29;
        Uri r4 = r7.uri;
        if (r4 == null) goto L29;
        String r5 = r4.getAuthority();
        if (r5 == null) goto L28;
        List<String> r8 = r7.uri.getPathSegments();
        if (r8 == null) goto L26;
        if (r8.isEmpty() == true) goto L26;
        if (r8.size() != 1) goto L20;
        return Integer.parseInt(r8.get(0));
    L18:
        throw new FileNotFoundException("Last path segment is not a resource ID: " + r7.uri);
    L20:
        if (r8.size() != 2) goto L24;
        return r6.getIdentifier(r8.get(1), r8.get(0), r5);
    L24:
        throw new FileNotFoundException("More than two path segments: " + r7.uri);
    L26:
        throw new FileNotFoundException("No path segments: " + r7.uri);
    L28:
        throw new FileNotFoundException("No package provided: " + r7.uri);
    L29:
        return r3;
    }

    static Resources getResources(Context r3, Request r4) throws FileNotFoundException {
        if (r4.resourceId != 0) goto L16;
        Uri r5 = r4.uri;
        if (r5 == null) goto L16;
        String r6 = r5.getAuthority();
        if (r6 == null) goto L14;
        return r3.getPackageManager().getResourcesForApplication(r6);
    L12:
        throw new FileNotFoundException("Unable to obtain resources for package: " + r4.uri);
    L14:
        throw new FileNotFoundException("No package provided: " + r4.uri);
    L16:
        return r3.getResources();
    }

    static <T> T getService(Context r3, String r4) {
        return (T) r3.getSystemService(r4);
    }

    static boolean hasPermission(Context r3, String r4) {
        if (r3.checkCallingOrSelfPermission(r4) != 0) goto L6;
        return true;
    L6:
        return false;
    }

    static boolean isAirplaneModeOn(Context r3) {
        if (Settings.Global.getInt(r3.getContentResolver(), "airplane_mode_on", 0) == 0) goto L7;
        return true;
    L7:
        return false;
    }

    static boolean isMain() {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) goto L6;
        return true;
    L6:
        return false;
    }

    static boolean isWebPFile(BufferedSource r3) throws IOException {
        if (r3.x(0, WEBP_FILE_HEADER_RIFF) == true) goto L5;
        return false;
    L5:
        if (r3.x(8, WEBP_FILE_HEADER_WEBP) == false) goto L10;
        return true;
    L10:
        return false;
    }

    static void log(String r3, String r4, String r5) {
        log(r3, r4, r5, "");
    }

    static String getLogIdsForHunter(BitmapHunter r4, String r5) {
        StringBuilder r3 = new StringBuilder(r5);
        Action r6 = r4.getAction();
        if (r6 == null) goto L5;
        r3.append(r6.request.logId());
    L5:
        List<Action> r7 = r4.getActions();
        if (r7 == null) goto L14;
        int r8 = r7.size();
        int r9 = 0;
    L8:
        if (r9 >= r8) goto L14;
        if (r9 > 0) goto L11;
        if (r6 != null) goto L11;
    L12:
        r3.append(r7.get(r9).request.logId());
        r9 = r9 + 1;
    L11:
        r3.append(", ");
    L14:
        return r3.toString();
    }

    static void log(String r3, String r4, String r5, String r6) {
        Log.d("Picasso", String.format("%1$-11s %2$-12s %3$s %4$s", new Object[]{r3, r4, r5, r6}));
    }

    static String createKey(Request r4, StringBuilder r5) {
        String r3 = r4.stableKey;
        if (r3 == null) goto L5;
        r5.ensureCapacity(r3.length() + 50);
        r5.append(r4.stableKey);
    L9:
        r5.append('\n');
        if (r4.rotationDegrees == 0.0f) goto L16;
        r5.append("rotation:");
        r5.append(r4.rotationDegrees);
        if (r4.hasRotationPivot == false) goto L14;
        r5.append('@');
        r5.append(r4.rotationPivotX);
        r5.append('x');
        r5.append(r4.rotationPivotY);
    L14:
        r5.append('\n');
    L16:
        if (r4.hasSize() == false) goto L19;
        r5.append("resize:");
        r5.append(r4.targetWidth);
        r5.append('x');
        r5.append(r4.targetHeight);
        r5.append('\n');
    L19:
        if (r4.centerCrop == false) goto L22;
        r5.append("centerCrop:");
        r5.append(r4.centerCropGravity);
        r5.append('\n');
    L24:
        List<Transformation> r6 = r4.transformations;
        if (r6 == null) goto L30;
        int r7 = r6.size();
        int r8 = 0;
    L27:
        if (r8 >= r7) goto L30;
        r5.append(r4.transformations.get(r8).key());
        r5.append('\n');
        r8 = r8 + 1;
    L30:
        return r5.toString();
    L22:
        if (r4.centerInside == false) goto L24;
        r5.append("centerInside");
        r5.append('\n');
        goto L24
    L5:
        Uri r9 = r4.uri;
        if (r9 == null) goto L8;
        String r10 = r9.toString();
        r5.ensureCapacity(r10.length() + 50);
        r5.append(r10);
        goto L9
    L8:
        r5.ensureCapacity(50);
        r5.append(r4.resourceId);
        goto L9
    }
}
