package com.mbridge.msdk.playercommon.exoplayer2.text.cea;

import android.text.Layout;
import androidx.annotation.NonNull;
import com.mbridge.msdk.playercommon.exoplayer2.text.Cue;

/* JADX INFO: loaded from: classes5.dex */
final class Cea708Cue extends Cue implements Comparable<Cea708Cue> {
    public static final int PRIORITY_UNSET = -1;
    public final int priority;

    public Cea708Cue(CharSequence r3, Layout.Alignment r4, float r5, int r6, int r7, float r8, int r9, float r10, boolean r11, int r12, int r13) {
        super(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12);
        this.priority = r13;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(@NonNull Cea708Cue r3) {
        return compareTo2(r3);
    }

    /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
    public int compareTo2(@NonNull Cea708Cue r3) {
        int r4 = r3.priority;
        int r5 = this.priority;
        if (r4 >= r5) goto L6;
        return -1;
    L6:
        if (r4 <= r5) goto L9;
        return 1;
    L9:
        return 0;
    }
}
