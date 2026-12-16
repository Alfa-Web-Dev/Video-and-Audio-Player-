package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.widget.SpinnerAdapter;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.view.ContextThemeWrapper;

/* JADX INFO: loaded from: classes.dex */
public interface ThemedSpinnerAdapter extends SpinnerAdapter {

    public static final class Helper {
        private final Context mContext;
        private LayoutInflater mDropDownInflater;
        private final LayoutInflater mInflater;

        public Helper(@NonNull Context r3) {
            this.mContext = r3;
            this.mInflater = LayoutInflater.from(r3);
        }

        @NonNull
        public LayoutInflater getDropDownViewInflater() {
            LayoutInflater r3 = this.mDropDownInflater;
            if (r3 == null) goto L6;
            return r3;
        L6:
            return this.mInflater;
        }

        @Nullable
        public Resources.Theme getDropDownViewTheme() {
            LayoutInflater r3 = this.mDropDownInflater;
            if (r3 != null) goto L7;
            return null;
        L7:
            return r3.getContext().getTheme();
        }

        public void setDropDownViewTheme(@Nullable Resources.Theme r3) {
            if (r3 != null) goto L6;
            this.mDropDownInflater = null;
            return;
        L6:
            if (r3.equals(this.mContext.getTheme()) == false) goto L9;
            this.mDropDownInflater = this.mInflater;
            return;
        L9:
            this.mDropDownInflater = LayoutInflater.from(new ContextThemeWrapper(this.mContext, r3));
        }
    }

    @Nullable
    Resources.Theme getDropDownViewTheme();

    void setDropDownViewTheme(@Nullable Resources.Theme r3);
}
