package androidx.recyclerview.widget;

import androidx.annotation.NonNull;
import androidx.collection.LongSparseArray;

/* JADX INFO: loaded from: classes2.dex */
interface StableIdStorage {

    public static class IsolatedStableIdStorage implements StableIdStorage {
        long mNextStableId;

        class WrapperStableIdLookup implements StableIdLookup {
            private final LongSparseArray<Long> mLocalToGlobalLookup;
            final /* synthetic */ IsolatedStableIdStorage this$0;

            WrapperStableIdLookup(IsolatedStableIdStorage r3) {
                this.this$0 = r3;
                this.mLocalToGlobalLookup = new LongSparseArray();
            }

            @Override // androidx.recyclerview.widget.StableIdStorage.StableIdLookup
            public long localToGlobal(long r3) {
                Long r4 = this.mLocalToGlobalLookup.get(r3);
                if (r4 != null) goto L6;
                r4 = Long.valueOf(this.this$0.obtainId());
                this.mLocalToGlobalLookup.put(r3, r4);
            L6:
                return r4.longValue();
            }
        }

        public IsolatedStableIdStorage() {
            this.mNextStableId = 0;
        }

        @Override // androidx.recyclerview.widget.StableIdStorage
        @NonNull
        public StableIdLookup createStableIdLookup() {
            return new WrapperStableIdLookup(this);
        }

        long obtainId() {
            long r3 = this.mNextStableId;
            this.mNextStableId = 1 + r3;
            return r3;
        }
    }

    public static class NoStableIdStorage implements StableIdStorage {
        private final StableIdLookup mNoIdLookup;

        public NoStableIdStorage() {
            this.mNoIdLookup = new AnonymousClass1(this);
        }

        @Override // androidx.recyclerview.widget.StableIdStorage
        @NonNull
        public StableIdLookup createStableIdLookup() {
            return this.mNoIdLookup;
        }
    }

    public static class SharedPoolStableIdStorage implements StableIdStorage {
        private final StableIdLookup mSameIdLookup;

        public SharedPoolStableIdStorage() {
            this.mSameIdLookup = new AnonymousClass1(this);
        }

        @Override // androidx.recyclerview.widget.StableIdStorage
        @NonNull
        public StableIdLookup createStableIdLookup() {
            return this.mSameIdLookup;
        }
    }

    public interface StableIdLookup {
        long localToGlobal(long r3);
    }

    @NonNull
    StableIdLookup createStableIdLookup();
}
