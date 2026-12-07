// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.emr_serverless_spark20230808.models;

import com.aliyun.tea.*;

public class GetJobRunResponseBody extends TeaModel {
    /**
     * <p>The job run details.</p>
     */
    @NameInMap("jobRun")
    public GetJobRunResponseBodyJobRun jobRun;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>DD6B1B2A-5837-5237-ABE4-FF0C8944****</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static GetJobRunResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetJobRunResponseBody self = new GetJobRunResponseBody();
        return TeaModel.build(map, self);
    }

    public GetJobRunResponseBody setJobRun(GetJobRunResponseBodyJobRun jobRun) {
        this.jobRun = jobRun;
        return this;
    }
    public GetJobRunResponseBodyJobRun getJobRun() {
        return this.jobRun;
    }

    public GetJobRunResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetJobRunResponseBodyJobRunConfigurationOverrides extends TeaModel {
        /**
         * <p>The list of configurations.</p>
         */
        @NameInMap("configurations")
        public java.util.List<Configuration> configurations;

        public static GetJobRunResponseBodyJobRunConfigurationOverrides build(java.util.Map<String, ?> map) throws Exception {
            GetJobRunResponseBodyJobRunConfigurationOverrides self = new GetJobRunResponseBodyJobRunConfigurationOverrides();
            return TeaModel.build(map, self);
        }

        public GetJobRunResponseBodyJobRunConfigurationOverrides setConfigurations(java.util.List<Configuration> configurations) {
            this.configurations = configurations;
            return this;
        }
        public java.util.List<Configuration> getConfigurations() {
            return this.configurations;
        }

    }

    public static class GetJobRunResponseBodyJobRunStateChangeReason extends TeaModel {
        /**
         * <p>The error code.</p>
         * 
         * <strong>example:</strong>
         * <p>ERR-100000</p>
         */
        @NameInMap("code")
        public String code;

        /**
         * <p>The error message.</p>
         * 
         * <strong>example:</strong>
         * <p>connection refused</p>
         */
        @NameInMap("message")
        public String message;

        public static GetJobRunResponseBodyJobRunStateChangeReason build(java.util.Map<String, ?> map) throws Exception {
            GetJobRunResponseBodyJobRunStateChangeReason self = new GetJobRunResponseBodyJobRunStateChangeReason();
            return TeaModel.build(map, self);
        }

        public GetJobRunResponseBodyJobRunStateChangeReason setCode(String code) {
            this.code = code;
            return this;
        }
        public String getCode() {
            return this.code;
        }

        public GetJobRunResponseBodyJobRunStateChangeReason setMessage(String message) {
            this.message = message;
            return this;
        }
        public String getMessage() {
            return this.message;
        }

    }

    public static class GetJobRunResponseBodyJobRunTokenDetails extends TeaModel {
        /**
         * <p>Specifies whether thinking mode is enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("enableThinking")
        public String enableThinking;

        /**
         * <p>The input modality.</p>
         * 
         * <strong>example:</strong>
         * <p>text</p>
         */
        @NameInMap("inputModality")
        public String inputModality;

        /**
         * <p>The metering item.</p>
         * 
         * <strong>example:</strong>
         * <p>context_0-256k_input_token</p>
         */
        @NameInMap("itemCode")
        public String itemCode;

        /**
         * <p>The metering type. Valid values: LANGUAGE, EMBEDDING, COUNT, MULTI, BATCH, ASR, TTS, and REQUEST.</p>
         * 
         * <strong>example:</strong>
         * <p>LANGUAGE</p>
         */
        @NameInMap("meterKind")
        public String meterKind;

        /**
         * <p>The name of the model.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen-plus</p>
         */
        @NameInMap("modelName")
        public String modelName;

        /**
         * <p>The quantity.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("quantity")
        public Long quantity;

        /**
         * <p>The range of input tokens.</p>
         * 
         * <strong>example:</strong>
         * <p>0&lt;Token≤256K</p>
         */
        @NameInMap("tokenRange")
        public String tokenRange;

        /**
         * <p>The source of the tokens, such as input or output.</p>
         * 
         * <strong>example:</strong>
         * <p>input</p>
         */
        @NameInMap("tokenSource")
        public String tokenSource;

        /**
         * <p>The number of tokens consumed.</p>
         * 
         * <strong>example:</strong>
         * <p>10000</p>
         */
        @NameInMap("tokenUsed")
        public Long tokenUsed;

        public static GetJobRunResponseBodyJobRunTokenDetails build(java.util.Map<String, ?> map) throws Exception {
            GetJobRunResponseBodyJobRunTokenDetails self = new GetJobRunResponseBodyJobRunTokenDetails();
            return TeaModel.build(map, self);
        }

        public GetJobRunResponseBodyJobRunTokenDetails setEnableThinking(String enableThinking) {
            this.enableThinking = enableThinking;
            return this;
        }
        public String getEnableThinking() {
            return this.enableThinking;
        }

        public GetJobRunResponseBodyJobRunTokenDetails setInputModality(String inputModality) {
            this.inputModality = inputModality;
            return this;
        }
        public String getInputModality() {
            return this.inputModality;
        }

        public GetJobRunResponseBodyJobRunTokenDetails setItemCode(String itemCode) {
            this.itemCode = itemCode;
            return this;
        }
        public String getItemCode() {
            return this.itemCode;
        }

        public GetJobRunResponseBodyJobRunTokenDetails setMeterKind(String meterKind) {
            this.meterKind = meterKind;
            return this;
        }
        public String getMeterKind() {
            return this.meterKind;
        }

        public GetJobRunResponseBodyJobRunTokenDetails setModelName(String modelName) {
            this.modelName = modelName;
            return this;
        }
        public String getModelName() {
            return this.modelName;
        }

        public GetJobRunResponseBodyJobRunTokenDetails setQuantity(Long quantity) {
            this.quantity = quantity;
            return this;
        }
        public Long getQuantity() {
            return this.quantity;
        }

        public GetJobRunResponseBodyJobRunTokenDetails setTokenRange(String tokenRange) {
            this.tokenRange = tokenRange;
            return this;
        }
        public String getTokenRange() {
            return this.tokenRange;
        }

        public GetJobRunResponseBodyJobRunTokenDetails setTokenSource(String tokenSource) {
            this.tokenSource = tokenSource;
            return this;
        }
        public String getTokenSource() {
            return this.tokenSource;
        }

        public GetJobRunResponseBodyJobRunTokenDetails setTokenUsed(Long tokenUsed) {
            this.tokenUsed = tokenUsed;
            return this;
        }
        public Long getTokenUsed() {
            return this.tokenUsed;
        }

    }

    public static class GetJobRunResponseBodyJobRun extends TeaModel {
        /**
         * <p>The code type of the job run. Valid values:</p>
         * <ul>
         * <li><p>SQL</p>
         * </li>
         * <li><p>JAR</p>
         * </li>
         * <li><p>PYTHON</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>SQL</p>
         */
        @NameInMap("codeType")
        public String codeType;

        /**
         * <p>The configuration overrides for the Spark job.</p>
         */
        @NameInMap("configurationOverrides")
        public GetJobRunResponseBodyJobRunConfigurationOverrides configurationOverrides;

        /**
         * <p>The version actually displayed in the console.</p>
         * 
         * <strong>example:</strong>
         * <p>esr-4.0.0 (Spark 3.5.2, Scala 2.12)</p>
         */
        @NameInMap("displayReleaseVersion")
        public String displayReleaseVersion;

        /**
         * <p>The end time of the job run. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1684122914000</p>
         */
        @NameInMap("endTime")
        public Long endTime;

        /**
         * <p>The environment ID.</p>
         * 
         * <strong>example:</strong>
         * <p>env-cpv569tlhtgndjl8****</p>
         */
        @NameInMap("environmentId")
        public String environmentId;

        /**
         * <p>The execution timeout period.</p>
         * 
         * <strong>example:</strong>
         * <p>3600</p>
         */
        @NameInMap("executionTimeoutSeconds")
        public Integer executionTimeoutSeconds;

        /**
         * <p>The timestamp in milliseconds when the resources are ready, which is the first report time. If the first report time is empty, the job report time is used. If both are empty, null is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>1684119314000</p>
         */
        @NameInMap("firstReportTime")
        public Long firstReportTime;

        /**
         * <p>Specifies whether Fusion engine acceleration is enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("fusion")
        public Boolean fusion;

        /**
         * <p>The information about the Spark driver.</p>
         */
        @NameInMap("jobDriver")
        public JobDriver jobDriver;

        /**
         * <p>The job run ID.</p>
         * 
         * <strong>example:</strong>
         * <p>jr-93d98d2f7061****</p>
         */
        @NameInMap("jobRunId")
        public String jobRunId;

        /**
         * <p>The path to the execution log.</p>
         */
        @NameInMap("log")
        public RunLog log;

        /**
         * <p>The name of the job run.</p>
         * 
         * <strong>example:</strong>
         * <p>jobName</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The download URL of the notebook file. This parameter is returned only when the job type is NOTEBOOK.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="http://workflow-ide-cn-hangzhou.oss-cn-hangzhou.aliyuncs.com/spark-notebook-output/w-xxxxxxxxx/xxxxxxx">http://workflow-ide-cn-hangzhou.oss-cn-hangzhou.aliyuncs.com/spark-notebook-output/w-xxxxxxxxx/xxxxxxx</a></p>
         */
        @NameInMap("notebookAccessUrl")
        public String notebookAccessUrl;

        /**
         * <p>The priority of the job run.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("priority")
        public String priority;

        /**
         * <p>The Spark DPI engine version used to run the job.</p>
         * 
         * <strong>example:</strong>
         * <p>esr-3.3.1</p>
         */
        @NameInMap("releaseVersion")
        public String releaseVersion;

        /**
         * <p>The UID of the user who created the job run.</p>
         * 
         * <strong>example:</strong>
         * <p>150978934701****</p>
         */
        @NameInMap("resourceOwnerId")
        public String resourceOwnerId;

        /**
         * <p>The name of the queue used to run the job.</p>
         * 
         * <strong>example:</strong>
         * <p>root_queue</p>
         */
        @NameInMap("resourceQueueId")
        public String resourceQueueId;

        /**
         * <p>The resource startup duration in milliseconds, which is calculated by subtracting the first submission time from the resource ready time. If the first submission time or the resource ready time is missing, or if the calculation result is negative, null is returned instead of 0.</p>
         * 
         * <strong>example:</strong>
         * <p>60000</p>
         */
        @NameInMap("resourceStartupDurationMs")
        public Long resourceStartupDurationMs;

        /**
         * <p>The job run duration in milliseconds, which is calculated by subtracting the resource ready time from the job end time. If the job is not ended, the current time is used. If the resource ready time is missing or the calculation result is negative, null is returned instead of 0.</p>
         * 
         * <strong>example:</strong>
         * <p>120000</p>
         */
        @NameInMap("runDurationMs")
        public Long runDurationMs;

        /**
         * <p>The state of the job run.</p>
         * 
         * <strong>example:</strong>
         * <p>Running</p>
         */
        @NameInMap("state")
        public String state;

        /**
         * <p>The reason for the state change.</p>
         */
        @NameInMap("stateChangeReason")
        public GetJobRunResponseBodyJobRunStateChangeReason stateChangeReason;

        /**
         * <p>The submission time of the job run. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1684119314000</p>
         */
        @NameInMap("submitTime")
        public Long submitTime;

        /**
         * <p>The list of tags.</p>
         */
        @NameInMap("tags")
        public java.util.List<Tag> tags;

        /**
         * <p>The details of the tokens consumed.</p>
         */
        @NameInMap("tokenDetails")
        public java.util.List<GetJobRunResponseBodyJobRunTokenDetails> tokenDetails;

        /**
         * <p>The total number of tokens consumed.</p>
         * 
         * <strong>example:</strong>
         * <p>10000</p>
         */
        @NameInMap("totalTokens")
        public Long totalTokens;

        /**
         * <p>The Web UI of the job run.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="http://spark-ui">http://spark-ui</a></p>
         */
        @NameInMap("webUI")
        public String webUI;

        /**
         * <p>The workspace ID.</p>
         * 
         * <strong>example:</strong>
         * <p>w-d2d82aa09155****</p>
         */
        @NameInMap("workspaceId")
        public String workspaceId;

        public static GetJobRunResponseBodyJobRun build(java.util.Map<String, ?> map) throws Exception {
            GetJobRunResponseBodyJobRun self = new GetJobRunResponseBodyJobRun();
            return TeaModel.build(map, self);
        }

        public GetJobRunResponseBodyJobRun setCodeType(String codeType) {
            this.codeType = codeType;
            return this;
        }
        public String getCodeType() {
            return this.codeType;
        }

        public GetJobRunResponseBodyJobRun setConfigurationOverrides(GetJobRunResponseBodyJobRunConfigurationOverrides configurationOverrides) {
            this.configurationOverrides = configurationOverrides;
            return this;
        }
        public GetJobRunResponseBodyJobRunConfigurationOverrides getConfigurationOverrides() {
            return this.configurationOverrides;
        }

        public GetJobRunResponseBodyJobRun setDisplayReleaseVersion(String displayReleaseVersion) {
            this.displayReleaseVersion = displayReleaseVersion;
            return this;
        }
        public String getDisplayReleaseVersion() {
            return this.displayReleaseVersion;
        }

        public GetJobRunResponseBodyJobRun setEndTime(Long endTime) {
            this.endTime = endTime;
            return this;
        }
        public Long getEndTime() {
            return this.endTime;
        }

        public GetJobRunResponseBodyJobRun setEnvironmentId(String environmentId) {
            this.environmentId = environmentId;
            return this;
        }
        public String getEnvironmentId() {
            return this.environmentId;
        }

        public GetJobRunResponseBodyJobRun setExecutionTimeoutSeconds(Integer executionTimeoutSeconds) {
            this.executionTimeoutSeconds = executionTimeoutSeconds;
            return this;
        }
        public Integer getExecutionTimeoutSeconds() {
            return this.executionTimeoutSeconds;
        }

        public GetJobRunResponseBodyJobRun setFirstReportTime(Long firstReportTime) {
            this.firstReportTime = firstReportTime;
            return this;
        }
        public Long getFirstReportTime() {
            return this.firstReportTime;
        }

        public GetJobRunResponseBodyJobRun setFusion(Boolean fusion) {
            this.fusion = fusion;
            return this;
        }
        public Boolean getFusion() {
            return this.fusion;
        }

        public GetJobRunResponseBodyJobRun setJobDriver(JobDriver jobDriver) {
            this.jobDriver = jobDriver;
            return this;
        }
        public JobDriver getJobDriver() {
            return this.jobDriver;
        }

        public GetJobRunResponseBodyJobRun setJobRunId(String jobRunId) {
            this.jobRunId = jobRunId;
            return this;
        }
        public String getJobRunId() {
            return this.jobRunId;
        }

        public GetJobRunResponseBodyJobRun setLog(RunLog log) {
            this.log = log;
            return this;
        }
        public RunLog getLog() {
            return this.log;
        }

        public GetJobRunResponseBodyJobRun setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetJobRunResponseBodyJobRun setNotebookAccessUrl(String notebookAccessUrl) {
            this.notebookAccessUrl = notebookAccessUrl;
            return this;
        }
        public String getNotebookAccessUrl() {
            return this.notebookAccessUrl;
        }

        public GetJobRunResponseBodyJobRun setPriority(String priority) {
            this.priority = priority;
            return this;
        }
        public String getPriority() {
            return this.priority;
        }

        public GetJobRunResponseBodyJobRun setReleaseVersion(String releaseVersion) {
            this.releaseVersion = releaseVersion;
            return this;
        }
        public String getReleaseVersion() {
            return this.releaseVersion;
        }

        public GetJobRunResponseBodyJobRun setResourceOwnerId(String resourceOwnerId) {
            this.resourceOwnerId = resourceOwnerId;
            return this;
        }
        public String getResourceOwnerId() {
            return this.resourceOwnerId;
        }

        public GetJobRunResponseBodyJobRun setResourceQueueId(String resourceQueueId) {
            this.resourceQueueId = resourceQueueId;
            return this;
        }
        public String getResourceQueueId() {
            return this.resourceQueueId;
        }

        public GetJobRunResponseBodyJobRun setResourceStartupDurationMs(Long resourceStartupDurationMs) {
            this.resourceStartupDurationMs = resourceStartupDurationMs;
            return this;
        }
        public Long getResourceStartupDurationMs() {
            return this.resourceStartupDurationMs;
        }

        public GetJobRunResponseBodyJobRun setRunDurationMs(Long runDurationMs) {
            this.runDurationMs = runDurationMs;
            return this;
        }
        public Long getRunDurationMs() {
            return this.runDurationMs;
        }

        public GetJobRunResponseBodyJobRun setState(String state) {
            this.state = state;
            return this;
        }
        public String getState() {
            return this.state;
        }

        public GetJobRunResponseBodyJobRun setStateChangeReason(GetJobRunResponseBodyJobRunStateChangeReason stateChangeReason) {
            this.stateChangeReason = stateChangeReason;
            return this;
        }
        public GetJobRunResponseBodyJobRunStateChangeReason getStateChangeReason() {
            return this.stateChangeReason;
        }

        public GetJobRunResponseBodyJobRun setSubmitTime(Long submitTime) {
            this.submitTime = submitTime;
            return this;
        }
        public Long getSubmitTime() {
            return this.submitTime;
        }

        public GetJobRunResponseBodyJobRun setTags(java.util.List<Tag> tags) {
            this.tags = tags;
            return this;
        }
        public java.util.List<Tag> getTags() {
            return this.tags;
        }

        public GetJobRunResponseBodyJobRun setTokenDetails(java.util.List<GetJobRunResponseBodyJobRunTokenDetails> tokenDetails) {
            this.tokenDetails = tokenDetails;
            return this;
        }
        public java.util.List<GetJobRunResponseBodyJobRunTokenDetails> getTokenDetails() {
            return this.tokenDetails;
        }

        public GetJobRunResponseBodyJobRun setTotalTokens(Long totalTokens) {
            this.totalTokens = totalTokens;
            return this;
        }
        public Long getTotalTokens() {
            return this.totalTokens;
        }

        public GetJobRunResponseBodyJobRun setWebUI(String webUI) {
            this.webUI = webUI;
            return this;
        }
        public String getWebUI() {
            return this.webUI;
        }

        public GetJobRunResponseBodyJobRun setWorkspaceId(String workspaceId) {
            this.workspaceId = workspaceId;
            return this;
        }
        public String getWorkspaceId() {
            return this.workspaceId;
        }

    }

}
