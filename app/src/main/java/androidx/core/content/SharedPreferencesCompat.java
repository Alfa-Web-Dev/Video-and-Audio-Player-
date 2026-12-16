package androidx.core.content;

import android.content.SharedPreferences;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class SharedPreferencesCompat {

    @Deprecated
    public static final class EditorCompat {
        private static EditorCompat sInstance;
        private final Helper mHelper;

        private static class Helper {
            Helper() {
            }

            public void apply(@NonNull SharedPreferences.Editor r3) {
                r3.apply();     // Catch: AbstractMethodError -> L4
                return;
            L4:
                r3.commit();
            }
        }

        private EditorCompat() {
            this.mHelper = new Helper();
        }

        @Deprecated
        public static EditorCompat getInstance() {
            if (sInstance != null) goto L6;
            sInstance = new EditorCompat();
        L6:
            return sInstance;
        }

        @Deprecated
        public void apply(@NonNull SharedPreferences.Editor r3) {
            this.mHelper.apply(r3);
        }
    }

    private SharedPreferencesCompat() {
    }
}
