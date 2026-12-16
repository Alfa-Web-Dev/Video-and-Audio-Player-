package com.apm.insight;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.apm.insight.runtime.ConfigManager;
import com.apm.insight.runtime.l;
import com.tiktok.util.UrlConst;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class MonitorCrash {
    public static CustomRequestHeader mCustomRequestHeader = null;
    private static volatile boolean sAppMonitorCrashInit = false;
    Config mConfig;
    AttachUserData mCustomData;
    AttachUserData mCustomLongData;
    HeaderParams mParams;
    HashMap<String, String> mTagMap;

    public class Config {
        String mAid;
        String mChannel;
        String mDeviceId;
        String[] mPackageName;
        String mSSID;
        String[] mSoList;
        String[] mThreadList;
        String mUID;
        long mVersionInt;
        String mVersionStr;
        final /* synthetic */ MonitorCrash this$0;

        public Config(MonitorCrash r3) {
            this.this$0 = r3;
            this.mVersionInt = -1;
        }

        public Config setChannel(String r3) {
            this.mChannel = r3;
            com.apm.insight.j.b.c();
            return this;
        }

        public Config setDeviceId(String r3) {
            this.mDeviceId = r3;
            com.apm.insight.j.b.c();
            return this;
        }

        public Config setPackageName(String... r3) {
            this.mPackageName = r3;
            com.apm.insight.j.b.c();
            return this;
        }

        public Config setSSID(String r3) {
            this.mSSID = r3;
            com.apm.insight.j.b.c();
            return this;
        }

        public Config setSoList(String[] r3) {
            this.mSoList = r3;
            com.apm.insight.j.b.c();
            return this;
        }

        public Config setThreadList(String[] r3) {
            this.mThreadList = r3;
            com.apm.insight.j.b.c();
            return this;
        }

        public Config setUID(String r3) {
            this.mUID = r3;
            com.apm.insight.j.b.c();
            return this;
        }

        public Config setPackageName(String r3) {
            return setPackageName(new String[]{r3});
        }
    }

    public interface HeaderParams {
        Map<String, Object> getCommonParams();
    }

    static {
    }

    private MonitorCrash(Context r3, String r4, long r5, String r6) {
        this.mTagMap = new HashMap();
        Config r7 = new Config(this);
        this.mConfig = r7;
        r7.mAid = r4;
        r7.mVersionInt = r5;
        r7.mVersionStr = r6;
        d.a(r3, this);
    }

    @Nullable
    public static MonitorCrash init(Context r8, String r9, long r10, String r12) {
        if (sAppMonitorCrashInit == false) goto L5;
        return null;
    L5:
        monitor-enter(MonitorCrash.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (sAppMonitorCrashInit == true) goto L13;
        sAppMonitorCrashInit = true;     // Catch: Throwable -> L11
        l.a(r8);     // Catch: Throwable -> L11
        MonitorCrash r3 = new MonitorCrash(r8, r9, r10, r12);     // Catch: Throwable -> L11
        monitor-exit(MonitorCrash.class);     // Catch: Throwable -> L11
        return r3;
    L13:
        monitor-exit(MonitorCrash.class);     // Catch: Throwable -> L11
        return null;
    }

    public static MonitorCrash initSDK(Context r6, String r7, long r8, String r10, String r11, String[] r12) {
        l.a(r6);
        MonitorCrash r3 = new MonitorCrash(r7, r8, r10, new String[]{r11});
        r3.config().setPackageName(r11).setSoList(r12);
        return r3;
    }

    public static void setCustomRequestHeaderCallback(CustomRequestHeader r3) {
        mCustomRequestHeader = r3;
    }

    public MonitorCrash addTags(String r3, String r4) {
        this.mTagMap.put(r3, r4);
        return this;
    }

    @NonNull
    public Config config() {
        return this.mConfig;
    }

    public void registerCrashCallback(ICrashCallback r3, CrashType r4) {
        if (this != d.f23927a) goto L6;
        l.a(r3, r4);
        return;
    L6:
        l.a(new b(this.mConfig.mAid, r3), r4);
    }

    public void registerOOMCallback(IOOMCallback r3) {
        if (this != d.f23927a) goto L6;
        l.a(r3);
        return;
    L6:
        l.a(new b(this.mConfig.mAid, r3));
    }

    public void reportCustomErr(String r3, String r4, Throwable r5) {
        com.apm.insight.f.b.a(this, r5, r3, r4, "core_exception_monitor");
    }

    public MonitorCrash setCustomDataCallback(AttachUserData r3) {
        this.mCustomData = r3;
        return this;
    }

    public MonitorCrash setReportUrl(String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return this;
    L5:
        int r3 = r4.indexOf("://");
        if (r3 >= 0) goto L8;
        r4 = UrlConst.HTTPS.concat(r4);
        int r5 = 8;
    L9:
        int r6 = r4.indexOf("/", r5);
        if (r6 < 0) goto L12;
        r4 = r4.substring(0, r6);
    L12:
        a.a("set url ".concat(String.valueOf(r4)));
        e.i().setLaunchCrashUrl(r4 + ConfigManager.EXCEPTION_URL_SUFFIX);
        e.i().setJavaCrashUploadUrl(r4 + ConfigManager.JAVA_URL_SUFFIX);
        e.i().setNativeCrashUrl(r4 + ConfigManager.NATIVE_URL_SUFFIX);
        e.i().setConfigUrl(r4 + ConfigManager.CONFIG_URL_SUFFIX);
        return this;
    L8:
        r5 = r3 + 3;
        goto L9
    }

    public MonitorCrash withOtherHeaders(@Nullable HeaderParams r3) {
        this.mParams = r3;
        return this;
    }

    public static MonitorCrash initSDK(Context r3, String r4, long r5, String r6, String[] r7, String[] r8) {
        l.a(r3);
        MonitorCrash r9 = new MonitorCrash(r4, r5, r6, r7);
        r9.config().setPackageName(r7).setSoList(r8);
        return r9;
    }

    public static MonitorCrash initSDK(Context r6, String r7, long r8, String r10, String r11) {
        l.a(r6);
        MonitorCrash r3 = new MonitorCrash(r7, r8, r10, new String[]{r11});
        r3.config().setPackageName(r11);
        return r3;
    }

    private MonitorCrash(String r3, long r4, String r5, String... r6) {
        this.mTagMap = new HashMap();
        Config r7 = new Config(this);
        this.mConfig = r7;
        r7.mAid = r3;
        r7.mVersionInt = r4;
        r7.mVersionStr = r5;
        r7.mPackageName = r6;
        d.a(this);
    }

    public static MonitorCrash initSDK(Context r3, String r4, long r5, String r6, String... r7) {
        l.a(r3);
        MonitorCrash r8 = new MonitorCrash(r4, r5, r6, r7);
        r8.config().setPackageName(r7);
        return r8;
    }
}
