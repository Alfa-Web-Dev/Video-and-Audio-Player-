package androidx.test.core.view;

import android.view.MotionEvent;

/* JADX INFO: loaded from: classes2.dex */
public class PointerPropertiesBuilder {
    private int id;
    private int toolType;

    private PointerPropertiesBuilder() {
    }

    public static PointerPropertiesBuilder newBuilder() {
        return new PointerPropertiesBuilder();
    }

    public MotionEvent.PointerProperties build() {
        MotionEvent.PointerProperties r3 = new MotionEvent.PointerProperties();
        r3.id = this.id;
        r3.toolType = this.toolType;
        return r3;
    }

    public PointerPropertiesBuilder setId(int r3) {
        this.id = r3;
        return this;
    }

    public PointerPropertiesBuilder setToolType(int r3) {
        this.toolType = r3;
        return this;
    }
}
