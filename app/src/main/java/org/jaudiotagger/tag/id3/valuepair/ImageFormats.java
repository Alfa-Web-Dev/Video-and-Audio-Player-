package org.jaudiotagger.tag.id3.valuepair;

import com.inmobi.media.core.config.models.AdConfig;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class ImageFormats {
    public static final String MIME_TYPE_BMP = "image/bmp";
    public static final String MIME_TYPE_GIF = "image/gif";
    public static final String MIME_TYPE_JPEG = "image/jpeg";
    public static final String MIME_TYPE_JPG = "image/jpg";
    public static final String MIME_TYPE_PDF = "image/pdf";
    public static final String MIME_TYPE_PICT = "image/x-pict";
    public static final String MIME_TYPE_PNG = "image/png";
    public static final String MIME_TYPE_TIFF = "image/tiff";
    public static final String V22_BMP_FORMAT = "BMP";
    public static final String V22_GIF_FORMAT = "GIF";
    public static final String V22_JPG_FORMAT = "JPG";
    public static final String V22_PDF_FORMAT = "PDF";
    public static final String V22_PIC_FORMAT = "PIC";
    public static final String V22_PNG_FORMAT = "PNG";
    public static final String V22_TIF_FORMAT = "TIF";
    private static Map<String, String> imageFormatsToMimeType;
    private static Map<String, String> imageMimeTypeToFormat;

    static {
        imageFormatsToMimeType = new HashMap();
        imageMimeTypeToFormat = new HashMap();
        imageFormatsToMimeType.put(V22_JPG_FORMAT, "image/jpeg");
        imageFormatsToMimeType.put(V22_PNG_FORMAT, "image/png");
        imageFormatsToMimeType.put(V22_GIF_FORMAT, MIME_TYPE_GIF);
        imageFormatsToMimeType.put(V22_BMP_FORMAT, "image/bmp");
        imageFormatsToMimeType.put(V22_TIF_FORMAT, MIME_TYPE_TIFF);
        imageFormatsToMimeType.put(V22_PDF_FORMAT, MIME_TYPE_PDF);
        imageFormatsToMimeType.put("PIC", MIME_TYPE_PICT);
        Iterator<String> r3 = imageFormatsToMimeType.keySet().iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        String r4 = r3.next();
        String r5 = imageFormatsToMimeType.get(r4);
        imageMimeTypeToFormat.put(r5, r4);
        goto L4
    L6:
        imageMimeTypeToFormat.put(MIME_TYPE_JPG, V22_JPG_FORMAT);
    }

    public ImageFormats() {
    }

    public static boolean binaryDataIsBmpFormat(byte[] r3) {
        if (r3.length >= 2) goto L6;
        return false;
    L6:
        if (66 == (r3[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) goto L8;
    L10:
        return false;
    L8:
        if (77 != (r3[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) goto L10;
        return true;
    }

    public static boolean binaryDataIsGifFormat(byte[] r4) {
        if (r4.length >= 3) goto L6;
        return false;
    L6:
        if (71 == (r4[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) goto L8;
    L12:
        return false;
    L8:
        if (73 != (r4[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) goto L12;
        if (70 != (r4[2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) goto L12;
        return true;
    }

    public static boolean binaryDataIsJpgFormat(byte[] r5) {
        if (r5.length >= 4) goto L6;
        return false;
    L6:
        if (255 == (r5[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) goto L8;
    L14:
        return false;
    L8:
        if (216 != (r5[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) goto L14;
        if (255 != (r5[2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) goto L14;
        if (219 > (r5[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) goto L14;
        return true;
    }

    public static boolean binaryDataIsPdfFormat(byte[] r4) {
        if (r4.length >= 4) goto L6;
        return false;
    L6:
        if (37 == (r4[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) goto L8;
    L14:
        return false;
    L8:
        if (80 != (r4[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) goto L14;
        if (68 != (r4[2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) goto L14;
        if (70 != (r4[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) goto L14;
        return true;
    }

    public static boolean binaryDataIsPngFormat(byte[] r4) {
        if (r4.length >= 4) goto L6;
        return false;
    L6:
        if (137 == (r4[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) goto L8;
    L14:
        return false;
    L8:
        if (80 != (r4[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) goto L14;
        if (78 != (r4[2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) goto L14;
        if (71 != (r4[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) goto L14;
        return true;
    }

    public static boolean binaryDataIsTiffFormat(byte[] r8) {
        if (r8.length >= 4) goto L5;
        return false;
    L5:
        byte r3 = r8[0];
        if (73 != (r3 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) goto L14;
        if (73 != (r8[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) goto L14;
        if (42 != (r8[2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) goto L14;
        if ((r8[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) != 0) goto L14;
    L21:
        return true;
    L14:
        if (77 == (r3 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) goto L16;
    L22:
        return false;
    L16:
        if (77 != (r8[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) goto L22;
        if ((r8[2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) != 0) goto L22;
        if (42 != (r8[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) goto L22;
        goto L21
    }

    public static String getFormatForMimeType(String r3) {
        return imageMimeTypeToFormat.get(r3);
    }

    public static String getMimeTypeForBinarySignature(byte[] r3) {
        if (binaryDataIsPngFormat(r3) == false) goto L7;
        return "image/png";
    L7:
        if (binaryDataIsJpgFormat(r3) == false) goto L11;
        return "image/jpeg";
    L11:
        if (binaryDataIsGifFormat(r3) == false) goto L15;
        return MIME_TYPE_GIF;
    L15:
        if (binaryDataIsBmpFormat(r3) == false) goto L19;
        return "image/bmp";
    L19:
        if (binaryDataIsPdfFormat(r3) == false) goto L23;
        return MIME_TYPE_PDF;
    L23:
        if (binaryDataIsTiffFormat(r3) == false) goto L26;
        return MIME_TYPE_TIFF;
    L26:
        return null;
    }

    public static String getMimeTypeForFormat(String r3) {
        return imageFormatsToMimeType.get(r3);
    }

    public static boolean isPortableFormat(byte[] r3) {
        if (binaryDataIsPngFormat(r3) == false) goto L5;
        return true;
    L5:
        if (binaryDataIsJpgFormat(r3) == false) goto L7;
        return true;
    L7:
        if (binaryDataIsGifFormat(r3) == true) goto L14;
        return false;
    L14:
        return true;
    }
}
