package com.bykv.vk.openvk.preload.geckox.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class CheckRequestBodyModel {
    private Common common;
    private Map<String, Map<String, Object>> custom;
    private Map<String, List<ChannelInfo>> deployment;
    private Map<String, Object> deployments;
    private Map<String, Map<String, LocalChannel>> local;

    public static class Channel {
        String channelName;
        public String localVersion;

        public Channel(String r3) {
            this.channelName = r3;
        }

        public JSONObject toJson() {
            JSONObject r3 = new JSONObject();     // Catch: Throwable -> L4
            r3.put("c", this.channelName);     // Catch: Throwable -> L4
            r3.put("l_v", this.localVersion);     // Catch: Throwable -> L4
            return r3;
        L4:
            return null;
        }
    }

    public static class ChannelInfo {
        private String channel;
        private long localVersion;

        public ChannelInfo(String r3, long r4) {
            this.channel = r3;
            this.localVersion = r4;
        }

        public JSONObject toJson() {
            JSONObject r3 = new JSONObject();     // Catch: Throwable -> L4
            r3.put("channel", this.channel);     // Catch: Throwable -> L4
            r3.put("local_version", this.localVersion);     // Catch: Throwable -> L4
            return r3;
        L4:
            return null;
        }
    }

    public static class Channels {
        public List<Channel> channels;

        public Channels() {
            this.channels = new ArrayList();
        }

        public JSONObject toJson() {
            JSONObject r3 = new JSONObject();
            if (this.channels == null) goto L10;
            JSONArray r4 = new JSONArray();     // Catch: Throwable -> L11
            int r5 = 0;
        L7:
            if (r5 >= this.channels.size()) goto L9;
            r4.put(this.channels.get(r5).toJson());     // Catch: Throwable -> L11
            r5 = r5 + 1;     // Catch: Throwable -> L11
            goto L7
        L9:
            r3.put("channels", r4);     // Catch: Throwable -> L11
        L10:
            return r3;
        }
    }

    public static class Group {
        public String groupName;
        public List<TargetChannel> targetChannels;

        public Group() {
        }

        public JSONObject toJson() {
            JSONObject r3 = new JSONObject();     // Catch: Throwable -> L13
            List<TargetChannel> r4 = this.targetChannels;     // Catch: Throwable -> L13
            if (r4 != null) goto L5;
        L11:
            r3.put("group_name", this.groupName);     // Catch: Throwable -> L13
            return r3;
        L5:
            if (r4.isEmpty() == true) goto L11;
            JSONArray r5 = new JSONArray();     // Catch: Throwable -> L13
            int r6 = 0;
        L8:
            if (r6 >= this.targetChannels.size()) goto L10;
            r5.put(this.targetChannels.get(r6).toJson());     // Catch: Throwable -> L13
            r6 = r6 + 1;     // Catch: Throwable -> L13
            goto L8
        L10:
            r3.put("target_channels", r5);     // Catch: Throwable -> L13
        L13:
            return null;
        }
    }

    public static final enum GroupType extends Enum<GroupType> {
        private static final /* synthetic */ GroupType[] $VALUES = null;
        public static final GroupType HIGHPRIORITY = null;
        public static final GroupType NORMAL = null;
        private String value;

        static {
            GroupType r3 = new GroupType("NORMAL", 0, "normal");
            NORMAL = r3;
            GroupType r4 = new GroupType("HIGHPRIORITY", 1, "high_priority");
            HIGHPRIORITY = r4;
            $VALUES = new GroupType[]{r3, r4};
        }

        private GroupType(String r3, int r4, String r5) {
            super(r3, r4);
            this.value = r5;
        }

        public static GroupType valueOf(String r3) {
            return (GroupType) Enum.valueOf(GroupType.class, r3);
        }

        public static GroupType[] values() {
            return (GroupType[]) $VALUES.clone();
        }

        public final String getValue() {
            return this.value;
        }
    }

    public static class LocalChannel {
        public Long localVersion;

        public LocalChannel() {
        }

        public JSONObject toJson() {
            JSONObject r3 = new JSONObject();     // Catch: Throwable -> L4
            r3.put("l_v", this.localVersion);     // Catch: Throwable -> L4
            return r3;
        L4:
            return null;
        }
    }

    public static class ProcessorParams {
        public String domain;

        public ProcessorParams() {
        }
    }

    public static class TargetChannel {
        public String channelName;
        public Long targetVersion;

        public TargetChannel() {
        }

        public JSONObject toJson() {
            JSONObject r3 = new JSONObject();     // Catch: Throwable -> L4
            r3.put("c", this.channelName);     // Catch: Throwable -> L4
            r3.put("t_v", this.targetVersion);     // Catch: Throwable -> L4
            return r3;
        L4:
            return null;
        }

        public TargetChannel(String r3) {
            this.channelName = r3;
        }

        public TargetChannel(String r3, Long r4) {
            this.channelName = r3;
            this.targetVersion = r4;
        }
    }

    public CheckRequestBodyModel() {
    }

    public void putChannelInfo(String r3, List<ChannelInfo> r4) {
        if (this.deployment != null) goto L5;
        this.deployment = new HashMap();
    L5:
        this.deployment.put(r3, r4);
    }

    public void setCommon(Common r3) {
        this.common = r3;
    }

    public void setCustom(Map<String, Map<String, Object>> r3) {
        this.custom = r3;
    }

    public void setDeployments(Map<String, Object> r3) {
        this.deployments = r3;
    }

    public void setLocal(Map<String, Map<String, LocalChannel>> r3) {
        this.local = r3;
    }

    public String toJson() {
        JSONObject r3 = new JSONObject();     // Catch: Throwable -> L74
        Common r4 = this.common;     // Catch: Throwable -> L74
        if (r4 == null) goto L5;
        r3.put("common", r4.toJson());     // Catch: Throwable -> L74
    L5:
        Map<String, List<ChannelInfo>> r5 = this.deployment;     // Catch: Throwable -> L74
        if (r5 != null) goto L8;
    L20:
        Map<String, Object> r6 = this.deployments;     // Catch: Throwable -> L74
        if (r6 != null) goto L23;
    L36:
        Map<String, Map<String, LocalChannel>> r7 = this.local;     // Catch: Throwable -> L74
        if (r7 != null) goto L39;
    L53:
        Map<String, Map<String, Object>> r8 = this.custom;     // Catch: Throwable -> L74
        if (r8 != null) goto L56;
    L72:
        return r3.toString();
    L56:
        if (r8.isEmpty() == true) goto L72;
        JSONObject r9 = new JSONObject();     // Catch: Throwable -> L74
        Iterator<Map.Entry<String, Map<String, Object>>> r10 = this.custom.entrySet().iterator();     // Catch: Throwable -> L74
    L59:
        if (r10.hasNext() == false) goto L71;
        Map.Entry<String, Map<String, Object>> r11 = r10.next();     // Catch: Throwable -> L74
        String r12 = r11.getKey();     // Catch: Throwable -> L74
        Map<String, Object> r13 = r11.getValue();     // Catch: Throwable -> L74
        if (r13 == null) goto L59;
        if (r13.isEmpty() == true) goto L59;
        JSONObject r14 = new JSONObject();     // Catch: Throwable -> L74
        Iterator<Map.Entry<String, Object>> r15 = r13.entrySet().iterator();     // Catch: Throwable -> L74
    L66:
        if (r15.hasNext() == false) goto L70;
        Map.Entry<String, Object> r16 = r15.next();     // Catch: Throwable -> L74
        Object r17 = r16.getValue();     // Catch: Throwable -> L74
        if ((r17 instanceof String) == false) goto L66;
        r14.put(r16.getKey(), r17);     // Catch: Throwable -> L74
        goto L66
    L70:
        r9.put(r12, r14);     // Catch: Throwable -> L74
        goto L59
    L71:
        r3.put("custom", r9);     // Catch: Throwable -> L74
        goto L72
    L39:
        if (r7.isEmpty() == true) goto L53;
        JSONObject r18 = new JSONObject();     // Catch: Throwable -> L74
        Iterator<Map.Entry<String, Map<String, LocalChannel>>> r19 = this.local.entrySet().iterator();     // Catch: Throwable -> L74
    L42:
        if (r19.hasNext() == false) goto L52;
        Map.Entry<String, Map<String, LocalChannel>> r20 = r19.next();     // Catch: Throwable -> L74
        String r21 = r20.getKey();     // Catch: Throwable -> L74
        Map<String, LocalChannel> r22 = r20.getValue();     // Catch: Throwable -> L74
        if (r22 == null) goto L42;
        if (r22.isEmpty() == true) goto L42;
        JSONObject r23 = new JSONObject();     // Catch: Throwable -> L74
        Iterator<Map.Entry<String, LocalChannel>> r24 = r22.entrySet().iterator();     // Catch: Throwable -> L74
    L49:
        if (r24.hasNext() == false) goto L51;
        Map.Entry<String, LocalChannel> r25 = r24.next();     // Catch: Throwable -> L74
        r23.put(r25.getKey(), r25.getValue().toJson());     // Catch: Throwable -> L74
        goto L49
    L51:
        r18.put(r21, r23);     // Catch: Throwable -> L74
        goto L42
    L52:
        r3.put("local", r18);     // Catch: Throwable -> L74
        goto L53
    L23:
        if (r6.isEmpty() == true) goto L36;
        JSONObject r26 = new JSONObject();     // Catch: Throwable -> L74
        Iterator<Map.Entry<String, Object>> r27 = this.deployments.entrySet().iterator();     // Catch: Throwable -> L74
    L26:
        if (r27.hasNext() == false) goto L35;
        Map.Entry<String, Object> r28 = r27.next();     // Catch: Throwable -> L74
        Object r29 = r28.getValue();     // Catch: Throwable -> L74
        if (r29 == null) goto L26;
        if ((r29 instanceof Channels) == true) goto L31;
        if ((r29 instanceof Group) == false) goto L26;
        r26.put(r28.getKey(), ((Group) r29).toJson());     // Catch: Throwable -> L74
        goto L26
    L31:
        r26.put(r28.getKey(), ((Channels) r29).toJson());     // Catch: Throwable -> L74
        goto L26
    L35:
        r3.put("deployments", r26);     // Catch: Throwable -> L74
        goto L36
    L8:
        if (r5.isEmpty() == true) goto L20;
        JSONObject r30 = new JSONObject();     // Catch: Throwable -> L74
        Iterator<Map.Entry<String, List<ChannelInfo>>> r31 = this.deployment.entrySet().iterator();     // Catch: Throwable -> L74
    L11:
        if (r31.hasNext() == false) goto L19;
        Map.Entry<String, List<ChannelInfo>> r32 = r31.next();     // Catch: Throwable -> L74
        JSONArray r33 = new JSONArray();     // Catch: Throwable -> L74
        Iterator<ChannelInfo> r34 = r32.getValue().iterator();     // Catch: Throwable -> L74
    L14:
        if (r34.hasNext() == false) goto L18;
        JSONObject r35 = r34.next().toJson();     // Catch: Throwable -> L74
        if (r35 == null) goto L14;
        r33.put(r35);     // Catch: Throwable -> L74
        goto L14
    L18:
        r30.put(r32.getKey(), r33);     // Catch: Throwable -> L74
        goto L11
    L19:
        r3.put("deployment", r30);     // Catch: Throwable -> L74
    L74:
        return null;
    }
}
