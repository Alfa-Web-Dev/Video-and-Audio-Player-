package ads_mobile_sdk;

import android.webkit.ConsoleMessage;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class w41 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f17371a = null;

    static {
        int[] r3 = new int[ConsoleMessage.MessageLevel.values().length];
        r3[ConsoleMessage.MessageLevel.ERROR.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
    L11:
        r3[ConsoleMessage.MessageLevel.WARNING.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
    L15:
        r3[ConsoleMessage.MessageLevel.DEBUG.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
    L6:
        f17371a = r3;
    }
}
