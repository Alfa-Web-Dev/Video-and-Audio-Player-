package androidx.databinding;

/* JADX INFO: loaded from: classes.dex */
public interface Observable {

    public static abstract class OnPropertyChangedCallback {
        public OnPropertyChangedCallback() {
        }

        public abstract void onPropertyChanged(Observable r3, int r4);
    }

    void addOnPropertyChangedCallback(OnPropertyChangedCallback r3);

    void removeOnPropertyChangedCallback(OnPropertyChangedCallback r3);
}
