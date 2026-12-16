package androidx.media3.exoplayer.source;

import androidx.media3.common.util.UnstableApi;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public interface CompositeSequenceableLoaderFactory {
    SequenceableLoader create(List<? extends SequenceableLoader> r3, List<List<Integer>> r4);

    @Deprecated
    SequenceableLoader createCompositeSequenceableLoader(SequenceableLoader... r3);

    SequenceableLoader empty();
}
