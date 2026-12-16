package androidx.versionedparcelable;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ParcelUtils {
    private static final String INNER_BUNDLE_KEY = "a";

    private ParcelUtils() {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static <T extends VersionedParcelable> T fromInputStream(InputStream r3) {
        return (T) new VersionedParcelStream(r3, null).readVersionedParcelable();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static <T extends VersionedParcelable> T fromParcelable(Parcelable r3) {
        if ((r3 instanceof ParcelImpl) == false) goto L7;
        return (T) ((ParcelImpl) r3).getVersionedParcel();
    L7:
        throw new IllegalArgumentException("Invalid parcel");
    }

    @Nullable
    public static <T extends VersionedParcelable> T getVersionedParcelable(@NonNull Bundle r3, @NonNull String r4) {
        Bundle r5 = (Bundle) r3.getParcelable(r4);     // Catch: RuntimeException -> L8
        if (r5 != null) goto L6;
        return null;
    L6:
        r5.setClassLoader(ParcelUtils.class.getClassLoader());     // Catch: RuntimeException -> L8
        return (T) fromParcelable(r5.getParcelable("a"));
    L8:
        return null;
    }

    @Nullable
    public static <T extends VersionedParcelable> List<T> getVersionedParcelableList(Bundle r3, String r4) {
        ArrayList r5 = new ArrayList();
        Bundle r6 = (Bundle) r3.getParcelable(r4);     // Catch: RuntimeException -> L9
        r6.setClassLoader(ParcelUtils.class.getClassLoader());     // Catch: RuntimeException -> L9
        Iterator r7 = r6.getParcelableArrayList("a").iterator();     // Catch: RuntimeException -> L9
    L5:
        if (r7.hasNext() == false) goto L8;
        r5.add(fromParcelable((Parcelable) r7.next()));     // Catch: RuntimeException -> L9
        goto L5
    L8:
        return r5;
    L9:
        return null;
    }

    public static void putVersionedParcelable(@NonNull Bundle r3, @NonNull String r4, @Nullable VersionedParcelable r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        Bundle r6 = new Bundle();
        r6.putParcelable("a", toParcelable(r5));
        r3.putParcelable(r4, r6);
    }

    public static void putVersionedParcelableList(@NonNull Bundle r3, @NonNull String r4, @NonNull List<? extends VersionedParcelable> r5) {
        Bundle r6 = new Bundle();
        ArrayList<? extends Parcelable> r7 = new ArrayList();
        Iterator<? extends VersionedParcelable> r8 = r5.iterator();
    L4:
        if (r8.hasNext() == false) goto L6;
        r7.add(toParcelable(r8.next()));
        goto L4
    L6:
        r6.putParcelableArrayList("a", r7);
        r3.putParcelable(r4, r6);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static void toOutputStream(VersionedParcelable r3, OutputStream r4) {
        VersionedParcelStream r5 = new VersionedParcelStream(null, r4);
        r5.writeVersionedParcelable(r3);
        r5.closeField();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static Parcelable toParcelable(VersionedParcelable r3) {
        return new ParcelImpl(r3);
    }
}
