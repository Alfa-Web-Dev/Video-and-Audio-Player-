package androidx.emoji2.text;

import android.annotation.SuppressLint;
import android.os.Build;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
class EmojiExclusions {

    @RequiresApi(34)
    private static class EmojiExclusions_Api34 {
        private EmojiExclusions_Api34() {
        }

        @NonNull
        @DoNotInline
        static Set<int[]> getExclusions() {
            return EmojiExclusions_Reflections.getExclusions();
        }
    }

    private static class EmojiExclusions_Reflections {
        private EmojiExclusions_Reflections() {
        }

        @NonNull
        @SuppressLint({"BanUncheckedReflection"})
        static Set<int[]> getExclusions() {
            Object r3 = Class.forName("android.text.EmojiConsistency").getMethod("getEmojiConsistencySet", null).invoke(null, null);     // Catch: Throwable -> L13
            if (r3 == null) goto L5;
            Set<int[]> r4 = (Set) r3;     // Catch: Throwable -> L13
            Iterator<int[]> r5 = r4.iterator();     // Catch: Throwable -> L13
        L8:
            if (r5.hasNext() == false) goto L19;
            if ((r5.next() instanceof int[]) == true) goto L8;
            return Collections.EMPTY_SET;
        L19:
            return r4;
        L5:
            return Collections.EMPTY_SET;
        L14:
            return Collections.EMPTY_SET;
        }
    }

    private EmojiExclusions() {
    }

    @NonNull
    static Set<int[]> getEmojiExclusions() {
        if (Build.VERSION.SDK_INT < 34) goto L7;
        return EmojiExclusions_Api34.getExclusions();
    L7:
        return EmojiExclusions_Reflections.getExclusions();
    }
}
