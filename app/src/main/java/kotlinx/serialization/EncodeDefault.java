package kotlinx.serialization;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.Metadata;
import kotlin.annotation.MustBeDocumented;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Method from annotation default annotation not found: mode */
/* JADX INFO: loaded from: classes7.dex */
@Target({})
@kotlin.annotation.Target
@Retention(RetentionPolicy.RUNTIME)
@MustBeDocumented
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\u0002\u0018\u00002\u00020\u0001:\u0001\u0006B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lkotlinx/serialization/EncodeDefault;", "", "Lkotlinx/serialization/EncodeDefault$Mode;", "mode", "<init>", "(Lkotlinx/serialization/EncodeDefault$Mode;)V", "Mode", "kotlinx-serialization-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@ExperimentalSerializationApi
@Documented
public @interface EncodeDefault {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lkotlinx/serialization/EncodeDefault$Mode;", "", "<init>", "(Ljava/lang/String;I)V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "kotlinx-serialization-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @ExperimentalSerializationApi
    public static final enum Mode extends Enum<Mode> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Mode f92895a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Mode f92896b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final /* synthetic */ Mode[] f92897c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f92898d = null;

        static {
            f92895a = new Mode("ALWAYS", 0);
            f92896b = new Mode("NEVER", 1);
            Mode[] r3 = d();
            f92897c = r3;
            f92898d = EnumEntriesKt.a(r3);
        }

        private Mode(String r3, int r4) {
            super(r3, r4);
        }

        private static final /* synthetic */ Mode[] d() {
            return new Mode[]{f92895a, f92896b};
        }

        public static Mode valueOf(String r3) {
            return (Mode) Enum.valueOf(Mode.class, r3);
        }

        public static Mode[] values() {
            return (Mode[]) f92897c.clone();
        }
    }
}
