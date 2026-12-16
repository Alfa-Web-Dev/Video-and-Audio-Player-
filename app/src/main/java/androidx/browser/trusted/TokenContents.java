package androidx.browser.trusted;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class TokenContents {
    private final byte[] mContents;
    private List<byte[]> mFingerprints;
    private String mPackageName;

    private TokenContents(byte[] r3) {
        this.mContents = r3;
    }

    public static /* synthetic */ int a(byte[] r3, byte[] r4) {
        return compareByteArrays(r3, r4);
    }

    private static int compareByteArrays(byte[] r4, byte[] r5) {
        if (r4 != r5) goto L5;
        return 0;
    L5:
        if (r4 != null) goto L8;
        return -1;
    L8:
        if (r5 != null) goto L11;
        return 1;
    L11:
        int r3 = 0;
    L13:
        if (r3 >= Math.min(r4.length, r5.length)) goto L20;
        byte r6 = r4[r3];
        byte r7 = r5[r3];
        if (r6 != r7) goto L17;
        r3 = r3 + 1;
        goto L13
    L17:
        return r6 - r7;
    L20:
        if (r4.length != r5.length) goto L22;
        return 0;
    L22:
        return r4.length - r5.length;
    }

    static TokenContents create(String r3, List<byte[]> r4) throws IOException {
        return new TokenContents(createToken(r3, r4), r3, r4);
    }

    private static byte[] createToken(String r3, List<byte[]> r4) throws IOException {
        Collections.sort(r4, new g());
        ByteArrayOutputStream r5 = new ByteArrayOutputStream();
        DataOutputStream r6 = new DataOutputStream(r5);
        r6.writeUTF(r3);
        r6.writeInt(r4.size());
        Iterator<byte[]> r7 = r4.iterator();
    L4:
        if (r7.hasNext() == false) goto L6;
        byte[] r8 = r7.next();
        r6.writeInt(r8.length);
        r6.write(r8);
        goto L4
    L6:
        r6.flush();
        return r5.toByteArray();
    }

    static TokenContents deserialize(byte[] r3) {
        return new TokenContents(r3);
    }

    private void parseIfNeeded() throws IOException {
        if (this.mPackageName != null) goto L12;
        DataInputStream r3 = new DataInputStream(new ByteArrayInputStream(this.mContents));
        this.mPackageName = r3.readUTF();
        int r4 = r3.readInt();
        this.mFingerprints = new ArrayList(r4);
        int r5 = 0;
    L6:
        if (r5 >= r4) goto L15;
        int r6 = r3.readInt();
        byte[] r7 = new byte[r6];
        if (r3.read(r7) != r6) goto L11;
        this.mFingerprints.add(r7);
        r5 = r5 + 1;
        goto L6
    L11:
        throw new IllegalStateException("Could not read fingerprint");
    L15:
        return;
    }

    public boolean equals(Object r3) {
        if (this != r3) goto L5;
        return true;
    L5:
        if (r3 != null) goto L7;
        return false;
    L7:
        if (TokenContents.class == r3.getClass()) goto L10;
        return false;
    L10:
        return Arrays.equals(this.mContents, ((TokenContents) r3).mContents);
    }

    public byte[] getFingerprint(int r3) throws IOException {
        parseIfNeeded();
        List<byte[]> r4 = this.mFingerprints;
        if (r4 == null) goto L7;
        return Arrays.copyOf(r4.get(r3), this.mFingerprints.get(r3).length);
    L7:
        throw new IllegalStateException();
    }

    public int getFingerprintCount() throws IOException {
        parseIfNeeded();
        List<byte[]> r3 = this.mFingerprints;
        if (r3 == null) goto L7;
        return r3.size();
    L7:
        throw new IllegalStateException();
    }

    public String getPackageName() throws IOException {
        parseIfNeeded();
        String r3 = this.mPackageName;
        if (r3 == null) goto L6;
        return r3;
    L6:
        throw new IllegalStateException();
    }

    public int hashCode() {
        return Arrays.hashCode(this.mContents);
    }

    public byte[] serialize() {
        byte[] r3 = this.mContents;
        return Arrays.copyOf(r3, r3.length);
    }

    private TokenContents(byte[] r3, String r4, List<byte[]> r5) {
        this.mContents = r3;
        this.mPackageName = r4;
        this.mFingerprints = new ArrayList(r5.size());
        Iterator<byte[]> r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        byte[] r7 = r6.next();
        this.mFingerprints.add(Arrays.copyOf(r7, r7.length));
        goto L4
    }
}
