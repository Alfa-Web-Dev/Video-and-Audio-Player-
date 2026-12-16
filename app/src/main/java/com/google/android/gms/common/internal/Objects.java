package com.google.android.gms.common.internal;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
public final class Objects {

    @KeepForSdk
    public static final class ToStringHelper {
        private final List zza;
        private final Object zzb;

        /* synthetic */ ToStringHelper(Object r3, byte[] r4) {
            Preconditions.checkNotNull(r3);
            this.zzb = r3;
            this.zza = new ArrayList();
        }

        @NonNull
        @KeepForSdk
        public ToStringHelper add(@NonNull String r4, @Nullable Object r5) {
            Preconditions.checkNotNull(r4);
            int r3 = r4.length();
            String r6 = String.valueOf(r5);
            int r7 = r3 + 1;
            StringBuilder r8 = new StringBuilder(r7 + r6.length());
            r8.append(r4);
            r8.append("=");
            r8.append(r6);
            String r9 = r8.toString();
            this.zza.add(r9);
            return this;
        }

        @NonNull
        @KeepForSdk
        public String toString() {
            StringBuilder r3 = new StringBuilder(100);
            r3.append(this.zzb.getClass().getSimpleName());
            r3.append('{');
            List r4 = this.zza;
            int r5 = r4.size();
            int r6 = 0;
        L3:
            if (r6 >= r5) goto L8;
            r3.append((String) r4.get(r6));
            if (r6 >= (r5 - 1)) goto L7;
            r3.append(", ");
        L7:
            r6 = r6 + 1;
            goto L3
        L8:
            r3.append('}');
            return r3.toString();
        }
    }

    private Objects() {
        throw new AssertionError("Uninstantiable");
    }

    @KeepForSdk
    public static boolean checkBundlesEquality(@NonNull Bundle r5, @NonNull Bundle r6) {
        if (r5 == null) goto L19;
        if (r6 == null) goto L19;
        if (r5.size() == r6.size()) goto L9;
        return false;
    L9:
        Set<String> r3 = r5.keySet();
        if (r3.containsAll(r6.keySet()) == true) goto L12;
        return false;
    L12:
        Iterator<String> r4 = r3.iterator();
    L14:
        if (r4.hasNext() == false) goto L18;
        String r7 = r4.next();
        if (equal(r5.get(r7), r6.get(r7)) == true) goto L14;
        return false;
    L18:
        return true;
    L19:
        if (r5 != r6) goto L21;
        return true;
    L21:
        return false;
    }

    @KeepForSdk
    public static boolean equal(@Nullable Object r3, @Nullable Object r4) {
        if (r3 != r4) goto L5;
        return true;
    L5:
        if (r3 != null) goto L7;
    L9:
        return false;
    L7:
        if (r3.equals(r4) == false) goto L9;
        return true;
    }

    @KeepForSdk
    public static int hashCode(@NonNull Object... r3) {
        return Arrays.hashCode(r3);
    }

    @NonNull
    @KeepForSdk
    public static ToStringHelper toStringHelper(@NonNull Object r3) {
        return new ToStringHelper(r3, null);
    }
}
