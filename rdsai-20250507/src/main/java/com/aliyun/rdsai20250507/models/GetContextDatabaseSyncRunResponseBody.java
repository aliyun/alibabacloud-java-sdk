// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rdsai20250507.models;

import com.aliyun.tea.*;

public class GetContextDatabaseSyncRunResponseBody extends TeaModel {
    /**
     * <p>The error code.</p>
     * 
     * <strong>example:</strong>
     * <p>Sample value</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The returned data.</p>
     */
    @NameInMap("Data")
    public GetContextDatabaseSyncRunResponseBodyData data;

    /**
     * <p>The HTTP status code.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("HttpStatusCode")
    public Long httpStatusCode;

    /**
     * <p>The message.</p>
     * 
     * <strong>example:</strong>
     * <p>Sample value</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>id-001</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static GetContextDatabaseSyncRunResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetContextDatabaseSyncRunResponseBody self = new GetContextDatabaseSyncRunResponseBody();
        return TeaModel.build(map, self);
    }

    public GetContextDatabaseSyncRunResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetContextDatabaseSyncRunResponseBody setData(GetContextDatabaseSyncRunResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetContextDatabaseSyncRunResponseBodyData getData() {
        return this.data;
    }

    public GetContextDatabaseSyncRunResponseBody setHttpStatusCode(Long httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Long getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public GetContextDatabaseSyncRunResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetContextDatabaseSyncRunResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetContextDatabaseSyncRunResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetContextDatabaseSyncRunResponseBodyDataSummaryNodes extends TeaModel {
        /**
         * <p>The number of node operations that were written and confirmed by read-back during this run, including creating folders, creating or binding documents, and updating node names or locations.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("Applied")
        public Integer applied;

        /**
         * <p>The number of nodes that failed to synchronize because target-side validation failed or writes were rejected. Each node is counted only once. For specific reasons, see the run details.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Blocked")
        public Integer blocked;

        /**
         * <p>The number of nodes whose names or locations on the target side are inconsistent with the source side, and for which user modifications are retained according to the conflict policy.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("Conflicts")
        public Integer conflicts;

        /**
         * <p>The number of documents that are confirmed deleted on the source side, for which deletion has been initiated on the target side and is pending completion.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("DeletePending")
        public Integer deletePending;

        /**
         * <p>The number of folders that are confirmed deleted on the source side and have been deleted and confirmed non-existent on the target side.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("Deleted")
        public Integer deleted;

        /**
         * <p>The number of source directory nodes observed during this run, deduplicated by source node keys.</p>
         * 
         * <strong>example:</strong>
         * <p>12</p>
         */
        @NameInMap("Observed")
        public Integer observed;

        /**
         * <p>The number of nodes that are confirmed deleted on the source side but retained on the target side according to the keep policy.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("Retained")
        public Integer retained;

        /**
         * <p>Indicates whether the source directory was fully scanned during this run. If this value is false, deletions on the source side are not processed. The related judgments are deferred to the next full scan run, and the run status is partial.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("ScanComplete")
        public Boolean scanComplete;

        /**
         * <p>The number of source nodes whose corresponding nodes no longer exist on the target side, usually because they were manually deleted by users. These nodes are not automatically rebuilt.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("TargetAbsent")
        public Integer targetAbsent;

        public static GetContextDatabaseSyncRunResponseBodyDataSummaryNodes build(java.util.Map<String, ?> map) throws Exception {
            GetContextDatabaseSyncRunResponseBodyDataSummaryNodes self = new GetContextDatabaseSyncRunResponseBodyDataSummaryNodes();
            return TeaModel.build(map, self);
        }

        public GetContextDatabaseSyncRunResponseBodyDataSummaryNodes setApplied(Integer applied) {
            this.applied = applied;
            return this;
        }
        public Integer getApplied() {
            return this.applied;
        }

        public GetContextDatabaseSyncRunResponseBodyDataSummaryNodes setBlocked(Integer blocked) {
            this.blocked = blocked;
            return this;
        }
        public Integer getBlocked() {
            return this.blocked;
        }

        public GetContextDatabaseSyncRunResponseBodyDataSummaryNodes setConflicts(Integer conflicts) {
            this.conflicts = conflicts;
            return this;
        }
        public Integer getConflicts() {
            return this.conflicts;
        }

        public GetContextDatabaseSyncRunResponseBodyDataSummaryNodes setDeletePending(Integer deletePending) {
            this.deletePending = deletePending;
            return this;
        }
        public Integer getDeletePending() {
            return this.deletePending;
        }

        public GetContextDatabaseSyncRunResponseBodyDataSummaryNodes setDeleted(Integer deleted) {
            this.deleted = deleted;
            return this;
        }
        public Integer getDeleted() {
            return this.deleted;
        }

        public GetContextDatabaseSyncRunResponseBodyDataSummaryNodes setObserved(Integer observed) {
            this.observed = observed;
            return this;
        }
        public Integer getObserved() {
            return this.observed;
        }

        public GetContextDatabaseSyncRunResponseBodyDataSummaryNodes setRetained(Integer retained) {
            this.retained = retained;
            return this;
        }
        public Integer getRetained() {
            return this.retained;
        }

        public GetContextDatabaseSyncRunResponseBodyDataSummaryNodes setScanComplete(Boolean scanComplete) {
            this.scanComplete = scanComplete;
            return this;
        }
        public Boolean getScanComplete() {
            return this.scanComplete;
        }

        public GetContextDatabaseSyncRunResponseBodyDataSummaryNodes setTargetAbsent(Integer targetAbsent) {
            this.targetAbsent = targetAbsent;
            return this;
        }
        public Integer getTargetAbsent() {
            return this.targetAbsent;
        }

    }

    public static class GetContextDatabaseSyncRunResponseBodyDataSummary extends TeaModel {
        /**
         * <p>The number of cancelled items.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("Cancelled")
        public Integer cancelled;

        /**
         * <p>The number of deferred items.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("Deferred")
        public Integer deferred;

        /**
         * <p>The number of failed items.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("Failed")
        public Integer failed;

        /**
         * <p>The number of items with updated metadata.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("MetadataUpdated")
        public Integer metadataUpdated;

        /**
         * <p>The summary statistics of source directory node synchronization. This field is returned only when the job is configured with structureMode=source-tree or sourceDeletion=delete-confirmed.</p>
         */
        @NameInMap("Nodes")
        public GetContextDatabaseSyncRunResponseBodyDataSummaryNodes nodes;

        /**
         * <p>The number of items being processed.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Processing")
        public Integer processing;

        /**
         * <p>The number of skipped items.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Skipped")
        public Integer skipped;

        /**
         * <p>The number of unchanged items.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("Unchanged")
        public Integer unchanged;

        /**
         * <p>The number of accepted items.</p>
         * 
         * <strong>example:</strong>
         * <p>12</p>
         */
        @NameInMap("UploadAccepted")
        public Integer uploadAccepted;

        /**
         * <p>The number of uploaded items.</p>
         * 
         * <strong>example:</strong>
         * <p>12</p>
         */
        @NameInMap("Uploaded")
        public Integer uploaded;

        public static GetContextDatabaseSyncRunResponseBodyDataSummary build(java.util.Map<String, ?> map) throws Exception {
            GetContextDatabaseSyncRunResponseBodyDataSummary self = new GetContextDatabaseSyncRunResponseBodyDataSummary();
            return TeaModel.build(map, self);
        }

        public GetContextDatabaseSyncRunResponseBodyDataSummary setCancelled(Integer cancelled) {
            this.cancelled = cancelled;
            return this;
        }
        public Integer getCancelled() {
            return this.cancelled;
        }

        public GetContextDatabaseSyncRunResponseBodyDataSummary setDeferred(Integer deferred) {
            this.deferred = deferred;
            return this;
        }
        public Integer getDeferred() {
            return this.deferred;
        }

        public GetContextDatabaseSyncRunResponseBodyDataSummary setFailed(Integer failed) {
            this.failed = failed;
            return this;
        }
        public Integer getFailed() {
            return this.failed;
        }

        public GetContextDatabaseSyncRunResponseBodyDataSummary setMetadataUpdated(Integer metadataUpdated) {
            this.metadataUpdated = metadataUpdated;
            return this;
        }
        public Integer getMetadataUpdated() {
            return this.metadataUpdated;
        }

        public GetContextDatabaseSyncRunResponseBodyDataSummary setNodes(GetContextDatabaseSyncRunResponseBodyDataSummaryNodes nodes) {
            this.nodes = nodes;
            return this;
        }
        public GetContextDatabaseSyncRunResponseBodyDataSummaryNodes getNodes() {
            return this.nodes;
        }

        public GetContextDatabaseSyncRunResponseBodyDataSummary setProcessing(Integer processing) {
            this.processing = processing;
            return this;
        }
        public Integer getProcessing() {
            return this.processing;
        }

        public GetContextDatabaseSyncRunResponseBodyDataSummary setSkipped(Integer skipped) {
            this.skipped = skipped;
            return this;
        }
        public Integer getSkipped() {
            return this.skipped;
        }

        public GetContextDatabaseSyncRunResponseBodyDataSummary setUnchanged(Integer unchanged) {
            this.unchanged = unchanged;
            return this;
        }
        public Integer getUnchanged() {
            return this.unchanged;
        }

        public GetContextDatabaseSyncRunResponseBodyDataSummary setUploadAccepted(Integer uploadAccepted) {
            this.uploadAccepted = uploadAccepted;
            return this;
        }
        public Integer getUploadAccepted() {
            return this.uploadAccepted;
        }

        public GetContextDatabaseSyncRunResponseBodyDataSummary setUploaded(Integer uploaded) {
            this.uploaded = uploaded;
            return this;
        }
        public Integer getUploaded() {
            return this.uploaded;
        }

    }

    public static class GetContextDatabaseSyncRunResponseBodyData extends TeaModel {
        /**
         * <p>The number of attempts.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Attempt")
        public Integer attempt;

        /**
         * <p>The time when the cancellation was requested.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09-23T10:00:00+08:00</p>
         */
        @NameInMap("CancelRequestedAt")
        public String cancelRequestedAt;

        /**
         * <p>Indicates whether the run is a dry run.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("DryRun")
        public Boolean dryRun;

        /**
         * <p>The end time.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09-23T10:00:00+08:00</p>
         */
        @NameInMap("FinishedAt")
        public String finishedAt;

        /**
         * <p>Indicates whether this run is a forced resynchronization. Runs created before the forced resynchronization feature was released return false.</p>
         */
        @NameInMap("Force")
        public Boolean force;

        /**
         * <p>The configuration version number of the import job.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("JobConfigVersion")
        public Integer jobConfigVersion;

        /**
         * <p>The job ID, which is a system-generated UUID.</p>
         * 
         * <strong>example:</strong>
         * <p>550e8400-e29b-41d4-a716-446655440000</p>
         */
        @NameInMap("JobId")
        public String jobId;

        /**
         * <p>The name of the import job.</p>
         * 
         * <strong>example:</strong>
         * <p>R&amp;D team document import</p>
         */
        @NameInMap("JobName")
        public String jobName;

        /**
         * <p>The ID of the destination knowledge base.</p>
         * 
         * <strong>example:</strong>
         * <p>kb-as1llqmkol****</p>
         */
        @NameInMap("KnowledgeBaseId")
        public String knowledgeBaseId;

        /**
         * <p>The latest error message.</p>
         * 
         * <strong>example:</strong>
         * <p>The data source authorization has expired</p>
         */
        @NameInMap("LastError")
        public String lastError;

        /**
         * <p>The plugin reference.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="mailto:dingtalk@1.0.0">dingtalk@1.0.0</a></p>
         */
        @NameInMap("PluginRef")
        public String pluginRef;

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>1B2C3D4E-5F6A-4B7C-8D9E-0F1A2B3C4D5E</p>
         */
        @NameInMap("RequestId")
        public String requestId;

        /**
         * <p>The run ID, which is a system-generated UUID.</p>
         * 
         * <strong>example:</strong>
         * <p>550e8400-e29b-41d4-a716-446655440000</p>
         */
        @NameInMap("RunId")
        public String runId;

        /**
         * <p>The scheduled run time.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09-23T10:00:00+08:00</p>
         */
        @NameInMap("ScheduledAt")
        public String scheduledAt;

        /**
         * <p>The start time.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09-23T10:00:00+08:00</p>
         */
        @NameInMap("StartedAt")
        public String startedAt;

        /**
         * <p>The run status. Valid values: queued, running, cancelling, succeeded, partial, failed, cancelled, skipped, and dead.</p>
         * 
         * <strong>example:</strong>
         * <p>running</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The summary of the run results.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;uploaded&quot;:12,&quot;unchanged&quot;:3,&quot;skipped&quot;:1,&quot;deferred&quot;:0,&quot;failed&quot;:0,&quot;processing&quot;:0}</p>
         */
        @NameInMap("Summary")
        public GetContextDatabaseSyncRunResponseBodyDataSummary summary;

        /**
         * <p>The trigger method of the run. Valid values: manual, schedule, and retry.</p>
         * 
         * <strong>example:</strong>
         * <p>manual</p>
         */
        @NameInMap("Trigger")
        public String trigger;

        public static GetContextDatabaseSyncRunResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetContextDatabaseSyncRunResponseBodyData self = new GetContextDatabaseSyncRunResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetContextDatabaseSyncRunResponseBodyData setAttempt(Integer attempt) {
            this.attempt = attempt;
            return this;
        }
        public Integer getAttempt() {
            return this.attempt;
        }

        public GetContextDatabaseSyncRunResponseBodyData setCancelRequestedAt(String cancelRequestedAt) {
            this.cancelRequestedAt = cancelRequestedAt;
            return this;
        }
        public String getCancelRequestedAt() {
            return this.cancelRequestedAt;
        }

        public GetContextDatabaseSyncRunResponseBodyData setDryRun(Boolean dryRun) {
            this.dryRun = dryRun;
            return this;
        }
        public Boolean getDryRun() {
            return this.dryRun;
        }

        public GetContextDatabaseSyncRunResponseBodyData setFinishedAt(String finishedAt) {
            this.finishedAt = finishedAt;
            return this;
        }
        public String getFinishedAt() {
            return this.finishedAt;
        }

        public GetContextDatabaseSyncRunResponseBodyData setForce(Boolean force) {
            this.force = force;
            return this;
        }
        public Boolean getForce() {
            return this.force;
        }

        public GetContextDatabaseSyncRunResponseBodyData setJobConfigVersion(Integer jobConfigVersion) {
            this.jobConfigVersion = jobConfigVersion;
            return this;
        }
        public Integer getJobConfigVersion() {
            return this.jobConfigVersion;
        }

        public GetContextDatabaseSyncRunResponseBodyData setJobId(String jobId) {
            this.jobId = jobId;
            return this;
        }
        public String getJobId() {
            return this.jobId;
        }

        public GetContextDatabaseSyncRunResponseBodyData setJobName(String jobName) {
            this.jobName = jobName;
            return this;
        }
        public String getJobName() {
            return this.jobName;
        }

        public GetContextDatabaseSyncRunResponseBodyData setKnowledgeBaseId(String knowledgeBaseId) {
            this.knowledgeBaseId = knowledgeBaseId;
            return this;
        }
        public String getKnowledgeBaseId() {
            return this.knowledgeBaseId;
        }

        public GetContextDatabaseSyncRunResponseBodyData setLastError(String lastError) {
            this.lastError = lastError;
            return this;
        }
        public String getLastError() {
            return this.lastError;
        }

        public GetContextDatabaseSyncRunResponseBodyData setPluginRef(String pluginRef) {
            this.pluginRef = pluginRef;
            return this;
        }
        public String getPluginRef() {
            return this.pluginRef;
        }

        public GetContextDatabaseSyncRunResponseBodyData setRequestId(String requestId) {
            this.requestId = requestId;
            return this;
        }
        public String getRequestId() {
            return this.requestId;
        }

        public GetContextDatabaseSyncRunResponseBodyData setRunId(String runId) {
            this.runId = runId;
            return this;
        }
        public String getRunId() {
            return this.runId;
        }

        public GetContextDatabaseSyncRunResponseBodyData setScheduledAt(String scheduledAt) {
            this.scheduledAt = scheduledAt;
            return this;
        }
        public String getScheduledAt() {
            return this.scheduledAt;
        }

        public GetContextDatabaseSyncRunResponseBodyData setStartedAt(String startedAt) {
            this.startedAt = startedAt;
            return this;
        }
        public String getStartedAt() {
            return this.startedAt;
        }

        public GetContextDatabaseSyncRunResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetContextDatabaseSyncRunResponseBodyData setSummary(GetContextDatabaseSyncRunResponseBodyDataSummary summary) {
            this.summary = summary;
            return this;
        }
        public GetContextDatabaseSyncRunResponseBodyDataSummary getSummary() {
            return this.summary;
        }

        public GetContextDatabaseSyncRunResponseBodyData setTrigger(String trigger) {
            this.trigger = trigger;
            return this;
        }
        public String getTrigger() {
            return this.trigger;
        }

    }

}
