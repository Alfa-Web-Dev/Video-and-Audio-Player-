package androidx.core.provider;

import android.util.Base64;
import androidx.annotation.ArrayRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.util.Preconditions;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class FontRequest {
    private final List<List<byte[]>> mCertificates;
    private final int mCertificatesArray;
    private final String mIdentifier;
    private final String mProviderAuthority;
    private final String mProviderPackage;
    private final String mQuery;

    public FontRequest(@NonNull String r3, @NonNull String r4, @NonNull String r5, @NonNull List<List<byte[]>> r6) {
        this.mProviderAuthority = (String) Preconditions.checkNotNull(r3);
        this.mProviderPackage = (String) Preconditions.checkNotNull(r4);
        this.mQuery = (String) Preconditions.checkNotNull(r5);
        this.mCertificates = (List) Preconditions.checkNotNull(r6);
        this.mCertificatesArray = 0;
        this.mIdentifier = createIdentifier(r3, r4, r5);
    }

    private String createIdentifier(@NonNull String r3, @NonNull String r4, @NonNull String r5) {
        return r3 + "-" + r4 + "-" + r5;
    }

    @Nullable
    public List<List<byte[]>> getCertificates() {
        return this.mCertificates;
    }

    @ArrayRes
    public int getCertificatesArrayResId() {
        return this.mCertificatesArray;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    String getId() {
        return this.mIdentifier;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @Deprecated
    public String getIdentifier() {
        return this.mIdentifier;
    }

    @NonNull
    public String getProviderAuthority() {
        return this.mProviderAuthority;
    }

    @NonNull
    public String getProviderPackage() {
        return this.mProviderPackage;
    }

    @NonNull
    public String getQuery() {
        return this.mQuery;
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder();
        r3.append("FontRequest {mProviderAuthority: " + this.mProviderAuthority + ", mProviderPackage: " + this.mProviderPackage + ", mQuery: " + this.mQuery + ", mCertificates:");
        int r4 = 0;
    L4:
        if (r4 >= this.mCertificates.size()) goto L10;
        r3.append(" [");
        List<byte[]> r5 = this.mCertificates.get(r4);
        int r6 = 0;
    L7:
        if (r6 >= r5.size()) goto L9;
        r3.append(" \"");
        r3.append(Base64.encodeToString(r5.get(r6), 0));
        r3.append("\"");
        r6 = r6 + 1;
        goto L7
    L9:
        r3.append(" ]");
        r4 = r4 + 1;
        goto L4
    L10:
        r3.append("}");
        r3.append("mCertificatesArray: " + this.mCertificatesArray);
        return r3.toString();
    }

    public FontRequest(@NonNull String r3, @NonNull String r4, @NonNull String r5, @ArrayRes int r6) {
        this.mProviderAuthority = (String) Preconditions.checkNotNull(r3);
        this.mProviderPackage = (String) Preconditions.checkNotNull(r4);
        this.mQuery = (String) Preconditions.checkNotNull(r5);
        this.mCertificates = null;
        if (r6 == 0) goto L5;
        boolean r7 = true;
    L6:
        Preconditions.checkArgument(r7);
        this.mCertificatesArray = r6;
        this.mIdentifier = createIdentifier(r3, r4, r5);
        return;
    L5:
        r7 = false;
        goto L6
    }
}
