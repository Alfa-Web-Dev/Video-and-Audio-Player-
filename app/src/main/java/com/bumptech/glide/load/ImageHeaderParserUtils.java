package com.bumptech.glide.load;

import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.load.resource.bitmap.RecyclableBufferedInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ImageHeaderParserUtils {

    private interface OrientationReader {
        int a(ImageHeaderParser r3);
    }

    private interface TypeReader {
        ImageHeaderParser.ImageType a(ImageHeaderParser r3);
    }

    public static int a(List r3, final ParcelFileDescriptorRewinder r4, final ArrayPool r5) {
        return d(r3, new AnonymousClass6(r4, r5));
    }

    public static int b(List r3, final InputStream r4, final ArrayPool r5) {
        if (r4 != null) goto L6;
        return -1;
    L6:
        if (r4.markSupported() == true) goto L8;
        r4 = new RecyclableBufferedInputStream(r4, r5);
    L8:
        r4.mark(5242880);
        return d(r3, new AnonymousClass5(r4, r5));
    }

    public static int c(List r3, final ByteBuffer r4, final ArrayPool r5) {
        if (r4 != null) goto L6;
        return -1;
    L6:
        return d(r3, new AnonymousClass4(r4, r5));
    }

    private static int d(List r4, OrientationReader r5) {
        int r3 = r4.size();
        int r6 = 0;
    L4:
        if (r6 >= r3) goto L9;
        int r7 = r5.a((ImageHeaderParser) r4.get(r6));
        if (r7 != (-1)) goto L7;
        r6 = r6 + 1;
        goto L4
    L7:
        return r7;
    L9:
        return -1;
    }

    public static ImageHeaderParser.ImageType e(List r3, final ParcelFileDescriptorRewinder r4, final ArrayPool r5) {
        return h(r3, new AnonymousClass3(r4, r5));
    }

    public static ImageHeaderParser.ImageType f(List r3, final InputStream r4, ArrayPool r5) {
        if (r4 != null) goto L6;
        return ImageHeaderParser.ImageType.UNKNOWN;
    L6:
        if (r4.markSupported() == true) goto L8;
        r4 = new RecyclableBufferedInputStream(r4, r5);
    L8:
        r4.mark(5242880);
        return h(r3, new AnonymousClass1(r4));
    }

    public static ImageHeaderParser.ImageType g(List r3, final ByteBuffer r4) {
        if (r4 != null) goto L6;
        return ImageHeaderParser.ImageType.UNKNOWN;
    L6:
        return h(r3, new AnonymousClass2(r4));
    }

    private static ImageHeaderParser.ImageType h(List r4, TypeReader r5) {
        int r3 = r4.size();
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L9;
        ImageHeaderParser.ImageType r7 = r5.a((ImageHeaderParser) r4.get(r6));
        if (r7 != ImageHeaderParser.ImageType.UNKNOWN) goto L6;
        r6 = r6 + 1;
        goto L3
    L6:
        return r7;
    L9:
        return ImageHeaderParser.ImageType.UNKNOWN;
    }
}
