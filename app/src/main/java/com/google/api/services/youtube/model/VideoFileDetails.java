package com.google.api.services.youtube.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.json.JsonString;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Key;
import java.math.BigInteger;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class VideoFileDetails extends GenericJson {

    @Key
    private List<VideoFileDetailsAudioStream> audioStreams;

    @JsonString
    @Key
    private BigInteger bitrateBps;

    @Key
    private String container;

    @Key
    private String creationTime;

    @JsonString
    @Key
    private BigInteger durationMs;

    @Key
    private String fileName;

    @JsonString
    @Key
    private BigInteger fileSize;

    @Key
    private String fileType;

    @Key
    private List<VideoFileDetailsVideoStream> videoStreams;

    public VideoFileDetails() {
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public /* bridge */ /* synthetic */ GenericJson clone() {
        return clone();
    }

    public List<VideoFileDetailsAudioStream> getAudioStreams() {
        return this.audioStreams;
    }

    public BigInteger getBitrateBps() {
        return this.bitrateBps;
    }

    public String getContainer() {
        return this.container;
    }

    public String getCreationTime() {
        return this.creationTime;
    }

    public BigInteger getDurationMs() {
        return this.durationMs;
    }

    public String getFileName() {
        return this.fileName;
    }

    public BigInteger getFileSize() {
        return this.fileSize;
    }

    public String getFileType() {
        return this.fileType;
    }

    public List<VideoFileDetailsVideoStream> getVideoStreams() {
        return this.videoStreams;
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData
    public /* bridge */ /* synthetic */ GenericJson set(String r3, Object r4) {
        return set(r3, r4);
    }

    public VideoFileDetails setAudioStreams(List<VideoFileDetailsAudioStream> r3) {
        this.audioStreams = r3;
        return this;
    }

    public VideoFileDetails setBitrateBps(BigInteger r3) {
        this.bitrateBps = r3;
        return this;
    }

    public VideoFileDetails setContainer(String r3) {
        this.container = r3;
        return this;
    }

    public VideoFileDetails setCreationTime(String r3) {
        this.creationTime = r3;
        return this;
    }

    public VideoFileDetails setDurationMs(BigInteger r3) {
        this.durationMs = r3;
        return this;
    }

    public VideoFileDetails setFileName(String r3) {
        this.fileName = r3;
        return this;
    }

    public VideoFileDetails setFileSize(BigInteger r3) {
        this.fileSize = r3;
        return this;
    }

    public VideoFileDetails setFileType(String r3) {
        this.fileType = r3;
        return this;
    }

    public VideoFileDetails setVideoStreams(List<VideoFileDetailsVideoStream> r3) {
        this.videoStreams = r3;
        return this;
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public /* bridge */ /* synthetic */ GenericData clone() {
        return clone();
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData
    public /* bridge */ /* synthetic */ GenericData set(String r3, Object r4) {
        return set(r3, r4);
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        return clone();
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData
    public VideoFileDetails set(String r3, Object r4) {
        return (VideoFileDetails) super.set(r3, r4);
    }

    @Override // com.google.api.client.json.GenericJson, com.google.api.client.util.GenericData, java.util.AbstractMap
    public VideoFileDetails clone() {
        return (VideoFileDetails) super.clone();
    }
}
