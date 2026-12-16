package com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4;

import android.util.Log;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import java.nio.ByteBuffer;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public final class PsshAtomUtil {
    private static final String TAG = "PsshAtomUtil";

    private static class PsshAtom {
        private final byte[] schemeData;
        private final UUID uuid;
        private final int version;

        public PsshAtom(UUID r3, int r4, byte[] r5) {
            this.uuid = r3;
            this.version = r4;
            this.schemeData = r5;
        }

        static /* synthetic */ UUID access$000(PsshAtom r3) {
            return r3.uuid;
        }

        static /* synthetic */ int access$100(PsshAtom r3) {
            return r3.version;
        }

        static /* synthetic */ byte[] access$200(PsshAtom r3) {
            return r3.schemeData;
        }
    }

    private PsshAtomUtil() {
    }

    public static byte[] buildPsshAtom(UUID r3, @Nullable byte[] r4) {
        return buildPsshAtom(r3, null, r4);
    }

    @Nullable
    private static PsshAtom parsePsshAtom(byte[] r9) {
        ParsableByteArray r3 = new ParsableByteArray(r9);
        if (r3.limit() >= 32) goto L5;
        return null;
    L5:
        r3.setPosition(0);
        if (r3.readInt() == (r3.bytesLeft() + 4)) goto L9;
        return null;
    L9:
        if (r3.readInt() == Atom.TYPE_pssh) goto L11;
        return null;
    L11:
        int r4 = Atom.parseFullAtomVersion(r3.readInt());
        if (r4 <= 1) goto L15;
        Log.w(TAG, "Unsupported pssh version: " + r4);
        return null;
    L15:
        UUID r5 = new UUID(r3.readLong(), r3.readLong());
        if (r4 != 1) goto L18;
        r3.skipBytes(r3.readUnsignedIntToInt() * 16);
    L18:
        int r6 = r3.readUnsignedIntToInt();
        if (r6 == r3.bytesLeft()) goto L21;
        return null;
    L21:
        byte[] r7 = new byte[r6];
        r3.readBytes(r7, 0, r6);
        return new PsshAtom(r5, r4, r7);
    }

    @Nullable
    public static byte[] parseSchemeSpecificData(byte[] r3, UUID r4) {
        PsshAtom r5 = parsePsshAtom(r3);
        if (r5 != null) goto L5;
        return null;
    L5:
        if (r4 == null) goto L11;
        if (r4.equals(PsshAtom.access$000(r5)) == true) goto L11;
        Log.w(TAG, "UUID mismatch. Expected: " + r4 + ", got: " + PsshAtom.access$000(r5) + ".");
        return null;
    L11:
        return PsshAtom.access$200(r5);
    }

    @Nullable
    public static UUID parseUuid(byte[] r3) {
        PsshAtom r4 = parsePsshAtom(r3);
        if (r4 != null) goto L7;
        return null;
    L7:
        return PsshAtom.access$000(r4);
    }

    public static int parseVersion(byte[] r3) {
        PsshAtom r4 = parsePsshAtom(r3);
        if (r4 != null) goto L7;
        return -1;
    L7:
        return PsshAtom.access$100(r4);
    }

    public static byte[] buildPsshAtom(UUID r7, @Nullable UUID[] r8, @Nullable byte[] r9) {
        int r3 = 0;
        if (r8 == null) goto L5;
        boolean r4 = true;
    L6:
        if (r9 == null) goto L8;
        int r5 = r9.length;
    L9:
        int r6 = r5 + 32;
        if (r4 == false) goto L12;
        r6 = r6 + ((r8.length * 16) + 4);
    L12:
        ByteBuffer r10 = ByteBuffer.allocate(r6);
        r10.putInt(r6);
        r10.putInt(Atom.TYPE_pssh);
        if (r4 == false) goto L15;
        int r11 = 16777216;
    L16:
        r10.putInt(r11);
        r10.putLong(r7.getMostSignificantBits());
        r10.putLong(r7.getLeastSignificantBits());
        if (r4 == false) goto L21;
        r10.putInt(r8.length);
        int r12 = r8.length;
    L19:
        if (r3 >= r12) goto L21;
        UUID r13 = r8[r3];
        r10.putLong(r13.getMostSignificantBits());
        r10.putLong(r13.getLeastSignificantBits());
        r3 = r3 + 1;
    L21:
        if (r5 == 0) goto L24;
        r10.putInt(r9.length);
        r10.put(r9);
    L24:
        return r10.array();
    L15:
        r11 = 0;
        goto L16
    L8:
        r5 = 0;
        goto L9
    L5:
        r4 = false;
        goto L6
    }
}
