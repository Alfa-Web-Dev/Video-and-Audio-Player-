package androidx.test.platform.device;

/* JADX INFO: loaded from: classes2.dex */
public interface DeviceController {

    public static final enum ScreenOrientation extends Enum<ScreenOrientation> {
        private static final /* synthetic */ ScreenOrientation[] $VALUES = null;
        public static final ScreenOrientation LANDSCAPE = null;
        public static final ScreenOrientation PORTRAIT = null;

        static {
            ScreenOrientation r3 = new ScreenOrientation("PORTRAIT", 0);
            PORTRAIT = r3;
            ScreenOrientation r4 = new ScreenOrientation("LANDSCAPE", 1);
            LANDSCAPE = r4;
            $VALUES = new ScreenOrientation[]{r3, r4};
        }

        private ScreenOrientation(String r3, int r4) {
            super(r3, r4);
        }

        public static ScreenOrientation valueOf(String r3) {
            return (ScreenOrientation) Enum.valueOf(ScreenOrientation.class, r3);
        }

        public static ScreenOrientation[] values() {
            return (ScreenOrientation[]) $VALUES.clone();
        }
    }

    void setDeviceMode(int r3);

    void setScreenOrientation(int r3);
}
