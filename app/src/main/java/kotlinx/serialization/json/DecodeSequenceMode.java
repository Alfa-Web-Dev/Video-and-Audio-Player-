package kotlinx.serialization.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlinx.serialization.ExperimentalSerializationApi;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lkotlinx/serialization/json/DecodeSequenceMode;", "", "<init>", "(Ljava/lang/String;I)V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "kotlinx-serialization-json"}, k = 1, mv = {2, 0, 0}, xi = 48)
@ExperimentalSerializationApi
public final enum DecodeSequenceMode extends Enum<DecodeSequenceMode> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final DecodeSequenceMode f93160a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final DecodeSequenceMode f93161b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final DecodeSequenceMode f93162c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ DecodeSequenceMode[] f93163d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f93164e = null;

    static {
        f93160a = new DecodeSequenceMode("WHITESPACE_SEPARATED", 0);
        f93161b = new DecodeSequenceMode("ARRAY_WRAPPED", 1);
        f93162c = new DecodeSequenceMode("AUTO_DETECT", 2);
        DecodeSequenceMode[] r3 = d();
        f93163d = r3;
        f93164e = EnumEntriesKt.a(r3);
    }

    private DecodeSequenceMode(String r3, int r4) {
        super(r3, r4);
    }

    private static final /* synthetic */ DecodeSequenceMode[] d() {
        return new DecodeSequenceMode[]{f93160a, f93161b, f93162c};
    }

    public static DecodeSequenceMode valueOf(String r3) {
        return (DecodeSequenceMode) Enum.valueOf(DecodeSequenceMode.class, r3);
    }

    public static DecodeSequenceMode[] values() {
        return (DecodeSequenceMode[]) f93163d.clone();
    }
}
