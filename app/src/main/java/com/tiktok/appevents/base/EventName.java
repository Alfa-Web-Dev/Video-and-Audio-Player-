package com.tiktok.appevents.base;

import com.facebook.appevents.AppEventsConstants;
import com.facebook.appevents.internal.ViewHierarchyConstants;

/* JADX INFO: loaded from: classes6.dex */
public final enum EventName extends Enum<EventName> {
    private static final /* synthetic */ EventName[] $VALUES = null;
    public static final EventName ACHIEVE_LEVEL = null;
    public static final EventName ADD_PAYMENT_INFO = null;
    public static final EventName COMPLETE_TUTORIAL = null;
    public static final EventName CREATE_GROUP = null;
    public static final EventName CREATE_ROLE = null;
    public static final EventName GENERATE_LEAD = null;
    public static final EventName IMPRESSION_LEVEL_AD_REVENUE = null;
    public static final EventName INSTALL_APP = null;
    public static final EventName IN_APP_AD_CLICK = null;
    public static final EventName IN_APP_AD_IMPR = null;
    public static final EventName JOIN_GROUP = null;
    public static final EventName LAUNCH_APP = null;

    @Deprecated
    public static final EventName LOAN_APPLICATION = null;

    @Deprecated
    public static final EventName LOAN_APPROVAL = null;

    @Deprecated
    public static final EventName LOAN_DISBURSAL = null;
    public static final EventName LOGIN = null;
    public static final EventName RATE = null;
    public static final EventName REGISTRATION = null;
    public static final EventName SEARCH = null;
    public static final EventName SPEND_CREDITS = null;
    public static final EventName START_TRIAL = null;
    public static final EventName SUBSCRIBE = null;
    public static final EventName UNLOCK_ACHIEVEMENT = null;
    private String eventName;

    static {
        EventName r3 = new EventName("ACHIEVE_LEVEL", 0, "AchieveLevel");
        ACHIEVE_LEVEL = r3;
        EventName r4 = new EventName(ViewHierarchyConstants.ADD_PAYMENT_INFO, 1, "AddPaymentInfo");
        ADD_PAYMENT_INFO = r4;
        EventName r5 = new EventName("COMPLETE_TUTORIAL", 2, "CompleteTutorial");
        COMPLETE_TUTORIAL = r5;
        EventName r6 = new EventName("CREATE_GROUP", 3, "CreateGroup");
        CREATE_GROUP = r6;
        EventName r7 = new EventName("CREATE_ROLE", 4, "CreateRole");
        CREATE_ROLE = r7;
        EventName r8 = new EventName("GENERATE_LEAD", 5, "GenerateLead");
        GENERATE_LEAD = r8;
        EventName r9 = new EventName("IN_APP_AD_CLICK", 6, "InAppADClick");
        IN_APP_AD_CLICK = r9;
        EventName r10 = new EventName("IN_APP_AD_IMPR", 7, "InAppAdImpr");
        IN_APP_AD_IMPR = r10;
        EventName r11 = new EventName("INSTALL_APP", 8, "InstallApp");
        INSTALL_APP = r11;
        EventName r12 = new EventName("JOIN_GROUP", 9, "JoinGroup");
        JOIN_GROUP = r12;
        EventName r13 = new EventName("LAUNCH_APP", 10, "LaunchAPP");
        LAUNCH_APP = r13;
        EventName r14 = new EventName("LOAN_APPLICATION", 11, "LoanApplication");
        LOAN_APPLICATION = r14;
        EventName r15 = new EventName("LOAN_APPROVAL", 12, "LoanApproval");
        LOAN_APPROVAL = r15;
        EventName r16 = new EventName("LOAN_DISBURSAL", 13, "LoanDisbursal");
        LOAN_DISBURSAL = r16;
        EventName r17 = new EventName("LOGIN", 14, "Login");
        LOGIN = r17;
        EventName r18 = new EventName("RATE", 15, "Rate");
        RATE = r18;
        EventName r19 = new EventName("REGISTRATION", 16, "Registration");
        REGISTRATION = r19;
        EventName r20 = new EventName(ViewHierarchyConstants.SEARCH, 17, "Search");
        SEARCH = r20;
        EventName r21 = new EventName("SPEND_CREDITS", 18, "SpendCredits");
        SPEND_CREDITS = r21;
        EventName r22 = new EventName("START_TRIAL", 19, AppEventsConstants.EVENT_NAME_START_TRIAL);
        START_TRIAL = r22;
        EventName r23 = new EventName("SUBSCRIBE", 20, AppEventsConstants.EVENT_NAME_SUBSCRIBE);
        SUBSCRIBE = r23;
        EventName r24 = new EventName("IMPRESSION_LEVEL_AD_REVENUE", 21, "ImpressionLevelAdRevenue");
        IMPRESSION_LEVEL_AD_REVENUE = r24;
        EventName r25 = new EventName("UNLOCK_ACHIEVEMENT", 22, "UnlockAchievement");
        UNLOCK_ACHIEVEMENT = r25;
        $VALUES = new EventName[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25};
    }

    private EventName(String r3, int r4, String r5) {
        super(r3, r4);
        this.eventName = r5;
    }

    public static EventName valueOf(String r3) {
        return (EventName) Enum.valueOf(EventName.class, r3);
    }

    public static EventName[] values() {
        return (EventName[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.eventName;
    }
}
