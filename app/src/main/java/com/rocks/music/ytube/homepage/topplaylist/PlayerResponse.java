package com.rocks.music.ytube.homepage.topplaylist;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class PlayerResponse {

    @SerializedName("data")
    @Expose
    private List<DataPlayer> playerList;

    @SerializedName(PglCryptUtils.KEY_MESSAGE)
    @Expose
    private String response;

    @SerializedName("status")
    @Expose
    private int status;

    public PlayerResponse() {
    }

    public List<DataPlayer> getPlayerList() {
        return this.playerList;
    }

    public String getResponse() {
        return this.response;
    }

    public int getStatus() {
        return this.status;
    }

    public void setPlayerList(List<DataPlayer> r3) {
        this.playerList = r3;
    }

    public void setResponse(String r3) {
        this.response = r3;
    }

    public void setStatus(int r3) {
        this.status = r3;
    }
}
