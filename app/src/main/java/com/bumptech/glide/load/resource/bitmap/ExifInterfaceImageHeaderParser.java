package com.bumptech.glide.load.resource.bitmap;

import androidx.annotation.RequiresApi;
import androidx.exifinterface.media.ExifInterface;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.util.ByteBufferUtil;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
@RequiresApi(27)
public final class ExifInterfaceImageHeaderParser implements ImageHeaderParser {
    public ExifInterfaceImageHeaderParser() {
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public int a(ByteBuffer r3, ArrayPool r4) {
        return c(ByteBufferUtil.g(r3), r4);
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public ImageHeaderParser.ImageType b(InputStream r3) {
        return ImageHeaderParser.ImageType.UNKNOWN;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public int c(InputStream r3, ArrayPool r4) {
        int r5 = new ExifInterface(r3).getAttributeInt(ExifInterface.TAG_ORIENTATION, 1);
        if (r5 != 0) goto L6;
        return -1;
    L6:
        return r5;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public ImageHeaderParser.ImageType d(ByteBuffer r3) {
        return ImageHeaderParser.ImageType.UNKNOWN;
    }
}
