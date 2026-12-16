package androidx.webkit;

import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class CustomHeader {
    private final String mName;
    private final Set<String> mRules;
    private final String mValue;

    public CustomHeader(String r3, String r4, Set<String> r5) {
        this.mName = r3;
        this.mValue = r4;
        this.mRules = r5;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof CustomHeader) == true) goto L8;
        return false;
    L8:
        CustomHeader r6 = (CustomHeader) r5;
        if (Objects.equals(this.mName, r6.mName) == true) goto L11;
    L15:
        return false;
    L11:
        if (Objects.equals(this.mValue, r6.mValue) == false) goto L15;
        if (Objects.equals(this.mRules, r6.mRules) == false) goto L15;
        return true;
    }

    public String getName() {
        return this.mName;
    }

    public Set<String> getRules() {
        return this.mRules;
    }

    public String getValue() {
        return this.mValue;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.mName, this.mValue, this.mRules});
    }
}
