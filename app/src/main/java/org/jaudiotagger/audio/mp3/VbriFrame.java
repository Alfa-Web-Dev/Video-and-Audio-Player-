package org.jaudiotagger.audio.mp3;

import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import com.inmobi.media.core.config.models.AdConfig;
import java.nio.ByteBuffer;
import java.util.Arrays;
import org.jaudiotagger.audio.AudioFile;
import org.jaudiotagger.audio.exceptions.InvalidAudioFrameException;

/* JADX INFO: loaded from: classes7.dex */
public class VbriFrame {
    private static final int BYTE_1 = 0;
    private static final int BYTE_2 = 1;
    private static final int BYTE_3 = 2;
    private static final int BYTE_4 = 3;
    public static final int MAX_BUFFER_SIZE_NEEDED_TO_READ_VBRI = 156;
    private static final int VBRI_AUDIOSIZE_BUFFER_SIZE = 4;
    private static final int VBRI_DELAY_BUFFER_SIZE = 2;
    private static final int VBRI_FRAMECOUNT_BUFFER_SIZE = 4;
    private static final int VBRI_HEADER_BUFFER_SIZE = 120;
    private static final int VBRI_IDENTIFIER_BUFFER_SIZE = 4;
    private static final int VBRI_OFFSET = 36;
    private static final int VBRI_QUALITY_BUFFER_SIZE = 2;
    private static final int VBRI_TOC_ENTRY_BUFFER_SIZE = 2;
    private static final byte[] VBRI_VBR_ID = null;
    private int audioSize;
    private int frameCount;
    private ByteBuffer header;
    private LameFrame lameFrame;
    private boolean vbr;

    static {
        VBRI_VBR_ID = new byte[]{86, 66, 82, 73};
    }

    private VbriFrame(ByteBuffer r3) {
        this.vbr = false;
        this.frameCount = -1;
        this.audioSize = -1;
        this.header = r3;
        r3.rewind();
        r3.position(10);
        setAudioSize();
        setFrameCount();
    }

    public static ByteBuffer isVbriFrame(ByteBuffer r3, MPEGFrameHeader r4) {
        int r5 = r3.position();
        AudioFile.logger.finest("Checking VBRI Frame at" + r5);
        r3.position(r5 + 36);
        ByteBuffer r6 = r3.slice();
        r3.position(r5);
        byte[] r7 = new byte[4];
        r6.get(r7);
        if (Arrays.equals(r7, VBRI_VBR_ID) == true) goto L6;
        return null;
    L6:
        AudioFile.logger.finest("Found VBRI Frame");
        return r6;
    }

    public static VbriFrame parseVBRIFrame(ByteBuffer r3) throws InvalidAudioFrameException {
        return new VbriFrame(r3);
    }

    private void setAudioSize() {
        byte[] r3 = new byte[4];
        this.header.get(r3);
        int r4 = (((r3[0] << 24) & ViewCompat.MEASURED_STATE_MASK) | ((r3[1] << 16) & 16711680)) | ((r3[2] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
        this.audioSize = (r3[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | r4;
    }

    private void setFrameCount() {
        byte[] r3 = new byte[4];
        this.header.get(r3);
        int r4 = (((r3[0] << 24) & ViewCompat.MEASURED_STATE_MASK) | ((r3[1] << 16) & 16711680)) | ((r3[2] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
        this.frameCount = (r3[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | r4;
    }

    public final int getAudioSize() {
        return this.audioSize;
    }

    public String getEncoder() {
        return "Fraunhofer";
    }

    public final int getFrameCount() {
        return this.frameCount;
    }

    public final boolean isVbr() {
        return true;
    }

    public String toString() {
        return "VBRIheader vbr:" + this.vbr + " frameCount:" + this.frameCount + " audioFileSize:" + this.audioSize + " encoder:" + getEncoder();
    }
}
