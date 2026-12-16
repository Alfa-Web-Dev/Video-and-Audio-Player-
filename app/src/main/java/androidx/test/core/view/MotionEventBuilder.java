package androidx.test.core.view;

import android.os.SystemClock;
import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class MotionEventBuilder {
    private int action;
    private int actionIndex;
    private int buttonState;
    private int deviceId;
    private long downTime;
    private int edgeFlags;
    private long eventTime;
    private int flags;
    private int metaState;
    private List<MotionEvent.PointerCoords> pointerCoordsList;
    private List<MotionEvent.PointerProperties> pointerPropertiesList;
    private int source;
    private float xPrecision;
    private float yPrecision;

    private MotionEventBuilder() {
        this.downTime = 0;
        this.eventTime = SystemClock.uptimeMillis();
        this.action = 0;
        this.actionIndex = -1;
        this.pointerPropertiesList = new ArrayList();
        this.pointerCoordsList = new ArrayList();
        this.metaState = 0;
        this.buttonState = 0;
        this.xPrecision = 0.0f;
        this.yPrecision = 0.0f;
        this.deviceId = 0;
        this.edgeFlags = 0;
        this.source = 0;
        this.flags = 0;
    }

    private static void checkState(boolean r3, String r4) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalStateException(r4);
    }

    public static MotionEventBuilder newBuilder() {
        return new MotionEventBuilder();
    }

    public MotionEvent build() {
        if (this.pointerPropertiesList.size() != 0) goto L5;
        setPointer(0.0f, 0.0f);
    L5:
        int r3 = this.actionIndex;
        if (r3 == (-1)) goto L8;
        int r4 = r3 << 8;
        this.action = r4 | this.action;
    L8:
        long r5 = this.downTime;
        long r6 = this.eventTime;
        int r7 = this.action;
        int r8 = this.pointerPropertiesList.size();
        List<MotionEvent.PointerProperties> r9 = this.pointerPropertiesList;
        MotionEvent.PointerProperties[] r10 = (MotionEvent.PointerProperties[]) r9.toArray(new MotionEvent.PointerProperties[r9.size()]);
        List<MotionEvent.PointerCoords> r11 = this.pointerCoordsList;
        return MotionEvent.obtain(r5, r6, r7, r8, r10, (MotionEvent.PointerCoords[]) r11.toArray(new MotionEvent.PointerCoords[r11.size()]), this.metaState, this.buttonState, this.xPrecision, this.yPrecision, this.deviceId, this.edgeFlags, this.source, this.flags);
    }

    public MotionEventBuilder setAction(int r3) {
        this.action = r3;
        return this;
    }

    public MotionEventBuilder setActionIndex(int r3) {
        if (r3 > 255) goto L5;
        boolean r4 = true;
    L6:
        checkState(r4, "pointerIndex must be less than 0xff");
        this.actionIndex = r3;
        return this;
    L5:
        r4 = false;
        goto L6
    }

    public MotionEventBuilder setButtonState(int r3) {
        this.buttonState = r3;
        return this;
    }

    public MotionEventBuilder setDeviceId(int r3) {
        this.deviceId = r3;
        return this;
    }

    public MotionEventBuilder setDownTime(long r3) {
        this.downTime = r3;
        return this;
    }

    public MotionEventBuilder setEdgeFlags(int r3) {
        this.edgeFlags = r3;
        return this;
    }

    public MotionEventBuilder setEventTime(long r3) {
        this.eventTime = r3;
        return this;
    }

    public MotionEventBuilder setFlags(int r3) {
        this.flags = r3;
        return this;
    }

    public MotionEventBuilder setMetaState(int r3) {
        this.metaState = r3;
        return this;
    }

    public MotionEventBuilder setPointer(float r3, float r4) {
        MotionEvent.PointerProperties r5 = new MotionEvent.PointerProperties();
        r5.id = this.pointerPropertiesList.size();
        MotionEvent.PointerCoords r6 = new MotionEvent.PointerCoords();
        r6.x = r3;
        r6.y = r4;
        return setPointer(r5, r6);
    }

    public MotionEventBuilder setSource(int r3) {
        this.source = r3;
        return this;
    }

    public MotionEventBuilder setXPrecision(float r3) {
        this.xPrecision = r3;
        return this;
    }

    public MotionEventBuilder setYPrecision(float r3) {
        this.yPrecision = r3;
        return this;
    }

    public MotionEventBuilder setPointer(MotionEvent.PointerProperties r3, MotionEvent.PointerCoords r4) {
        this.pointerPropertiesList.add(r3);
        this.pointerCoordsList.add(r4);
        return this;
    }
}
