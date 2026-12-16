package com.bumptech.glide.load;

import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import java.io.InputStream;
import java.nio.ByteBuffer;
import org.jaudiotagger.tag.id3.valuepair.ImageFormats;

/* JADX INFO: loaded from: classes2.dex */
public interface ImageHeaderParser {

    /* JADX INFO: renamed from: com.bumptech.glide.load.ImageHeaderParser$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f24550a = null;

        static {
            int[] r3 = new int[ImageType.values().length];
            f24550a = r3;
            r3[ImageType.WEBP.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L10:
            f24550a[ImageType.WEBP_A.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L12:
            f24550a[ImageType.ANIMATED_WEBP.ordinal()] = 3;     // Catch: NoSuchFieldError -> L9
            return;
        }
    }

    public static final enum ImageType extends Enum<ImageType> {
        private static final /* synthetic */ ImageType[] $VALUES = null;
        public static final ImageType ANIMATED_AVIF = null;
        public static final ImageType ANIMATED_WEBP = null;
        public static final ImageType AVIF = null;
        public static final ImageType GIF = null;
        public static final ImageType JPEG = null;
        public static final ImageType PNG = null;
        public static final ImageType PNG_A = null;
        public static final ImageType RAW = null;
        public static final ImageType UNKNOWN = null;
        public static final ImageType WEBP = null;
        public static final ImageType WEBP_A = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f24551a;

        static {
            GIF = new ImageType(ImageFormats.V22_GIF_FORMAT, 0, true);
            JPEG = new ImageType("JPEG", 1, false);
            RAW = new ImageType("RAW", 2, false);
            PNG_A = new ImageType("PNG_A", 3, true);
            PNG = new ImageType(ImageFormats.V22_PNG_FORMAT, 4, false);
            WEBP_A = new ImageType("WEBP_A", 5, true);
            WEBP = new ImageType("WEBP", 6, false);
            ANIMATED_WEBP = new ImageType("ANIMATED_WEBP", 7, true);
            AVIF = new ImageType("AVIF", 8, true);
            ANIMATED_AVIF = new ImageType("ANIMATED_AVIF", 9, true);
            UNKNOWN = new ImageType("UNKNOWN", 10, false);
            $VALUES = d();
        }

        private ImageType(String r3, int r4, boolean r5) {
            super(r3, r4);
            this.f24551a = r5;
        }

        private static /* synthetic */ ImageType[] d() {
            return new ImageType[]{GIF, JPEG, RAW, PNG_A, PNG, WEBP_A, WEBP, ANIMATED_WEBP, AVIF, ANIMATED_AVIF, UNKNOWN};
        }

        public static ImageType valueOf(String r3) {
            return (ImageType) Enum.valueOf(ImageType.class, r3);
        }

        public static ImageType[] values() {
            return (ImageType[]) $VALUES.clone();
        }

        public boolean hasAlpha() {
            return this.f24551a;
        }

        public boolean isWebp() {
            int r3 = AnonymousClass1.f24550a[ordinal()];
            if (r3 != 1) goto L5;
        L10:
            return true;
        L5:
            if (r3 == 2) goto L10;
            if (r3 == 3) goto L10;
            return false;
        }
    }

    int a(ByteBuffer r3, ArrayPool r4);

    ImageType b(InputStream r3);

    int c(InputStream r3, ArrayPool r4);

    ImageType d(ByteBuffer r3);
}
