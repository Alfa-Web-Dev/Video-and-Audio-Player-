package androidx.mediarouter.media;

import android.content.IntentFilter;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class MediaRouteSelector {
    public static final MediaRouteSelector EMPTY = null;
    static final String KEY_CONTROL_CATEGORIES = "controlCategories";
    private final Bundle mBundle;
    List<String> mControlCategories;

    public static final class Builder {
        private ArrayList<String> mControlCategories;

        public Builder() {
        }

        @NonNull
        public Builder addControlCategories(@NonNull Collection<String> r3) {
            if (r3 == null) goto L11;
            if (r3.isEmpty() == true) goto L9;
            Iterator<String> r4 = r3.iterator();
        L7:
            if (r4.hasNext() == false) goto L9;
            addControlCategory(r4.next());
        L9:
            return this;
        L11:
            throw new IllegalArgumentException("categories must not be null");
        }

        @NonNull
        public Builder addControlCategory(@NonNull String r3) {
            if (r3 == null) goto L11;
            if (this.mControlCategories != null) goto L7;
            this.mControlCategories = new ArrayList();
        L7:
            if (this.mControlCategories.contains(r3) == true) goto L9;
            this.mControlCategories.add(r3);
        L9:
            return this;
        L11:
            throw new IllegalArgumentException("category must not be null");
        }

        @NonNull
        public Builder addSelector(@NonNull MediaRouteSelector r3) {
            if (r3 == null) goto L6;
            addControlCategories(r3.getControlCategories());
            return this;
        L6:
            throw new IllegalArgumentException("selector must not be null");
        }

        @NonNull
        public MediaRouteSelector build() {
            if (this.mControlCategories == null) goto L5;
            Bundle r3 = new Bundle();
            r3.putStringArrayList(MediaRouteSelector.KEY_CONTROL_CATEGORIES, this.mControlCategories);
            return new MediaRouteSelector(r3, this.mControlCategories);
        L5:
            return MediaRouteSelector.EMPTY;
        }

        public Builder(@NonNull MediaRouteSelector r3) {
            if (r3 == null) goto L9;
            r3.ensureControlCategories();
            if (r3.mControlCategories.isEmpty() == true) goto L10;
            this.mControlCategories = new ArrayList(r3.mControlCategories);
            return;
        L10:
            return;
        L9:
            throw new IllegalArgumentException("selector must not be null");
        }
    }

    static {
        EMPTY = new MediaRouteSelector(new Bundle(), null);
    }

    MediaRouteSelector(Bundle r3, List<String> r4) {
        this.mBundle = r3;
        this.mControlCategories = r4;
    }

    @Nullable
    public static MediaRouteSelector fromBundle(@Nullable Bundle r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        return new MediaRouteSelector(r3, null);
    }

    @NonNull
    public Bundle asBundle() {
        return this.mBundle;
    }

    public boolean contains(@NonNull MediaRouteSelector r3) {
        if (r3 != null) goto L5;
        return false;
    L5:
        ensureControlCategories();
        r3.ensureControlCategories();
        return this.mControlCategories.containsAll(r3.mControlCategories);
    }

    void ensureControlCategories() {
        if (this.mControlCategories != null) goto L10;
        ArrayList<String> r3 = this.mBundle.getStringArrayList(KEY_CONTROL_CATEGORIES);
        this.mControlCategories = r3;
        if (r3 != null) goto L7;
    L8:
        this.mControlCategories = Collections.EMPTY_LIST;
        return;
    L7:
        if (r3.isEmpty() == true) goto L8;
        return;
    }

    public boolean equals(Object r3) {
        if ((r3 instanceof MediaRouteSelector) == false) goto L6;
        MediaRouteSelector r4 = (MediaRouteSelector) r3;
        ensureControlCategories();
        r4.ensureControlCategories();
        return this.mControlCategories.equals(r4.mControlCategories);
    L6:
        return false;
    }

    @NonNull
    public List<String> getControlCategories() {
        ensureControlCategories();
        return new ArrayList(this.mControlCategories);
    }

    public boolean hasControlCategory(@Nullable String r5) {
        if (r5 != null) goto L5;
        return false;
    L5:
        ensureControlCategories();
        int r3 = this.mControlCategories.size();
        int r4 = 0;
    L6:
        if (r4 >= r3) goto L12;
        if (this.mControlCategories.get(r4).equals(r5) == true) goto L9;
        r4 = r4 + 1;
        goto L6
    L9:
        return true;
    L12:
        return false;
    }

    public int hashCode() {
        ensureControlCategories();
        return this.mControlCategories.hashCode();
    }

    public boolean isEmpty() {
        ensureControlCategories();
        return this.mControlCategories.isEmpty();
    }

    public boolean isValid() {
        ensureControlCategories();
        if (this.mControlCategories.contains(null) == false) goto L6;
        return false;
    L6:
        return true;
    }

    public boolean matchesControlFilters(@Nullable List<IntentFilter> r5) {
        if (r5 != null) goto L5;
        return false;
    L5:
        ensureControlCategories();
        if (this.mControlCategories.isEmpty() == false) goto L8;
        return false;
    L8:
        Iterator<IntentFilter> r6 = r5.iterator();
    L10:
        if (r6.hasNext() == false) goto L21;
        IntentFilter r3 = r6.next();
        if (r3 == null) goto L10;
        Iterator<String> r4 = this.mControlCategories.iterator();
    L16:
        if (r4.hasNext() == false) goto L10;
        if (r3.hasCategory(r4.next()) == false) goto L16;
        return true;
    L21:
        return false;
    }

    @NonNull
    public String toString() {
        return "MediaRouteSelector{ controlCategories=" + Arrays.toString(getControlCategories().toArray()) + " }";
    }
}
