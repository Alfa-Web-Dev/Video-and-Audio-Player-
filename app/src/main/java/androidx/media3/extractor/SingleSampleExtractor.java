package androidx.media3.extractor;

import androidx.media3.common.Format;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import com.google.common.base.Preconditions;
import java.io.IOException;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class SingleSampleExtractor implements Extractor {
    private static final int FIXED_READ_LENGTH = 1024;
    public static final int IMAGE_TRACK_ID = 1024;
    private static final int STATE_ENDED = 2;
    private static final int STATE_READING = 1;
    private ExtractorOutput extractorOutput;
    private final int fileSignature;
    private final int fileSignatureLength;
    private final String sampleMimeType;
    private int size;
    private int state;
    private TrackOutput trackOutput;

    public SingleSampleExtractor(int r3, int r4, String r5) {
        this.fileSignature = r3;
        this.fileSignatureLength = r4;
        this.sampleMimeType = r5;
    }

    @RequiresNonNull
    private void outputImageTrackAndSeekMap(String r4) {
        TrackOutput r3 = this.extractorOutput.track(1024, 4);
        this.trackOutput = r3;
        r3.format(new Format.Builder().setContainerMimeType(r4).setSampleMimeType(r4).build());
        this.extractorOutput.endTracks();
        this.extractorOutput.seekMap(new SingleSampleSeekMap(-9223372036854775807L));
        this.state = 1;
    }

    private void readSegment(ExtractorInput r8) throws IOException {
        int r9 = ((TrackOutput) Preconditions.t(this.trackOutput)).sampleData(r8, 1024, true);
        if (r9 != (-1)) goto L6;
        this.state = 2;
        this.trackOutput.sampleMetadata(0, 1, this.size, 0, null);
        this.size = 0;
        return;
    L6:
        this.size += r9;
    }

    @Override // androidx.media3.extractor.Extractor
    public void init(ExtractorOutput r3) {
        this.extractorOutput = r3;
        outputImageTrackAndSeekMap(this.sampleMimeType);
    }

    @Override // androidx.media3.extractor.Extractor
    public int read(ExtractorInput r3, PositionHolder r4) throws IOException {
        int r5 = this.state;
        if (r5 != 1) goto L5;
        readSegment(r3);
        return 0;
    L5:
        if (r5 != 2) goto L9;
        return -1;
    L9:
        throw new IllegalStateException();
    }

    @Override // androidx.media3.extractor.Extractor
    public void release() {
    }

    @Override // androidx.media3.extractor.Extractor
    public void seek(long r3, long r4) {
        if (r3 != 0) goto L5;
    L8:
        this.state = 1;
        this.size = 0;
        return;
    L5:
        if (this.state == 1) goto L8;
    }

    @Override // androidx.media3.extractor.Extractor
    public boolean sniff(ExtractorInput r6) throws IOException {
        if (this.fileSignature != (-1)) goto L5;
    L7:
        boolean r3 = false;
    L8:
        Preconditions.z(r3);
        ParsableByteArray r4 = new ParsableByteArray(this.fileSignatureLength);
        r6.peekFully(r4.getData(), 0, this.fileSignatureLength);
        if (r4.readUnsignedShort() != this.fileSignature) goto L11;
        return true;
    L11:
        return false;
    L5:
        if (this.fileSignatureLength == (-1)) goto L7;
        r3 = true;
        goto L8
    }
}
