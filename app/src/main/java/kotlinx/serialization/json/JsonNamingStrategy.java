package kotlinx.serialization.json;

import androidx.media3.extractor.text.ttml.TtmlNode;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.ExperimentalSerializationApi;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\bç\u0080\u0001\u0018\u00002\u00020\u0001:\u0001\nJ'\u0010\b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lkotlinx/serialization/json/JsonNamingStrategy;", "", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "", "elementIndex", "", "serialName", "a", "(Lkotlinx/serialization/descriptors/SerialDescriptor;ILjava/lang/String;)Ljava/lang/String;", "Builtins", "kotlinx-serialization-json"}, k = 1, mv = {2, 0, 0}, xi = 48)
@ExperimentalSerializationApi
public interface JsonNamingStrategy {

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tR \u0010\u000f\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u000b\u0012\u0004\b\u000e\u0010\u0003\u001a\u0004\b\f\u0010\rR \u0010\u0013\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010\u000b\u0012\u0004\b\u0012\u0010\u0003\u001a\u0004\b\u0011\u0010\r¨\u0006\u0014"}, d2 = {"Lkotlinx/serialization/json/JsonNamingStrategy$Builtins;", "", "<init>", "()V", "", "serialName", "", TtmlNode.RUBY_DELIMITER, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;C)Ljava/lang/String;", "Lkotlinx/serialization/json/JsonNamingStrategy;", "Lkotlinx/serialization/json/JsonNamingStrategy;", "getSnakeCase", "()Lkotlinx/serialization/json/JsonNamingStrategy;", "getSnakeCase$annotations", "SnakeCase", "c", "getKebabCase", "getKebabCase$annotations", "KebabCase", "kotlinx-serialization-json"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @ExperimentalSerializationApi
    @SourceDebugExtension
    public static final class Builtins {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Builtins f93223a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final JsonNamingStrategy f93224b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final JsonNamingStrategy f93225c = null;

        static {
            f93223a = new Builtins();
            f93224b = new JsonNamingStrategy$Builtins$SnakeCase$1();
            f93225c = new JsonNamingStrategy$Builtins$KebabCase$1();
        }

        private Builtins() {
        }

        public static final /* synthetic */ String a(Builtins r3, String r4, char r5) {
            return r3.b(r4, r5);
        }

        private final String b(String r9, char r10) {
            StringBuilder r3 = new StringBuilder(r9.length() * 2);
            Character r4 = null;
            int r5 = 0;
            int r6 = 0;
        L4:
            if (r5 >= r9.length()) goto L25;
            char r7 = r9.charAt(r5);
            if (Character.isUpperCase(r7) == false) goto L16;
            if (r6 == 0) goto L9;
        L13:
            if (r4 == null) goto L15;
            r3.append(r4.charValue());
        L15:
            r6 = r6 + 1;
            r4 = Character.valueOf(Character.toLowerCase(r7));
        L24:
            r5 = r5 + 1;
            goto L4
        L9:
            if (r3.length() <= 0) goto L13;
            if (StringsKt.I1(r3) == r10) goto L13;
            r3.append(r10);
            goto L13
        L16:
            if (r4 != null) goto L18;
        L23:
            r3.append(r7);
            goto L24
        L18:
            if (r6 > 1) goto L20;
        L22:
            r3.append(r4.charValue());
            r4 = null;
            r6 = 0;
            goto L23
        L20:
            if (Character.isLetter(r7) == false) goto L22;
            r3.append(r10);
            goto L22
        L25:
            if (r4 == null) goto L27;
            r3.append(r4.charValue());
        L27:
            String r11 = r3.toString();
            Intrinsics.g(r11, "toString(...)");
            return r11;
        }
    }

    String a(SerialDescriptor r3, int r4, String r5);
}
