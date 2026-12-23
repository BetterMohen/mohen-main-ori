package com.downloader.database;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface DbHelper {
    void clear();

    DownloadModel find(int id);

    List<DownloadModel> getUnwantedModels(int days);

    void insert(DownloadModel model);

    void remove(int id);

    void update(DownloadModel model);

    void updateProgress(int id, long downloadedBytes, long lastModifiedAt);
}
