package androidx.media3.common.text;

import android.os.Bundle;
import androidx.media3.common.util.BundleCollectionUtil;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Ordering;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class CueGroup {
    private static final Ordering<Cue> CUES_PRIORITY_COMPARATOR = null;

    @UnstableApi
    public static final CueGroup EMPTY_TIME_ZERO = null;
    private static final String FIELD_CUES = null;
    private static final String FIELD_PRESENTATION_TIME_US = null;
    public final ImmutableList<Cue> cues;

    @UnstableApi
    public final long presentationTimeUs;

    static {
        CUES_PRIORITY_COMPARATOR = Ordering.g().k(new a());
        EMPTY_TIME_ZERO = new CueGroup(ImmutableList.F(), 0);
        FIELD_CUES = Util.intToStringMaxRadix(0);
        FIELD_PRESENTATION_TIME_US = Util.intToStringMaxRadix(1);
    }

    @UnstableApi
    public CueGroup(List<Cue> r3, long r4) {
        this.cues = ImmutableList.W(CUES_PRIORITY_COMPARATOR, r3);
        this.presentationTimeUs = r4;
    }

    public static /* synthetic */ Integer a(Cue r3) {
        return Integer.valueOf(r3.zIndex);
    }

    private static ImmutableList<Cue> filterOutBitmapCues(List<Cue> r3) {
        ImmutableList.Builder r4 = ImmutableList.u();
        int r5 = 0;
    L4:
        if (r5 >= r3.size()) goto L11;
        if (r3.get(r5).bitmap != null) goto L9;
        r4.i(r3.get(r5));
    L9:
        r5 = r5 + 1;
        goto L4
    L11:
        return r4.m();
    }

    @UnstableApi
    public static CueGroup fromBundle(Bundle r3) {
        ArrayList r4 = r3.getParcelableArrayList(FIELD_CUES);
        if (r4 != null) goto L5;
        ImmutableList r5 = ImmutableList.F();
    L7:
        return new CueGroup(r5, r3.getLong(FIELD_PRESENTATION_TIME_US));
    L5:
        r5 = BundleCollectionUtil.fromBundleList(new b(), r4);
        goto L7
    }

    @UnstableApi
    public Bundle toBundle() {
        Bundle r3 = new Bundle();
        r3.putParcelableArrayList(FIELD_CUES, BundleCollectionUtil.toBundleArrayList(filterOutBitmapCues(this.cues), new c()));
        r3.putLong(FIELD_PRESENTATION_TIME_US, this.presentationTimeUs);
        return r3;
    }
}
