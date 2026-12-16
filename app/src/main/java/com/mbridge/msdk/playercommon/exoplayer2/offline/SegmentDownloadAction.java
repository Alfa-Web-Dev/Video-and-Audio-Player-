package com.mbridge.msdk.playercommon.exoplayer2.offline;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.lang.Comparable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public abstract class SegmentDownloadAction<K extends Comparable<K>> extends DownloadAction {
    public final List<K> keys;

    protected static abstract class SegmentDownloadActionDeserializer<K> extends DownloadAction.Deserializer {
        public SegmentDownloadActionDeserializer(String r3, int r4) {
            super(r3, r4);
        }

        protected abstract DownloadAction createDownloadAction(Uri r3, boolean r4, byte[] r5, List<K> r6);

        @Override // com.mbridge.msdk.playercommon.exoplayer2.offline.DownloadAction.Deserializer
        public final DownloadAction readFromStream(int r7, DataInputStream r8) throws IOException {
            Uri r9 = Uri.parse(r8.readUTF());
            boolean r3 = r8.readBoolean();
            byte[] r4 = new byte[r8.readInt()];
            r8.readFully(r4);
            int r5 = r8.readInt();
            List<K> r6 = new ArrayList();
            int r10 = 0;
        L3:
            if (r10 >= r5) goto L6;
            r6.add(readKey(r8));
            r10 = r10 + 1;
            goto L3
        L6:
            return createDownloadAction(r9, r3, r4, r6);
        }

        protected abstract K readKey(DataInputStream r3) throws IOException;
    }

    protected SegmentDownloadAction(String r3, int r4, Uri r5, boolean r6, @Nullable byte[] r7, List<K> r8) {
        super(r3, r4, r5, r6, r7);
        if (r6 == false) goto L6;
        Assertions.checkArgument(r8.isEmpty());
        this.keys = Collections.EMPTY_LIST;
        return;
    L6:
        ArrayList r9 = new ArrayList(r8);
        Collections.sort(r9);
        this.keys = Collections.unmodifiableList(r9);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.offline.DownloadAction
    public boolean equals(@Nullable Object r3) {
        if (this != r3) goto L6;
        return true;
    L6:
        if (super.equals(r3) == true) goto L10;
        return false;
    L10:
        return this.keys.equals(((SegmentDownloadAction) r3).keys);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.offline.DownloadAction
    public int hashCode() {
        return (super.hashCode() * 31) + this.keys.hashCode();
    }

    protected abstract void writeKey(DataOutputStream r3, K r4) throws IOException;

    @Override // com.mbridge.msdk.playercommon.exoplayer2.offline.DownloadAction
    public final void writeToStream(DataOutputStream r3) throws IOException {
        r3.writeUTF(this.uri.toString());
        r3.writeBoolean(this.isRemoveAction);
        r3.writeInt(this.data.length);
        r3.write(this.data);
        r3.writeInt(this.keys.size());
        int r4 = 0;
    L4:
        if (r4 >= this.keys.size()) goto L6;
        writeKey(r3, this.keys.get(r4));
        r4 = r4 + 1;
        goto L4
    }
}
