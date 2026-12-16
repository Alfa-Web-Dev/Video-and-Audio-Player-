package androidx.biometric;

import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
class BiometricErrorData {
    private final int mErrorCode;

    @Nullable
    private final CharSequence mErrorMessage;

    BiometricErrorData(int r3, @Nullable CharSequence r4) {
        this.mErrorCode = r3;
        this.mErrorMessage = r4;
    }

    @Nullable
    private static String convertToString(@Nullable CharSequence r3) {
        if (r3 != null) goto L4;
        return null;
    L4:
        return r3.toString();
    }

    private boolean isErrorMessageEqualTo(@Nullable CharSequence r3) {
        String r4 = convertToString(this.mErrorMessage);
        String r5 = convertToString(r3);
        if (r4 != null) goto L5;
        if (r5 != null) goto L5;
        return true;
    L5:
        if (r4 != null) goto L7;
        return false;
    L7:
        if (r4.equals(r5) == false) goto L13;
        return true;
    L13:
        return false;
    }

    public boolean equals(@Nullable Object r4) {
        if ((r4 instanceof BiometricErrorData) == false) goto L10;
        BiometricErrorData r5 = (BiometricErrorData) r4;
        if (this.mErrorCode != r5.mErrorCode) goto L10;
        if (isErrorMessageEqualTo(r5.mErrorMessage) == false) goto L10;
        return true;
    L10:
        return false;
    }

    int getErrorCode() {
        return this.mErrorCode;
    }

    @Nullable
    CharSequence getErrorMessage() {
        return this.mErrorMessage;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.mErrorCode), convertToString(this.mErrorMessage)});
    }
}
