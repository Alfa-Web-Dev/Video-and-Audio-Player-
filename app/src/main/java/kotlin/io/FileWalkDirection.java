package kotlin.io;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lkotlin/io/FileWalkDirection;", "", "<init>", "(Ljava/lang/String;I)V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final enum FileWalkDirection extends Enum<FileWalkDirection> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final FileWalkDirection f86468a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final FileWalkDirection f86469b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ FileWalkDirection[] f86470c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f86471d = null;

    static {
        f86468a = new FileWalkDirection("TOP_DOWN", 0);
        f86469b = new FileWalkDirection("BOTTOM_UP", 1);
        FileWalkDirection[] r3 = d();
        f86470c = r3;
        f86471d = EnumEntriesKt.a(r3);
    }

    private FileWalkDirection(String r3, int r4) {
        super(r3, r4);
    }

    private static final /* synthetic */ FileWalkDirection[] d() {
        return new FileWalkDirection[]{f86468a, f86469b};
    }

    public static FileWalkDirection valueOf(String r3) {
        return (FileWalkDirection) Enum.valueOf(FileWalkDirection.class, r3);
    }

    public static FileWalkDirection[] values() {
        return (FileWalkDirection[]) f86470c.clone();
    }
}
