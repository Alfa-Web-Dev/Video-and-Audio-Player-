package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.ParcelFileDescriptor;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.ImageHeaderParserUtils;
import com.bumptech.glide.load.data.InputStreamRewinder;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.util.ByteBufferUtil;
import com.bumptech.glide.util.Preconditions;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
interface ImageReader {

    public static final class ByteArrayReader implements ImageReader {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte[] f25188a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f25189b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ArrayPool f25190c;

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        public void a() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        public int b() {
            return ImageHeaderParserUtils.c(this.f25189b, ByteBuffer.wrap(this.f25188a), this.f25190c);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        public Bitmap c(BitmapFactory.Options r4) {
            byte[] r3 = this.f25188a;
            return BitmapFactory.decodeByteArray(r3, 0, r3.length, r4);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        public ImageHeaderParser.ImageType d() {
            return ImageHeaderParserUtils.g(this.f25189b, ByteBuffer.wrap(this.f25188a));
        }
    }

    public static final class ByteBufferReader implements ImageReader {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ByteBuffer f25191a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f25192b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ArrayPool f25193c;

        ByteBufferReader(ByteBuffer r3, List r4, ArrayPool r5) {
            this.f25191a = r3;
            this.f25192b = r4;
            this.f25193c = r5;
        }

        private InputStream e() {
            return ByteBufferUtil.g(ByteBufferUtil.d(this.f25191a));
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        public void a() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        public int b() {
            return ImageHeaderParserUtils.c(this.f25192b, ByteBufferUtil.d(this.f25191a), this.f25193c);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        public Bitmap c(BitmapFactory.Options r3) {
            return BitmapFactory.decodeStream(e(), null, r3);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        public ImageHeaderParser.ImageType d() {
            return ImageHeaderParserUtils.g(this.f25192b, ByteBufferUtil.d(this.f25191a));
        }
    }

    public static final class FileReader implements ImageReader {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final File f25194a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f25195b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ArrayPool f25196c;

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        public void a() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        public int b() {
            RecyclableBufferedInputStream r3 = new RecyclableBufferedInputStream(new FileInputStream(this.f25194a), this.f25196c);     // Catch: Throwable -> L9
            int r4 = ImageHeaderParserUtils.b(this.f25195b, r3, this.f25196c);     // Catch: Throwable -> L7
            r3.close();     // Catch: IOException -> L14
        L6:
            return r4;
        L7:
            Throwable th = th;
        L11:
            if (r3 != null) goto L18;
        L13:
            throw th;
        L18:
            r3.close();     // Catch: IOException -> L15
        L9:
            th = move-exception;
            r3 = null;
            th = th;
            goto L11
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        public Bitmap c(BitmapFactory.Options r5) {
            RecyclableBufferedInputStream r3 = null;
            RecyclableBufferedInputStream r4 = new RecyclableBufferedInputStream(new FileInputStream(this.f25194a), this.f25196c);     // Catch: Throwable -> L9
            Bitmap r6 = BitmapFactory.decodeStream(r4, null, r5);     // Catch: Throwable -> L7
            r4.close();     // Catch: IOException -> L13
        L6:
            return r6;
        L7:
            th = th;
            r3 = r4;
        L10:
            if (r3 != null) goto L21;
        L12:
            throw th;
        L21:
            r3.close();     // Catch: IOException -> L14
        L9:
            th = th;
            goto L10
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        public ImageHeaderParser.ImageType d() {
            RecyclableBufferedInputStream r3 = new RecyclableBufferedInputStream(new FileInputStream(this.f25194a), this.f25196c);     // Catch: Throwable -> L9
            ImageHeaderParser.ImageType r4 = ImageHeaderParserUtils.f(this.f25195b, r3, this.f25196c);     // Catch: Throwable -> L7
            r3.close();     // Catch: IOException -> L14
        L6:
            return r4;
        L7:
            Throwable th = th;
        L11:
            if (r3 != null) goto L18;
        L13:
            throw th;
        L18:
            r3.close();     // Catch: IOException -> L15
        L9:
            th = move-exception;
            r3 = null;
            th = th;
            goto L11
        }
    }

    public static final class InputStreamImageReader implements ImageReader {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final InputStreamRewinder f25197a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ArrayPool f25198b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List f25199c;

        InputStreamImageReader(InputStream r3, List r4, ArrayPool r5) {
            this.f25198b = (ArrayPool) Preconditions.d(r5);
            this.f25199c = (List) Preconditions.d(r4);
            this.f25197a = new InputStreamRewinder(r3, r5);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        public void a() {
            this.f25197a.c();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        public int b() {
            return ImageHeaderParserUtils.b(this.f25199c, this.f25197a.d(), this.f25198b);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        public Bitmap c(BitmapFactory.Options r3) {
            return BitmapFactory.decodeStream(this.f25197a.d(), null, r3);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        public ImageHeaderParser.ImageType d() {
            return ImageHeaderParserUtils.f(this.f25199c, this.f25197a.d(), this.f25198b);
        }
    }

    @RequiresApi(21)
    public static final class ParcelFileDescriptorImageReader implements ImageReader {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ArrayPool f25200a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f25201b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ParcelFileDescriptorRewinder f25202c;

        ParcelFileDescriptorImageReader(ParcelFileDescriptor r3, List r4, ArrayPool r5) {
            this.f25200a = (ArrayPool) Preconditions.d(r5);
            this.f25201b = (List) Preconditions.d(r4);
            this.f25202c = new ParcelFileDescriptorRewinder(r3);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        public void a() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        public int b() {
            return ImageHeaderParserUtils.a(this.f25201b, this.f25202c, this.f25200a);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        public Bitmap c(BitmapFactory.Options r3) {
            return BitmapFactory.decodeFileDescriptor(this.f25202c.d().getFileDescriptor(), null, r3);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        public ImageHeaderParser.ImageType d() {
            return ImageHeaderParserUtils.e(this.f25201b, this.f25202c, this.f25200a);
        }
    }

    void a();

    int b();

    Bitmap c(BitmapFactory.Options r3);

    ImageHeaderParser.ImageType d();
}
