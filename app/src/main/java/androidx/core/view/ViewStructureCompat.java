package androidx.core.view;

import android.view.ViewStructure;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
public class ViewStructureCompat {
    private final Object mWrappedObj;

    @RequiresApi(23)
    private static class Api23Impl {
        private Api23Impl() {
        }

        static void setClassName(ViewStructure r3, String r4) {
            r3.setClassName(r4);
        }

        static void setContentDescription(ViewStructure r3, CharSequence r4) {
            r3.setContentDescription(r4);
        }

        static void setDimens(ViewStructure r3, int r4, int r5, int r6, int r7, int r8, int r9) {
            r3.setDimens(r4, r5, r6, r7, r8, r9);
        }

        static void setText(ViewStructure r3, CharSequence r4) {
            r3.setText(r4);
        }
    }

    private ViewStructureCompat(@NonNull ViewStructure r3) {
        this.mWrappedObj = r3;
    }

    @NonNull
    @RequiresApi(23)
    public static ViewStructureCompat toViewStructureCompat(@NonNull ViewStructure r3) {
        return new ViewStructureCompat(r3);
    }

    public void setClassName(@NonNull String r3) {
        Api23Impl.setClassName((ViewStructure) this.mWrappedObj, r3);
    }

    public void setContentDescription(@NonNull CharSequence r3) {
        Api23Impl.setContentDescription((ViewStructure) this.mWrappedObj, r3);
    }

    public void setDimens(int r9, int r10, int r11, int r12, int r13, int r14) {
        Api23Impl.setDimens((ViewStructure) this.mWrappedObj, r9, r10, r11, r12, r13, r14);
    }

    public void setText(@NonNull CharSequence r3) {
        Api23Impl.setText((ViewStructure) this.mWrappedObj, r3);
    }

    @NonNull
    @RequiresApi(23)
    public ViewStructure toViewStructure() {
        return (ViewStructure) this.mWrappedObj;
    }
}
