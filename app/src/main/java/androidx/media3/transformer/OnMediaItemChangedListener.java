package androidx.media3.transformer;

import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import androidx.media3.common.Format;

/* JADX INFO: loaded from: classes2.dex */
interface OnMediaItemChangedListener {
    void onMediaItemChanged(EditedMediaItem r3, long r4, @Nullable Format r5, boolean r6, @IntRange(from = 0) long r7);
}
