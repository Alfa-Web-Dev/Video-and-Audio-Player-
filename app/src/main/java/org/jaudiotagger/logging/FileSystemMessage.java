package org.jaudiotagger.logging;

/* JADX INFO: loaded from: classes7.dex */
public final enum FileSystemMessage extends Enum<FileSystemMessage> {
    private static final /* synthetic */ FileSystemMessage[] $VALUES = null;
    public static final FileSystemMessage ACCESS_IS_DENIED = null;
    public static final FileSystemMessage PERMISSION_DENIED = null;
    String msg;

    static {
        FileSystemMessage r3 = new FileSystemMessage("ACCESS_IS_DENIED", 0, "Access is denied");
        ACCESS_IS_DENIED = r3;
        FileSystemMessage r4 = new FileSystemMessage("PERMISSION_DENIED", 1, "Permission denied");
        PERMISSION_DENIED = r4;
        $VALUES = new FileSystemMessage[]{r3, r4};
    }

    private FileSystemMessage(String r3, int r4, String r5) {
        super(r3, r4);
        this.msg = r5;
    }

    public static FileSystemMessage valueOf(String r3) {
        return (FileSystemMessage) Enum.valueOf(FileSystemMessage.class, r3);
    }

    public static FileSystemMessage[] values() {
        return (FileSystemMessage[]) $VALUES.clone();
    }

    public String getMsg() {
        return this.msg;
    }
}
