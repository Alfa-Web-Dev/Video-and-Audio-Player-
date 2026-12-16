package org.jaudiotagger.audio.asf.io;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.HashSet;
import java.util.Set;
import org.jaudiotagger.audio.asf.data.GUID;
import org.jaudiotagger.audio.asf.util.Utils;

/* JADX INFO: loaded from: classes7.dex */
public class ChunkRemover implements ChunkModifier {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final Set<GUID> toRemove;

    static {
    }

    public ChunkRemover(GUID... r5) {
        this.toRemove = new HashSet();
        int r3 = r5.length;
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L5;
        GUID r6 = r5[r4];
        this.toRemove.add(r6);
        r4 = r4 + 1;
        goto L3
    }

    @Override // org.jaudiotagger.audio.asf.io.ChunkModifier
    public boolean isApplicable(GUID r3) {
        return this.toRemove.contains(r3);
    }

    @Override // org.jaudiotagger.audio.asf.io.ChunkModifier
    public ModificationResult modify(GUID r5, InputStream r6, OutputStream r7) throws IOException {
        if (r5 == null) goto L4;
        long r3 = Utils.readUINT64(r6);
        r6.skip(r3 - 24);
        return new ModificationResult(-1, r3 * (-1), new GUID[]{r5});
    L4:
        return new ModificationResult(0, 0, new GUID[0]);
    }
}
