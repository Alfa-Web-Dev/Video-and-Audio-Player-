package com.mbridge.msdk.playercommon.exoplayer2.extractor;

import com.mbridge.msdk.playercommon.exoplayer2.metadata.Metadata;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.CommentFrame;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.Id3Decoder;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.InternalFrame;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
public final class GaplessInfoHolder {
    private static final Pattern GAPLESS_COMMENT_PATTERN = null;
    private static final String GAPLESS_DESCRIPTION = "iTunSMPB";
    private static final String GAPLESS_DOMAIN = "com.apple.iTunes";
    public static final Id3Decoder.FramePredicate GAPLESS_INFO_ID3_FRAME_PREDICATE = null;
    public int encoderDelay;
    public int encoderPadding;

    static {
        GAPLESS_INFO_ID3_FRAME_PREDICATE = new AnonymousClass1();
        GAPLESS_COMMENT_PATTERN = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");
    }

    public GaplessInfoHolder() {
        this.encoderDelay = -1;
        this.encoderPadding = -1;
    }

    private boolean setFromComment(String r5) {
        Matcher r6 = GAPLESS_COMMENT_PATTERN.matcher(r5);
        if (r6.find() == true) goto L13;
        return false;
    L13:
        int r3 = Integer.parseInt(r6.group(1), 16);     // Catch: NumberFormatException -> L12
        int r7 = Integer.parseInt(r6.group(2), 16);     // Catch: NumberFormatException -> L12
        if (r3 > 0) goto L8;
        if (r7 > 0) goto L8;
        return false;
    L8:
        this.encoderDelay = r3;     // Catch: NumberFormatException -> L12
        this.encoderPadding = r7;     // Catch: NumberFormatException -> L12
        return true;
    L16:
        return false;
    }

    public boolean hasGaplessInfo() {
        if (this.encoderDelay != (-1)) goto L5;
        return false;
    L5:
        if (this.encoderPadding == (-1)) goto L10;
        return true;
    L10:
        return false;
    }

    public boolean setFromMetadata(Metadata r8) {
        int r3 = 0;
    L4:
        if (r3 >= r8.length()) goto L22;
        Metadata.Entry r4 = r8.get(r3);
        if ((r4 instanceof CommentFrame) == false) goto L13;
        CommentFrame r5 = (CommentFrame) r4;
        if (GAPLESS_DESCRIPTION.equals(r5.description) == false) goto L21;
        if (setFromComment(r5.text) == false) goto L21;
        return true;
    L21:
        r3 = r3 + 1;
        goto L4
    L13:
        if ((r4 instanceof InternalFrame) == false) goto L21;
        InternalFrame r6 = (InternalFrame) r4;
        if (GAPLESS_DOMAIN.equals(r6.domain) == false) goto L21;
        if (GAPLESS_DESCRIPTION.equals(r6.description) == false) goto L21;
        if (setFromComment(r6.text) == false) goto L21;
        return true;
    L22:
        return false;
    }

    public boolean setFromXingHeaderValue(int r3) {
        int r4 = r3 >> 12;
        int r5 = r3 & 4095;
        if (r4 > 0) goto L8;
        if (r5 > 0) goto L8;
        return false;
    L8:
        this.encoderDelay = r4;
        this.encoderPadding = r5;
        return true;
    }
}
