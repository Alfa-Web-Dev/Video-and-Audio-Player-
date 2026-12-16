package org.jaudiotagger.utils;

import androidx.media3.muxer.WebmConstants;
import com.google.android.gms.cast.HlsSegmentFormat;
import com.inmobi.media.core.config.models.AdConfig;
import com.vungle.ads.internal.protos.Sdk;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class FileTypeUtil {
    private static final int BUFFER_SIZE = 4096;
    private static final int MAX_SIGNATURE_SIZE = 8;
    private static Map<String, String> extensionMap;
    private static final Integer[] mp3v1Sig_1 = null;
    private static final Integer[] mp3v1Sig_2 = null;
    private static final Integer[] mp3v1Sig_3 = null;
    private static final Integer[] mp3v1Sig_4 = null;
    private static final Integer[] mp3v2Sig = null;
    private static final Integer[] mp4Sig = null;
    private static Map<String, Integer[]> signatureMap;

    static {
        Integer[] r3 = {73, 68, 51};
        mp3v2Sig = r3;
        Integer[] r4 = {255, 243};
        mp3v1Sig_1 = r4;
        Integer[] r5 = {255, 250};
        mp3v1Sig_2 = r5;
        Integer[] r6 = {255, 242};
        mp3v1Sig_3 = r6;
        Integer[] r7 = {255, Integer.valueOf(WebmConstants.MkvEbmlElement.REFERENCE_BLOCK)};
        mp3v1Sig_4 = r7;
        Integer[] r8 = {0, 0, 0, null, 102, 116, Integer.valueOf(Sdk.SDKError.Reason.TPAT_ERROR_VALUE), Integer.valueOf(Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE)};
        mp4Sig = r8;
        HashMap r9 = new HashMap();
        signatureMap = r9;
        r9.put("MP3IDv2", r3);
        signatureMap.put("MP3IDv1_1", r4);
        signatureMap.put("MP3IDv1_2", r5);
        signatureMap.put("MP3IDv1_3", r6);
        signatureMap.put("MP3IDv1_4", r7);
        signatureMap.put("MP4", r8);
        HashMap r10 = new HashMap();
        extensionMap = r10;
        r10.put("MP3IDv2", HlsSegmentFormat.MP3);
        extensionMap.put("MP3IDv1_1", HlsSegmentFormat.MP3);
        extensionMap.put("MP3IDv1_2", HlsSegmentFormat.MP3);
        extensionMap.put("MP3IDv1_3", HlsSegmentFormat.MP3);
        extensionMap.put("MP3IDv1_4", HlsSegmentFormat.MP3);
        extensionMap.put("MP4", "m4a");
        extensionMap.put("UNKNOWN", "");
    }

    public FileTypeUtil() {
    }

    public static String getMagicExt(String r3) {
        return extensionMap.get(r3);
    }

    public static String getMagicFileType(File r6) throws IOException {
        byte[] r3 = new byte[4096];
        FileInputStream r4 = new FileInputStream(r6);
        int r7 = r4.read(r3, 0, 4096);     // Catch: Throwable -> L8
        int r5 = r7;
    L5:
        if (r7 >= 8) goto L10;
        if (r5 <= 0) goto L10;
        r5 = r4.read(r3, r7, 4096 - r7);     // Catch: Throwable -> L8
        r7 = r7 + r5;     // Catch: Throwable -> L8
    L10:
        String r8 = "UNKNOWN";
        Iterator<String> r9 = signatureMap.keySet().iterator();     // Catch: Throwable -> L8
    L11:
        if (r9.hasNext() == false) goto L16;
        String r10 = r9.next();     // Catch: Throwable -> L8
        if (matchesSignature(signatureMap.get(r10), r3, r7) == false) goto L11;
        r8 = r10;
    L16:
        r4.close();
        return r8;
    L8:
        th = move-exception;
        r4.close();
        throw th;
    }

    public static void main(String[] r3) throws IOException {
        String r4 = getMagicFileType(new File("C:/Users/keerthi/Dropbox/Works/Java/github/GaanaExtractor/workspace/jaudiotagger/testm4a"));
        System.out.println("File type: " + r4);
        System.out.println("File Extension: " + getMagicExt(r4));
    }

    private static boolean matchesSignature(Integer[] r3, byte[] r4, int r5) {
        if (r5 >= r3.length) goto L5;
        return false;
    L5:
        int r6 = 0;
    L7:
        if (r6 >= r3.length) goto L14;
        Integer r7 = r3[r6];
        if (r7 == null) goto L13;
        if (r7.intValue() == (r4[r6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) goto L13;
        return false;
    L13:
        r6 = r6 + 1;
        goto L7
    L14:
        return true;
    }
}
