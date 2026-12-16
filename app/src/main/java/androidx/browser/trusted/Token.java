package androidx.browser.trusted;

import android.content.pm.PackageManager;
import android.util.Log;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class Token {
    private static final String TAG = "Token";
    private final TokenContents mContents;

    private Token(TokenContents r3) {
        this.mContents = r3;
    }

    public static Token create(String r3, PackageManager r4) {
        List<byte[]> r5 = PackageIdentityUtils.getFingerprintsForPackage(r3, r4);
        if (r5 != null) goto L10;
        return null;
    L10:
        return new Token(TokenContents.create(r3, r5));
    L7:
        e = move-exception;
        Log.e(TAG, "Exception when creating token.", e);
        return null;
    }

    public static Token deserialize(byte[] r3) {
        return new Token(TokenContents.deserialize(r3));
    }

    public boolean matches(String r3, PackageManager r4) {
        return PackageIdentityUtils.packageMatchesToken(r3, r4, this.mContents);
    }

    public byte[] serialize() {
        return this.mContents.serialize();
    }
}
