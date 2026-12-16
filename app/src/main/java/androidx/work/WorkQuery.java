package androidx.work;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public final class WorkQuery {
    private final List<UUID> mIds;
    private final List<WorkInfo.State> mStates;
    private final List<String> mTags;
    private final List<String> mUniqueWorkNames;

    public static final class Builder {
        List<UUID> mIds;
        List<WorkInfo.State> mStates;
        List<String> mTags;
        List<String> mUniqueWorkNames;

        private Builder() {
            this.mIds = new ArrayList();
            this.mUniqueWorkNames = new ArrayList();
            this.mTags = new ArrayList();
            this.mStates = new ArrayList();
        }

        @NonNull
        @SuppressLint({"BuilderSetStyle"})
        public static Builder fromIds(@NonNull List<UUID> r3) {
            Builder r4 = new Builder();
            r4.addIds(r3);
            return r4;
        }

        @NonNull
        @SuppressLint({"BuilderSetStyle"})
        public static Builder fromStates(@NonNull List<WorkInfo.State> r3) {
            Builder r4 = new Builder();
            r4.addStates(r3);
            return r4;
        }

        @NonNull
        @SuppressLint({"BuilderSetStyle"})
        public static Builder fromTags(@NonNull List<String> r3) {
            Builder r4 = new Builder();
            r4.addTags(r3);
            return r4;
        }

        @NonNull
        @SuppressLint({"BuilderSetStyle"})
        public static Builder fromUniqueWorkNames(@NonNull List<String> r3) {
            Builder r4 = new Builder();
            r4.addUniqueWorkNames(r3);
            return r4;
        }

        @NonNull
        public Builder addIds(@NonNull List<UUID> r3) {
            this.mIds.addAll(r3);
            return this;
        }

        @NonNull
        public Builder addStates(@NonNull List<WorkInfo.State> r3) {
            this.mStates.addAll(r3);
            return this;
        }

        @NonNull
        public Builder addTags(@NonNull List<String> r3) {
            this.mTags.addAll(r3);
            return this;
        }

        @NonNull
        public Builder addUniqueWorkNames(@NonNull List<String> r3) {
            this.mUniqueWorkNames.addAll(r3);
            return this;
        }

        @NonNull
        public WorkQuery build() {
            if (this.mIds.isEmpty() == false) goto L14;
            if (this.mUniqueWorkNames.isEmpty() == false) goto L14;
            if (this.mTags.isEmpty() == false) goto L14;
            if (this.mStates.isEmpty() == false) goto L14;
            throw new IllegalArgumentException("Must specify ids, uniqueNames, tags or states when building a WorkQuery");
        L14:
            return new WorkQuery(this);
        }
    }

    WorkQuery(@NonNull Builder r3) {
        this.mIds = r3.mIds;
        this.mUniqueWorkNames = r3.mUniqueWorkNames;
        this.mTags = r3.mTags;
        this.mStates = r3.mStates;
    }

    @NonNull
    public static WorkQuery fromIds(@NonNull List<UUID> r3) {
        return Builder.fromIds(r3).build();
    }

    @NonNull
    public static WorkQuery fromStates(@NonNull List<WorkInfo.State> r3) {
        return Builder.fromStates(r3).build();
    }

    @NonNull
    public static WorkQuery fromTags(@NonNull List<String> r3) {
        return Builder.fromTags(r3).build();
    }

    @NonNull
    public static WorkQuery fromUniqueWorkNames(@NonNull String... r3) {
        return Builder.fromUniqueWorkNames(Arrays.asList(r3)).build();
    }

    @NonNull
    public List<UUID> getIds() {
        return this.mIds;
    }

    @NonNull
    public List<WorkInfo.State> getStates() {
        return this.mStates;
    }

    @NonNull
    public List<String> getTags() {
        return this.mTags;
    }

    @NonNull
    public List<String> getUniqueWorkNames() {
        return this.mUniqueWorkNames;
    }

    @NonNull
    public static WorkQuery fromIds(@NonNull UUID... r3) {
        return fromIds(Arrays.asList(r3));
    }

    @NonNull
    public static WorkQuery fromStates(@NonNull WorkInfo.State... r3) {
        return Builder.fromStates(Arrays.asList(r3)).build();
    }

    @NonNull
    public static WorkQuery fromTags(@NonNull String... r3) {
        return fromTags(Arrays.asList(r3));
    }

    @NonNull
    public static WorkQuery fromUniqueWorkNames(@NonNull List<String> r3) {
        return Builder.fromUniqueWorkNames(r3).build();
    }
}
