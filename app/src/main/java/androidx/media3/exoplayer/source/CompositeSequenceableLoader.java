package androidx.media3.exoplayer.source;

import androidx.media3.common.util.UnstableApi;
import androidx.media3.exoplayer.LoadingInfo;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class CompositeSequenceableLoader implements SequenceableLoader {
    private long lastAudioVideoBufferedPositionUs;
    private final ImmutableList<SequenceableLoaderWithTrackTypes> loadersWithTrackTypes;

    private static final class SequenceableLoaderWithTrackTypes implements SequenceableLoader {
        private final SequenceableLoader loader;
        private final ImmutableList<Integer> trackTypes;

        public SequenceableLoaderWithTrackTypes(SequenceableLoader r3, List<Integer> r4) {
            this.loader = r3;
            this.trackTypes = ImmutableList.y(r4);
        }

        @Override // androidx.media3.exoplayer.source.SequenceableLoader
        public boolean continueLoading(LoadingInfo r3) {
            return this.loader.continueLoading(r3);
        }

        @Override // androidx.media3.exoplayer.source.SequenceableLoader
        public long getBufferedPositionUs() {
            return this.loader.getBufferedPositionUs();
        }

        @Override // androidx.media3.exoplayer.source.SequenceableLoader
        public long getNextLoadPositionUs() {
            return this.loader.getNextLoadPositionUs();
        }

        public ImmutableList<Integer> getTrackTypes() {
            return this.trackTypes;
        }

        @Override // androidx.media3.exoplayer.source.SequenceableLoader
        public boolean isLoading() {
            return this.loader.isLoading();
        }

        @Override // androidx.media3.exoplayer.source.SequenceableLoader
        public void reevaluateBuffer(long r3) {
            this.loader.reevaluateBuffer(r3);
        }
    }

    @Deprecated
    public CompositeSequenceableLoader(SequenceableLoader[] r3) {
        this(ImmutableList.A(r3), Collections.nCopies(r3.length, ImmutableList.G(-1)));
    }

    @Override // androidx.media3.exoplayer.source.SequenceableLoader
    public boolean continueLoading(LoadingInfo r13) {
        boolean r3 = false;
    L3:
        long r4 = getNextLoadPositionUs();
        if (r4 == Long.MIN_VALUE) goto L5;
        int r6 = 0;
        boolean r7 = false;
    L8:
        if (r6 >= this.loadersWithTrackTypes.size()) goto L20;
        long r8 = this.loadersWithTrackTypes.get(r6).getNextLoadPositionUs();
        if (r8 != Long.MIN_VALUE) goto L12;
    L14:
        boolean r10 = false;
    L16:
        if (r8 == r4) goto L18;
        if (r10 == true) goto L18;
    L19:
        r6 = r6 + 1;
    L18:
        r7 = r7 | this.loadersWithTrackTypes.get(r6).continueLoading(r13);
        goto L19
    L12:
        if (r8 > r13.playbackPositionUs) goto L14;
        r10 = true;
        goto L16
    L20:
        r3 = r3 | r7;
        if (r7 == true) goto L3;
        return r3;
    L5:
        return r3;
    }

    @Override // androidx.media3.exoplayer.source.SequenceableLoader
    public long getBufferedPositionUs() {
        int r3 = 0;
        long r4 = Long.MAX_VALUE;
        long r5 = Long.MAX_VALUE;
    L4:
        if (r3 >= this.loadersWithTrackTypes.size()) goto L19;
        SequenceableLoaderWithTrackTypes r7 = this.loadersWithTrackTypes.get(r3);
        long r10 = r7.getBufferedPositionUs();
        if (r7.getTrackTypes().contains(1) == true) goto L12;
        if (r7.getTrackTypes().contains(2) == true) goto L12;
        if (r7.getTrackTypes().contains(4) == true) goto L12;
    L15:
        if (r10 == Long.MIN_VALUE) goto L17;
        r5 = Math.min(r5, r10);
    L17:
        r3 = r3 + 1;
    L12:
        if (r10 == Long.MIN_VALUE) goto L15;
        r4 = Math.min(r4, r10);
        goto L15
    L19:
        if (r4 == Long.MAX_VALUE) goto L23;
        this.lastAudioVideoBufferedPositionUs = r4;
        return r4;
    L23:
        if (r5 == Long.MAX_VALUE) goto L28;
        long r6 = this.lastAudioVideoBufferedPositionUs;
        if (r6 == (-9223372036854775807L)) goto L27;
        return r6;
    L27:
        return r5;
    L28:
        return Long.MIN_VALUE;
    }

    @Override // androidx.media3.exoplayer.source.SequenceableLoader
    public long getNextLoadPositionUs() {
        int r3 = 0;
        long r4 = Long.MAX_VALUE;
    L4:
        if (r3 >= this.loadersWithTrackTypes.size()) goto L10;
        long r8 = this.loadersWithTrackTypes.get(r3).getNextLoadPositionUs();
        if (r8 == Long.MIN_VALUE) goto L8;
        r4 = Math.min(r4, r8);
    L8:
        r3 = r3 + 1;
        goto L4
    L10:
        if (r4 != Long.MAX_VALUE) goto L12;
        return Long.MIN_VALUE;
    L12:
        return r4;
    }

    @Override // androidx.media3.exoplayer.source.SequenceableLoader
    public boolean isLoading() {
        int r3 = 0;
    L4:
        if (r3 >= this.loadersWithTrackTypes.size()) goto L10;
        if (this.loadersWithTrackTypes.get(r3).isLoading() == true) goto L7;
        r3 = r3 + 1;
        goto L4
    L7:
        return true;
    L10:
        return false;
    }

    @Override // androidx.media3.exoplayer.source.SequenceableLoader
    public void reevaluateBuffer(long r3) {
        int r4 = 0;
    L4:
        if (r4 >= this.loadersWithTrackTypes.size()) goto L6;
        this.loadersWithTrackTypes.get(r4).reevaluateBuffer(r3);
        r4 = r4 + 1;
        goto L4
    }

    public CompositeSequenceableLoader(List<? extends SequenceableLoader> r6, List<List<Integer>> r7) {
        ImmutableList.Builder r3 = ImmutableList.u();
        int r4 = 0;
        if (r6.size() != r7.size()) goto L5;
        boolean r5 = true;
    L6:
        Preconditions.d(r5);
    L8:
        if (r4 >= r6.size()) goto L10;
        r3.i(new SequenceableLoaderWithTrackTypes(r6.get(r4), r7.get(r4)));
        r4 = r4 + 1;
        goto L8
    L10:
        this.loadersWithTrackTypes = r3.m();
        this.lastAudioVideoBufferedPositionUs = -9223372036854775807L;
        return;
    L5:
        r5 = false;
        goto L6
    }
}
