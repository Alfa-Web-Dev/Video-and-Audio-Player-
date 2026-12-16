package androidx.media3.extractor.text;

import androidx.media3.common.text.Cue;
import androidx.media3.common.util.UnstableApi;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public interface Subtitle {
    List<Cue> getCues(long r3);

    long getEventTime(int r3);

    int getEventTimeCount();

    int getNextEventTimeIndex(long r3);
}
