package org.jaudiotagger.audio.asf.data;

import com.facebook.internal.AnalyticsEvents;
import java.math.BigInteger;
import org.jaudiotagger.audio.asf.util.Utils;

/* JADX INFO: loaded from: classes7.dex */
public class VideoStreamChunk extends StreamChunk {
    private byte[] codecId;
    private long pictureHeight;
    private long pictureWidth;

    public VideoStreamChunk(BigInteger r3) {
        super(GUID.GUID_VIDEOSTREAM, r3);
        this.codecId = new byte[0];
    }

    public byte[] getCodecId() {
        return (byte[]) this.codecId.clone();
    }

    public String getCodecIdAsString() {
        if (this.codecId != null) goto L7;
        return AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN;
    L7:
        return new String(getCodecId());
    }

    public long getPictureHeight() {
        return this.pictureHeight;
    }

    public long getPictureWidth() {
        return this.pictureWidth;
    }

    @Override // org.jaudiotagger.audio.asf.data.StreamChunk, org.jaudiotagger.audio.asf.data.Chunk
    public String prettyPrint(String r6) {
        StringBuilder r3 = new StringBuilder(super.prettyPrint(r6));
        StringBuilder r4 = new StringBuilder();
        String r5 = Utils.LINE_SEPARATOR;
        r4.append(r5);
        r4.append(r6);
        r4.append("|->VideoStream");
        r3.insert(0, r4.toString());
        r3.append(r6);
        r3.append("Video info:");
        r3.append(r5);
        r3.append(r6);
        r3.append("      |->Width  : ");
        r3.append(getPictureWidth());
        r3.append(r5);
        r3.append(r6);
        r3.append("      |->Heigth : ");
        r3.append(getPictureHeight());
        r3.append(r5);
        r3.append(r6);
        r3.append("      |->Codec  : ");
        r3.append(getCodecIdAsString());
        r3.append(r5);
        return r3.toString();
    }

    public void setCodecId(byte[] r3) {
        this.codecId = (byte[]) r3.clone();
    }

    public void setPictureHeight(long r3) {
        this.pictureHeight = r3;
    }

    public void setPictureWidth(long r3) {
        this.pictureWidth = r3;
    }
}
