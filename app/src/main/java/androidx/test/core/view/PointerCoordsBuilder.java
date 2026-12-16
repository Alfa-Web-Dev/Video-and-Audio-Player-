package androidx.test.core.view;

import android.view.MotionEvent;

/* JADX INFO: loaded from: classes2.dex */
public class PointerCoordsBuilder {
    private float orientation;
    private float pressure;
    private float size;
    private float toolMajor;
    private float toolMinor;
    private float touchMajor;
    private float touchMinor;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f22022x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f22023y;

    private PointerCoordsBuilder() {
        this.f22022x = 0.0f;
        this.f22023y = 0.0f;
        this.pressure = 1.0f;
        this.size = 1.0f;
    }

    public static PointerCoordsBuilder newBuilder() {
        return new PointerCoordsBuilder();
    }

    public MotionEvent.PointerCoords build() {
        MotionEvent.PointerCoords r3 = new MotionEvent.PointerCoords();
        r3.x = this.f22022x;
        r3.y = this.f22023y;
        r3.pressure = this.pressure;
        r3.size = this.size;
        r3.touchMajor = this.touchMajor;
        r3.touchMinor = this.touchMinor;
        r3.toolMajor = this.toolMajor;
        r3.toolMinor = this.toolMinor;
        r3.orientation = this.orientation;
        return r3;
    }

    public PointerCoordsBuilder setCoords(float r3, float r4) {
        this.f22022x = r3;
        this.f22023y = r4;
        return this;
    }

    public PointerCoordsBuilder setOrientation(float r3) {
        this.orientation = r3;
        return this;
    }

    public PointerCoordsBuilder setPressure(float r3) {
        this.pressure = r3;
        return this;
    }

    public PointerCoordsBuilder setSize(float r3) {
        this.size = r3;
        return this;
    }

    public PointerCoordsBuilder setTool(float r3, float r4) {
        this.toolMajor = r3;
        this.toolMinor = r4;
        return this;
    }

    public PointerCoordsBuilder setTouch(float r3, float r4) {
        this.touchMajor = r3;
        this.touchMinor = r4;
        return this;
    }
}
