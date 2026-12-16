package org.jaudiotagger.audio.asf.data;

import cz.msebera.android.httpclient.message.TokenParser;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import org.jaudiotagger.audio.asf.util.Utils;

/* JADX INFO: loaded from: classes7.dex */
public class StreamBitratePropertiesChunk extends Chunk {
    private final List<Long> bitRates;
    private final List<Integer> streamNumbers;

    public StreamBitratePropertiesChunk(BigInteger r3) {
        super(GUID.GUID_STREAM_BITRATE_PROPERTIES, r3);
        this.bitRates = new ArrayList();
        this.streamNumbers = new ArrayList();
    }

    public void addBitrateRecord(int r3, long r4) {
        this.streamNumbers.add(Integer.valueOf(r3));
        this.bitRates.add(Long.valueOf(r4));
    }

    public long getAvgBitrate(int r3) {
        Integer r4 = Integer.valueOf(r3);
        int r5 = this.streamNumbers.indexOf(r4);
        if (r5 != (-1)) goto L7;
        return -1;
    L7:
        return this.bitRates.get(r5).longValue();
    }

    @Override // org.jaudiotagger.audio.asf.data.Chunk
    public String prettyPrint(String r4) {
        StringBuilder r3 = new StringBuilder(super.prettyPrint(r4));
        int r5 = 0;
    L4:
        if (r5 >= this.bitRates.size()) goto L7;
        r3.append(r4);
        r3.append("  |-> Stream no. \"");
        r3.append(this.streamNumbers.get(r5));
        r3.append("\" has an average bitrate of \"");
        r3.append(this.bitRates.get(r5));
        r3.append(TokenParser.DQUOTE);
        r3.append(Utils.LINE_SEPARATOR);
        r5 = r5 + 1;
        goto L4
    L7:
        return r3.toString();
    }
}
