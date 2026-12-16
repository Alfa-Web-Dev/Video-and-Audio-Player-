package com.facebook.appevents.codeless.internal;

import com.facebook.appevents.internal.ViewHierarchyConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\u0018\u0000 \"2\u00020\u0001:\u0003!\"#BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\n\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003¢\u0006\u0002\u0010\u0011R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\r0\n8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8F¢\u0006\u0006\u001a\u0004\b \u0010\u001e¨\u0006$"}, d2 = {"Lcom/facebook/appevents/codeless/internal/EventBinding;", "", "eventName", "", "method", "Lcom/facebook/appevents/codeless/internal/EventBinding$MappingMethod;", "type", "Lcom/facebook/appevents/codeless/internal/EventBinding$ActionType;", "appVersion", "path", "", "Lcom/facebook/appevents/codeless/internal/PathComponent;", "parameters", "Lcom/facebook/appevents/codeless/internal/ParameterComponent;", "componentId", "pathType", "activityName", "(Ljava/lang/String;Lcom/facebook/appevents/codeless/internal/EventBinding$MappingMethod;Lcom/facebook/appevents/codeless/internal/EventBinding$ActionType;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getActivityName", "()Ljava/lang/String;", "getAppVersion", "getComponentId", "getEventName", "getMethod", "()Lcom/facebook/appevents/codeless/internal/EventBinding$MappingMethod;", "getPathType", "getType", "()Lcom/facebook/appevents/codeless/internal/EventBinding$ActionType;", "viewParameters", "getViewParameters", "()Ljava/util/List;", "viewPath", "getViewPath", "ActionType", "Companion", "MappingMethod", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class EventBinding {

    @NotNull
    public static final Companion Companion = null;

    @NotNull
    private final String activityName;

    @NotNull
    private final String appVersion;

    @NotNull
    private final String componentId;

    @NotNull
    private final String eventName;

    @NotNull
    private final MappingMethod method;

    @NotNull
    private final List<ParameterComponent> parameters;

    @NotNull
    private final List<PathComponent> path;

    @NotNull
    private final String pathType;

    @NotNull
    private final ActionType type;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/facebook/appevents/codeless/internal/EventBinding$ActionType;", "", "(Ljava/lang/String;I)V", "CLICK", "SELECTED", "TEXT_CHANGED", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final enum ActionType extends Enum<ActionType> {
        private static final /* synthetic */ ActionType[] $VALUES = null;
        public static final ActionType CLICK = null;
        public static final ActionType SELECTED = null;
        public static final ActionType TEXT_CHANGED = null;

        private static final /* synthetic */ ActionType[] $values() {
            return new ActionType[]{CLICK, SELECTED, TEXT_CHANGED};
        }

        static {
            CLICK = new ActionType("CLICK", 0);
            SELECTED = new ActionType("SELECTED", 1);
            TEXT_CHANGED = new ActionType("TEXT_CHANGED", 2);
            $VALUES = $values();
        }

        private ActionType(String r3, int r4) {
            super(r3, r4);
        }

        public static ActionType valueOf(String r3) {
            return (ActionType) Enum.valueOf(ActionType.class, r3);
        }

        public static ActionType[] values() {
            return (ActionType[]) $VALUES.clone();
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0007¨\u0006\u000b"}, d2 = {"Lcom/facebook/appevents/codeless/internal/EventBinding$Companion;", "", "()V", "getInstanceFromJson", "Lcom/facebook/appevents/codeless/internal/EventBinding;", "mapping", "Lorg/json/JSONObject;", "parseArray", "", "array", "Lorg/json/JSONArray;", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        @JvmStatic
        @NotNull
        public final EventBinding getInstanceFromJson(@NotNull JSONObject r14) throws JSONException, IllegalArgumentException {
            Intrinsics.h(r14, "mapping");
            String r3 = r14.getString("event_name");
            String r4 = r14.getString("method");
            Intrinsics.g(r4, "mapping.getString(\"method\")");
            Locale r5 = Locale.ENGLISH;
            Intrinsics.g(r5, ViewHierarchyConstants.ENGLISH);
            String r6 = r4.toUpperCase(r5);
            Intrinsics.g(r6, "this as java.lang.String).toUpperCase(locale)");
            MappingMethod r7 = MappingMethod.valueOf(r6);
            String r8 = r14.getString("event_type");
            Intrinsics.g(r8, "mapping.getString(\"event_type\")");
            Intrinsics.g(r5, ViewHierarchyConstants.ENGLISH);
            String r9 = r8.toUpperCase(r5);
            Intrinsics.g(r9, "this as java.lang.String).toUpperCase(locale)");
            ActionType r10 = ActionType.valueOf(r9);
            String r11 = r14.getString("app_version");
            JSONArray r12 = r14.getJSONArray("path");
            ArrayList r13 = new ArrayList();
            int r15 = r12.length();
            int r16 = 0;
        L3:
            if (r16 >= r15) goto L5;
            JSONObject r17 = r12.getJSONObject(r16);
            Intrinsics.g(r17, "jsonPath");
            r13.add(new PathComponent(r17));
            r16 = r16 + 1;
            goto L3
        L5:
            String r18 = r14.optString(Constants.EVENT_MAPPING_PATH_TYPE_KEY, Constants.PATH_TYPE_ABSOLUTE);
            JSONArray r19 = r14.optJSONArray("parameters");
            int r20 = 0;
            ArrayList r21 = new ArrayList();
            if (r19 == null) goto L10;
            int r22 = r19.length();
        L8:
            if (r20 >= r22) goto L10;
            JSONObject r110 = r19.getJSONObject(r20);
            Intrinsics.g(r110, "jsonParameter");
            r21.add(new ParameterComponent(r110));
            r20 = r20 + 1;
        L10:
            String r23 = r14.optString("component_id");
            String r111 = r14.optString("activity_name");
            Intrinsics.g(r3, "eventName");
            Intrinsics.g(r11, "appVersion");
            Intrinsics.g(r23, "componentId");
            Intrinsics.g(r18, "pathType");
            Intrinsics.g(r111, "activityName");
            return new EventBinding(r3, r7, r10, r11, r13, r21, r23, r18, r111);
        }

        @JvmStatic
        @NotNull
        public final List<EventBinding> parseArray(@Nullable JSONArray r6) {
            ArrayList r3 = new ArrayList();
            if (r6 != null) goto L10;
        L8:
            return r3;
        L10:
            int r4 = r6.length();     // Catch: Throwable -> L9
            int r5 = 0;
        L5:
            if (r5 >= r4) goto L8;
            JSONObject r7 = r6.getJSONObject(r5);     // Catch: Throwable -> L9
            Intrinsics.g(r7, "array.getJSONObject(i)");     // Catch: Throwable -> L9
            r3.add(getInstanceFromJson(r7));     // Catch: Throwable -> L9
            r5 = r5 + 1;
            goto L5
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/facebook/appevents/codeless/internal/EventBinding$MappingMethod;", "", "(Ljava/lang/String;I)V", "MANUAL", "INFERENCE", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final enum MappingMethod extends Enum<MappingMethod> {
        private static final /* synthetic */ MappingMethod[] $VALUES = null;
        public static final MappingMethod INFERENCE = null;
        public static final MappingMethod MANUAL = null;

        private static final /* synthetic */ MappingMethod[] $values() {
            return new MappingMethod[]{MANUAL, INFERENCE};
        }

        static {
            MANUAL = new MappingMethod("MANUAL", 0);
            INFERENCE = new MappingMethod("INFERENCE", 1);
            $VALUES = $values();
        }

        private MappingMethod(String r3, int r4) {
            super(r3, r4);
        }

        public static MappingMethod valueOf(String r3) {
            return (MappingMethod) Enum.valueOf(MappingMethod.class, r3);
        }

        public static MappingMethod[] values() {
            return (MappingMethod[]) $VALUES.clone();
        }
    }

    static {
        Companion = new Companion(null);
    }

    public EventBinding(@NotNull String r3, @NotNull MappingMethod r4, @NotNull ActionType r5, @NotNull String r6, @NotNull List<PathComponent> r7, @NotNull List<ParameterComponent> r8, @NotNull String r9, @NotNull String r10, @NotNull String r11) {
        Intrinsics.h(r3, "eventName");
        Intrinsics.h(r4, "method");
        Intrinsics.h(r5, "type");
        Intrinsics.h(r6, "appVersion");
        Intrinsics.h(r7, "path");
        Intrinsics.h(r8, "parameters");
        Intrinsics.h(r9, "componentId");
        Intrinsics.h(r10, "pathType");
        Intrinsics.h(r11, "activityName");
        this.eventName = r3;
        this.method = r4;
        this.type = r5;
        this.appVersion = r6;
        this.path = r7;
        this.parameters = r8;
        this.componentId = r9;
        this.pathType = r10;
        this.activityName = r11;
    }

    @JvmStatic
    @NotNull
    public static final EventBinding getInstanceFromJson(@NotNull JSONObject r3) throws JSONException, IllegalArgumentException {
        return Companion.getInstanceFromJson(r3);
    }

    @JvmStatic
    @NotNull
    public static final List<EventBinding> parseArray(@Nullable JSONArray r3) {
        return Companion.parseArray(r3);
    }

    @NotNull
    public final String getActivityName() {
        return this.activityName;
    }

    @NotNull
    public final String getAppVersion() {
        return this.appVersion;
    }

    @NotNull
    public final String getComponentId() {
        return this.componentId;
    }

    @NotNull
    public final String getEventName() {
        return this.eventName;
    }

    @NotNull
    public final MappingMethod getMethod() {
        return this.method;
    }

    @NotNull
    public final String getPathType() {
        return this.pathType;
    }

    @NotNull
    public final ActionType getType() {
        return this.type;
    }

    @NotNull
    public final List<ParameterComponent> getViewParameters() {
        List<ParameterComponent> r3 = Collections.unmodifiableList(this.parameters);
        Intrinsics.g(r3, "unmodifiableList(parameters)");
        return r3;
    }

    @NotNull
    public final List<PathComponent> getViewPath() {
        List<PathComponent> r3 = Collections.unmodifiableList(this.path);
        Intrinsics.g(r3, "unmodifiableList(path)");
        return r3;
    }
}
