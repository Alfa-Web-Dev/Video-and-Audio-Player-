package androidx.test.core.content.pm;

import android.annotation.TargetApi;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Build;
import androidx.annotation.Nullable;
import androidx.test.internal.util.Checks;
import e.a;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class PackageInfoBuilder {

    @Nullable
    private ApplicationInfo applicationInfo;
    private long longVersionCode;

    @Nullable
    private String packageName;
    private final Map<String, Integer> requestedPermissionsMap;

    @Nullable
    private String versionName;

    private PackageInfoBuilder() {
        this.longVersionCode = 0;
        this.requestedPermissionsMap = new HashMap();
    }

    public static PackageInfoBuilder newBuilder() {
        return new PackageInfoBuilder();
    }

    public PackageInfoBuilder addRequestedPermission(String r3, int r4) {
        this.requestedPermissionsMap.put(r3, Integer.valueOf(r4));
        return this;
    }

    public PackageInfo build() {
        Checks.checkNotNull(this.packageName, "Mandatory field 'packageName' missing.");
        PackageInfo r3 = new PackageInfo();
        r3.packageName = this.packageName;
        r3.versionName = this.versionName;
        if (Build.VERSION.SDK_INT < 28) goto L5;
        a.a(r3, this.longVersionCode);
    L7:
        if (this.applicationInfo != null) goto L9;
        this.applicationInfo = ApplicationInfoBuilder.newBuilder().setPackageName(this.packageName).build();
    L9:
        r3.applicationInfo = this.applicationInfo;
        int r4 = 0;
        r3.requestedPermissions = (String[]) this.requestedPermissionsMap.keySet().toArray(new String[0]);
        Integer[] r5 = (Integer[]) this.requestedPermissionsMap.values().toArray(new Integer[0]);
        int[] r6 = new int[r5.length];
    L11:
        if (r4 >= r5.length) goto L13;
        r6[r4] = r5[r4].intValue();
        r4 = r4 + 1;
        goto L11
    L13:
        r3.requestedPermissionsFlags = r6;
        Checks.checkState(r3.packageName.equals(r3.applicationInfo.packageName), "Field 'packageName' must match field 'applicationInfo.packageName'");
        return r3;
    L5:
        r3.versionCode = (int) this.longVersionCode;
        goto L7
    }

    public PackageInfoBuilder setApplicationInfo(ApplicationInfo r3) {
        this.applicationInfo = r3;
        return this;
    }

    public PackageInfoBuilder setPackageName(String r3) {
        this.packageName = r3;
        return this;
    }

    @TargetApi(28)
    public PackageInfoBuilder setVersionCode(long r3) {
        this.longVersionCode = r3;
        return this;
    }

    public PackageInfoBuilder setVersionName(String r3) {
        this.versionName = r3;
        return this;
    }
}
