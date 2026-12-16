package com.mbridge.msdk.playercommon.exoplayer2.text.subrip;

import android.text.Html;
import android.text.TextUtils;
import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.text.Cue;
import com.mbridge.msdk.playercommon.exoplayer2.text.SimpleSubtitleDecoder;
import com.mbridge.msdk.playercommon.exoplayer2.text.Subtitle;
import com.mbridge.msdk.playercommon.exoplayer2.text.SubtitleDecoderException;
import com.mbridge.msdk.playercommon.exoplayer2.util.LongArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
public final class SubripDecoder extends SimpleSubtitleDecoder {
    private static final String SUBRIP_TIMECODE = "(?:(\\d+):)?(\\d+):(\\d+),(\\d+)";
    private static final Pattern SUBRIP_TIMING_LINE = null;
    private static final String TAG = "SubripDecoder";
    private final StringBuilder textBuilder;

    static {
        SUBRIP_TIMING_LINE = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+),(\\d+))\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+),(\\d+))?\\s*");
    }

    public SubripDecoder() {
        super(TAG);
        this.textBuilder = new StringBuilder();
    }

    private static long parseTimecode(Matcher r6, int r7) {
        return ((((Long.parseLong(r6.group(r7 + 1)) * 3600000) + (Long.parseLong(r6.group(r7 + 2)) * 60000)) + (Long.parseLong(r6.group(r7 + 3)) * 1000)) + Long.parseLong(r6.group(r7 + 4))) * 1000;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.text.SimpleSubtitleDecoder
    protected /* bridge */ /* synthetic */ Subtitle decode(byte[] r3, int r4, boolean r5) throws SubtitleDecoderException {
        return decode(r3, r4, r5);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.text.SimpleSubtitleDecoder
    protected SubripSubtitle decode(byte[] r7, int r8, boolean r9) {
        ArrayList r3 = new ArrayList();
        LongArray r4 = new LongArray();
        ParsableByteArray r5 = new ParsableByteArray(r7, r8);
    L3:
        String r10 = r5.readLine();
        if (r10 == null) goto L30;
        if (r10.length() == 0) goto L3;
        Integer.parseInt(r10);     // Catch: NumberFormatException -> L29
        String r11 = r5.readLine();
        if (r11 == null) goto L11;
        Matcher r12 = SUBRIP_TIMING_LINE.matcher(r11);
        if (r12.matches() == true) goto L14;
        Log.w(TAG, "Skipping invalid timing: " + r11);
        goto L3
    L14:
        boolean r13 = true;
        r4.add(parseTimecode(r12, 1));
        if (TextUtils.isEmpty(r12.group(6)) == true) goto L17;
        r4.add(parseTimecode(r12, 6));
    L18:
        this.textBuilder.setLength(0);
    L19:
        String r14 = r5.readLine();
        if (TextUtils.isEmpty(r14) == true) goto L25;
        if (this.textBuilder.length() <= 0) goto L24;
        this.textBuilder.append("<br>");
    L24:
        this.textBuilder.append(r14.trim());
        goto L19
    L25:
        r3.add(new Cue(Html.fromHtml(this.textBuilder.toString())));
        if (r13 == false) goto L3;
        r3.add(null);
        goto L3
    L17:
        r13 = false;
        goto L18
    L11:
        Log.w(TAG, "Unexpected end");
    L29:
        Log.w(TAG, "Skipping invalid index: " + r10);
    L30:
        Cue[] r15 = new Cue[r3.size()];
        r3.toArray(r15);
        return new SubripSubtitle(r15, r4.toArray());
    }
}
