package androidx.media3.extractor.metadata.scte35;

import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class PrivateCommand extends SpliceCommand {
    public final byte[] commandBytes;
    public final long identifier;
    public final long ptsAdjustment;

    private PrivateCommand(long r3, byte[] r4, long r5) {
        this.ptsAdjustment = r5;
        this.identifier = r3;
        this.commandBytes = r4;
    }

    static PrivateCommand parseFromSection(ParsableByteArray r6, int r7, long r8) {
        long r3 = r6.readUnsignedInt();
        int r9 = r7 - 4;
        byte[] r4 = new byte[r9];
        r6.readBytes(r4, 0, r9);
        return new PrivateCommand(r3, r4, r8);
    }

    @Override // androidx.media3.extractor.metadata.scte35.SpliceCommand
    public String toString() {
        return "SCTE-35 PrivateCommand { ptsAdjustment=" + this.ptsAdjustment + ", identifier= " + this.identifier + " }";
    }
}
