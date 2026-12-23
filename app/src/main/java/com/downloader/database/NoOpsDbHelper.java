package com.downloader.database;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class NoOpsDbHelper implements DbHelper {
    @Override // com.downloader.database.DbHelper
    public void clear() {
    }

    @Override // com.downloader.database.DbHelper
    public DownloadModel find(int id) {
        return null;
    }

    @Override // com.downloader.database.DbHelper
    public List<DownloadModel> getUnwantedModels(int days) {
        return null;
    }

    @Override // com.downloader.database.DbHelper
    public void insert(DownloadModel model) {
    }

    @Override // com.downloader.database.DbHelper
    public void remove(int id) {
    }

    @Override // com.downloader.database.DbHelper
    public void update(DownloadModel model) {
    }

    @Override // com.downloader.database.DbHelper
    public void updateProgress(int id, long downloadedBytes, long lastModifiedAt) {
    }
}
