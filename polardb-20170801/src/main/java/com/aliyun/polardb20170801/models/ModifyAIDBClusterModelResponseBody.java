// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.polardb20170801.models;

import com.aliyun.tea.*;

public class ModifyAIDBClusterModelResponseBody extends TeaModel {
    /**
     * <p>Indicates whether the request is a dry run.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("DryRun")
    public Boolean dryRun;

    /**
     * <p>The list of container environment variable names removed in this change.</p>
     */
    @NameInMap("EnvironmentVariableRemovals")
    public java.util.List<String> environmentVariableRemovals;

    /**
     * <p>The container environment variables added or updated in this change. The key is the variable name.</p>
     */
    @NameInMap("EnvironmentVariableUpserts")
    public java.util.Map<String, String> environmentVariableUpserts;

    /**
     * <p>The list of fields changed in the head component in this update.</p>
     */
    @NameInMap("HeadDiffs")
    public java.util.List<ModifyAIDBClusterModelResponseBodyHeadDiffs> headDiffs;

    /**
     * <p>The model type of the instance.</p>
     * 
     * <strong>example:</strong>
     * <p>custom</p>
     */
    @NameInMap("ModelType")
    public String modelType;

    /**
     * <p>Indicates whether the existing head pod is preserved in this update.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("PreserveHeadPod")
    public Boolean preserveHeadPod;

    /**
     * <p>The preview summary segments. This parameter is returned only when DryRun is set to true. The segments are displayed in the order they are returned.</p>
     */
    @NameInMap("PreviewSummary")
    public java.util.List<String> previewSummary;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>3AA6E0E4-1234-5678-90AB-1234567890AB</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the client-facing invocation name is modified in this change.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("ServedModelNameChanged")
    public Boolean servedModelNameChanged;

    /**
     * <p>The resolved name of the target model.</p>
     * 
     * <strong>example:</strong>
     * <p>Qwen3-32B</p>
     */
    @NameInMap("TargetModelName")
    public String targetModelName;

    /**
     * <p>The resolved target OSS path.</p>
     * 
     * <strong>example:</strong>
     * <p>/my-model-bucket/models/qwen3</p>
     */
    @NameInMap("TargetOssPath")
    public String targetOssPath;

    /**
     * <p>The ID of the asynchronous task. This value is empty when DryRun is set to true.</p>
     * 
     * <strong>example:</strong>
     * <p>123456</p>
     */
    @NameInMap("TaskId")
    public Integer taskId;

    /**
     * <p>The number of change batches.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("TotalBatches")
    public Long totalBatches;

    /**
     * <p>The number of affected model service instances.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("TotalMsds")
    public Long totalMsds;

    /**
     * <p>The strategy used for this model update.</p>
     * 
     * <strong>example:</strong>
     * <p>gatewayOnly</p>
     */
    @NameInMap("UpdateStrategy")
    public String updateStrategy;

    /**
     * <p>The change warnings returned by the upstream service. The caller must display these warnings.</p>
     */
    @NameInMap("Warnings")
    public java.util.List<String> warnings;

    /**
     * <p>The list of fields changed in the worker component in this update.</p>
     */
    @NameInMap("WorkerDiffs")
    public java.util.List<ModifyAIDBClusterModelResponseBodyWorkerDiffs> workerDiffs;

    public static ModifyAIDBClusterModelResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ModifyAIDBClusterModelResponseBody self = new ModifyAIDBClusterModelResponseBody();
        return TeaModel.build(map, self);
    }

    public ModifyAIDBClusterModelResponseBody setDryRun(Boolean dryRun) {
        this.dryRun = dryRun;
        return this;
    }
    public Boolean getDryRun() {
        return this.dryRun;
    }

    public ModifyAIDBClusterModelResponseBody setEnvironmentVariableRemovals(java.util.List<String> environmentVariableRemovals) {
        this.environmentVariableRemovals = environmentVariableRemovals;
        return this;
    }
    public java.util.List<String> getEnvironmentVariableRemovals() {
        return this.environmentVariableRemovals;
    }

    public ModifyAIDBClusterModelResponseBody setEnvironmentVariableUpserts(java.util.Map<String, String> environmentVariableUpserts) {
        this.environmentVariableUpserts = environmentVariableUpserts;
        return this;
    }
    public java.util.Map<String, String> getEnvironmentVariableUpserts() {
        return this.environmentVariableUpserts;
    }

    public ModifyAIDBClusterModelResponseBody setHeadDiffs(java.util.List<ModifyAIDBClusterModelResponseBodyHeadDiffs> headDiffs) {
        this.headDiffs = headDiffs;
        return this;
    }
    public java.util.List<ModifyAIDBClusterModelResponseBodyHeadDiffs> getHeadDiffs() {
        return this.headDiffs;
    }

    public ModifyAIDBClusterModelResponseBody setModelType(String modelType) {
        this.modelType = modelType;
        return this;
    }
    public String getModelType() {
        return this.modelType;
    }

    public ModifyAIDBClusterModelResponseBody setPreserveHeadPod(Boolean preserveHeadPod) {
        this.preserveHeadPod = preserveHeadPod;
        return this;
    }
    public Boolean getPreserveHeadPod() {
        return this.preserveHeadPod;
    }

    public ModifyAIDBClusterModelResponseBody setPreviewSummary(java.util.List<String> previewSummary) {
        this.previewSummary = previewSummary;
        return this;
    }
    public java.util.List<String> getPreviewSummary() {
        return this.previewSummary;
    }

    public ModifyAIDBClusterModelResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ModifyAIDBClusterModelResponseBody setServedModelNameChanged(Boolean servedModelNameChanged) {
        this.servedModelNameChanged = servedModelNameChanged;
        return this;
    }
    public Boolean getServedModelNameChanged() {
        return this.servedModelNameChanged;
    }

    public ModifyAIDBClusterModelResponseBody setTargetModelName(String targetModelName) {
        this.targetModelName = targetModelName;
        return this;
    }
    public String getTargetModelName() {
        return this.targetModelName;
    }

    public ModifyAIDBClusterModelResponseBody setTargetOssPath(String targetOssPath) {
        this.targetOssPath = targetOssPath;
        return this;
    }
    public String getTargetOssPath() {
        return this.targetOssPath;
    }

    public ModifyAIDBClusterModelResponseBody setTaskId(Integer taskId) {
        this.taskId = taskId;
        return this;
    }
    public Integer getTaskId() {
        return this.taskId;
    }

    public ModifyAIDBClusterModelResponseBody setTotalBatches(Long totalBatches) {
        this.totalBatches = totalBatches;
        return this;
    }
    public Long getTotalBatches() {
        return this.totalBatches;
    }

    public ModifyAIDBClusterModelResponseBody setTotalMsds(Long totalMsds) {
        this.totalMsds = totalMsds;
        return this;
    }
    public Long getTotalMsds() {
        return this.totalMsds;
    }

    public ModifyAIDBClusterModelResponseBody setUpdateStrategy(String updateStrategy) {
        this.updateStrategy = updateStrategy;
        return this;
    }
    public String getUpdateStrategy() {
        return this.updateStrategy;
    }

    public ModifyAIDBClusterModelResponseBody setWarnings(java.util.List<String> warnings) {
        this.warnings = warnings;
        return this;
    }
    public java.util.List<String> getWarnings() {
        return this.warnings;
    }

    public ModifyAIDBClusterModelResponseBody setWorkerDiffs(java.util.List<ModifyAIDBClusterModelResponseBodyWorkerDiffs> workerDiffs) {
        this.workerDiffs = workerDiffs;
        return this;
    }
    public java.util.List<ModifyAIDBClusterModelResponseBodyWorkerDiffs> getWorkerDiffs() {
        return this.workerDiffs;
    }

    public static class ModifyAIDBClusterModelResponseBodyHeadDiffs extends TeaModel {
        /**
         * <p>The name of the changed field.</p>
         * 
         * <strong>example:</strong>
         * <p>ModelParams</p>
         */
        @NameInMap("Field")
        public String field;

        /**
         * <p>The field value after the change.</p>
         * 
         * <strong>example:</strong>
         * <p>32768</p>
         */
        @NameInMap("NewValue")
        public String newValue;

        /**
         * <p>The field value before the change.</p>
         * 
         * <strong>example:</strong>
         * <p>16384</p>
         */
        @NameInMap("OldValue")
        public String oldValue;

        public static ModifyAIDBClusterModelResponseBodyHeadDiffs build(java.util.Map<String, ?> map) throws Exception {
            ModifyAIDBClusterModelResponseBodyHeadDiffs self = new ModifyAIDBClusterModelResponseBodyHeadDiffs();
            return TeaModel.build(map, self);
        }

        public ModifyAIDBClusterModelResponseBodyHeadDiffs setField(String field) {
            this.field = field;
            return this;
        }
        public String getField() {
            return this.field;
        }

        public ModifyAIDBClusterModelResponseBodyHeadDiffs setNewValue(String newValue) {
            this.newValue = newValue;
            return this;
        }
        public String getNewValue() {
            return this.newValue;
        }

        public ModifyAIDBClusterModelResponseBodyHeadDiffs setOldValue(String oldValue) {
            this.oldValue = oldValue;
            return this;
        }
        public String getOldValue() {
            return this.oldValue;
        }

    }

    public static class ModifyAIDBClusterModelResponseBodyWorkerDiffs extends TeaModel {
        /**
         * <p>The name of the changed field.</p>
         * 
         * <strong>example:</strong>
         * <p>ModelParams</p>
         */
        @NameInMap("Field")
        public String field;

        /**
         * <p>The field value after the change.</p>
         * 
         * <strong>example:</strong>
         * <p>32768</p>
         */
        @NameInMap("NewValue")
        public String newValue;

        /**
         * <p>The field value before the change.</p>
         * 
         * <strong>example:</strong>
         * <p>16384</p>
         */
        @NameInMap("OldValue")
        public String oldValue;

        public static ModifyAIDBClusterModelResponseBodyWorkerDiffs build(java.util.Map<String, ?> map) throws Exception {
            ModifyAIDBClusterModelResponseBodyWorkerDiffs self = new ModifyAIDBClusterModelResponseBodyWorkerDiffs();
            return TeaModel.build(map, self);
        }

        public ModifyAIDBClusterModelResponseBodyWorkerDiffs setField(String field) {
            this.field = field;
            return this;
        }
        public String getField() {
            return this.field;
        }

        public ModifyAIDBClusterModelResponseBodyWorkerDiffs setNewValue(String newValue) {
            this.newValue = newValue;
            return this;
        }
        public String getNewValue() {
            return this.newValue;
        }

        public ModifyAIDBClusterModelResponseBodyWorkerDiffs setOldValue(String oldValue) {
            this.oldValue = oldValue;
            return this;
        }
        public String getOldValue() {
            return this.oldValue;
        }

    }

}
