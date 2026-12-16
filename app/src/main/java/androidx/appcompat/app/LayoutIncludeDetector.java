package androidx.appcompat.app;

import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.Deque;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes.dex */
class LayoutIncludeDetector {

    @NonNull
    private final Deque<WeakReference<XmlPullParser>> mXmlParserStack;

    LayoutIncludeDetector() {
        this.mXmlParserStack = new ArrayDeque();
    }

    private static boolean isParserOutdated(@Nullable XmlPullParser r3) {
        if (r3 != null) goto L13;
    L11:
        return true;
    L13:
        if (r3.getEventType() == 3) goto L11;
        if (r3.getEventType() == 1) goto L11;
        return false;
    }

    @Nullable
    private static XmlPullParser popOutdatedAttrHolders(@NonNull Deque<WeakReference<XmlPullParser>> r3) {
    L3:
        if (r3.isEmpty() == true) goto L8;
        XmlPullParser r4 = r3.peek().get();
        if (isParserOutdated(r4) == false) goto L7;
        r3.pop();
        goto L3
    L7:
        return r4;
    L8:
        return null;
    }

    private static boolean shouldInheritContext(@NonNull XmlPullParser r3, @Nullable XmlPullParser r4) {
        if (r4 == null) goto L8;
        if (r3 == r4) goto L13;
        if (r4.getEventType() != 2) goto L14;
        return "include".equals(r4.getName());
    L14:
        return false;
    L15:
        return false;
    L13:
        return false;
    L8:
        return false;
    }

    boolean detect(@NonNull AttributeSet r5) {
        if ((r5 instanceof XmlPullParser) == false) goto L9;
        XmlPullParser r6 = (XmlPullParser) r5;
        if (r6.getDepth() != 1) goto L11;
        XmlPullParser r3 = popOutdatedAttrHolders(this.mXmlParserStack);
        this.mXmlParserStack.push(new WeakReference(r6));
        if (shouldInheritContext(r6, r3) == false) goto L12;
        return true;
    L12:
        return false;
    L11:
        return false;
    L9:
        return false;
    }
}
