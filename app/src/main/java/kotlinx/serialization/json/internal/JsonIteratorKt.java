package kotlinx.serialization.json.internal;

import kotlin.Metadata;
import kotlinx.serialization.json.DecodeSequenceMode;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"kotlinx-serialization-json"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class JsonIteratorKt {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f93296a = null;

        static {
            int[] r3 = new int[DecodeSequenceMode.values().length];
            r3[DecodeSequenceMode.f93160a.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r3[DecodeSequenceMode.f93161b.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r3[DecodeSequenceMode.f93162c.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            f93296a = r3;
        }
    }
}
