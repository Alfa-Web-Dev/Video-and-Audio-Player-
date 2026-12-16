package androidx.media3.extractor.heif;

import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.ExtractorInput;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
final class HeifSniffer {
    private HeifSniffer() {
    }

    public static boolean sniff(ExtractorInput r12, boolean r13) throws IOException {
        ParsableByteArray r3 = new ParsableByteArray(16);
        boolean r4 = true;
    L3:
        r3.reset(8);
        if (r12.peekFully(r3.getData(), 0, 8, true) == false) goto L5;
        long r7 = r3.readUnsignedInt();
        int r5 = r3.readInt();
        if (r7 == 1) goto L9;
        int r9 = 8;
    L13:
        long r10 = r9;
        if (r7 < r10) goto L15;
        int r8 = (int) (r7 - r10);
        if (r4 == true) goto L19;
        if (r5 == 1836086884) goto L31;
        if (r8 == 0) goto L3;
        r12.advancePeekPosition(r8);
        goto L3
    L31:
        return true;
    L19:
        if (r5 != 1718909296) goto L28;
        if (r8 < 8) goto L28;
        r3.reset(4);
        r12.peekFully(r3.getData(), 0, 4);
        if (r3.readInt() != 1751476579) goto L24;
        if (r13 == false) goto L26;
        r12.advancePeekPosition(r8 - 4);
        r4 = false;
        goto L3
    L26:
        return true;
    L24:
        return false;
    L28:
        return false;
    L15:
        return false;
    L9:
        if (r12.peekFully(r3.getData(), 8, 8, true) == false) goto L10;
        r7 = r3.readUnsignedLongToLong();
        r9 = 16;
        goto L13
    L10:
        return false;
    L5:
        return false;
    }
}
