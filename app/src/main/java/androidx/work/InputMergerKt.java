package androidx.work;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jaudiotagger.tag.id3.AbstractID3v1Tag;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0001H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {AbstractID3v1Tag.TAG, "", "fromClassName", "Landroidx/work/InputMerger;", "className", "work-runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class InputMergerKt {

    @NotNull
    private static final String TAG = null;

    static {
        String r3 = Logger.tagWithPrefix("InputMerger");
        Intrinsics.g(r3, "tagWithPrefix(\"InputMerger\")");
        TAG = r3;
    }

    @Nullable
    public static final InputMerger fromClassName(@NotNull String r6) {
        Intrinsics.h(r6, "className");
        Object r3 = Class.forName(r6).getDeclaredConstructor(null).newInstance(null);     // Catch: Exception -> L5
        Intrinsics.f(r3, "null cannot be cast to non-null type androidx.work.InputMerger");     // Catch: Exception -> L5
        return (InputMerger) r3;
    L5:
        e = move-exception;
        Logger.get().error(TAG, "Trouble instantiating " + r6, e);
        return null;
    }
}
