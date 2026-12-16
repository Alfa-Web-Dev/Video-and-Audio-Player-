package com.bumptech.glide.load.resource.bitmap;

import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.MediaDataSource;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.media3.effect.DebugTraceUtil;
import com.bumptech.glide.load.Option;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import tv.danmaku.ijk.media.player.misc.IMediaFormat;

/* JADX INFO: loaded from: classes2.dex */
public class VideoDecoder<T> implements ResourceDecoder<T, Bitmap> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Option f25234d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Option f25235e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final MediaMetadataRetrieverFactory f25236f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final List f25237g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MediaInitializer f25238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BitmapPool f25239b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final MediaMetadataRetrieverFactory f25240c;

    @RequiresApi(16)
    private static final class AssetFileDescriptorInitializer implements MediaInitializer<AssetFileDescriptor> {
        private AssetFileDescriptorInitializer() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.VideoDecoder.MediaInitializer
        public /* bridge */ /* synthetic */ void a(MediaExtractor r3, Object r4) {
            c(r3, (AssetFileDescriptor) r4);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.VideoDecoder.MediaInitializer
        public /* bridge */ /* synthetic */ void b(MediaMetadataRetriever r3, Object r4) {
            d(r3, (AssetFileDescriptor) r4);
        }

        public void c(MediaExtractor r7, AssetFileDescriptor r8) {
            r7.setDataSource(r8.getFileDescriptor(), r8.getStartOffset(), r8.getLength());
        }

        public void d(MediaMetadataRetriever r7, AssetFileDescriptor r8) {
            r7.setDataSource(r8.getFileDescriptor(), r8.getStartOffset(), r8.getLength());
        }

        /* synthetic */ AssetFileDescriptorInitializer(AnonymousClass1 r3) {
            this();
        }
    }

    @RequiresApi(23)
    static final class ByteBufferInitializer implements MediaInitializer<ByteBuffer> {
        ByteBufferInitializer() {
        }

        private MediaDataSource c(final ByteBuffer r3) {
            return new AnonymousClass1(this, r3);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.VideoDecoder.MediaInitializer
        public /* bridge */ /* synthetic */ void a(MediaExtractor r3, Object r4) {
            d(r3, (ByteBuffer) r4);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.VideoDecoder.MediaInitializer
        public /* bridge */ /* synthetic */ void b(MediaMetadataRetriever r3, Object r4) {
            e(r3, (ByteBuffer) r4);
        }

        public void d(MediaExtractor r3, ByteBuffer r4) {
            r3.setDataSource(c(r4));
        }

        public void e(MediaMetadataRetriever r3, ByteBuffer r4) {
            r3.setDataSource(c(r4));
        }
    }

    @VisibleForTesting
    interface MediaInitializer<T> {
        void a(MediaExtractor r3, Object r4);

        void b(MediaMetadataRetriever r3, Object r4);
    }

    @VisibleForTesting
    static class MediaMetadataRetrieverFactory {
        MediaMetadataRetrieverFactory() {
        }

        public MediaMetadataRetriever a() {
            return new MediaMetadataRetriever();
        }
    }

    static final class ParcelFileDescriptorInitializer implements MediaInitializer<ParcelFileDescriptor> {
        ParcelFileDescriptorInitializer() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.VideoDecoder.MediaInitializer
        public /* bridge */ /* synthetic */ void a(MediaExtractor r3, Object r4) {
            c(r3, (ParcelFileDescriptor) r4);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.VideoDecoder.MediaInitializer
        public /* bridge */ /* synthetic */ void b(MediaMetadataRetriever r3, Object r4) {
            d(r3, (ParcelFileDescriptor) r4);
        }

        public void c(MediaExtractor r3, ParcelFileDescriptor r4) {
            r3.setDataSource(r4.getFileDescriptor());
        }

        public void d(MediaMetadataRetriever r3, ParcelFileDescriptor r4) {
            r3.setDataSource(r4.getFileDescriptor());
        }
    }

    private static final class VideoDecoderException extends RuntimeException {
        private static final long serialVersionUID = -2556382523004027815L;

        VideoDecoderException() {
            super("MediaMetadataRetriever failed to retrieve a frame without throwing, check the adb logs for .*MetadataRetriever.* prior to this exception for details");
        }
    }

    static {
        f25234d = Option.a("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.TargetFrame", -1L, new AnonymousClass1());
        f25235e = Option.a("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.FrameOption", 2, new AnonymousClass2());
        f25236f = new MediaMetadataRetrieverFactory();
        f25237g = Collections.unmodifiableList(Arrays.asList(new String[]{"TP1A", "TD1A.220804.031"}));
    }

    VideoDecoder(BitmapPool r3, MediaInitializer r4) {
        this(r3, r4, f25236f);
    }

    public static ResourceDecoder c(BitmapPool r3) {
        return new VideoDecoder(r3, new AssetFileDescriptorInitializer(null));
    }

    public static ResourceDecoder d(BitmapPool r3) {
        return new VideoDecoder(r3, new ByteBufferInitializer());
    }

    private static Bitmap e(MediaMetadataRetriever r8, Bitmap r9) {
        if (j() == true) goto L22;
    L24:
        return r9;
    L22:
        if (i(r8) == false) goto L24;
        if (Math.abs(Integer.parseInt(r8.extractMetadata(24))) != 180) goto L17;
        if (Log.isLoggable(DebugTraceUtil.COMPONENT_VIDEO_DECODER, 3) == false) goto L14;
        Log.d(DebugTraceUtil.COMPONENT_VIDEO_DECODER, "Applying HDR 180 deg thumbnail correction");
    L14:
        Matrix r6 = new Matrix();
        r6.postRotate(180.0f, r9.getWidth() / 2.0f, r9.getHeight() / 2.0f);
        return Bitmap.createBitmap(r9, 0, 0, r9.getWidth(), r9.getHeight(), r6, true);
    L17:
        return r9;
    L19:
        if (Log.isLoggable(DebugTraceUtil.COMPONENT_VIDEO_DECODER, 3) == false) goto L25;
        Log.d(DebugTraceUtil.COMPONENT_VIDEO_DECODER, "Exception trying to extract HDR transfer function or rotation");
        return r9;
    L25:
        return r9;
    }

    private Bitmap f(Object r3, MediaMetadataRetriever r4, long r5, int r6, int r7, int r8, DownsampleStrategy r9) {
        if (l(r3, r4) == true) goto L21;
        if (Build.VERSION.SDK_INT >= 27) goto L7;
    L12:
        Bitmap r10 = null;
    L13:
        if (r10 != null) goto L15;
        r10 = g(r4, r5, r6);
    L15:
        Bitmap r11 = e(r4, r10);
        if (r11 == null) goto L19;
        return r11;
    L19:
        throw new VideoDecoderException();
    L7:
        if (r7 == Integer.MIN_VALUE) goto L12;
        if (r8 == Integer.MIN_VALUE) goto L12;
        if (r9 == DownsampleStrategy.f25150f) goto L12;
        r10 = h(r4, r5, r6, r7, r8, r9);
        goto L13
    L21:
        throw new IllegalStateException("Cannot decode VP8 video on CrOS.");
    }

    private static Bitmap g(MediaMetadataRetriever r3, long r4, int r5) {
        return r3.getFrameAtTime(r4, r5);
    }

    private static Bitmap h(MediaMetadataRetriever r9, long r10, int r12, int r13, int r14, DownsampleStrategy r15) {
        int r3 = Integer.parseInt(r9.extractMetadata(18));     // Catch: Throwable -> L10
        int r4 = Integer.parseInt(r9.extractMetadata(19));     // Catch: Throwable -> L10
        int r5 = Integer.parseInt(r9.extractMetadata(24));     // Catch: Throwable -> L10
        if (r5 != 90) goto L6;
    L7:
        r4 = r3;
        r3 = r4;
    L8:
        float r16 = r15.b(r3, r4, r13, r14);     // Catch: Throwable -> L10
        return g.a(r9, r10, r12, Math.round(r3 * r16), Math.round(r16 * r4));
    L6:
        if (r5 != 270) goto L8;
    L10:
        th = move-exception;
        if (Log.isLoggable(DebugTraceUtil.COMPONENT_VIDEO_DECODER, 3) == false) goto L18;
        Log.d(DebugTraceUtil.COMPONENT_VIDEO_DECODER, "Exception trying to decode a scaled frame on oreo+, falling back to a fullsize frame", th);
        return null;
    L18:
        return null;
    }

    private static boolean i(MediaMetadataRetriever r3) {
        String r4 = r3.extractMetadata(36);
        String r5 = r3.extractMetadata(35);
        int r6 = Integer.parseInt(r4);
        int r7 = Integer.parseInt(r5);
        if (r6 == 7) goto L5;
        if (r6 == 6) goto L5;
        return false;
    L5:
        if (r7 != 6) goto L10;
        return true;
    L10:
        return false;
    }

    static boolean j() {
        if (Build.MODEL.startsWith("Pixel") == true) goto L5;
    L8:
        int r3 = Build.VERSION.SDK_INT;
        if (r3 < 30) goto L13;
        if (r3 >= 33) goto L15;
        return true;
    L15:
        return false;
    L13:
        return false;
    L5:
        if (Build.VERSION.SDK_INT != 33) goto L8;
        return k();
    }

    private static boolean k() {
        Iterator r3 = f25237g.iterator();
    L4:
        if (r3.hasNext() == false) goto L9;
        String r4 = (String) r3.next();
        if (Build.ID.startsWith(r4) == false) goto L4;
        return true;
    L9:
        return false;
    }

    private boolean l(Object r6, MediaMetadataRetriever r7) {
        String r3 = Build.DEVICE;
        if (r3 != null) goto L5;
    L35:
        return false;
    L5:
        if (r3.matches(".+_cheets|cheets_.+") == false) goto L35;
        MediaExtractor r4 = null;
    L21:
        th = th;
    L36:
    L27:
        th = move-exception;
        if (r4 == null) goto L34;
        r4.release();
    L34:
        throw th;
    L24:
        if (Log.isLoggable(DebugTraceUtil.COMPONENT_VIDEO_DECODER, 3) == false) goto L29;
        Log.d(DebugTraceUtil.COMPONENT_VIDEO_DECODER, "Exception trying to extract track info for a webm video on CrOS.", th);     // Catch: Throwable -> L27
    L29:
        if (r4 == null) goto L31;
        r4.release();
    L31:
        return false;
    L8:
        if ("video/webm".equals(r7.extractMetadata(12)) == true) goto L10;
        return false;
    L10:
        MediaExtractor r8 = new MediaExtractor();     // Catch: Throwable -> L21
        this.f25238a.a(r8, r6);     // Catch: Throwable -> L18
        int r9 = r8.getTrackCount();     // Catch: Throwable -> L18
        int r5 = 0;
    L12:
        if (r5 >= r9) goto L20;
        if ("video/x-vnd.on2.vp8".equals(r8.getTrackFormat(r5).getString(IMediaFormat.KEY_MIME)) == true) goto L15;
        r5 = r5 + 1;
        goto L12
    L15:
        r8.release();
        return true;
    L20:
        r8.release();
    L18:
        th = th;
        r4 = r8;
        goto L36
    }

    public static ResourceDecoder m(BitmapPool r3) {
        return new VideoDecoder(r3, new ParcelFileDescriptorInitializer());
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    public boolean a(Object r3, Options r4) {
        return true;
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    public Resource b(Object r11, int r12, int r13, Options r14) {
        long r4 = ((Long) r14.c(f25234d)).longValue();
        if (r4 < 0) goto L5;
    L9:
        Integer r3 = (Integer) r14.c(f25235e);
        if (r3 != null) goto L12;
        r3 = 2;
    L12:
        DownsampleStrategy r15 = (DownsampleStrategy) r14.c(DownsampleStrategy.f25152h);
        if (r15 != null) goto L15;
        r15 = DownsampleStrategy.f25151g;
    L15:
        DownsampleStrategy r9 = r15;
        MediaMetadataRetriever r5 = this.f25240c.a();
        this.f25238a.b(r5, r11);     // Catch: Throwable -> L27
        Bitmap r16 = f(r11, r5, r4, r3.intValue(), r12, r13, r9);     // Catch: Throwable -> L25
        if (Build.VERSION.SDK_INT < 29) goto L22;
        androidx.documentfile.provider.a.a(r5);
    L24:
        return BitmapResource.c(r16, this.f25239b);
    L22:
        r5.release();
    L25:
        th = th;
    L26:
        Throwable r17 = th;
        if (Build.VERSION.SDK_INT < 29) goto L32;
        androidx.documentfile.provider.a.a(r5);
        throw r17;
    L32:
        r5.release();
        throw r17;
    L27:
        th = th;
        goto L26
    L5:
        if (r4 == (-1)) goto L9;
        throw new IllegalArgumentException("Requested frame must be non-negative, or DEFAULT_FRAME, given: " + r4);
    }

    VideoDecoder(BitmapPool r3, MediaInitializer r4, MediaMetadataRetrieverFactory r5) {
        this.f25239b = r3;
        this.f25238a = r4;
        this.f25240c = r5;
    }
}
