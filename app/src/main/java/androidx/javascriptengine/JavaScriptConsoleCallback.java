package androidx.javascriptengine;

import androidx.annotation.RestrictTo;
import androidx.exifinterface.media.ExifInterface;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public interface JavaScriptConsoleCallback {

    public static final class ConsoleMessage {
        static final int LEVEL_ALL = 31;
        public static final int LEVEL_DEBUG = 2;
        public static final int LEVEL_ERROR = 8;
        public static final int LEVEL_INFO = 4;
        public static final int LEVEL_LOG = 1;
        public static final int LEVEL_WARNING = 16;
        private final int mColumn;
        private final int mLevel;
        private final int mLine;
        private final String mMessage;
        private final String mSource;
        private final String mTrace;

        @Retention(RetentionPolicy.SOURCE)
        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public @interface Level {
        }

        public ConsoleMessage(int r3, String r4, String r5, int r6, int r7, String r8) {
            this.mLevel = r3;
            this.mMessage = r4;
            this.mSource = r5;
            this.mLine = r6;
            this.mColumn = r7;
            this.mTrace = r8;
        }

        private String getLevelInitial() {
            int r3 = this.mLevel;
            if (r3 != 1) goto L5;
            return "L";
        L5:
            if (r3 != 2) goto L7;
            return "D";
        L7:
            if (r3 != 4) goto L9;
            return "I";
        L9:
            if (r3 != 8) goto L11;
            return ExifInterface.LONGITUDE_EAST;
        L11:
            if (r3 == 16) goto L14;
            return "?";
        L14:
            return ExifInterface.LONGITUDE_WEST;
        }

        public int getColumn() {
            return this.mColumn;
        }

        public int getLevel() {
            return this.mLevel;
        }

        public int getLine() {
            return this.mLine;
        }

        public String getMessage() {
            return this.mMessage;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public String getSource() {
            return this.mSource;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public String getTrace() {
            return this.mTrace;
        }

        public String toString() {
            return getLevelInitial() + " <expression>:" + this.mLine + ":" + this.mColumn + ": " + this.mMessage;
        }
    }

    default void onConsoleClear() {
    }

    void onConsoleMessage(ConsoleMessage r3);
}
