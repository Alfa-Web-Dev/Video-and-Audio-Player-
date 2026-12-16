package hb.xvideoplayer;

import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes7.dex */
public class MxVideoPlayerManager {
    public static WeakReference<MxMediaPlayerListener> mCurScrollListener;
    public static LinkedList<WeakReference<MxMediaPlayerListener>> mListenerList;

    static {
        mListenerList = new LinkedList();
    }

    public MxVideoPlayerManager() {
    }

    public static void checkAndPutListener(MxMediaPlayerListener r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        if (mListenerList != null) goto L7;
        return;
    L7:
        if (r6.getScreenType() != 3) goto L9;
        return;
    L9:
        if (r6.getScreenType() == 2) goto L38;
        int r3 = 1;
        int r4 = -1;
    L13:
        if (r3 >= mListenerList.size()) goto L22;
        MxMediaPlayerListener r5 = mListenerList.get(r3).get();
        String r7 = r6.getUrl();
        String r8 = r5.getUrl();
        if (TextUtils.isEmpty(r7) == true) goto L21;
        if (TextUtils.isEmpty(r8) == true) goto L21;
        if (r7.equals(r8) == false) goto L21;
        r4 = r3;
    L21:
        r3 = r3 + 1;
        goto L13
    L22:
        if (r4 == (-1)) goto L36;
        mListenerList.remove(r4);
        if (mListenerList.size() > r4) goto L27;
        mListenerList.addLast(new WeakReference(r6));
        return;
    L27:
        mListenerList.set(r4, new WeakReference(r6));
        return;
    L36:
        return;
    }

    public static void completeAll() {
        MxMediaPlayerListener r3 = popListener();
    L3:
        if (r3 == null) goto L5;
        r3.onCompletion();
        r3 = popListener();
        goto L3
    }

    public static MxMediaPlayerListener getCurrentListener() {
        if (mListenerList.size() > 0) goto L7;
        return null;
    L7:
        return mListenerList.getFirst().get();
    }

    public static MxMediaPlayerListener popListener() {
        if (mListenerList.size() > 0) goto L7;
        return null;
    L7:
        return mListenerList.pop().get();
    }

    public static void putListener(MxMediaPlayerListener r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        mListenerList.push(new WeakReference(r3));
    }

    public static void putScrollListener(MxMediaPlayerListener r3) {
        if (r3.getScreenType() != 3) goto L5;
        return;
    L5:
        if (r3.getScreenType() == 2) goto L10;
        mCurScrollListener = new WeakReference(r3);
        return;
    }
}
