package androidx.media3.common;

import android.util.SparseBooleanArray;
import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;
import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.CanIgnoreReturnValue;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class FlagSet {
    private final SparseBooleanArray flags;

    /* JADX INFO: renamed from: androidx.media3.common.FlagSet$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private boolean buildCalled;
        private final SparseBooleanArray flags;

        public Builder() {
            this.flags = new SparseBooleanArray();
        }

        @CanIgnoreReturnValue
        public Builder add(int r3) {
            Preconditions.z(!this.buildCalled);
            this.flags.append(r3, true);
            return this;
        }

        @CanIgnoreReturnValue
        public Builder addAll(int... r4) {
            int r3 = r4.length;
            int r5 = 0;
        L3:
            if (r5 >= r3) goto L5;
            add(r4[r5]);
            r5 = r5 + 1;
            goto L3
        L5:
            return this;
        }

        @CanIgnoreReturnValue
        public Builder addIf(int r3, boolean r4) {
            if (r4 == true) goto L4;
            return this;
        L4:
            return add(r3);
        }

        public FlagSet build() {
            Preconditions.z(!this.buildCalled);
            this.buildCalled = true;
            return new FlagSet(this.flags, null);
        }

        @CanIgnoreReturnValue
        public Builder remove(int r3) {
            Preconditions.z(!this.buildCalled);
            this.flags.delete(r3);
            return this;
        }

        @CanIgnoreReturnValue
        public Builder removeAll(int... r4) {
            int r3 = r4.length;
            int r5 = 0;
        L3:
            if (r5 >= r3) goto L5;
            remove(r4[r5]);
            r5 = r5 + 1;
            goto L3
        L5:
            return this;
        }

        @CanIgnoreReturnValue
        public Builder removeIf(int r3, boolean r4) {
            if (r4 == true) goto L4;
            return this;
        L4:
            return remove(r3);
        }

        @CanIgnoreReturnValue
        public Builder addAll(FlagSet r3) {
            int r4 = 0;
        L4:
            if (r4 >= r3.size()) goto L6;
            add(r3.get(r4));
            r4 = r4 + 1;
            goto L4
        L6:
            return this;
        }
    }

    /* synthetic */ FlagSet(SparseBooleanArray r3, AnonymousClass1 r4) {
        this(r3);
    }

    public boolean contains(int r3) {
        return this.flags.get(r3);
    }

    public boolean containsAny(int... r5) {
        int r3 = r5.length;
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L9;
        if (contains(r5[r4]) == true) goto L6;
        r4 = r4 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    public boolean equals(@Nullable Object r3) {
        if (this != r3) goto L6;
        return true;
    L6:
        if ((r3 instanceof FlagSet) == true) goto L10;
        return false;
    L10:
        return this.flags.equals(((FlagSet) r3).flags);
    }

    public int get(int r3) {
        Preconditions.r(r3, size());
        return this.flags.keyAt(r3);
    }

    public int hashCode() {
        return this.flags.hashCode();
    }

    public int size() {
        return this.flags.size();
    }

    private FlagSet(SparseBooleanArray r3) {
        this.flags = r3;
    }

    public boolean containsAny(FlagSet r4) {
        int r3 = 0;
    L4:
        if (r3 >= r4.size()) goto L10;
        if (contains(r4.get(r3)) == true) goto L7;
        r3 = r3 + 1;
        goto L4
    L7:
        return true;
    L10:
        return false;
    }
}
