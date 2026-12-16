package ads_mobile_sdk;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public interface o84 {
    static byte[] b() {
        short r3 = (short) (g50.a(((~168057522) & 567809566) | 2007585056, (168057522 & 1112917790) | 1200484641, -1571978772, 181271232) ^ (1761250573 % 1089653714));
        int[] r4 = {217161528, 116398319, 202500381, 316821730, 269928717, 415634762, 5622716, 529302443, 418646579};
        int r5 = r4[0];
        int r6 = r4[1];
        int r7 = r4[2];
        int r8 = r4[3];
        int r9 = r4[4];
        int r10 = r4[5];
        int r11 = r4[6];
        int r12 = r4[7];
        int r13 = r4[8];
        ByteBuffer r14 = ByteBuffer.allocate(g50.a((r6 & (~r5)) | r7, (r5 & r8) | r9, r10, r11) ^ (r12 % r13));
        r14.order(ByteOrder.LITTLE_ENDIAN);
        r14.putShort(r3);
        r14.putInt(372226337);
        return r14.array();
    }
}
