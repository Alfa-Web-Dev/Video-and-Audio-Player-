package com.android.billingclient.api;

import androidx.annotation.NonNull;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class InAppMessageParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList f23534a;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Set f23535a;

        public Builder() {
            this.f23535a = new HashSet();
        }

        @NonNull
        public Builder addAllInAppMessageCategoriesToShow() {
            this.f23535a.add(2);
            return this;
        }

        @NonNull
        public Builder addInAppMessageCategoryToShow(int r3) {
            this.f23535a.add(Integer.valueOf(r3));
            return this;
        }

        @NonNull
        public InAppMessageParams build() {
            return new InAppMessageParams(this.f23535a, null);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface InAppMessageCategoryId {
        public static final int TRANSACTIONAL = 2;
        public static final int UNKNOWN_IN_APP_MESSAGE_CATEGORY_ID = 0;
    }

    /* synthetic */ InAppMessageParams(Set r3, zzdz r4) {
        this.f23534a = new ArrayList(Collections.unmodifiableList(new ArrayList(r3)));
    }

    @NonNull
    public static Builder newBuilder() {
        return new Builder();
    }

    final ArrayList a() {
        return this.f23534a;
    }
}
