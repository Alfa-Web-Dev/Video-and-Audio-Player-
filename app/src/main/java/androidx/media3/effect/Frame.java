package androidx.media3.effect;

import androidx.annotation.RestrictTo;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
@UnstableApi
public interface Frame {

    public interface Metadata {
    }

    Metadata getMetadata();

    void release();
}
