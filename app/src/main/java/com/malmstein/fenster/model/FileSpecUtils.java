package com.malmstein.fenster.model;

import android.media.MediaMetadataRetriever;
import android.net.Uri;
import java.io.File;
import java.net.URLConnection;

/* JADX INFO: loaded from: classes5.dex */
public class FileSpecUtils {
    public FileSpecUtils() {
    }

    public static BaseFile.FileInfo getInfo(File r24, int r25) {
        MediaMetadataRetriever r3 = new MediaMetadataRetriever();     // Catch: Exception -> L4
        r3.setDataSource(String.valueOf(Uri.parse(r24.getPath())));     // Catch: Exception -> L4
        String r4 = r3.extractMetadata(9);     // Catch: Exception -> L4
        String r5 = r3.extractMetadata(20);     // Catch: Exception -> L4
        String r6 = r3.extractMetadata(18);     // Catch: Exception -> L4
        String r7 = r3.extractMetadata(19);     // Catch: Exception -> L4
        BaseFile.FileInfo r8 = new BaseFile.FileInfo(Integer.parseInt(r6), Integer.parseInt(r7), r24.length(), Long.parseLong(r4), Long.parseLong(r5), r25);     // Catch: Exception -> L4
        r3.release();     // Catch: Exception -> L4
        return r8;
    L5:
        return new BaseFile.FileInfo(0, 0, r24.length(), 0, 0, r25);
    }

    public static boolean isImageFile(String r3) {
        String r4 = URLConnection.guessContentTypeFromName(r3);
        if (r4 != null) goto L5;
        return false;
    L5:
        if (r4.startsWith("image") == false) goto L10;
        return true;
    L10:
        return false;
    }

    public static boolean isImageFileFilterUsingMimeType(String r3) {
        if (r3 != null) goto L4;
        return false;
    L4:
        if (r3.startsWith("image") == false) goto L9;
        return true;
    L9:
        return false;
    }

    public static BaseFile.FileInfo getInfo(long r11, long r13, int r15) {
        long r3 = r11;
        int r9 = r15;
        return new BaseFile.FileInfo(0, 0, r3, r13, 0, r9);
    L7:
        long r4 = r3;
        return new BaseFile.FileInfo(0, 0, r4, 0, 0, r9);
    L6:
        r3 = r11;
        r9 = r15;
        goto L7
    }
}
