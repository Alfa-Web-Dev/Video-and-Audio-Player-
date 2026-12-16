package androidx.mediarouter.media;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class MediaRouteProviderDescriptor {
    private static final String KEY_ROUTES = "routes";
    private static final String KEY_SUPPORTS_DYNAMIC_GROUP_ROUTE = "supportsDynamicGroupRoute";
    Bundle mBundle;
    final List<MediaRouteDescriptor> mRoutes;
    final boolean mSupportsDynamicGroupRoute;

    public static final class Builder {
        private final List<MediaRouteDescriptor> mRoutes;
        private boolean mSupportsDynamicGroupRoute;

        public Builder() {
            this.mRoutes = new ArrayList();
            this.mSupportsDynamicGroupRoute = false;
        }

        @NonNull
        public Builder addRoute(@NonNull MediaRouteDescriptor r3) {
            if (r3 == null) goto L10;
            if (this.mRoutes.contains(r3) == true) goto L8;
            this.mRoutes.add(r3);
            return this;
        L8:
            throw new IllegalArgumentException("route descriptor already added");
        L10:
            throw new IllegalArgumentException("route must not be null");
        }

        @NonNull
        public Builder addRoutes(@NonNull Collection<MediaRouteDescriptor> r3) {
            if (r3 == null) goto L11;
            if (r3.isEmpty() == true) goto L9;
            Iterator<MediaRouteDescriptor> r4 = r3.iterator();
        L7:
            if (r4.hasNext() == false) goto L9;
            addRoute(r4.next());
        L9:
            return this;
        L11:
            throw new IllegalArgumentException("routes must not be null");
        }

        @NonNull
        public MediaRouteProviderDescriptor build() {
            return new MediaRouteProviderDescriptor(this.mRoutes, this.mSupportsDynamicGroupRoute);
        }

        @NonNull
        Builder setRoutes(@Nullable Collection<MediaRouteDescriptor> r3) {
            this.mRoutes.clear();
            if (r3 == null) goto L5;
            this.mRoutes.addAll(r3);
        L5:
            return this;
        }

        @NonNull
        public Builder setSupportsDynamicGroupRoute(boolean r3) {
            this.mSupportsDynamicGroupRoute = r3;
            return this;
        }

        public Builder(@NonNull MediaRouteProviderDescriptor r3) {
            ArrayList r4 = new ArrayList();
            this.mRoutes = r4;
            this.mSupportsDynamicGroupRoute = false;
            if (r3 == null) goto L7;
            r4.addAll(r3.getRoutes());
            this.mSupportsDynamicGroupRoute = r3.mSupportsDynamicGroupRoute;
            return;
        L7:
            throw new IllegalArgumentException("descriptor must not be null");
        }
    }

    MediaRouteProviderDescriptor(@NonNull List<MediaRouteDescriptor> r3, boolean r4) {
        if (r3.isEmpty() == false) goto L5;
        this.mRoutes = Collections.EMPTY_LIST;
    L6:
        this.mSupportsDynamicGroupRoute = r4;
        return;
    L5:
        this.mRoutes = Collections.unmodifiableList(new ArrayList(r3));
        goto L6
    }

    @Nullable
    public static MediaRouteProviderDescriptor fromBundle(@Nullable Bundle r5) {
        if (r5 != null) goto L5;
        return null;
    L5:
        ArrayList r3 = new ArrayList();
        ArrayList r4 = r5.getParcelableArrayList(KEY_ROUTES);
        if (r4 == null) goto L12;
        int r6 = 0;
    L9:
        if (r6 >= r4.size()) goto L12;
        r3.add(MediaRouteDescriptor.fromBundle((Bundle) r4.get(r6)));
        r6 = r6 + 1;
    L12:
        return new MediaRouteProviderDescriptor(r3, r5.getBoolean(KEY_SUPPORTS_DYNAMIC_GROUP_ROUTE, false));
    }

    @NonNull
    public Bundle asBundle() {
        Bundle r3 = this.mBundle;
        if (r3 == null) goto L5;
        return r3;
    L5:
        this.mBundle = new Bundle();
        if (this.mRoutes.isEmpty() == true) goto L11;
        int r4 = this.mRoutes.size();
        ArrayList<? extends Parcelable> r5 = new ArrayList(r4);
        int r6 = 0;
    L8:
        if (r6 >= r4) goto L10;
        r5.add(this.mRoutes.get(r6).asBundle());
        r6 = r6 + 1;
        goto L8
    L10:
        this.mBundle.putParcelableArrayList(KEY_ROUTES, r5);
    L11:
        this.mBundle.putBoolean(KEY_SUPPORTS_DYNAMIC_GROUP_ROUTE, this.mSupportsDynamicGroupRoute);
        return this.mBundle;
    }

    @NonNull
    public List<MediaRouteDescriptor> getRoutes() {
        return this.mRoutes;
    }

    public boolean isValid() {
        int r3 = getRoutes().size();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L11;
        MediaRouteDescriptor r5 = this.mRoutes.get(r4);
        if (r5 == null) goto L10;
        if (r5.isValid() == false) goto L10;
        r4 = r4 + 1;
    L10:
        return false;
    L11:
        return true;
    }

    public boolean supportsDynamicGroupRoute() {
        return this.mSupportsDynamicGroupRoute;
    }

    @NonNull
    public String toString() {
        return "MediaRouteProviderDescriptor{ routes=" + Arrays.toString(getRoutes().toArray()) + ", isValid=" + isValid() + " }";
    }
}
