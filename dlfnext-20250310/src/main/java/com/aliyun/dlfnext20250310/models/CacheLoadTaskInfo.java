// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dlfnext20250310.models;

import com.aliyun.tea.*;

public class CacheLoadTaskInfo extends TeaModel {
    @NameInMap("catalogId")
    public String catalogId;

    @NameInMap("completedFiles")
    public Long completedFiles;

    @NameInMap("database")
    public String database;

    @NameInMap("enumeratedFiles")
    public Long enumeratedFiles;

    @NameInMap("enumerationDone")
    public Boolean enumerationDone;

    @NameInMap("extraOptions")
    public java.util.Map<String, String> extraOptions;

    @NameInMap("failedFiles")
    public Long failedFiles;

    @NameInMap("lastError")
    public String lastError;

    @NameInMap("loadedBytes")
    public Long loadedBytes;

    @NameInMap("path")
    public String path;

    @NameInMap("startedAt")
    public Long startedAt;

    @NameInMap("status")
    public String status;

    @NameInMap("table")
    public String table;

    @NameInMap("taskId")
    public String taskId;

    @NameInMap("taskUpdatedAt")
    public Long taskUpdatedAt;

    @NameInMap("totalBytes")
    public Long totalBytes;

    @NameInMap("totalFiles")
    public Long totalFiles;

    public static CacheLoadTaskInfo build(java.util.Map<String, ?> map) throws Exception {
        CacheLoadTaskInfo self = new CacheLoadTaskInfo();
        return TeaModel.build(map, self);
    }

    public CacheLoadTaskInfo setCatalogId(String catalogId) {
        this.catalogId = catalogId;
        return this;
    }
    public String getCatalogId() {
        return this.catalogId;
    }

    public CacheLoadTaskInfo setCompletedFiles(Long completedFiles) {
        this.completedFiles = completedFiles;
        return this;
    }
    public Long getCompletedFiles() {
        return this.completedFiles;
    }

    public CacheLoadTaskInfo setDatabase(String database) {
        this.database = database;
        return this;
    }
    public String getDatabase() {
        return this.database;
    }

    public CacheLoadTaskInfo setEnumeratedFiles(Long enumeratedFiles) {
        this.enumeratedFiles = enumeratedFiles;
        return this;
    }
    public Long getEnumeratedFiles() {
        return this.enumeratedFiles;
    }

    public CacheLoadTaskInfo setEnumerationDone(Boolean enumerationDone) {
        this.enumerationDone = enumerationDone;
        return this;
    }
    public Boolean getEnumerationDone() {
        return this.enumerationDone;
    }

    public CacheLoadTaskInfo setExtraOptions(java.util.Map<String, String> extraOptions) {
        this.extraOptions = extraOptions;
        return this;
    }
    public java.util.Map<String, String> getExtraOptions() {
        return this.extraOptions;
    }

    public CacheLoadTaskInfo setFailedFiles(Long failedFiles) {
        this.failedFiles = failedFiles;
        return this;
    }
    public Long getFailedFiles() {
        return this.failedFiles;
    }

    public CacheLoadTaskInfo setLastError(String lastError) {
        this.lastError = lastError;
        return this;
    }
    public String getLastError() {
        return this.lastError;
    }

    public CacheLoadTaskInfo setLoadedBytes(Long loadedBytes) {
        this.loadedBytes = loadedBytes;
        return this;
    }
    public Long getLoadedBytes() {
        return this.loadedBytes;
    }

    public CacheLoadTaskInfo setPath(String path) {
        this.path = path;
        return this;
    }
    public String getPath() {
        return this.path;
    }

    public CacheLoadTaskInfo setStartedAt(Long startedAt) {
        this.startedAt = startedAt;
        return this;
    }
    public Long getStartedAt() {
        return this.startedAt;
    }

    public CacheLoadTaskInfo setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public CacheLoadTaskInfo setTable(String table) {
        this.table = table;
        return this;
    }
    public String getTable() {
        return this.table;
    }

    public CacheLoadTaskInfo setTaskId(String taskId) {
        this.taskId = taskId;
        return this;
    }
    public String getTaskId() {
        return this.taskId;
    }

    public CacheLoadTaskInfo setTaskUpdatedAt(Long taskUpdatedAt) {
        this.taskUpdatedAt = taskUpdatedAt;
        return this;
    }
    public Long getTaskUpdatedAt() {
        return this.taskUpdatedAt;
    }

    public CacheLoadTaskInfo setTotalBytes(Long totalBytes) {
        this.totalBytes = totalBytes;
        return this;
    }
    public Long getTotalBytes() {
        return this.totalBytes;
    }

    public CacheLoadTaskInfo setTotalFiles(Long totalFiles) {
        this.totalFiles = totalFiles;
        return this;
    }
    public Long getTotalFiles() {
        return this.totalFiles;
    }

}
