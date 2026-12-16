package androidx.work.impl.constraints.trackers;

import androidx.work.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jaudiotagger.tag.id3.AbstractID3v1Tag;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0002"}, d2 = {AbstractID3v1Tag.TAG, "", "work-runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class BroadcastReceiverConstraintTrackerKt {

    @NotNull
    private static final String TAG = null;

    static {
        String r3 = Logger.tagWithPrefix("BrdcstRcvrCnstrntTrckr");
        Intrinsics.g(r3, "tagWithPrefix(\"BrdcstRcvrCnstrntTrckr\")");
        TAG = r3;
    }

    public static final /* synthetic */ String access$getTAG$p() {
        return TAG;
    }
}
