package com.mbridge.msdk.playercommon.exoplayer2.text.webvtt;

import com.mbridge.msdk.playercommon.exoplayer2.text.SubtitleDecoderException;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
public final class WebvttParserUtil {
    private static final Pattern COMMENT = null;
    private static final Pattern HEADER = null;

    static {
        COMMENT = Pattern.compile("^NOTE(( |\t).*)?$");
        HEADER = Pattern.compile("^\ufeff?WEBVTT(( |\t).*)?$");
    }

    private WebvttParserUtil() {
    }

    public static Matcher findNextCueHeader(ParsableByteArray r3) {
    L2:
        String r4 = r3.readLine();
        if (r4 == null) goto L14;
        if (COMMENT.matcher(r4).matches() == true) goto L6;
        Matcher r5 = WebvttCueParser.CUE_HEADER_PATTERN.matcher(r4);
        if (r5.matches() == false) goto L2;
        return r5;
    L6:
        String r6 = r3.readLine();
        if (r6 == null) goto L2;
        if (r6.isEmpty() == true) goto L2;
    L14:
        return null;
    }

    public static float parsePercentage(String r3) throws NumberFormatException {
        if (r3.endsWith("%") == false) goto L7;
        return Float.parseFloat(r3.substring(0, r3.length() - 1)) / 100.0f;
    L7:
        throw new NumberFormatException("Percentages must end with %");
    }

    public static long parseTimestampUs(String r8) throws NumberFormatException {
        String[] r9 = Util.splitAtFirst(r8, "\\.");
        int r3 = 0;
        String[] r4 = Util.split(r9[0], ":");
        int r5 = r4.length;
        long r6 = 0;
    L3:
        if (r3 >= r5) goto L5;
        r6 = (r6 * 60) + Long.parseLong(r4[r3]);
        r3 = r3 + 1;
        goto L3
    L5:
        long r7 = r6 * 1000;
        if (r9.length != 2) goto L9;
        r7 = r7 + Long.parseLong(r9[1]);
    L9:
        return r7 * 1000;
    }

    public static void validateWebvttHeaderLine(ParsableByteArray r3) throws SubtitleDecoderException {
        String r4 = r3.readLine();
        if (r4 == null) goto L8;
        if (HEADER.matcher(r4).matches() == false) goto L8;
        return;
    L8:
        throw new SubtitleDecoderException("Expected WEBVTT. Got " + r4);
    }
}
