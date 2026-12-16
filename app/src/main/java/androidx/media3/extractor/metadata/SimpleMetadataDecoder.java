package androidx.media3.extractor.metadata;

import androidx.annotation.Nullable;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.UnstableApi;
import com.google.common.base.Preconditions;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public abstract class SimpleMetadataDecoder implements MetadataDecoder {
    public SimpleMetadataDecoder() {
    }

    @Override // androidx.media3.extractor.metadata.MetadataDecoder
    @Nullable
    public final Metadata decode(MetadataInputBuffer r3) {
        ByteBuffer r4 = (ByteBuffer) Preconditions.t(r3.data);
        if (r4.position() == 0) goto L5;
    L9:
        boolean r5 = false;
    L10:
        Preconditions.d(r5);
        return decode(r3, r4);
    L5:
        if (r4.hasArray() == false) goto L9;
        if (r4.arrayOffset() != 0) goto L9;
        r5 = true;
        goto L10
    }

    @Nullable
    protected abstract Metadata decode(MetadataInputBuffer r3, ByteBuffer r4);
}
