package hb.xvideoplayer;

/* JADX INFO: loaded from: classes7.dex */
public interface MxUserAction {
    public static final int ACTION_BRIGHTNESS = 18;
    public static final int ACTION_EXIT_FROM_SCREEN = 16;
    public static final int ACTION_ORIANTATION_CHANGE = 17;
    public static final int NEXT_VIDEO = 14;
    public static final int ON_AUTO_COMPLETE = 6;
    public static final int ON_CLICK_PAUSE = 3;
    public static final int ON_CLICK_RESUME = 4;
    public static final int ON_CLICK_START_AUTO_COMPLETE = 2;
    public static final int ON_CLICK_START_ERROR = 1;
    public static final int ON_CLICK_START_ICON = 0;
    public static final int ON_ENTER_FULLSCREEN = 7;
    public static final int ON_ENTER_TINY_SCREEN = 9;
    public static final int ON_QUIT_FULLSCREEN = 8;
    public static final int ON_QUIT_TINY_SCREEN = 10;
    public static final int ON_SEEK_POSITION = 5;
    public static final int ON_TOUCH_SCREEN_SEEK_BRIGHTNESS = 12;
    public static final int ON_TOUCH_SCREEN_SEEK_POSITION = 13;
    public static final int ON_TOUCH_SCREEN_SEEK_VOLUME = 11;
    public static final int PREV_VIDEO = 15;

    void onActionEvent(int r3, String r4, int r5, Object... r6);
}
