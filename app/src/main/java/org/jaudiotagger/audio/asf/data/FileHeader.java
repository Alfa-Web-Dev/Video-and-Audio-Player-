package org.jaudiotagger.audio.asf.data;

import java.math.BigInteger;
import java.util.Date;
import org.jaudiotagger.audio.asf.util.Utils;

/* JADX INFO: loaded from: classes7.dex */
public class FileHeader extends Chunk {
    private final BigInteger duration;
    private final Date fileCreationTime;
    private final BigInteger fileSize;
    private final long flags;
    private final long maxPackageSize;
    private final long minPackageSize;
    private final BigInteger packageCount;
    private final BigInteger timeEndPos;
    private final BigInteger timeStartPos;
    private final long uncompressedFrameSize;

    public FileHeader(BigInteger r3, BigInteger r4, BigInteger r5, BigInteger r6, BigInteger r7, BigInteger r8, BigInteger r9, long r10, long r11, long r13, long r15) {
        super(GUID.GUID_FILE, r3);
        this.fileSize = r4;
        this.packageCount = r6;
        this.duration = r7;
        this.timeStartPos = r8;
        this.timeEndPos = r9;
        this.flags = r10;
        this.minPackageSize = r11;
        this.maxPackageSize = r13;
        this.uncompressedFrameSize = r15;
        this.fileCreationTime = Utils.getDateOf(r5).getTime();
    }

    public BigInteger getDuration() {
        return this.duration;
    }

    public int getDurationInSeconds() {
        return this.duration.divide(new BigInteger("10000000")).intValue();
    }

    public Date getFileCreationTime() {
        return new Date(this.fileCreationTime.getTime());
    }

    public BigInteger getFileSize() {
        return this.fileSize;
    }

    public long getFlags() {
        return this.flags;
    }

    public long getMaxPackageSize() {
        return this.maxPackageSize;
    }

    public long getMinPackageSize() {
        return this.minPackageSize;
    }

    public BigInteger getPackageCount() {
        return this.packageCount;
    }

    public float getPreciseDuration() {
        return (float) (getDuration().doubleValue() / 1.0E7d);
    }

    public BigInteger getTimeEndPos() {
        return this.timeEndPos;
    }

    public BigInteger getTimeStartPos() {
        return this.timeStartPos;
    }

    public long getUncompressedFrameSize() {
        return this.uncompressedFrameSize;
    }

    @Override // org.jaudiotagger.audio.asf.data.Chunk
    public String prettyPrint(String r6) {
        StringBuilder r3 = new StringBuilder(super.prettyPrint(r6));
        r3.append(r6);
        r3.append("  |-> Filesize      = ");
        r3.append(getFileSize().toString());
        r3.append(" Bytes");
        String r4 = Utils.LINE_SEPARATOR;
        r3.append(r4);
        r3.append(r6);
        r3.append("  |-> Media duration= ");
        r3.append(getDuration().divide(new BigInteger("10000")).toString());
        r3.append(" ms");
        r3.append(r4);
        r3.append(r6);
        r3.append("  |-> Created at    = ");
        r3.append(getFileCreationTime());
        r3.append(r4);
        return r3.toString();
    }
}
