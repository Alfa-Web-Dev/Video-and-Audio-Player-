package com.mbridge.msdk.playercommon.exoplayer2.upstream;

import android.net.Uri;
import android.util.Base64;
import com.mbridge.msdk.playercommon.exoplayer2.ParserException;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.io.IOException;
import java.net.URLDecoder;

/* JADX INFO: loaded from: classes5.dex */
public final class DataSchemeDataSource implements DataSource {
    public static final String SCHEME_DATA = "data";
    private int bytesRead;
    private byte[] data;
    private DataSpec dataSpec;

    public DataSchemeDataSource() {
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource
    public void close() throws IOException {
        this.dataSpec = null;
        this.data = null;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource
    public Uri getUri() {
        DataSpec r3 = this.dataSpec;
        if (r3 != null) goto L5;
        return null;
    L5:
        return r3.uri;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource
    public long open(DataSpec r5) throws IOException {
        this.dataSpec = r5;
        Uri r6 = r5.uri;
        String r3 = r6.getScheme();
        if ("data".equals(r3) == false) goto L19;
        String[] r4 = Util.split(r6.getSchemeSpecificPart(), ",");
        if (r4.length != 2) goto L17;
        String r7 = r4[1];
        if (r4[0].contains(";base64") == true) goto L20;
        this.data = URLDecoder.decode(r7, "US-ASCII").getBytes();
    L15:
        return this.data.length;
    L20:
        this.data = Base64.decode(r7, 0);     // Catch: IllegalArgumentException -> L10
    L10:
        e = move-exception;
        throw new ParserException("Error while parsing Base64 encoded string: " + r7, e);
    L17:
        throw new ParserException("Unexpected URI format: " + r6);
    L19:
        throw new ParserException("Unsupported scheme: " + r3);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource
    public int read(byte[] r3, int r4, int r5) {
        if (r5 != 0) goto L5;
        return 0;
    L5:
        int r6 = this.data.length - this.bytesRead;
        if (r6 != 0) goto L9;
        return -1;
    L9:
        int r7 = Math.min(r5, r6);
        System.arraycopy(this.data, this.bytesRead, r3, r4, r7);
        this.bytesRead += r7;
        return r7;
    }
}
