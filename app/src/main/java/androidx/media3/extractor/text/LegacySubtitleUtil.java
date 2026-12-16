package androidx.media3.extractor.text;

import androidx.media3.common.text.Cue;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.UnstableApi;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public class LegacySubtitleUtil {
    private LegacySubtitleUtil() {
    }

    private static int getStartIndex(Subtitle r4, long r5) {
        if (r5 != (-9223372036854775807L)) goto L6;
        return 0;
    L6:
        int r3 = r4.getNextEventTimeIndex(r5);
        if (r3 != (-1)) goto L9;
        r3 = r4.getEventTimeCount();
    L9:
        if (r3 > 0) goto L11;
        return r3;
    L11:
        if (r4.getEventTime(r3 - 1) == r5) goto L13;
        return r3;
    L13:
        return r3 - 1;
    }

    private static void outputSubtitleEvent(Subtitle r6, int r7, Consumer<CuesWithTiming> r8) {
        long r3 = r6.getEventTime(r7);
        List<Cue> r4 = r6.getCues(r3);
        if (r4.isEmpty() == false) goto L6;
        return;
    L6:
        if (r7 == (r6.getEventTimeCount() - 1)) goto L12;
        long r5 = r6.getEventTime(r7 + 1) - r6.getEventTime(r7);
        if (r5 <= 0) goto L13;
        r8.accept(new CuesWithTiming(r4, r3, r5));
        return;
    L13:
        return;
    L12:
        throw new IllegalStateException();
    }

    public static void toCuesWithTiming(Subtitle r11, SubtitleParser.OutputOptions r12, Consumer<CuesWithTiming> r13) {
        int r3 = getStartIndex(r11, r12.startTimeUs);
        int r4 = 0;
        if (r12.startTimeUs != (-9223372036854775807L)) goto L5;
    L11:
        boolean r5 = false;
    L12:
        int r6 = r3;
    L14:
        if (r6 >= r11.getEventTimeCount()) goto L17;
        outputSubtitleEvent(r11, r6, r13);
        r6 = r6 + 1;
        goto L14
    L17:
        if (r12.outputAllCues == false) goto L28;
        if (r5 == false) goto L20;
        r3 = r3 - 1;
    L20:
        if (r4 >= r3) goto L22;
        outputSubtitleEvent(r11, r4, r13);
        r4 = r4 + 1;
        goto L20
    L22:
        if (r5 == false) goto L29;
        r13.accept(new CuesWithTiming(r11.getCues(r12.startTimeUs), r11.getEventTime(r3), r12.startTimeUs - r11.getEventTime(r3)));
        return;
    L29:
        return;
    L28:
        return;
    L5:
        if (r3 >= r11.getEventTimeCount()) goto L11;
        List<Cue> r7 = r11.getCues(r12.startTimeUs);
        long r8 = r11.getEventTime(r3);
        if (r7.isEmpty() == true) goto L11;
        long r9 = r12.startTimeUs;
        if (r9 >= r8) goto L11;
        r13.accept(new CuesWithTiming(r7, r9, r8 - r9));
        r5 = true;
        goto L12
    }
}
