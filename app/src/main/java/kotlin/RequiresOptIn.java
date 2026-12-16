package kotlin;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.google.android.gms.cast.MediaError;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Method from annotation default annotation not found: level */
/* JADX WARN: Method from annotation default annotation not found: message */
/* JADX INFO: loaded from: classes7.dex */
@Target({ElementType.ANNOTATION_TYPE})
@SinceKotlin
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\u0002\u0018\u00002\u00020\u0001:\u0001\bB\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lkotlin/RequiresOptIn;", "", "", PglCryptUtils.KEY_MESSAGE, "Lkotlin/RequiresOptIn$Level;", "level", "<init>", "(Ljava/lang/String;Lkotlin/RequiresOptIn$Level;)V", "Level", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
@kotlin.annotation.Target
@Retention(RetentionPolicy.CLASS)
@kotlin.annotation.Retention
public @interface RequiresOptIn {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lkotlin/RequiresOptIn$Level;", "", "<init>", "(Ljava/lang/String;I)V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final enum Level extends Enum<Level> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Level f86124a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Level f86125b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final /* synthetic */ Level[] f86126c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f86127d = null;

        static {
            f86124a = new Level("WARNING", 0);
            f86125b = new Level(MediaError.ERROR_TYPE_ERROR, 1);
            Level[] r3 = d();
            f86126c = r3;
            f86127d = EnumEntriesKt.a(r3);
        }

        private Level(String r3, int r4) {
            super(r3, r4);
        }

        private static final /* synthetic */ Level[] d() {
            return new Level[]{f86124a, f86125b};
        }

        public static Level valueOf(String r3) {
            return (Level) Enum.valueOf(Level.class, r3);
        }

        public static Level[] values() {
            return (Level[]) f86126c.clone();
        }
    }
}
