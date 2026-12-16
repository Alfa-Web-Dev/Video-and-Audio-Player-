package androidx.media3.extractor.text;

import androidx.annotation.Nullable;
import androidx.media3.common.text.Cue;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.decoder.DecoderOutputBuffer;
import com.google.common.base.Preconditions;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public abstract class SubtitleOutputBuffer extends DecoderOutputBuffer implements Subtitle {
    private long subsampleOffsetUs;

    @Nullable
    private Subtitle subtitle;

    public SubtitleOutputBuffer() {
    }

    @Override // androidx.media3.decoder.DecoderOutputBuffer, androidx.media3.decoder.Buffer
    public void clear() {
        super.clear();
        this.subtitle = null;
    }

    @Override // androidx.media3.extractor.text.Subtitle
    public List<Cue> getCues(long r4) {
        return ((Subtitle) Preconditions.t(this.subtitle)).getCues(r4 - this.subsampleOffsetUs);
    }

    @Override // androidx.media3.extractor.text.Subtitle
    public long getEventTime(int r5) {
        return ((Subtitle) Preconditions.t(this.subtitle)).getEventTime(r5) + this.subsampleOffsetUs;
    }

    @Override // androidx.media3.extractor.text.Subtitle
    public int getEventTimeCount() {
        return ((Subtitle) Preconditions.t(this.subtitle)).getEventTimeCount();
    }

    @Override // androidx.media3.extractor.text.Subtitle
    public int getNextEventTimeIndex(long r4) {
        return ((Subtitle) Preconditions.t(this.subtitle)).getNextEventTimeIndex(r4 - this.subsampleOffsetUs);
    }

    public void setContent(long r3, Subtitle r5, long r6) {
        this.timeUs = r3;
        this.subtitle = r5;
        if (r6 == Long.MAX_VALUE) goto L6;
        r3 = r6;
    L6:
        this.subsampleOffsetUs = r3;
    }
}
