package com.downloader.database;

/* JADX INFO: loaded from: classes.dex */
public class DownloadModel {
    static final String DIR_PATH = "dir_path";
    static final String DOWNLOADED_BYTES = "downloaded_bytes";
    static final String ETAG = "etag";
    static final String FILE_NAME = "file_name";

    /* JADX INFO: renamed from: ID */
    static final String f57ID = "id";
    static final String LAST_MODIFIED_AT = "last_modified_at";
    static final String TOTAL_BYTES = "total_bytes";
    static final String URL = "url";
    private String dirPath;
    private long downloadedBytes;
    private String eTag;
    private String fileName;

    /* JADX INFO: renamed from: id */
    private int f58id;
    private long lastModifiedAt;
    private long totalBytes;
    private String url;

    public int getId() {
        return this.f58id;
    }

    public void setId(int id) {
        this.f58id = id;
    }

    public String getUrl() {
        return this.url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getETag() {
        return this.eTag;
    }

    public void setETag(String eTag) {
        this.eTag = eTag;
    }

    public String getDirPath() {
        return this.dirPath;
    }

    public void setDirPath(String dirPath) {
        this.dirPath = dirPath;
    }

    public String getFileName() {
        return this.fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public long getTotalBytes() {
        return this.totalBytes;
    }

    public void setTotalBytes(long totalBytes) {
        this.totalBytes = totalBytes;
    }

    public long getDownloadedBytes() {
        return this.downloadedBytes;
    }

    public void setDownloadedBytes(long downloadedBytes) {
        this.downloadedBytes = downloadedBytes;
    }

    public long getLastModifiedAt() {
        return this.lastModifiedAt;
    }

    public void setLastModifiedAt(long lastModifiedAt) {
        this.lastModifiedAt = lastModifiedAt;
    }
}
