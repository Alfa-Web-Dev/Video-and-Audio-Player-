package androidx.multidex;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.facebook.internal.AnalyticsEvents;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;

/* JADX INFO: loaded from: classes2.dex */
final class MultiDexExtractor implements Closeable {
    private static final int BUFFER_SIZE = 16384;
    private static final String DEX_PREFIX = "classes";
    static final String DEX_SUFFIX = ".dex";
    private static final String EXTRACTED_NAME_EXT = ".classes";
    static final String EXTRACTED_SUFFIX = ".zip";
    private static final String KEY_CRC = "crc";
    private static final String KEY_DEX_CRC = "dex.crc.";
    private static final String KEY_DEX_NUMBER = "dex.number";
    private static final String KEY_DEX_TIME = "dex.time.";
    private static final String KEY_TIME_STAMP = "timestamp";
    private static final String LOCK_FILENAME = "MultiDex.lock";
    private static final int MAX_EXTRACT_ATTEMPTS = 3;
    private static final long NO_VALUE = -1;
    private static final String PREFS_FILE = "multidex.version";
    private static final String TAG = "MultiDex";
    private final FileLock cacheLock;
    private final File dexDir;
    private final FileChannel lockChannel;
    private final RandomAccessFile lockRaf;
    private final File sourceApk;
    private final long sourceCrc;

    private static class ExtractedDex extends File {
        public long crc;

        public ExtractedDex(File r3, String r4) {
            super(r3, r4);
            this.crc = -1;
        }
    }

    MultiDexExtractor(File r5, File r6) throws IOException {
        Log.i(TAG, "MultiDexExtractor(" + r5.getPath() + ", " + r6.getPath() + ")");
        this.sourceApk = r5;
        this.dexDir = r6;
        this.sourceCrc = getZipCrc(r5);
        File r7 = new File(r6, LOCK_FILENAME);
        RandomAccessFile r8 = new RandomAccessFile(r7, "rw");
        this.lockRaf = r8;
        FileChannel r9 = r8.getChannel();     // Catch: Error -> L7 RuntimeException -> L9 IOException -> L11
        this.lockChannel = r9;     // Catch: Error -> L7 RuntimeException -> L9 IOException -> L11
        Log.i(TAG, "Blocking on lock " + r7.getPath());     // Catch: Error -> L13 RuntimeException -> L15 IOException -> L17
        this.cacheLock = r9.lock();     // Catch: Error -> L13 RuntimeException -> L15 IOException -> L17
        Log.i(TAG, r7.getPath() + " locked");     // Catch: Error -> L7 RuntimeException -> L9 IOException -> L11
        return;
    L17:
        e = e;
    L18:
        closeQuietly(this.lockChannel);     // Catch: Error -> L7 RuntimeException -> L9 IOException -> L11
        throw e;     // Catch: Error -> L7 RuntimeException -> L9 IOException -> L11
    L13:
        e = e;
    L15:
        e = e;
    L11:
        e = e;
    L20:
        closeQuietly(this.lockRaf);
        throw e;
    L7:
        e = e;
    L9:
        e = e;
        goto L20
    }

    private void clearDexDir() {
        File[] r3 = this.dexDir.listFiles(new AnonymousClass1(this));
        if (r3 != null) goto L6;
        Log.w(TAG, "Failed to list secondary dex dir content (" + this.dexDir.getPath() + ").");
        return;
    L6:
        int r4 = r3.length;
        int r5 = 0;
    L7:
        if (r5 >= r4) goto L13;
        File r6 = r3[r5];
        Log.i(TAG, "Trying to delete old file " + r6.getPath() + " of size " + r6.length());
        if (r6.delete() == true) goto L11;
        Log.w(TAG, "Failed to delete old file " + r6.getPath());
    L12:
        r5 = r5 + 1;
        goto L7
    L11:
        Log.i(TAG, "Deleted old file " + r6.getPath());
        goto L12
    }

    private static void closeQuietly(Closeable r3) {
        r3.close();     // Catch: IOException -> L4
        return;
    L4:
        e = move-exception;
        Log.w(TAG, "Failed to close resource", e);
    }

    private static void extract(ZipFile r5, ZipEntry r6, File r7, String r8) throws IOException, FileNotFoundException {
        InputStream r9 = r5.getInputStream(r6);
        File r10 = File.createTempFile("tmp-" + r8, EXTRACTED_SUFFIX, r7.getParentFile());
        Log.i(TAG, "Extracting " + r10.getPath());
        ZipOutputStream r3 = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(r10)));     // Catch: Throwable -> L19
        ZipEntry r4 = new ZipEntry("classes.dex");     // Catch: Throwable -> L8
        r4.setTime(r6.getTime());     // Catch: Throwable -> L8
        r3.putNextEntry(r4);     // Catch: Throwable -> L8
        byte[] r11 = new byte[16384];     // Catch: Throwable -> L8
        int r12 = r9.read(r11);     // Catch: Throwable -> L8
    L6:
        if (r12 == (-1)) goto L10;
        r3.write(r11, 0, r12);     // Catch: Throwable -> L8
        r12 = r9.read(r11);     // Catch: Throwable -> L8
        goto L6
    L10:
        r3.closeEntry();     // Catch: Throwable -> L8
        r3.close();     // Catch: Throwable -> L19
        if (r10.setReadOnly() == false) goto L22;
        Log.i(TAG, "Renaming to " + r7.getPath());     // Catch: Throwable -> L19
        if (r10.renameTo(r7) == false) goto L18;
        closeQuietly(r9);
        r10.delete();
        return;
    L18:
        throw new IOException("Failed to rename \"" + r10.getAbsolutePath() + "\" to \"" + r7.getAbsolutePath() + "\"");     // Catch: Throwable -> L19
    L22:
        throw new IOException("Failed to mark readonly \"" + r10.getAbsolutePath() + "\" (tmp of \"" + r7.getAbsolutePath() + "\")");     // Catch: Throwable -> L19
    L8:
        th = move-exception;
        r3.close();     // Catch: Throwable -> L19
        throw th;     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        closeQuietly(r9);
        r10.delete();
        throw th;
    }

    private static SharedPreferences getMultiDexPreferences(Context r3) {
        return r3.getSharedPreferences(PREFS_FILE, 4);
    }

    private static long getTimeStamp(File r4) {
        long r3 = r4.lastModified();
        if (r3 == (-1)) goto L5;
        return r3;
    L5:
        return r3 - 1;
    }

    private static long getZipCrc(File r4) throws IOException {
        long r3 = ZipUtil.getZipCrc(r4);
        if (r3 == (-1)) goto L5;
        return r3;
    L5:
        return r3 - 1;
    }

    private static boolean isModified(Context r7, File r8, long r9, String r11) {
        SharedPreferences r10 = getMultiDexPreferences(r7);
        if (r10.getLong(r11 + "timestamp", -1) == getTimeStamp(r8)) goto L5;
        return true;
    L5:
        if (r10.getLong(r11 + KEY_CRC, -1) != r9) goto L11;
        return false;
    L11:
        return true;
    }

    private List<ExtractedDex> loadExistingExtractions(Context r15, String r16) throws IOException {
        Log.i(TAG, "loading existing secondary dex files");
        String r3 = this.sourceApk.getName() + EXTRACTED_NAME_EXT;
        SharedPreferences r4 = getMultiDexPreferences(r15);
        int r5 = r4.getInt(r16 + KEY_DEX_NUMBER, 1);
        ArrayList r6 = new ArrayList(r5 + (-1));
        int r7 = 2;
    L3:
        if (r7 > r5) goto L15;
        ExtractedDex r8 = new ExtractedDex(this.dexDir, r3 + r7 + EXTRACTED_SUFFIX);
        if (r8.isFile() == false) goto L14;
        r8.crc = getZipCrc(r8);
        long r10 = r4.getLong(r16 + KEY_DEX_CRC + r7, -1);
        long r9 = r4.getLong(r16 + KEY_DEX_TIME + r7, -1);
        long r12 = r8.lastModified();
        if (r9 != r12) goto L12;
        String r11 = r3;
        SharedPreferences r17 = r4;
        if (r10 != r8.crc) goto L12;
        r6.add(r8);
        r7 = r7 + 1;
        r4 = r17;
        r3 = r11;
    L12:
        throw new IOException("Invalid extracted dex: " + r8 + " (key \"" + r16 + "\"), expected modification time: " + r9 + ", modification time: " + r12 + ", expected crc: " + r10 + ", file crc: " + r8.crc);
    L14:
        throw new IOException("Missing extracted secondary dex file '" + r8.getPath() + "'");
    L15:
        return r6;
    }

    private List<ExtractedDex> performExtractions() throws IOException {
        String r6 = this.sourceApk.getName() + EXTRACTED_NAME_EXT;
        clearDexDir();
        ArrayList r7 = new ArrayList();
        ZipFile r8 = new ZipFile(this.sourceApk);
        int r10 = 2;
        ZipEntry r9 = r8.getEntry(DEX_PREFIX + 2 + DEX_SUFFIX);     // Catch: Throwable -> L12
    L4:
        if (r9 == null) goto L44;
        ExtractedDex r11 = new ExtractedDex(this.dexDir, r6 + r10 + EXTRACTED_SUFFIX);     // Catch: Throwable -> L12
        r7.add(r11);     // Catch: Throwable -> L12
        Log.i(TAG, "Extraction is needed for file " + r11);     // Catch: Throwable -> L12
        int r3 = 0;
        boolean r13 = false;
    L7:
        if (r3 >= 3) goto L26;
        if (r13 == true) goto L26;
        int r14 = r3 + 1;     // Catch: Throwable -> L12
        extract(r8, r9, r11, r6);     // Catch: Throwable -> L12
        r11.crc = getZipCrc(r11);     // Catch: Throwable -> L12 IOException -> L14
        boolean r4 = true;
    L16:
        StringBuilder r15 = new StringBuilder();     // Catch: Throwable -> L12
        r15.append("Extraction ");     // Catch: Throwable -> L12
        if (r4 == false) goto L19;
        String r16 = AnalyticsEvents.PARAMETER_SHARE_OUTCOME_SUCCEEDED;
    L20:
        r15.append(r16);     // Catch: Throwable -> L12
        r15.append(" '");     // Catch: Throwable -> L12
        r15.append(r11.getAbsolutePath());     // Catch: Throwable -> L12
        r15.append("': length ");     // Catch: Throwable -> L12
        r15.append(r11.length());     // Catch: Throwable -> L12
        r15.append(" - crc: ");     // Catch: Throwable -> L12
        r15.append(r11.crc);     // Catch: Throwable -> L12
        Log.i(TAG, r15.toString());     // Catch: Throwable -> L12
        if (r4 == true) goto L25;
        r11.delete();     // Catch: Throwable -> L12
        if (r11.exists() == false) goto L25;
        Log.w(TAG, "Failed to delete corrupted secondary dex '" + r11.getPath() + "'");     // Catch: Throwable -> L12
    L25:
        r13 = r4;
        r3 = r14;
        goto L7
    L19:
        r16 = "failed";
        goto L20
    L14:
        e = move-exception;
        Log.w(TAG, "Failed to read crc from " + r11.getAbsolutePath(), e);     // Catch: Throwable -> L12
        r4 = false;
    L26:
        if (r13 == false) goto L29;
        r10 = r10 + 1;     // Catch: Throwable -> L12
        r9 = r8.getEntry(DEX_PREFIX + r10 + DEX_SUFFIX);     // Catch: Throwable -> L12
        goto L4
    L29:
        throw new IOException("Could not create zip file " + r11.getAbsolutePath() + " for secondary dex (" + r10 + ")");     // Catch: Throwable -> L12
    L44:
        r8.close();     // Catch: IOException -> L32
    L34:
        return r7;
    L32:
        e = move-exception;
        Log.w(TAG, "Failed to close resource", e);
    L12:
        th = move-exception;
        r8.close();     // Catch: IOException -> L37
        throw th;
    L37:
        e = move-exception;
        Log.w(TAG, "Failed to close resource", e);
        throw th;
    }

    private static void putStoredApkInfo(Context r3, String r4, long r5, long r6, List<ExtractedDex> r8) {
        SharedPreferences.Editor r7 = getMultiDexPreferences(r3).edit();
        r7.putLong(r4 + "timestamp", r5);
        r7.putLong(r4 + KEY_CRC, r6);
        r7.putInt(r4 + KEY_DEX_NUMBER, r8.size() + 1);
        Iterator<ExtractedDex> r9 = r8.iterator();
        int r10 = 2;
    L4:
        if (r9.hasNext() == false) goto L6;
        ExtractedDex r11 = r9.next();
        r7.putLong(r4 + KEY_DEX_CRC + r10, r11.crc);
        r7.putLong(r4 + KEY_DEX_TIME + r10, r11.lastModified());
        r10 = r10 + 1;
        goto L4
    L6:
        r7.commit();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.cacheLock.release();
        this.lockChannel.close();
        this.lockRaf.close();
    }

    List<? extends File> load(Context r10, String r11, boolean r12) throws IOException {
        Log.i(TAG, "MultiDexExtractor.load(" + this.sourceApk.getPath() + ", " + r12 + ", " + r11 + ")");
        if (this.cacheLock.isValid() == false) goto L19;
        if (r12 == false) goto L6;
    L12:
        if (r12 == false) goto L14;
        Log.i(TAG, "Forced extraction must be performed.");
    L15:
        List<ExtractedDex> r7 = performExtractions();
        putStoredApkInfo(r10, r11, getTimeStamp(this.sourceApk), this.sourceCrc, r7);
    L11:
        List<ExtractedDex> r3 = r7;
    L16:
        Log.i(TAG, "load found " + r3.size() + " secondary dex files");
        return r3;
    L14:
        Log.i(TAG, "Detected that extraction must be performed.");
        goto L15
    L6:
        if (isModified(r10, this.sourceApk, this.sourceCrc, r11) == true) goto L12;
        r3 = loadExistingExtractions(r10, r11);     // Catch: IOException -> L9
    L9:
        e = move-exception;
        Log.w(TAG, "Failed to reload existing extracted secondary dex files, falling back to fresh extraction", e);
        r7 = performExtractions();
        putStoredApkInfo(r10, r11, getTimeStamp(this.sourceApk), this.sourceCrc, r7);
        goto L11
    L19:
        throw new IllegalStateException("MultiDexExtractor was closed");
    }
}
