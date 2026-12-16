package org.jaudiotagger.audio.mp3;

import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import com.inmobi.media.core.config.models.AdConfig;
import java.nio.ByteBuffer;
import java.util.Arrays;
import org.jaudiotagger.audio.AudioFile;
import org.jaudiotagger.audio.exceptions.InvalidAudioFrameException;

/* JADX INFO: loaded from: classes7.dex */
public class XingFrame {
    private static final int BYTE_1 = 0;
    private static final int BYTE_2 = 1;
    private static final int BYTE_3 = 2;
    private static final int BYTE_4 = 3;
    public static final int MAX_BUFFER_SIZE_NEEDED_TO_READ_XING = 192;
    private static final int MPEG_VERSION_1_MODE_MONO_OFFSET = 21;
    private static final int MPEG_VERSION_1_MODE_STEREO_OFFSET = 36;
    private static final int MPEG_VERSION_2_MODE_MONO_OFFSET = 13;
    private static final int MPEG_VERSION_2_MODE_STEREO_OFFSET = 21;
    private static final int XING_AUDIOSIZE_BUFFER_SIZE = 4;
    private static final byte[] XING_CBR_ID = null;
    private static final int XING_FLAG_BUFFER_SIZE = 4;
    private static final int XING_FRAMECOUNT_BUFFER_SIZE = 4;
    private static final int XING_HEADER_BUFFER_SIZE = 120;
    private static final int XING_IDENTIFIER_BUFFER_SIZE = 4;
    private static final byte[] XING_VBR_ID = null;
    private int audioSize;
    private int frameCount;
    private ByteBuffer header;
    private boolean isAudioSizeEnabled;
    private boolean isFrameCountEnabled;
    private LameFrame lameFrame;
    private boolean vbr;

    static {
        XING_VBR_ID = new byte[]{88, 105, 110, 103};
        XING_CBR_ID = new byte[]{73, 110, 102, 111};
    }

    private XingFrame(ByteBuffer r4) {
        this.vbr = false;
        this.isFrameCountEnabled = false;
        this.frameCount = -1;
        this.isAudioSizeEnabled = false;
        this.audioSize = -1;
        this.header = r4;
        r4.rewind();
        setVbr();
        byte[] r3 = new byte[4];
        r4.get(r3);
        if ((r3[3] & 1) == 0) goto L6;
        setFrameCount();
    L6:
        if ((r3[3] & 2) == 0) goto L9;
        setAudioSize();
    L9:
        if (r4.limit() < 156) goto L12;
        r4.position(120);
        this.lameFrame = LameFrame.parseLameFrame(r4);
        return;
    }

    public static ByteBuffer isXingFrame(ByteBuffer r3, MPEGFrameHeader r4) {
        int r5 = r3.position();
        if (r4.getVersion() != 3) goto L9;
        if (r4.getChannelMode() != 3) goto L7;
        r3.position(r5 + 21);
    L12:
        ByteBuffer r6 = r3.slice();
        r3.position(r5);
        byte[] r7 = new byte[4];
        r6.get(r7);
        if (Arrays.equals(r7, XING_VBR_ID) == false) goto L15;
    L18:
        AudioFile.logger.finest("Found Xing Frame");
        return r6;
    L15:
        if (Arrays.equals(r7, XING_CBR_ID) == true) goto L18;
        return null;
    L7:
        r3.position(r5 + 36);
        goto L12
    L9:
        if (r4.getChannelMode() != 3) goto L11;
        r3.position(r5 + 13);
        goto L12
    L11:
        r3.position(r5 + 21);
        goto L12
    }

    public static XingFrame parseXingFrame(ByteBuffer r3) throws InvalidAudioFrameException {
        return new XingFrame(r3);
    }

    private void setAudioSize() {
        byte[] r3 = new byte[4];
        this.header.get(r3);
        this.isAudioSizeEnabled = true;
        int r4 = (r3[0] << 24) & ViewCompat.MEASURED_STATE_MASK;
        int r5 = (((r3[1] << 16) & 16711680) | r4) | ((r3[2] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
        this.audioSize = (r3[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | r5;
    }

    private void setFrameCount() {
        byte[] r3 = new byte[4];
        this.header.get(r3);
        this.isFrameCountEnabled = true;
        int r4 = (r3[0] << 24) & ViewCompat.MEASURED_STATE_MASK;
        int r5 = (((r3[1] << 16) & 16711680) | r4) | ((r3[2] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
        this.frameCount = (r3[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | r5;
    }

    private void setVbr() {
        byte[] r3 = new byte[4];
        this.header.get(r3);
        if (Arrays.equals(r3, XING_VBR_ID) == false) goto L6;
        AudioFile.logger.finest("Is Vbr");
        this.vbr = true;
        return;
    }

    public final int getAudioSize() {
        return this.audioSize;
    }

    public final int getFrameCount() {
        return this.frameCount;
    }

    public LameFrame getLameFrame() {
        return this.lameFrame;
    }

    public final boolean isAudioSizeEnabled() {
        return this.isAudioSizeEnabled;
    }

    public final boolean isFrameCountEnabled() {
        return this.isFrameCountEnabled;
    }

    public final boolean isVbr() {
        return this.vbr;
    }

    public String toString() {
        return "xingheader vbr:" + this.vbr + " frameCountEnabled:" + this.isFrameCountEnabled + " frameCount:" + this.frameCount + " audioSizeEnabled:" + this.isAudioSizeEnabled + " audioFileSize:" + this.audioSize;
    }
}
