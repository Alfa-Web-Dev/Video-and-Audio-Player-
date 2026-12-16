package kotlinx.serialization.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.rareprob.adsengine.ListAdTypeShortCode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lkotlinx/serialization/json/ClassDiscriminatorMode;", "", "<init>", "(Ljava/lang/String;I)V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "kotlinx-serialization-json"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final enum ClassDiscriminatorMode extends Enum<ClassDiscriminatorMode> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ClassDiscriminatorMode f93155a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ClassDiscriminatorMode f93156b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ClassDiscriminatorMode f93157c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ ClassDiscriminatorMode[] f93158d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f93159e = null;

    static {
        f93155a = new ClassDiscriminatorMode(ListAdTypeShortCode.NONE, 0);
        f93156b = new ClassDiscriminatorMode("ALL_JSON_OBJECTS", 1);
        f93157c = new ClassDiscriminatorMode("POLYMORPHIC", 2);
        ClassDiscriminatorMode[] r3 = d();
        f93158d = r3;
        f93159e = EnumEntriesKt.a(r3);
    }

    private ClassDiscriminatorMode(String r3, int r4) {
        super(r3, r4);
    }

    private static final /* synthetic */ ClassDiscriminatorMode[] d() {
        return new ClassDiscriminatorMode[]{f93155a, f93156b, f93157c};
    }

    public static ClassDiscriminatorMode valueOf(String r3) {
        return (ClassDiscriminatorMode) Enum.valueOf(ClassDiscriminatorMode.class, r3);
    }

    public static ClassDiscriminatorMode[] values() {
        return (ClassDiscriminatorMode[]) f93158d.clone();
    }
}
