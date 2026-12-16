package androidx.core.telephony.mbms;

import android.content.Context;
import android.os.Build;
import android.telephony.mbms.ServiceInfo;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class MbmsHelper {

    @RequiresApi(28)
    static class Api28Impl {
        private Api28Impl() {
        }

        static CharSequence getBestNameForService(Context r5, ServiceInfo r6) {
            Set<Locale> r3 = r6.getNamedContentLocales();
            if (r3.isEmpty() == false) goto L5;
            return null;
        L5:
            String[] r4 = new String[r3.size()];
            Iterator<Locale> r7 = r6.getNamedContentLocales().iterator();
            int r8 = 0;
        L7:
            if (r7.hasNext() == false) goto L9;
            r4[r8] = r7.next().toLanguageTag();
            r8 = r8 + 1;
            goto L7
        L9:
            Locale r9 = r5.getResources().getConfiguration().getLocales().getFirstMatch(r4);
            if (r9 != null) goto L13;
            return null;
        L13:
            return r6.getNameForLocale(r9);
        }
    }

    private MbmsHelper() {
    }

    @Nullable
    public static CharSequence getBestNameForService(@NonNull Context r3, @NonNull ServiceInfo r4) {
        if (Build.VERSION.SDK_INT >= 28) goto L5;
        return null;
    L5:
        return Api28Impl.getBestNameForService(r3, r4);
    }
}
