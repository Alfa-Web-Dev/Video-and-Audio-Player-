package androidx.test.core.content.pm;

import android.content.pm.ApplicationInfo;
import androidx.annotation.Nullable;
import androidx.test.internal.util.Checks;

/* JADX INFO: loaded from: classes2.dex */
public final class ApplicationInfoBuilder {
    private int flags;

    @Nullable
    private String name;

    @Nullable
    private String packageName;

    private ApplicationInfoBuilder() {
        this.flags = 0;
    }

    public static ApplicationInfoBuilder newBuilder() {
        return new ApplicationInfoBuilder();
    }

    public ApplicationInfo build() {
        Checks.checkNotNull(this.packageName, "Mandatory field 'packageName' missing.");
        ApplicationInfo r3 = new ApplicationInfo();
        r3.flags = this.flags;
        r3.name = this.name;
        r3.packageName = this.packageName;
        return r3;
    }

    public ApplicationInfoBuilder setFlags(int r3) {
        this.flags = r3;
        return this;
    }

    public ApplicationInfoBuilder setName(@Nullable String r3) {
        this.name = r3;
        return this;
    }

    public ApplicationInfoBuilder setPackageName(String r3) {
        this.packageName = r3;
        return this;
    }
}
