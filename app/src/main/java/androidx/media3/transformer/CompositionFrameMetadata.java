package androidx.media3.transformer;

import androidx.media3.common.util.ExperimentalApi;
import androidx.media3.effect.Frame;

/* JADX INFO: loaded from: classes2.dex */
@ExperimentalApi
public class CompositionFrameMetadata implements Frame.Metadata {
    public final Composition composition;
    public final int itemIndex;
    public final int sequenceIndex;

    public CompositionFrameMetadata(Composition r3, int r4, int r5) {
        this.composition = r3;
        this.sequenceIndex = r4;
        this.itemIndex = r5;
    }
}
