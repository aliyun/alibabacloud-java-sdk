// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pai_dlc20201203.models;

import com.aliyun.tea.*;

public class GetJobResponseBody extends TeaModel {
    /**
     * <p>The visibility of the job. Valid values:</p>
     * <ul>
     * <li>PUBLIC: Visible to all users in the workspace.</li>
     * <li>PRIVATE (default): Visible only to you and administrators in the workspace.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>PRIVATE</p>
     */
    @NameInMap("Accessibility")
    public String accessibility;

    /**
     * <p>The cluster ID.</p>
     * 
     * <strong>example:</strong>
     * <p>a*****</p>
     */
    @NameInMap("ClusterId")
    public String clusterId;

    /**
     * <p>The code source.</p>
     */
    @NameInMap("CodeSource")
    public GetJobResponseBodyCodeSource codeSource;

    /**
     * <p>The access credential configuration.</p>
     */
    @NameInMap("CredentialConfig")
    public CredentialConfig credentialConfig;

    /**
     * <p>The list of custom environment variables.</p>
     */
    @NameInMap("CustomEnvs")
    public java.util.List<GetJobResponseBodyCustomEnvs> customEnvs;

    /**
     * <p>The list of data sources.</p>
     */
    @NameInMap("DataSources")
    public java.util.List<GetJobResponseBodyDataSources> dataSources;

    /**
     * <p>The description of the job.</p>
     * 
     * <strong>example:</strong>
     * <p>This is a training job</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The job name.</p>
     * 
     * <strong>example:</strong>
     * <p>tf-mnist-test</p>
     */
    @NameInMap("DisplayName")
    public String displayName;

    /**
     * <p>The job runtime, in seconds.</p>
     * 
     * <strong>example:</strong>
     * <p>3602</p>
     */
    @NameInMap("Duration")
    public Long duration;

    /**
     * <p>The elastic job parameters.</p>
     */
    @NameInMap("ElasticSpec")
    public JobElasticSpec elasticSpec;

    /**
     * <p>Indicates whether the debugger job is enabled.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("EnabledDebugger")
    public Boolean enabledDebugger;

    /**
     * <p>The environment variable configurations.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;ENABLE_DEBUG_MODE&quot;:&quot;true&quot;}</p>
     */
    @NameInMap("Envs")
    public java.util.Map<String, String> envs;

    /**
     * <p>Indicates whether the GPU profiling collector was successfully injected into at least one training pod in the job. A value of true indicates that a successful injection record exists. A value of false indicates that no successful injection record exists. This field is not returned if the injection history cannot be queried. This field does not reflect the current collection status.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("GPUProfilingInjected")
    public Boolean GPUProfilingInjected;

    /**
     * <p>The time when the job was created (UTC).</p>
     * 
     * <strong>example:</strong>
     * <p>2021-01-12T14:35:01Z</p>
     */
    @NameInMap("GmtCreateTime")
    public String gmtCreateTime;

    /**
     * <p>The time when the job failed (UTC).</p>
     * 
     * <strong>example:</strong>
     * <p>2021-01-12T15:36:08Z</p>
     */
    @NameInMap("GmtFailedTime")
    public String gmtFailedTime;

    /**
     * <p>The end time of the job in UTC.</p>
     * 
     * <strong>example:</strong>
     * <p>2021-01-12T15:36:08Z</p>
     */
    @NameInMap("GmtFinishTime")
    public String gmtFinishTime;

    /**
     * <p>The time when the job started running (UTC).</p>
     * 
     * <strong>example:</strong>
     * <p>2021-01-12T14:36:21Z</p>
     */
    @NameInMap("GmtRunningTime")
    public String gmtRunningTime;

    /**
     * <p>The time when the job was stopped (UTC).</p>
     * 
     * <strong>example:</strong>
     * <p>2021-01-12T15:36:08Z</p>
     */
    @NameInMap("GmtStoppedTime")
    public String gmtStoppedTime;

    /**
     * <p>The time when the job was submitted to the cluster (UTC).</p>
     * 
     * <strong>example:</strong>
     * <p>2021-01-12T14:36:01Z</p>
     */
    @NameInMap("GmtSubmittedTime")
    public String gmtSubmittedTime;

    /**
     * <p>The time when the job completed successfully (UTC).</p>
     * 
     * <strong>example:</strong>
     * <p>2021-01-12T15:36:08Z</p>
     */
    @NameInMap("GmtSuccessedTime")
    public String gmtSuccessedTime;

    /**
     * <p>The job ID.</p>
     * 
     * <strong>example:</strong>
     * <p>dlc*******</p>
     */
    @NameInMap("JobId")
    public String jobId;

    /**
     * <p>The job replica statuses.</p>
     */
    @NameInMap("JobReplicaStatuses")
    public java.util.List<JobReplicaStatus> jobReplicaStatuses;

    /**
     * <p>The node configurations in the job. For more information, see <strong>JobSpecs</strong> in the CreateJob API.</p>
     */
    @NameInMap("JobSpecs")
    public java.util.List<JobSpec> jobSpecs;

    /**
     * <p>The job type. It is specified by the JobType parameter in the <a href="https://help.aliyun.com/document_detail/459672.html">CreateJob</a> API.</p>
     * 
     * <strong>example:</strong>
     * <p>TFJob</p>
     */
    @NameInMap("JobType")
    public String jobType;

    /**
     * <p>All nodes running the job.</p>
     */
    @NameInMap("Pods")
    public java.util.List<GetJobResponseBodyPods> pods;

    /**
     * <p>The priority of the job. Valid values: 1 to 9.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("Priority")
    public Integer priority;

    /**
     * <p>The GPU profiling collection configuration submitted when the job was created.</p>
     */
    @NameInMap("ProfileSpec")
    public GetJobResponseBodyProfileSpec profileSpec;

    /**
     * <p>The reason code, which categorizes the sub-status under the current status.</p>
     * 
     * <strong>example:</strong>
     * <p>JobStoppedByUser</p>
     */
    @NameInMap("ReasonCode")
    public String reasonCode;

    /**
     * <p>The detailed description of the status.</p>
     * 
     * <strong>example:</strong>
     * <p>Job is stopped by user.</p>
     */
    @NameInMap("ReasonMessage")
    public String reasonMessage;

    /**
     * <p>The amount of CPU resources requested by the job.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("RequestCPU")
    public Integer requestCPU;

    /**
     * <p>The amount of GPU resources requested by the job.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("RequestGPU")
    public Double requestGPU;

    /**
     * <p>The request ID, which is used for troubleshooting and diagnostics.</p>
     * 
     * <strong>example:</strong>
     * <p>473469C7-AA6F-4DC5-B3DB-xxxxxxxx</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The amount of memory resources requested by the job.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("RequestMemory")
    public Double requestMemory;

    /**
     * <p>The ID of the resource group where the job runs.</p>
     * 
     * <strong>example:</strong>
     * <p>r******</p>
     */
    @NameInMap("ResourceId")
    public String resourceId;

    /**
     * <p>The resource level used when the job runs.</p>
     * 
     * <strong>example:</strong>
     * <p>L0</p>
     */
    @NameInMap("ResourceLevel")
    public String resourceLevel;

    /**
     * <p>The resource type. Valid values: ECS, Lingjun, and ACS.</p>
     * 
     * <strong>example:</strong>
     * <p>ECS</p>
     */
    @NameInMap("ResourceType")
    public String resourceType;

    /**
     * <p>The job restart records.</p>
     */
    @NameInMap("RestartRecord")
    public java.util.List<GetJobResponseBodyRestartRecord> restartRecord;

    /**
     * <p>The number of retries used and the maximum number of retries for the job.</p>
     * 
     * <strong>example:</strong>
     * <p>0/10</p>
     */
    @NameInMap("RestartTimes")
    public String restartTimes;

    /**
     * <p>The system environment variables grouped by job role.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Worker&quot;:{&quot;OMP_NUM_THREADS&quot;:&quot;4&quot;}}</p>
     */
    @NameInMap("RoleSystemEnvs")
    public java.util.Map<String, java.util.Map<String, ?>> roleSystemEnvs;

    /**
     * <p>The cumulative running and scaling duration of the job based on its status history, in seconds. Decimals are supported. Queuing and environment preparation time are not included. A value of 0 indicates that the cumulative duration is zero. A value of -1 indicates that the duration cannot be calculated or the calculation is disabled.</p>
     * 
     * <strong>example:</strong>
     * <p>473.5</p>
     */
    @NameInMap("RunningDuration")
    public Double runningDuration;

    /**
     * <p>The scheduling strategy configuration.</p>
     * 
     * <strong>example:</strong>
     * <p>Auto</p>
     */
    @NameInMap("SchedulingStrategy")
    public String schedulingStrategy;

    /**
     * <p>The additional parameter settings for the job.</p>
     */
    @NameInMap("Settings")
    public JobSettings settings;

    /**
     * <p>The running status of the job. Valid values:</p>
     * <ul>
     * <li>Creating</li>
     * <li>Queuing</li>
     * <li>Bidding (currently only applicable to Lingjun spot jobs)</li>
     * <li>EnvPreparing</li>
     * <li>SanityChecking</li>
     * <li>Running</li>
     * <li>Restarting</li>
     * <li>Stopping</li>
     * <li>SucceededReserving</li>
     * <li>FailedReserving</li>
     * <li>Succeeded</li>
     * <li>Failed</li>
     * <li>Stopped</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Stopped</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <p>The status history.</p>
     */
    @NameInMap("StatusHistory")
    public java.util.List<StatusTransitionItem> statusHistory;

    /**
     * <p>The substatus of the job, such as the preemption retry status.</p>
     * 
     * <strong>example:</strong>
     * <p>Restarting</p>
     */
    @NameInMap("SubStatus")
    public String subStatus;

    /**
     * <p>The job success policy.</p>
     * 
     * <strong>example:</strong>
     * <p>AllWorkers</p>
     */
    @NameInMap("SuccessPolicy")
    public String successPolicy;

    /**
     * <p>The tenant ID.</p>
     * 
     * <strong>example:</strong>
     * <p>GAR***W134</p>
     */
    @NameInMap("TenantId")
    public String tenantId;

    /**
     * <p>The folder where the third-party library file (requirements.txt) is located.</p>
     * 
     * <strong>example:</strong>
     * <p>/root/code/</p>
     */
    @NameInMap("ThirdpartyLibDir")
    public String thirdpartyLibDir;

    /**
     * <p>The list of third-party Python libraries to be installed.</p>
     */
    @NameInMap("ThirdpartyLibs")
    public java.util.List<String> thirdpartyLibs;

    /**
     * <p>The UpdateJob asynchronous operation record.</p>
     */
    @NameInMap("UpdateJobContext")
    public UpdateJobContext updateJobContext;

    /**
     * <p>The startup command for each node.</p>
     * 
     * <strong>example:</strong>
     * <p>python /root/code/mnist.py</p>
     */
    @NameInMap("UserCommand")
    public String userCommand;

    /**
     * <p>The Alibaba Cloud UID of the user who submitted the job.</p>
     * 
     * <strong>example:</strong>
     * <p>12*********</p>
     */
    @NameInMap("UserId")
    public String userId;

    /**
     * <p>The user VPC.</p>
     */
    @NameInMap("UserVpc")
    public GetJobResponseBodyUserVpc userVpc;

    /**
     * <p>The ID of the workspace to which the job belongs.</p>
     * 
     * <strong>example:</strong>
     * <p>268</p>
     */
    @NameInMap("WorkspaceId")
    public String workspaceId;

    /**
     * <p>The name of the workspace to which the job belongs.</p>
     * 
     * <strong>example:</strong>
     * <p>dlc-workspace</p>
     */
    @NameInMap("WorkspaceName")
    public String workspaceName;

    /**
     * <p>The list of supported profiling types, separated by commas, such as sysom. An empty string indicates that profiling is not supported.</p>
     * 
     * <strong>example:</strong>
     * <p>sysom</p>
     */
    @NameInMap("supportedProfilingTypes")
    @Deprecated
    public String supportedProfilingTypes;

    public static GetJobResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetJobResponseBody self = new GetJobResponseBody();
        return TeaModel.build(map, self);
    }

    public GetJobResponseBody setAccessibility(String accessibility) {
        this.accessibility = accessibility;
        return this;
    }
    public String getAccessibility() {
        return this.accessibility;
    }

    public GetJobResponseBody setClusterId(String clusterId) {
        this.clusterId = clusterId;
        return this;
    }
    public String getClusterId() {
        return this.clusterId;
    }

    public GetJobResponseBody setCodeSource(GetJobResponseBodyCodeSource codeSource) {
        this.codeSource = codeSource;
        return this;
    }
    public GetJobResponseBodyCodeSource getCodeSource() {
        return this.codeSource;
    }

    public GetJobResponseBody setCredentialConfig(CredentialConfig credentialConfig) {
        this.credentialConfig = credentialConfig;
        return this;
    }
    public CredentialConfig getCredentialConfig() {
        return this.credentialConfig;
    }

    public GetJobResponseBody setCustomEnvs(java.util.List<GetJobResponseBodyCustomEnvs> customEnvs) {
        this.customEnvs = customEnvs;
        return this;
    }
    public java.util.List<GetJobResponseBodyCustomEnvs> getCustomEnvs() {
        return this.customEnvs;
    }

    public GetJobResponseBody setDataSources(java.util.List<GetJobResponseBodyDataSources> dataSources) {
        this.dataSources = dataSources;
        return this;
    }
    public java.util.List<GetJobResponseBodyDataSources> getDataSources() {
        return this.dataSources;
    }

    public GetJobResponseBody setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public GetJobResponseBody setDisplayName(String displayName) {
        this.displayName = displayName;
        return this;
    }
    public String getDisplayName() {
        return this.displayName;
    }

    public GetJobResponseBody setDuration(Long duration) {
        this.duration = duration;
        return this;
    }
    public Long getDuration() {
        return this.duration;
    }

    public GetJobResponseBody setElasticSpec(JobElasticSpec elasticSpec) {
        this.elasticSpec = elasticSpec;
        return this;
    }
    public JobElasticSpec getElasticSpec() {
        return this.elasticSpec;
    }

    public GetJobResponseBody setEnabledDebugger(Boolean enabledDebugger) {
        this.enabledDebugger = enabledDebugger;
        return this;
    }
    public Boolean getEnabledDebugger() {
        return this.enabledDebugger;
    }

    public GetJobResponseBody setEnvs(java.util.Map<String, String> envs) {
        this.envs = envs;
        return this;
    }
    public java.util.Map<String, String> getEnvs() {
        return this.envs;
    }

    public GetJobResponseBody setGPUProfilingInjected(Boolean GPUProfilingInjected) {
        this.GPUProfilingInjected = GPUProfilingInjected;
        return this;
    }
    public Boolean getGPUProfilingInjected() {
        return this.GPUProfilingInjected;
    }

    public GetJobResponseBody setGmtCreateTime(String gmtCreateTime) {
        this.gmtCreateTime = gmtCreateTime;
        return this;
    }
    public String getGmtCreateTime() {
        return this.gmtCreateTime;
    }

    public GetJobResponseBody setGmtFailedTime(String gmtFailedTime) {
        this.gmtFailedTime = gmtFailedTime;
        return this;
    }
    public String getGmtFailedTime() {
        return this.gmtFailedTime;
    }

    public GetJobResponseBody setGmtFinishTime(String gmtFinishTime) {
        this.gmtFinishTime = gmtFinishTime;
        return this;
    }
    public String getGmtFinishTime() {
        return this.gmtFinishTime;
    }

    public GetJobResponseBody setGmtRunningTime(String gmtRunningTime) {
        this.gmtRunningTime = gmtRunningTime;
        return this;
    }
    public String getGmtRunningTime() {
        return this.gmtRunningTime;
    }

    public GetJobResponseBody setGmtStoppedTime(String gmtStoppedTime) {
        this.gmtStoppedTime = gmtStoppedTime;
        return this;
    }
    public String getGmtStoppedTime() {
        return this.gmtStoppedTime;
    }

    public GetJobResponseBody setGmtSubmittedTime(String gmtSubmittedTime) {
        this.gmtSubmittedTime = gmtSubmittedTime;
        return this;
    }
    public String getGmtSubmittedTime() {
        return this.gmtSubmittedTime;
    }

    public GetJobResponseBody setGmtSuccessedTime(String gmtSuccessedTime) {
        this.gmtSuccessedTime = gmtSuccessedTime;
        return this;
    }
    public String getGmtSuccessedTime() {
        return this.gmtSuccessedTime;
    }

    public GetJobResponseBody setJobId(String jobId) {
        this.jobId = jobId;
        return this;
    }
    public String getJobId() {
        return this.jobId;
    }

    public GetJobResponseBody setJobReplicaStatuses(java.util.List<JobReplicaStatus> jobReplicaStatuses) {
        this.jobReplicaStatuses = jobReplicaStatuses;
        return this;
    }
    public java.util.List<JobReplicaStatus> getJobReplicaStatuses() {
        return this.jobReplicaStatuses;
    }

    public GetJobResponseBody setJobSpecs(java.util.List<JobSpec> jobSpecs) {
        this.jobSpecs = jobSpecs;
        return this;
    }
    public java.util.List<JobSpec> getJobSpecs() {
        return this.jobSpecs;
    }

    public GetJobResponseBody setJobType(String jobType) {
        this.jobType = jobType;
        return this;
    }
    public String getJobType() {
        return this.jobType;
    }

    public GetJobResponseBody setPods(java.util.List<GetJobResponseBodyPods> pods) {
        this.pods = pods;
        return this;
    }
    public java.util.List<GetJobResponseBodyPods> getPods() {
        return this.pods;
    }

    public GetJobResponseBody setPriority(Integer priority) {
        this.priority = priority;
        return this;
    }
    public Integer getPriority() {
        return this.priority;
    }

    public GetJobResponseBody setProfileSpec(GetJobResponseBodyProfileSpec profileSpec) {
        this.profileSpec = profileSpec;
        return this;
    }
    public GetJobResponseBodyProfileSpec getProfileSpec() {
        return this.profileSpec;
    }

    public GetJobResponseBody setReasonCode(String reasonCode) {
        this.reasonCode = reasonCode;
        return this;
    }
    public String getReasonCode() {
        return this.reasonCode;
    }

    public GetJobResponseBody setReasonMessage(String reasonMessage) {
        this.reasonMessage = reasonMessage;
        return this;
    }
    public String getReasonMessage() {
        return this.reasonMessage;
    }

    public GetJobResponseBody setRequestCPU(Integer requestCPU) {
        this.requestCPU = requestCPU;
        return this;
    }
    public Integer getRequestCPU() {
        return this.requestCPU;
    }

    public GetJobResponseBody setRequestGPU(Double requestGPU) {
        this.requestGPU = requestGPU;
        return this;
    }
    public Double getRequestGPU() {
        return this.requestGPU;
    }

    public GetJobResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetJobResponseBody setRequestMemory(Double requestMemory) {
        this.requestMemory = requestMemory;
        return this;
    }
    public Double getRequestMemory() {
        return this.requestMemory;
    }

    public GetJobResponseBody setResourceId(String resourceId) {
        this.resourceId = resourceId;
        return this;
    }
    public String getResourceId() {
        return this.resourceId;
    }

    public GetJobResponseBody setResourceLevel(String resourceLevel) {
        this.resourceLevel = resourceLevel;
        return this;
    }
    public String getResourceLevel() {
        return this.resourceLevel;
    }

    public GetJobResponseBody setResourceType(String resourceType) {
        this.resourceType = resourceType;
        return this;
    }
    public String getResourceType() {
        return this.resourceType;
    }

    public GetJobResponseBody setRestartRecord(java.util.List<GetJobResponseBodyRestartRecord> restartRecord) {
        this.restartRecord = restartRecord;
        return this;
    }
    public java.util.List<GetJobResponseBodyRestartRecord> getRestartRecord() {
        return this.restartRecord;
    }

    public GetJobResponseBody setRestartTimes(String restartTimes) {
        this.restartTimes = restartTimes;
        return this;
    }
    public String getRestartTimes() {
        return this.restartTimes;
    }

    public GetJobResponseBody setRoleSystemEnvs(java.util.Map<String, java.util.Map<String, ?>> roleSystemEnvs) {
        this.roleSystemEnvs = roleSystemEnvs;
        return this;
    }
    public java.util.Map<String, java.util.Map<String, ?>> getRoleSystemEnvs() {
        return this.roleSystemEnvs;
    }

    public GetJobResponseBody setRunningDuration(Double runningDuration) {
        this.runningDuration = runningDuration;
        return this;
    }
    public Double getRunningDuration() {
        return this.runningDuration;
    }

    public GetJobResponseBody setSchedulingStrategy(String schedulingStrategy) {
        this.schedulingStrategy = schedulingStrategy;
        return this;
    }
    public String getSchedulingStrategy() {
        return this.schedulingStrategy;
    }

    public GetJobResponseBody setSettings(JobSettings settings) {
        this.settings = settings;
        return this;
    }
    public JobSettings getSettings() {
        return this.settings;
    }

    public GetJobResponseBody setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public GetJobResponseBody setStatusHistory(java.util.List<StatusTransitionItem> statusHistory) {
        this.statusHistory = statusHistory;
        return this;
    }
    public java.util.List<StatusTransitionItem> getStatusHistory() {
        return this.statusHistory;
    }

    public GetJobResponseBody setSubStatus(String subStatus) {
        this.subStatus = subStatus;
        return this;
    }
    public String getSubStatus() {
        return this.subStatus;
    }

    public GetJobResponseBody setSuccessPolicy(String successPolicy) {
        this.successPolicy = successPolicy;
        return this;
    }
    public String getSuccessPolicy() {
        return this.successPolicy;
    }

    public GetJobResponseBody setTenantId(String tenantId) {
        this.tenantId = tenantId;
        return this;
    }
    public String getTenantId() {
        return this.tenantId;
    }

    public GetJobResponseBody setThirdpartyLibDir(String thirdpartyLibDir) {
        this.thirdpartyLibDir = thirdpartyLibDir;
        return this;
    }
    public String getThirdpartyLibDir() {
        return this.thirdpartyLibDir;
    }

    public GetJobResponseBody setThirdpartyLibs(java.util.List<String> thirdpartyLibs) {
        this.thirdpartyLibs = thirdpartyLibs;
        return this;
    }
    public java.util.List<String> getThirdpartyLibs() {
        return this.thirdpartyLibs;
    }

    public GetJobResponseBody setUpdateJobContext(UpdateJobContext updateJobContext) {
        this.updateJobContext = updateJobContext;
        return this;
    }
    public UpdateJobContext getUpdateJobContext() {
        return this.updateJobContext;
    }

    public GetJobResponseBody setUserCommand(String userCommand) {
        this.userCommand = userCommand;
        return this;
    }
    public String getUserCommand() {
        return this.userCommand;
    }

    public GetJobResponseBody setUserId(String userId) {
        this.userId = userId;
        return this;
    }
    public String getUserId() {
        return this.userId;
    }

    public GetJobResponseBody setUserVpc(GetJobResponseBodyUserVpc userVpc) {
        this.userVpc = userVpc;
        return this;
    }
    public GetJobResponseBodyUserVpc getUserVpc() {
        return this.userVpc;
    }

    public GetJobResponseBody setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    public GetJobResponseBody setWorkspaceName(String workspaceName) {
        this.workspaceName = workspaceName;
        return this;
    }
    public String getWorkspaceName() {
        return this.workspaceName;
    }

    @Deprecated
    public GetJobResponseBody setSupportedProfilingTypes(String supportedProfilingTypes) {
        this.supportedProfilingTypes = supportedProfilingTypes;
        return this;
    }
    public String getSupportedProfilingTypes() {
        return this.supportedProfilingTypes;
    }

    public static class GetJobResponseBodyCodeSource extends TeaModel {
        /**
         * <p>The code branch.</p>
         * 
         * <strong>example:</strong>
         * <p>master</p>
         */
        @NameInMap("Branch")
        public String branch;

        /**
         * <p>The ID of the code source.</p>
         * 
         * <strong>example:</strong>
         * <p>code******</p>
         */
        @NameInMap("CodeSourceId")
        public String codeSourceId;

        /**
         * <p>The commit ID of the code.</p>
         * 
         * <strong>example:</strong>
         * <p>44da109b59f8596152987eaa8f3b2487xxxxxx</p>
         */
        @NameInMap("Commit")
        public String commit;

        /**
         * <p>The local mount path.</p>
         * 
         * <strong>example:</strong>
         * <p>/mnt/data</p>
         */
        @NameInMap("MountPath")
        public String mountPath;

        public static GetJobResponseBodyCodeSource build(java.util.Map<String, ?> map) throws Exception {
            GetJobResponseBodyCodeSource self = new GetJobResponseBodyCodeSource();
            return TeaModel.build(map, self);
        }

        public GetJobResponseBodyCodeSource setBranch(String branch) {
            this.branch = branch;
            return this;
        }
        public String getBranch() {
            return this.branch;
        }

        public GetJobResponseBodyCodeSource setCodeSourceId(String codeSourceId) {
            this.codeSourceId = codeSourceId;
            return this;
        }
        public String getCodeSourceId() {
            return this.codeSourceId;
        }

        public GetJobResponseBodyCodeSource setCommit(String commit) {
            this.commit = commit;
            return this;
        }
        public String getCommit() {
            return this.commit;
        }

        public GetJobResponseBodyCodeSource setMountPath(String mountPath) {
            this.mountPath = mountPath;
            return this;
        }
        public String getMountPath() {
            return this.mountPath;
        }

    }

    public static class GetJobResponseBodyCustomEnvs extends TeaModel {
        /**
         * <p>The name of the environment variable.</p>
         * 
         * <strong>example:</strong>
         * <p>PUB</p>
         */
        @NameInMap("Key")
        public String key;

        /**
         * <p>The value of the environment variable.</p>
         * 
         * <strong>example:</strong>
         * <p>keep</p>
         */
        @NameInMap("Value")
        public String value;

        /**
         * <p>The visibility of the environment variable. Valid values: public and private.</p>
         * 
         * <strong>example:</strong>
         * <p>public</p>
         */
        @NameInMap("Visible")
        public String visible;

        public static GetJobResponseBodyCustomEnvs build(java.util.Map<String, ?> map) throws Exception {
            GetJobResponseBodyCustomEnvs self = new GetJobResponseBodyCustomEnvs();
            return TeaModel.build(map, self);
        }

        public GetJobResponseBodyCustomEnvs setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public GetJobResponseBodyCustomEnvs setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

        public GetJobResponseBodyCustomEnvs setVisible(String visible) {
            this.visible = visible;
            return this;
        }
        public String getVisible() {
            return this.visible;
        }

    }

    public static class GetJobResponseBodyDataSources extends TeaModel {
        /**
         * <p>The ID of the data source.</p>
         * 
         * <strong>example:</strong>
         * <p>d*******</p>
         */
        @NameInMap("DataSourceId")
        public String dataSourceId;

        /**
         * <p>The local mount path. This parameter is optional. Default value: empty (indicating that the mount path in the data source is used).</p>
         * 
         * <strong>example:</strong>
         * <p>/mnt/data/</p>
         */
        @NameInMap("MountPath")
        public String mountPath;

        /**
         * <p>The path of the data source.</p>
         * 
         * <strong>example:</strong>
         * <p>oss://bucket.oss-cn-hangzhou-internal.aliyuncs.com/path/</p>
         */
        @NameInMap("Uri")
        public String uri;

        public static GetJobResponseBodyDataSources build(java.util.Map<String, ?> map) throws Exception {
            GetJobResponseBodyDataSources self = new GetJobResponseBodyDataSources();
            return TeaModel.build(map, self);
        }

        public GetJobResponseBodyDataSources setDataSourceId(String dataSourceId) {
            this.dataSourceId = dataSourceId;
            return this;
        }
        public String getDataSourceId() {
            return this.dataSourceId;
        }

        public GetJobResponseBodyDataSources setMountPath(String mountPath) {
            this.mountPath = mountPath;
            return this;
        }
        public String getMountPath() {
            return this.mountPath;
        }

        public GetJobResponseBodyDataSources setUri(String uri) {
            this.uri = uri;
            return this;
        }
        public String getUri() {
            return this.uri;
        }

    }

    public static class GetJobResponseBodyPodsHistoryPods extends TeaModel {
        /**
         * <p>The runtime of the pod.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("Duration")
        public Double duration;

        /**
         * <p>The time when the pod was created (UTC).</p>
         * 
         * <strong>example:</strong>
         * <p>2021-01-12T14:36:01Z</p>
         */
        @NameInMap("GmtCreateTime")
        public String gmtCreateTime;

        /**
         * <p>The time when the pod completed (UTC).</p>
         * 
         * <strong>example:</strong>
         * <p>2021-01-12T14:36:01Z</p>
         */
        @NameInMap("GmtFinishTime")
        public String gmtFinishTime;

        /**
         * <p>The time when the pod was started (UTC).</p>
         * 
         * <strong>example:</strong>
         * <p>2021-01-12T14:36:01Z</p>
         */
        @NameInMap("GmtStartTime")
        public String gmtStartTime;

        /**
         * <p>The Pod IP address.</p>
         * 
         * <strong>example:</strong>
         * <p>10.0.1.3</p>
         */
        @NameInMap("Ip")
        public String ip;

        /**
         * <p>The name of the node.</p>
         * 
         * <strong>example:</strong>
         * <p>i-a</p>
         */
        @NameInMap("NodeName")
        public String nodeName;

        /**
         * <p>The Pod ID.</p>
         * 
         * <strong>example:</strong>
         * <p>Worker</p>
         */
        @NameInMap("PodId")
        public String podId;

        /**
         * <p>The IP addresses of the pod.</p>
         */
        @NameInMap("PodIps")
        public java.util.List<PodNetworkInterface> podIps;

        /**
         * <p>The Pod UID.</p>
         * 
         * <strong>example:</strong>
         * <p>fe846462-af2c-4521-bd6f-96787a57591d</p>
         */
        @NameInMap("PodUid")
        public String podUid;

        /**
         * <p>The resource usage type of the pod.</p>
         * 
         * <strong>example:</strong>
         * <p>Normal</p>
         */
        @NameInMap("ResourceType")
        public String resourceType;

        /**
         * <p>The pod status.</p>
         * 
         * <strong>example:</strong>
         * <p>Failed</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The pod substatus, such as the preemption status. Valid values:</p>
         * <ul>
         * <li>Normal</li>
         * <li>Evicted</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Normal</p>
         */
        @NameInMap("SubStatus")
        public String subStatus;

        /**
         * <p>The pod type.</p>
         * 
         * <strong>example:</strong>
         * <p>Worker</p>
         */
        @NameInMap("Type")
        public String type;

        /**
         * <p>The list of supported profiling types, separated by commas, such as sysom. An empty string indicates that profiling is not supported.</p>
         * 
         * <strong>example:</strong>
         * <p>sysom</p>
         */
        @NameInMap("supportedProfilingTypes")
        @Deprecated
        public String supportedProfilingTypes;

        public static GetJobResponseBodyPodsHistoryPods build(java.util.Map<String, ?> map) throws Exception {
            GetJobResponseBodyPodsHistoryPods self = new GetJobResponseBodyPodsHistoryPods();
            return TeaModel.build(map, self);
        }

        public GetJobResponseBodyPodsHistoryPods setDuration(Double duration) {
            this.duration = duration;
            return this;
        }
        public Double getDuration() {
            return this.duration;
        }

        public GetJobResponseBodyPodsHistoryPods setGmtCreateTime(String gmtCreateTime) {
            this.gmtCreateTime = gmtCreateTime;
            return this;
        }
        public String getGmtCreateTime() {
            return this.gmtCreateTime;
        }

        public GetJobResponseBodyPodsHistoryPods setGmtFinishTime(String gmtFinishTime) {
            this.gmtFinishTime = gmtFinishTime;
            return this;
        }
        public String getGmtFinishTime() {
            return this.gmtFinishTime;
        }

        public GetJobResponseBodyPodsHistoryPods setGmtStartTime(String gmtStartTime) {
            this.gmtStartTime = gmtStartTime;
            return this;
        }
        public String getGmtStartTime() {
            return this.gmtStartTime;
        }

        public GetJobResponseBodyPodsHistoryPods setIp(String ip) {
            this.ip = ip;
            return this;
        }
        public String getIp() {
            return this.ip;
        }

        public GetJobResponseBodyPodsHistoryPods setNodeName(String nodeName) {
            this.nodeName = nodeName;
            return this;
        }
        public String getNodeName() {
            return this.nodeName;
        }

        public GetJobResponseBodyPodsHistoryPods setPodId(String podId) {
            this.podId = podId;
            return this;
        }
        public String getPodId() {
            return this.podId;
        }

        public GetJobResponseBodyPodsHistoryPods setPodIps(java.util.List<PodNetworkInterface> podIps) {
            this.podIps = podIps;
            return this;
        }
        public java.util.List<PodNetworkInterface> getPodIps() {
            return this.podIps;
        }

        public GetJobResponseBodyPodsHistoryPods setPodUid(String podUid) {
            this.podUid = podUid;
            return this;
        }
        public String getPodUid() {
            return this.podUid;
        }

        public GetJobResponseBodyPodsHistoryPods setResourceType(String resourceType) {
            this.resourceType = resourceType;
            return this;
        }
        public String getResourceType() {
            return this.resourceType;
        }

        public GetJobResponseBodyPodsHistoryPods setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetJobResponseBodyPodsHistoryPods setSubStatus(String subStatus) {
            this.subStatus = subStatus;
            return this;
        }
        public String getSubStatus() {
            return this.subStatus;
        }

        public GetJobResponseBodyPodsHistoryPods setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        @Deprecated
        public GetJobResponseBodyPodsHistoryPods setSupportedProfilingTypes(String supportedProfilingTypes) {
            this.supportedProfilingTypes = supportedProfilingTypes;
            return this;
        }
        public String getSupportedProfilingTypes() {
            return this.supportedProfilingTypes;
        }

    }

    public static class GetJobResponseBodyPods extends TeaModel {
        /**
         * <p>The runtime of the pod.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("Duration")
        public Double duration;

        /**
         * <p>The time when the pod was created (UTC).</p>
         * 
         * <strong>example:</strong>
         * <p>2021-01-12T14:36:01Z</p>
         */
        @NameInMap("GmtCreateTime")
        public String gmtCreateTime;

        /**
         * <p>The time when the node completed (UTC).</p>
         * 
         * <strong>example:</strong>
         * <p>2021-01-12T15:36:05Z</p>
         */
        @NameInMap("GmtFinishTime")
        public String gmtFinishTime;

        /**
         * <p>The time when the node was started (UTC).</p>
         * 
         * <strong>example:</strong>
         * <p>2021-01-12T14:36:01Z</p>
         */
        @NameInMap("GmtStartTime")
        public String gmtStartTime;

        /**
         * <p>The historical pods.</p>
         */
        @NameInMap("HistoryPods")
        public java.util.List<GetJobResponseBodyPodsHistoryPods> historyPods;

        /**
         * <p>The network IP address of the node.</p>
         * 
         * <strong>example:</strong>
         * <p>10.0.1.2</p>
         */
        @NameInMap("Ip")
        public String ip;

        /**
         * <p>The name of the node.</p>
         * 
         * <strong>example:</strong>
         * <p>i-a</p>
         */
        @NameInMap("NodeName")
        public String nodeName;

        /**
         * <p>The node ID. You can use this ID to call the GetPodLogs and GetPodEvents operations to obtain detailed logs and events of the node.</p>
         * 
         * <strong>example:</strong>
         * <p>Worker</p>
         */
        @NameInMap("PodId")
        public String podId;

        /**
         * <p>The IP addresses of the pod.</p>
         */
        @NameInMap("PodIps")
        public java.util.List<PodNetworkInterface> podIps;

        /**
         * <p>The Pod UID.</p>
         * 
         * <strong>example:</strong>
         * <p>fe846462-af2c-4521-bd6f-96787a57591d</p>
         */
        @NameInMap("PodUid")
        public String podUid;

        /**
         * <p>The resource usage type of the pod.</p>
         * 
         * <strong>example:</strong>
         * <p>Normal</p>
         */
        @NameInMap("ResourceType")
        public String resourceType;

        /**
         * <p>The node status. Valid values:</p>
         * <ul>
         * <li>Pending</li>
         * <li>Running</li>
         * <li>Succeeded</li>
         * <li>Failed</li>
         * <li>Unknown</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Running</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The pod substatus, such as the preemption status. Valid values:</p>
         * <ul>
         * <li>Normal</li>
         * <li>Evicted</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Normal</p>
         */
        @NameInMap("SubStatus")
        public String subStatus;

        /**
         * <p>The node type, which corresponds to a JobSpec in the JobSpecs parameter of the CreateJob operation.</p>
         * 
         * <strong>example:</strong>
         * <p>Worker</p>
         */
        @NameInMap("Type")
        public String type;

        /**
         * <p>The list of supported profiling types, separated by commas, such as sysom. An empty string indicates that profiling is not supported.</p>
         * 
         * <strong>example:</strong>
         * <p>sysom</p>
         */
        @NameInMap("supportedProfilingTypes")
        @Deprecated
        public String supportedProfilingTypes;

        public static GetJobResponseBodyPods build(java.util.Map<String, ?> map) throws Exception {
            GetJobResponseBodyPods self = new GetJobResponseBodyPods();
            return TeaModel.build(map, self);
        }

        public GetJobResponseBodyPods setDuration(Double duration) {
            this.duration = duration;
            return this;
        }
        public Double getDuration() {
            return this.duration;
        }

        public GetJobResponseBodyPods setGmtCreateTime(String gmtCreateTime) {
            this.gmtCreateTime = gmtCreateTime;
            return this;
        }
        public String getGmtCreateTime() {
            return this.gmtCreateTime;
        }

        public GetJobResponseBodyPods setGmtFinishTime(String gmtFinishTime) {
            this.gmtFinishTime = gmtFinishTime;
            return this;
        }
        public String getGmtFinishTime() {
            return this.gmtFinishTime;
        }

        public GetJobResponseBodyPods setGmtStartTime(String gmtStartTime) {
            this.gmtStartTime = gmtStartTime;
            return this;
        }
        public String getGmtStartTime() {
            return this.gmtStartTime;
        }

        public GetJobResponseBodyPods setHistoryPods(java.util.List<GetJobResponseBodyPodsHistoryPods> historyPods) {
            this.historyPods = historyPods;
            return this;
        }
        public java.util.List<GetJobResponseBodyPodsHistoryPods> getHistoryPods() {
            return this.historyPods;
        }

        public GetJobResponseBodyPods setIp(String ip) {
            this.ip = ip;
            return this;
        }
        public String getIp() {
            return this.ip;
        }

        public GetJobResponseBodyPods setNodeName(String nodeName) {
            this.nodeName = nodeName;
            return this;
        }
        public String getNodeName() {
            return this.nodeName;
        }

        public GetJobResponseBodyPods setPodId(String podId) {
            this.podId = podId;
            return this;
        }
        public String getPodId() {
            return this.podId;
        }

        public GetJobResponseBodyPods setPodIps(java.util.List<PodNetworkInterface> podIps) {
            this.podIps = podIps;
            return this;
        }
        public java.util.List<PodNetworkInterface> getPodIps() {
            return this.podIps;
        }

        public GetJobResponseBodyPods setPodUid(String podUid) {
            this.podUid = podUid;
            return this;
        }
        public String getPodUid() {
            return this.podUid;
        }

        public GetJobResponseBodyPods setResourceType(String resourceType) {
            this.resourceType = resourceType;
            return this;
        }
        public String getResourceType() {
            return this.resourceType;
        }

        public GetJobResponseBodyPods setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetJobResponseBodyPods setSubStatus(String subStatus) {
            this.subStatus = subStatus;
            return this;
        }
        public String getSubStatus() {
            return this.subStatus;
        }

        public GetJobResponseBodyPods setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        @Deprecated
        public GetJobResponseBodyPods setSupportedProfilingTypes(String supportedProfilingTypes) {
            this.supportedProfilingTypes = supportedProfilingTypes;
            return this;
        }
        public String getSupportedProfilingTypes() {
            return this.supportedProfilingTypes;
        }

    }

    public static class GetJobResponseBodyProfileSpecModulesParams extends TeaModel {
        /**
         * <p>The name of the module parameter. The name must be unique within the same module.</p>
         * 
         * <strong>example:</strong>
         * <p>backend</p>
         */
        @NameInMap("Key")
        public String key;

        /**
         * <p>The value of the module parameter corresponding to the key. The value constraints of the collection configuration are verified by DLC Service.</p>
         * 
         * <strong>example:</strong>
         * <p>NonCupti</p>
         */
        @NameInMap("Value")
        public String value;

        public static GetJobResponseBodyProfileSpecModulesParams build(java.util.Map<String, ?> map) throws Exception {
            GetJobResponseBodyProfileSpecModulesParams self = new GetJobResponseBodyProfileSpecModulesParams();
            return TeaModel.build(map, self);
        }

        public GetJobResponseBodyProfileSpecModulesParams setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public GetJobResponseBodyProfileSpecModulesParams setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class GetJobResponseBodyProfileSpecModules extends TeaModel {
        /**
         * <p>The name of the collection module. Valid values: gpucuda-metric, cpu-stack, and gpu-kernel. GpuKernel is an alias for gpu-kernel.</p>
         * 
         * <strong>example:</strong>
         * <p>gpu-kernel</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The gpu-kernel module supports parameter configuration.</p>
         */
        @NameInMap("Params")
        public java.util.List<GetJobResponseBodyProfileSpecModulesParams> params;

        public static GetJobResponseBodyProfileSpecModules build(java.util.Map<String, ?> map) throws Exception {
            GetJobResponseBodyProfileSpecModules self = new GetJobResponseBodyProfileSpecModules();
            return TeaModel.build(map, self);
        }

        public GetJobResponseBodyProfileSpecModules setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetJobResponseBodyProfileSpecModules setParams(java.util.List<GetJobResponseBodyProfileSpecModulesParams> params) {
            this.params = params;
            return this;
        }
        public java.util.List<GetJobResponseBodyProfileSpecModulesParams> getParams() {
            return this.params;
        }

    }

    public static class GetJobResponseBodyProfileSpec extends TeaModel {
        /**
         * <p>If this parameter is not specified, cpu-stack and gpu-kernel are used. When you specify a module, you must provide the Name parameter. When you specify a parameter item, you must provide both the Key and Value parameters.</p>
         */
        @NameInMap("Modules")
        public java.util.List<GetJobResponseBodyProfileSpecModules> modules;

        /**
         * <p>The capture window for continuous profiling, in seconds. Valid values: 5 to 300. If this parameter is not specified, the default value 30 is used.</p>
         * 
         * <strong>example:</strong>
         * <p>30</p>
         */
        @NameInMap("WindowSeconds")
        public Integer windowSeconds;

        public static GetJobResponseBodyProfileSpec build(java.util.Map<String, ?> map) throws Exception {
            GetJobResponseBodyProfileSpec self = new GetJobResponseBodyProfileSpec();
            return TeaModel.build(map, self);
        }

        public GetJobResponseBodyProfileSpec setModules(java.util.List<GetJobResponseBodyProfileSpecModules> modules) {
            this.modules = modules;
            return this;
        }
        public java.util.List<GetJobResponseBodyProfileSpecModules> getModules() {
            return this.modules;
        }

        public GetJobResponseBodyProfileSpec setWindowSeconds(Integer windowSeconds) {
            this.windowSeconds = windowSeconds;
            return this;
        }
        public Integer getWindowSeconds() {
            return this.windowSeconds;
        }

    }

    public static class GetJobResponseBodyRestartRecordDetailErrorInfoList extends TeaModel {
        /**
         * <p>The job blacklist.</p>
         */
        @NameInMap("AddJobLevelBlacklist")
        public Boolean addJobLevelBlacklist;

        /**
         * <p>The node blacklist.</p>
         */
        @NameInMap("AddNodeToBlacklist")
        public Boolean addNodeToBlacklist;

        /**
         * <p>The detailed error message.</p>
         * 
         * <strong>example:</strong>
         * <p>The training process exited with a non-zero status.</p>
         */
        @NameInMap("DetailErrorMsg")
        public String detailErrorMsg;

        /**
         * <p>The error code.</p>
         * 
         * <strong>example:</strong>
         * <p>499</p>
         */
        @NameInMap("ErrorCode")
        public String errorCode;

        /**
         * <p>The fault message.</p>
         * 
         * <strong>example:</strong>
         * <p>Training process exited unexpectedly.</p>
         */
        @NameInMap("ErrorMsg")
        public String errorMsg;

        /**
         * <p>The error source.</p>
         * 
         * <strong>example:</strong>
         * <p>AIMaster</p>
         */
        @NameInMap("ErrorSource")
        public String errorSource;

        /**
         * <p>The node.</p>
         * 
         * <strong>example:</strong>
         * <p>i-a</p>
         */
        @NameInMap("Node")
        public String node;

        /**
         * <p>The instance.</p>
         * 
         * <strong>example:</strong>
         * <p>dlc-example-master-0</p>
         */
        @NameInMap("Pod")
        public String pod;

        /**
         * <p>Indicates whether a restart is triggered.</p>
         */
        @NameInMap("TriggerRestart")
        public Boolean triggerRestart;

        public static GetJobResponseBodyRestartRecordDetailErrorInfoList build(java.util.Map<String, ?> map) throws Exception {
            GetJobResponseBodyRestartRecordDetailErrorInfoList self = new GetJobResponseBodyRestartRecordDetailErrorInfoList();
            return TeaModel.build(map, self);
        }

        public GetJobResponseBodyRestartRecordDetailErrorInfoList setAddJobLevelBlacklist(Boolean addJobLevelBlacklist) {
            this.addJobLevelBlacklist = addJobLevelBlacklist;
            return this;
        }
        public Boolean getAddJobLevelBlacklist() {
            return this.addJobLevelBlacklist;
        }

        public GetJobResponseBodyRestartRecordDetailErrorInfoList setAddNodeToBlacklist(Boolean addNodeToBlacklist) {
            this.addNodeToBlacklist = addNodeToBlacklist;
            return this;
        }
        public Boolean getAddNodeToBlacklist() {
            return this.addNodeToBlacklist;
        }

        public GetJobResponseBodyRestartRecordDetailErrorInfoList setDetailErrorMsg(String detailErrorMsg) {
            this.detailErrorMsg = detailErrorMsg;
            return this;
        }
        public String getDetailErrorMsg() {
            return this.detailErrorMsg;
        }

        public GetJobResponseBodyRestartRecordDetailErrorInfoList setErrorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }
        public String getErrorCode() {
            return this.errorCode;
        }

        public GetJobResponseBodyRestartRecordDetailErrorInfoList setErrorMsg(String errorMsg) {
            this.errorMsg = errorMsg;
            return this;
        }
        public String getErrorMsg() {
            return this.errorMsg;
        }

        public GetJobResponseBodyRestartRecordDetailErrorInfoList setErrorSource(String errorSource) {
            this.errorSource = errorSource;
            return this;
        }
        public String getErrorSource() {
            return this.errorSource;
        }

        public GetJobResponseBodyRestartRecordDetailErrorInfoList setNode(String node) {
            this.node = node;
            return this;
        }
        public String getNode() {
            return this.node;
        }

        public GetJobResponseBodyRestartRecordDetailErrorInfoList setPod(String pod) {
            this.pod = pod;
            return this;
        }
        public String getPod() {
            return this.pod;
        }

        public GetJobResponseBodyRestartRecordDetailErrorInfoList setTriggerRestart(Boolean triggerRestart) {
            this.triggerRestart = triggerRestart;
            return this;
        }
        public Boolean getTriggerRestart() {
            return this.triggerRestart;
        }

    }

    public static class GetJobResponseBodyRestartRecord extends TeaModel {
        /**
         * <p>The fault message list.</p>
         */
        @NameInMap("DetailErrorInfoList")
        public java.util.List<GetJobResponseBodyRestartRecordDetailErrorInfoList> detailErrorInfoList;

        /**
         * <p>The number of job restarts.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("JobRestartCount")
        public Long jobRestartCount;

        /**
         * <p>The phase in which the event occurred.</p>
         * 
         * <strong>example:</strong>
         * <p>Running</p>
         */
        @NameInMap("OccurPhase")
        public String occurPhase;

        /**
         * <p>The time when the event occurred.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-01T00:00:00Z</p>
         */
        @NameInMap("OccurTime")
        public String occurTime;

        /**
         * <p>The reason.</p>
         * 
         * <strong>example:</strong>
         * <p>Training process exited unexpectedly.</p>
         */
        @NameInMap("Reason")
        public String reason;

        /**
         * <p>The restart duration in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("RestartDurationInSec")
        public Long restartDurationInSec;

        /**
         * <p>The reason for the restart failure.</p>
         * 
         * <strong>example:</strong>
         * <p>Timed out waiting for the replacement pod.</p>
         */
        @NameInMap("RestartFailReason")
        public String restartFailReason;

        /**
         * <p>The restart level, such as pod-level restart or job-level restart.</p>
         * 
         * <strong>example:</strong>
         * <p>JobLevel</p>
         */
        @NameInMap("RestartLevelType")
        public String restartLevelType;

        /**
         * <p>The list of instance names that are individually rebuilt by pod in the same recovery batch.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;dlc1234567890abc-rollout-0&quot;]</p>
         */
        @NameInMap("RestartPods")
        public java.util.List<String> restartPods;

        /**
         * <p>The list of role names that are rebuilt as a whole group by role in the current recovery batch.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;trainer&quot;]</p>
         */
        @NameInMap("RestartRoles")
        public java.util.List<String> restartRoles;

        /**
         * <p>The restart status.</p>
         * 
         * <strong>example:</strong>
         * <p>Succeeded</p>
         */
        @NameInMap("RestartStatus")
        public String restartStatus;

        /**
         * <p>TriggerID</p>
         * 
         * <strong>example:</strong>
         * <p>trigger-example-001</p>
         */
        @NameInMap("TriggerID")
        public String triggerID;

        public static GetJobResponseBodyRestartRecord build(java.util.Map<String, ?> map) throws Exception {
            GetJobResponseBodyRestartRecord self = new GetJobResponseBodyRestartRecord();
            return TeaModel.build(map, self);
        }

        public GetJobResponseBodyRestartRecord setDetailErrorInfoList(java.util.List<GetJobResponseBodyRestartRecordDetailErrorInfoList> detailErrorInfoList) {
            this.detailErrorInfoList = detailErrorInfoList;
            return this;
        }
        public java.util.List<GetJobResponseBodyRestartRecordDetailErrorInfoList> getDetailErrorInfoList() {
            return this.detailErrorInfoList;
        }

        public GetJobResponseBodyRestartRecord setJobRestartCount(Long jobRestartCount) {
            this.jobRestartCount = jobRestartCount;
            return this;
        }
        public Long getJobRestartCount() {
            return this.jobRestartCount;
        }

        public GetJobResponseBodyRestartRecord setOccurPhase(String occurPhase) {
            this.occurPhase = occurPhase;
            return this;
        }
        public String getOccurPhase() {
            return this.occurPhase;
        }

        public GetJobResponseBodyRestartRecord setOccurTime(String occurTime) {
            this.occurTime = occurTime;
            return this;
        }
        public String getOccurTime() {
            return this.occurTime;
        }

        public GetJobResponseBodyRestartRecord setReason(String reason) {
            this.reason = reason;
            return this;
        }
        public String getReason() {
            return this.reason;
        }

        public GetJobResponseBodyRestartRecord setRestartDurationInSec(Long restartDurationInSec) {
            this.restartDurationInSec = restartDurationInSec;
            return this;
        }
        public Long getRestartDurationInSec() {
            return this.restartDurationInSec;
        }

        public GetJobResponseBodyRestartRecord setRestartFailReason(String restartFailReason) {
            this.restartFailReason = restartFailReason;
            return this;
        }
        public String getRestartFailReason() {
            return this.restartFailReason;
        }

        public GetJobResponseBodyRestartRecord setRestartLevelType(String restartLevelType) {
            this.restartLevelType = restartLevelType;
            return this;
        }
        public String getRestartLevelType() {
            return this.restartLevelType;
        }

        public GetJobResponseBodyRestartRecord setRestartPods(java.util.List<String> restartPods) {
            this.restartPods = restartPods;
            return this;
        }
        public java.util.List<String> getRestartPods() {
            return this.restartPods;
        }

        public GetJobResponseBodyRestartRecord setRestartRoles(java.util.List<String> restartRoles) {
            this.restartRoles = restartRoles;
            return this;
        }
        public java.util.List<String> getRestartRoles() {
            return this.restartRoles;
        }

        public GetJobResponseBodyRestartRecord setRestartStatus(String restartStatus) {
            this.restartStatus = restartStatus;
            return this;
        }
        public String getRestartStatus() {
            return this.restartStatus;
        }

        public GetJobResponseBodyRestartRecord setTriggerID(String triggerID) {
            this.triggerID = triggerID;
            return this;
        }
        public String getTriggerID() {
            return this.triggerID;
        }

    }

    public static class GetJobResponseBodyUserVpc extends TeaModel {
        /**
         * <p>The default route. This parameter is valid only for general-purpose compute resources. Valid values:</p>
         * <p>eth0: Uses the default network interface controller (NIC) to access external networks through the public gateway.
         * eth1: Uses the user elastic network interfaces (ENIs) to access external networks through the private gateway.</p>
         * 
         * <strong>example:</strong>
         * <p>eth0</p>
         */
        @NameInMap("DefaultRoute")
        public String defaultRoute;

        /**
         * <p>The extended CIDR block. Example: 192.168.0.1/24.</p>
         */
        @NameInMap("ExtendedCidrs")
        public java.util.List<String> extendedCidrs;

        /**
         * <p>The ID of the user security group.</p>
         * 
         * <strong>example:</strong>
         * <p>sg-abcdef****</p>
         */
        @NameInMap("SecurityGroupId")
        public String securityGroupId;

        /**
         * <p>The ID of the user vSwitch.</p>
         * 
         * <strong>example:</strong>
         * <p>vs-abcdef****</p>
         */
        @NameInMap("SwitchId")
        public String switchId;

        /**
         * <p>The ID of the user VPC.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-abcdef****</p>
         */
        @NameInMap("VpcId")
        public String vpcId;

        public static GetJobResponseBodyUserVpc build(java.util.Map<String, ?> map) throws Exception {
            GetJobResponseBodyUserVpc self = new GetJobResponseBodyUserVpc();
            return TeaModel.build(map, self);
        }

        public GetJobResponseBodyUserVpc setDefaultRoute(String defaultRoute) {
            this.defaultRoute = defaultRoute;
            return this;
        }
        public String getDefaultRoute() {
            return this.defaultRoute;
        }

        public GetJobResponseBodyUserVpc setExtendedCidrs(java.util.List<String> extendedCidrs) {
            this.extendedCidrs = extendedCidrs;
            return this;
        }
        public java.util.List<String> getExtendedCidrs() {
            return this.extendedCidrs;
        }

        public GetJobResponseBodyUserVpc setSecurityGroupId(String securityGroupId) {
            this.securityGroupId = securityGroupId;
            return this;
        }
        public String getSecurityGroupId() {
            return this.securityGroupId;
        }

        public GetJobResponseBodyUserVpc setSwitchId(String switchId) {
            this.switchId = switchId;
            return this;
        }
        public String getSwitchId() {
            return this.switchId;
        }

        public GetJobResponseBodyUserVpc setVpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public String getVpcId() {
            return this.vpcId;
        }

    }

}
