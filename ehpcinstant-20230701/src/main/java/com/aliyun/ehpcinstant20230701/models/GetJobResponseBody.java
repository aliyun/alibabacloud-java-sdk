// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ehpcinstant20230701.models;

import com.aliyun.tea.*;

public class GetJobResponseBody extends TeaModel {
    /**
     * <p>The job details.</p>
     */
    @NameInMap("JobInfo")
    public GetJobResponseBodyJobInfo jobInfo;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>896D338C-E4F4-41EC-A154-D605E5DE****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetJobResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetJobResponseBody self = new GetJobResponseBody();
        return TeaModel.build(map, self);
    }

    public GetJobResponseBody setJobInfo(GetJobResponseBodyJobInfo jobInfo) {
        this.jobInfo = jobInfo;
        return this;
    }
    public GetJobResponseBodyJobInfo getJobInfo() {
        return this.jobInfo;
    }

    public GetJobResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetJobResponseBodyJobInfoDependencyPolicyJobDependency extends TeaModel {
        /**
         * <p>The job ID.</p>
         * 
         * <strong>example:</strong>
         * <p>job-bjxxxxxxxxxxxx</p>
         */
        @NameInMap("JobId")
        public String jobId;

        /**
         * <p>The dependency type. Valid values:</p>
         * <ul>
         * <li>AfterSucceeded: All subtasks of the dependent job or array job run successfully (the exit code is 0).</li>
         * <li>AfterFailed: Any subtask of the dependent job or array job fails (the exit code is not 0).</li>
         * <li>AfterAny: The dependent job finishes running, regardless of success or failure.</li>
         * <li>AfterCorresponding: The corresponding subtask of the dependent array job runs successfully (the exit code is 0).
         * Default value: AfterSucceeded.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>AfterSucceeded</p>
         */
        @NameInMap("Type")
        public String type;

        public static GetJobResponseBodyJobInfoDependencyPolicyJobDependency build(java.util.Map<String, ?> map) throws Exception {
            GetJobResponseBodyJobInfoDependencyPolicyJobDependency self = new GetJobResponseBodyJobInfoDependencyPolicyJobDependency();
            return TeaModel.build(map, self);
        }

        public GetJobResponseBodyJobInfoDependencyPolicyJobDependency setJobId(String jobId) {
            this.jobId = jobId;
            return this;
        }
        public String getJobId() {
            return this.jobId;
        }

        public GetJobResponseBodyJobInfoDependencyPolicyJobDependency setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class GetJobResponseBodyJobInfoDependencyPolicy extends TeaModel {
        /**
         * <p>The job dependencies. A maximum of 10 dependencies are supported.</p>
         */
        @NameInMap("JobDependency")
        public java.util.List<GetJobResponseBodyJobInfoDependencyPolicyJobDependency> jobDependency;

        public static GetJobResponseBodyJobInfoDependencyPolicy build(java.util.Map<String, ?> map) throws Exception {
            GetJobResponseBodyJobInfoDependencyPolicy self = new GetJobResponseBodyJobInfoDependencyPolicy();
            return TeaModel.build(map, self);
        }

        public GetJobResponseBodyJobInfoDependencyPolicy setJobDependency(java.util.List<GetJobResponseBodyJobInfoDependencyPolicyJobDependency> jobDependency) {
            this.jobDependency = jobDependency;
            return this;
        }
        public java.util.List<GetJobResponseBodyJobInfoDependencyPolicyJobDependency> getJobDependency() {
            return this.jobDependency;
        }

    }

    public static class GetJobResponseBodyJobInfoDeploymentPolicyNetwork extends TeaModel {
        /**
         * <p>Specifies whether to create the resource in the zone corresponding to the passed vSwitch parameter. Valid values:</p>
         * <ul>
         * <li><p>true: The resource is created in the zone corresponding to the passed vSwitch parameter.</p>
         * </li>
         * <li><p>false: The resource is created in any zone with available resources.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("EnableENIMapping")
        public Boolean enableENIMapping;

        /**
         * <p>Specifies whether to create a public IP address.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("EnableExternalIpAddress")
        public Boolean enableExternalIpAddress;

        /**
         * <p>The VPC connection ID.</p>
         * 
         * <strong>example:</strong>
         * <p>vc-xxx</p>
         */
        @NameInMap("VpcConnectionId")
        public String vpcConnectionId;

        /**
         * <p>The vSwitch array.</p>
         */
        @NameInMap("Vswitch")
        public java.util.List<String> vswitch;

        public static GetJobResponseBodyJobInfoDeploymentPolicyNetwork build(java.util.Map<String, ?> map) throws Exception {
            GetJobResponseBodyJobInfoDeploymentPolicyNetwork self = new GetJobResponseBodyJobInfoDeploymentPolicyNetwork();
            return TeaModel.build(map, self);
        }

        public GetJobResponseBodyJobInfoDeploymentPolicyNetwork setEnableENIMapping(Boolean enableENIMapping) {
            this.enableENIMapping = enableENIMapping;
            return this;
        }
        public Boolean getEnableENIMapping() {
            return this.enableENIMapping;
        }

        public GetJobResponseBodyJobInfoDeploymentPolicyNetwork setEnableExternalIpAddress(Boolean enableExternalIpAddress) {
            this.enableExternalIpAddress = enableExternalIpAddress;
            return this;
        }
        public Boolean getEnableExternalIpAddress() {
            return this.enableExternalIpAddress;
        }

        public GetJobResponseBodyJobInfoDeploymentPolicyNetwork setVpcConnectionId(String vpcConnectionId) {
            this.vpcConnectionId = vpcConnectionId;
            return this;
        }
        public String getVpcConnectionId() {
            return this.vpcConnectionId;
        }

        public GetJobResponseBodyJobInfoDeploymentPolicyNetwork setVswitch(java.util.List<String> vswitch) {
            this.vswitch = vswitch;
            return this;
        }
        public java.util.List<String> getVswitch() {
            return this.vswitch;
        }

    }

    public static class GetJobResponseBodyJobInfoDeploymentPolicyTags extends TeaModel {
        /**
         * <p>The job tag key.</p>
         * 
         * <strong>example:</strong>
         * <p>TestKey</p>
         */
        @NameInMap("TagKey")
        public String tagKey;

        /**
         * <p>The job tag value.</p>
         * 
         * <strong>example:</strong>
         * <p>TestValue</p>
         */
        @NameInMap("TagValue")
        public String tagValue;

        public static GetJobResponseBodyJobInfoDeploymentPolicyTags build(java.util.Map<String, ?> map) throws Exception {
            GetJobResponseBodyJobInfoDeploymentPolicyTags self = new GetJobResponseBodyJobInfoDeploymentPolicyTags();
            return TeaModel.build(map, self);
        }

        public GetJobResponseBodyJobInfoDeploymentPolicyTags setTagKey(String tagKey) {
            this.tagKey = tagKey;
            return this;
        }
        public String getTagKey() {
            return this.tagKey;
        }

        public GetJobResponseBodyJobInfoDeploymentPolicyTags setTagValue(String tagValue) {
            this.tagValue = tagValue;
            return this;
        }
        public String getTagValue() {
            return this.tagValue;
        }

    }

    public static class GetJobResponseBodyJobInfoDeploymentPolicy extends TeaModel {
        /**
         * <p>The resource type. Currently, only Dedicated is supported. To use this value, you must apply to be added to the whitelist.</p>
         * 
         * <strong>example:</strong>
         * <p>Dedicated</p>
         */
        @NameInMap("AllocationSpec")
        public String allocationSpec;

        /**
         * <p>The computing power level. Valid values:</p>
         * <ul>
         * <li>General: general-purpose.</li>
         * <li>Performance: high-performance.</li>
         * </ul>
         * <p>Default value: General.</p>
         * 
         * <strong>example:</strong>
         * <p>General</p>
         */
        @NameInMap("Level")
        public String level;

        /**
         * <p>The network configuration information.</p>
         */
        @NameInMap("Network")
        public GetJobResponseBodyJobInfoDeploymentPolicyNetwork network;

        /**
         * <p>The resource pool.</p>
         * 
         * <strong>example:</strong>
         * <p>testpool</p>
         */
        @NameInMap("Pool")
        public String pool;

        /**
         * <p>The priority.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Priority")
        public Integer priority;

        /**
         * <p>The list of job tags.</p>
         */
        @NameInMap("Tags")
        public java.util.List<GetJobResponseBodyJobInfoDeploymentPolicyTags> tags;

        public static GetJobResponseBodyJobInfoDeploymentPolicy build(java.util.Map<String, ?> map) throws Exception {
            GetJobResponseBodyJobInfoDeploymentPolicy self = new GetJobResponseBodyJobInfoDeploymentPolicy();
            return TeaModel.build(map, self);
        }

        public GetJobResponseBodyJobInfoDeploymentPolicy setAllocationSpec(String allocationSpec) {
            this.allocationSpec = allocationSpec;
            return this;
        }
        public String getAllocationSpec() {
            return this.allocationSpec;
        }

        public GetJobResponseBodyJobInfoDeploymentPolicy setLevel(String level) {
            this.level = level;
            return this;
        }
        public String getLevel() {
            return this.level;
        }

        public GetJobResponseBodyJobInfoDeploymentPolicy setNetwork(GetJobResponseBodyJobInfoDeploymentPolicyNetwork network) {
            this.network = network;
            return this;
        }
        public GetJobResponseBodyJobInfoDeploymentPolicyNetwork getNetwork() {
            return this.network;
        }

        public GetJobResponseBodyJobInfoDeploymentPolicy setPool(String pool) {
            this.pool = pool;
            return this;
        }
        public String getPool() {
            return this.pool;
        }

        public GetJobResponseBodyJobInfoDeploymentPolicy setPriority(Integer priority) {
            this.priority = priority;
            return this;
        }
        public Integer getPriority() {
            return this.priority;
        }

        public GetJobResponseBodyJobInfoDeploymentPolicy setTags(java.util.List<GetJobResponseBodyJobInfoDeploymentPolicyTags> tags) {
            this.tags = tags;
            return this;
        }
        public java.util.List<GetJobResponseBodyJobInfoDeploymentPolicyTags> getTags() {
            return this.tags;
        }

    }

    public static class GetJobResponseBodyJobInfoSecurityPolicyFireWallPolicy extends TeaModel {
        /**
         * <p>The firewall policy array.</p>
         */
        @NameInMap("FirewallPolicyIds")
        public java.util.List<String> firewallPolicyIds;

        public static GetJobResponseBodyJobInfoSecurityPolicyFireWallPolicy build(java.util.Map<String, ?> map) throws Exception {
            GetJobResponseBodyJobInfoSecurityPolicyFireWallPolicy self = new GetJobResponseBodyJobInfoSecurityPolicyFireWallPolicy();
            return TeaModel.build(map, self);
        }

        public GetJobResponseBodyJobInfoSecurityPolicyFireWallPolicy setFirewallPolicyIds(java.util.List<String> firewallPolicyIds) {
            this.firewallPolicyIds = firewallPolicyIds;
            return this;
        }
        public java.util.List<String> getFirewallPolicyIds() {
            return this.firewallPolicyIds;
        }

    }

    public static class GetJobResponseBodyJobInfoSecurityPolicySecurityGroup extends TeaModel {
        /**
         * <p>The security group ID array.</p>
         */
        @NameInMap("SecurityGroupIds")
        public java.util.List<String> securityGroupIds;

        public static GetJobResponseBodyJobInfoSecurityPolicySecurityGroup build(java.util.Map<String, ?> map) throws Exception {
            GetJobResponseBodyJobInfoSecurityPolicySecurityGroup self = new GetJobResponseBodyJobInfoSecurityPolicySecurityGroup();
            return TeaModel.build(map, self);
        }

        public GetJobResponseBodyJobInfoSecurityPolicySecurityGroup setSecurityGroupIds(java.util.List<String> securityGroupIds) {
            this.securityGroupIds = securityGroupIds;
            return this;
        }
        public java.util.List<String> getSecurityGroupIds() {
            return this.securityGroupIds;
        }

    }

    public static class GetJobResponseBodyJobInfoSecurityPolicy extends TeaModel {
        /**
         * <p>The firewall policy.</p>
         */
        @NameInMap("FireWallPolicy")
        public GetJobResponseBodyJobInfoSecurityPolicyFireWallPolicy fireWallPolicy;

        /**
         * <p>The security group.</p>
         */
        @NameInMap("SecurityGroup")
        public GetJobResponseBodyJobInfoSecurityPolicySecurityGroup securityGroup;

        public static GetJobResponseBodyJobInfoSecurityPolicy build(java.util.Map<String, ?> map) throws Exception {
            GetJobResponseBodyJobInfoSecurityPolicy self = new GetJobResponseBodyJobInfoSecurityPolicy();
            return TeaModel.build(map, self);
        }

        public GetJobResponseBodyJobInfoSecurityPolicy setFireWallPolicy(GetJobResponseBodyJobInfoSecurityPolicyFireWallPolicy fireWallPolicy) {
            this.fireWallPolicy = fireWallPolicy;
            return this;
        }
        public GetJobResponseBodyJobInfoSecurityPolicyFireWallPolicy getFireWallPolicy() {
            return this.fireWallPolicy;
        }

        public GetJobResponseBodyJobInfoSecurityPolicy setSecurityGroup(GetJobResponseBodyJobInfoSecurityPolicySecurityGroup securityGroup) {
            this.securityGroup = securityGroup;
            return this;
        }
        public GetJobResponseBodyJobInfoSecurityPolicySecurityGroup getSecurityGroup() {
            return this.securityGroup;
        }

    }

    public static class GetJobResponseBodyJobInfoTasksExecutorPolicyArraySpec extends TeaModel {
        /**
         * <p>The end value of the array job index. Valid values: 0 to 4999. The value must be greater than or equal to IndexStart.</p>
         * 
         * <strong>example:</strong>
         * <p>9</p>
         */
        @NameInMap("IndexEnd")
        public Integer indexEnd;

        /**
         * <p>The start value of the array job index. Valid values: 0 to 4999.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("IndexStart")
        public Integer indexStart;

        /**
         * <p>The step size of the array job index.</p>
         * <blockquote>
         * <p>For example, if IndexStart is 1, IndexEnd is 5, and IndexStep is 2, the array job contains three subtasks with indexes 1, 3, and 5.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("IndexStep")
        public Integer indexStep;

        public static GetJobResponseBodyJobInfoTasksExecutorPolicyArraySpec build(java.util.Map<String, ?> map) throws Exception {
            GetJobResponseBodyJobInfoTasksExecutorPolicyArraySpec self = new GetJobResponseBodyJobInfoTasksExecutorPolicyArraySpec();
            return TeaModel.build(map, self);
        }

        public GetJobResponseBodyJobInfoTasksExecutorPolicyArraySpec setIndexEnd(Integer indexEnd) {
            this.indexEnd = indexEnd;
            return this;
        }
        public Integer getIndexEnd() {
            return this.indexEnd;
        }

        public GetJobResponseBodyJobInfoTasksExecutorPolicyArraySpec setIndexStart(Integer indexStart) {
            this.indexStart = indexStart;
            return this;
        }
        public Integer getIndexStart() {
            return this.indexStart;
        }

        public GetJobResponseBodyJobInfoTasksExecutorPolicyArraySpec setIndexStep(Integer indexStep) {
            this.indexStep = indexStep;
            return this;
        }
        public Integer getIndexStep() {
            return this.indexStep;
        }

    }

    public static class GetJobResponseBodyJobInfoTasksExecutorPolicy extends TeaModel {
        /**
         * <p>The array job details.</p>
         */
        @NameInMap("ArraySpec")
        public GetJobResponseBodyJobInfoTasksExecutorPolicyArraySpec arraySpec;

        /**
         * <p>The maximum number of nodes for job execution.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("MaxCount")
        public Integer maxCount;

        public static GetJobResponseBodyJobInfoTasksExecutorPolicy build(java.util.Map<String, ?> map) throws Exception {
            GetJobResponseBodyJobInfoTasksExecutorPolicy self = new GetJobResponseBodyJobInfoTasksExecutorPolicy();
            return TeaModel.build(map, self);
        }

        public GetJobResponseBodyJobInfoTasksExecutorPolicy setArraySpec(GetJobResponseBodyJobInfoTasksExecutorPolicyArraySpec arraySpec) {
            this.arraySpec = arraySpec;
            return this;
        }
        public GetJobResponseBodyJobInfoTasksExecutorPolicyArraySpec getArraySpec() {
            return this.arraySpec;
        }

        public GetJobResponseBodyJobInfoTasksExecutorPolicy setMaxCount(Integer maxCount) {
            this.maxCount = maxCount;
            return this;
        }
        public Integer getMaxCount() {
            return this.maxCount;
        }

    }

    public static class GetJobResponseBodyJobInfoTasksExecutorStatus extends TeaModel {
        /**
         * <p>The sub-job ID.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("ArrayId")
        public Integer arrayId;

        /**
         * <p>The time when the job was created. The time is in the YYYY-MM-DD HH:mm:ss format.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-02-04 13:54:10</p>
         */
        @NameInMap("CreateTime")
        public String createTime;

        /**
         * <p>The time when the job ended. The time is in the YYYY-MM-DD HH:mm:ss format.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-02-04 13:54:10</p>
         */
        @NameInMap("EndTime")
        public String endTime;

        /**
         * <p>The time when the job started. The time is in the YYYY-MM-DD HH:mm:ss format.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-02-04 13:54:10</p>
         */
        @NameInMap("StartTime")
        public String startTime;

        /**
         * <p>The job status.</p>
         * 
         * <strong>example:</strong>
         * <p>Running</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The description of the status reason.</p>
         * 
         * <strong>example:</strong>
         * <p>Creating executor</p>
         */
        @NameInMap("StatusReason")
        public String statusReason;

        public static GetJobResponseBodyJobInfoTasksExecutorStatus build(java.util.Map<String, ?> map) throws Exception {
            GetJobResponseBodyJobInfoTasksExecutorStatus self = new GetJobResponseBodyJobInfoTasksExecutorStatus();
            return TeaModel.build(map, self);
        }

        public GetJobResponseBodyJobInfoTasksExecutorStatus setArrayId(Integer arrayId) {
            this.arrayId = arrayId;
            return this;
        }
        public Integer getArrayId() {
            return this.arrayId;
        }

        public GetJobResponseBodyJobInfoTasksExecutorStatus setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public GetJobResponseBodyJobInfoTasksExecutorStatus setEndTime(String endTime) {
            this.endTime = endTime;
            return this;
        }
        public String getEndTime() {
            return this.endTime;
        }

        public GetJobResponseBodyJobInfoTasksExecutorStatus setStartTime(String startTime) {
            this.startTime = startTime;
            return this;
        }
        public String getStartTime() {
            return this.startTime;
        }

        public GetJobResponseBodyJobInfoTasksExecutorStatus setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetJobResponseBodyJobInfoTasksExecutorStatus setStatusReason(String statusReason) {
            this.statusReason = statusReason;
            return this;
        }
        public String getStatusReason() {
            return this.statusReason;
        }

    }

    public static class GetJobResponseBodyJobInfoTasksTaskSpecResourceDisks extends TeaModel {
        /**
         * <p>The size of the cloud disk.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("Size")
        public Integer size;

        /**
         * <p>The cloud disk type. Valid values:</p>
         * <ul>
         * <li>System: system cloud disk.</li>
         * <li>Data: data cloud disk.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>System</p>
         */
        @NameInMap("Type")
        public String type;

        public static GetJobResponseBodyJobInfoTasksTaskSpecResourceDisks build(java.util.Map<String, ?> map) throws Exception {
            GetJobResponseBodyJobInfoTasksTaskSpecResourceDisks self = new GetJobResponseBodyJobInfoTasksTaskSpecResourceDisks();
            return TeaModel.build(map, self);
        }

        public GetJobResponseBodyJobInfoTasksTaskSpecResourceDisks setSize(Integer size) {
            this.size = size;
            return this;
        }
        public Integer getSize() {
            return this.size;
        }

        public GetJobResponseBodyJobInfoTasksTaskSpecResourceDisks setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class GetJobResponseBodyJobInfoTasksTaskSpecResource extends TeaModel {
        /**
         * <p>The number of CPUs used to run the job.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Cores")
        public Float cores;

        /**
         * <p>The cloud disk array.</p>
         */
        @NameInMap("Disks")
        public java.util.List<GetJobResponseBodyJobInfoTasksTaskSpecResourceDisks> disks;

        /**
         * <p>Specifies whether to enable hyper-threading in the runtime environment. Default value: true.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("EnableHT")
        public Boolean enableHT;

        /**
         * <p>The hostname prefix of the runtime environment. The following limits apply:</p>
         * <ul>
         * <li>Periods (.) and hyphens (-) cannot be used as the first or last character, and cannot be used consecutively.</li>
         * <li>Windows environment: The length cannot exceed 10 characters. Periods (.) are not supported, and the name cannot contain only digits. It can contain uppercase and lowercase letters, digits, and hyphens (-).</li>
         * <li>Linux environment: The length cannot exceed 32 characters. Multiple periods (.) are supported. The string between two periods is a segment, and each segment can contain uppercase and lowercase letters, digits, and hyphens (-).</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>compute</p>
         */
        @NameInMap("HostNamePrefix")
        public String hostNamePrefix;

        /**
         * <p>The instance types of the runtime environment. A maximum of five instance types are supported.</p>
         */
        @NameInMap("InstanceTypes")
        public java.util.List<String> instanceTypes;

        /**
         * <p>The total amount of memory resources. Unit: GiB.</p>
         * 
         * <strong>example:</strong>
         * <p>4</p>
         */
        @NameInMap("Memory")
        public Integer memory;

        public static GetJobResponseBodyJobInfoTasksTaskSpecResource build(java.util.Map<String, ?> map) throws Exception {
            GetJobResponseBodyJobInfoTasksTaskSpecResource self = new GetJobResponseBodyJobInfoTasksTaskSpecResource();
            return TeaModel.build(map, self);
        }

        public GetJobResponseBodyJobInfoTasksTaskSpecResource setCores(Float cores) {
            this.cores = cores;
            return this;
        }
        public Float getCores() {
            return this.cores;
        }

        public GetJobResponseBodyJobInfoTasksTaskSpecResource setDisks(java.util.List<GetJobResponseBodyJobInfoTasksTaskSpecResourceDisks> disks) {
            this.disks = disks;
            return this;
        }
        public java.util.List<GetJobResponseBodyJobInfoTasksTaskSpecResourceDisks> getDisks() {
            return this.disks;
        }

        public GetJobResponseBodyJobInfoTasksTaskSpecResource setEnableHT(Boolean enableHT) {
            this.enableHT = enableHT;
            return this;
        }
        public Boolean getEnableHT() {
            return this.enableHT;
        }

        public GetJobResponseBodyJobInfoTasksTaskSpecResource setHostNamePrefix(String hostNamePrefix) {
            this.hostNamePrefix = hostNamePrefix;
            return this;
        }
        public String getHostNamePrefix() {
            return this.hostNamePrefix;
        }

        public GetJobResponseBodyJobInfoTasksTaskSpecResource setInstanceTypes(java.util.List<String> instanceTypes) {
            this.instanceTypes = instanceTypes;
            return this;
        }
        public java.util.List<String> getInstanceTypes() {
            return this.instanceTypes;
        }

        public GetJobResponseBodyJobInfoTasksTaskSpecResource setMemory(Integer memory) {
            this.memory = memory;
            return this;
        }
        public Integer getMemory() {
            return this.memory;
        }

    }

    public static class GetJobResponseBodyJobInfoTasksTaskSpecRetryPolicyExitCodeActions extends TeaModel {
        /**
         * <p>The next action of the task. Valid values:</p>
         * <ul>
         * <li><p>Retry: The job starts a new retry when a specific exit code is matched.</p>
         * </li>
         * <li><p>Exit: The job exits when a specific exit code is matched.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Exit</p>
         */
        @NameInMap("Action")
        public String action;

        /**
         * <p>The task exit code, which is used together with Action to form a job retry rule. Valid values: 0 to 255.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ExitCode")
        public Long exitCode;

        public static GetJobResponseBodyJobInfoTasksTaskSpecRetryPolicyExitCodeActions build(java.util.Map<String, ?> map) throws Exception {
            GetJobResponseBodyJobInfoTasksTaskSpecRetryPolicyExitCodeActions self = new GetJobResponseBodyJobInfoTasksTaskSpecRetryPolicyExitCodeActions();
            return TeaModel.build(map, self);
        }

        public GetJobResponseBodyJobInfoTasksTaskSpecRetryPolicyExitCodeActions setAction(String action) {
            this.action = action;
            return this;
        }
        public String getAction() {
            return this.action;
        }

        public GetJobResponseBodyJobInfoTasksTaskSpecRetryPolicyExitCodeActions setExitCode(Long exitCode) {
            this.exitCode = exitCode;
            return this;
        }
        public Long getExitCode() {
            return this.exitCode;
        }

    }

    public static class GetJobResponseBodyJobInfoTasksTaskSpecRetryPolicy extends TeaModel {
        /**
         * <p>The retry rules. A maximum of 10 rules are supported.</p>
         */
        @NameInMap("ExitCodeActions")
        public java.util.List<GetJobResponseBodyJobInfoTasksTaskSpecRetryPolicyExitCodeActions> exitCodeActions;

        /**
         * <p>The number of retries. Valid values: 1 to 10. Default value: 3.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("RetryCount")
        public Integer retryCount;

        public static GetJobResponseBodyJobInfoTasksTaskSpecRetryPolicy build(java.util.Map<String, ?> map) throws Exception {
            GetJobResponseBodyJobInfoTasksTaskSpecRetryPolicy self = new GetJobResponseBodyJobInfoTasksTaskSpecRetryPolicy();
            return TeaModel.build(map, self);
        }

        public GetJobResponseBodyJobInfoTasksTaskSpecRetryPolicy setExitCodeActions(java.util.List<GetJobResponseBodyJobInfoTasksTaskSpecRetryPolicyExitCodeActions> exitCodeActions) {
            this.exitCodeActions = exitCodeActions;
            return this;
        }
        public java.util.List<GetJobResponseBodyJobInfoTasksTaskSpecRetryPolicyExitCodeActions> getExitCodeActions() {
            return this.exitCodeActions;
        }

        public GetJobResponseBodyJobInfoTasksTaskSpecRetryPolicy setRetryCount(Integer retryCount) {
            this.retryCount = retryCount;
            return this;
        }
        public Integer getRetryCount() {
            return this.retryCount;
        }

    }

    public static class GetJobResponseBodyJobInfoTasksTaskSpecTaskExecutorVM extends TeaModel {
        /**
         * <p>The image ID.</p>
         * 
         * <strong>example:</strong>
         * <p>m-xxxx</p>
         */
        @NameInMap("Image")
        public String image;

        /**
         * <p>The pre-processing script. The script must be Base64-encoded.</p>
         * 
         * <strong>example:</strong>
         * <p>ZWNobyAiMTIzNCIgPiBgZGF0ZSArJXNg</p>
         */
        @NameInMap("PrologScript")
        public String prologScript;

        /**
         * <p>The job execution script. The script must be Base64-encoded.</p>
         * 
         * <strong>example:</strong>
         * <p>ZWNobyAiMTIzNCIgPiBgZGF0ZSArJXNg</p>
         */
        @NameInMap("Script")
        public String script;

        public static GetJobResponseBodyJobInfoTasksTaskSpecTaskExecutorVM build(java.util.Map<String, ?> map) throws Exception {
            GetJobResponseBodyJobInfoTasksTaskSpecTaskExecutorVM self = new GetJobResponseBodyJobInfoTasksTaskSpecTaskExecutorVM();
            return TeaModel.build(map, self);
        }

        public GetJobResponseBodyJobInfoTasksTaskSpecTaskExecutorVM setImage(String image) {
            this.image = image;
            return this;
        }
        public String getImage() {
            return this.image;
        }

        public GetJobResponseBodyJobInfoTasksTaskSpecTaskExecutorVM setPrologScript(String prologScript) {
            this.prologScript = prologScript;
            return this;
        }
        public String getPrologScript() {
            return this.prologScript;
        }

        public GetJobResponseBodyJobInfoTasksTaskSpecTaskExecutorVM setScript(String script) {
            this.script = script;
            return this;
        }
        public String getScript() {
            return this.script;
        }

    }

    public static class GetJobResponseBodyJobInfoTasksTaskSpecTaskExecutor extends TeaModel {
        /**
         * <p>The ECS instance.</p>
         */
        @NameInMap("VM")
        public GetJobResponseBodyJobInfoTasksTaskSpecTaskExecutorVM VM;

        public static GetJobResponseBodyJobInfoTasksTaskSpecTaskExecutor build(java.util.Map<String, ?> map) throws Exception {
            GetJobResponseBodyJobInfoTasksTaskSpecTaskExecutor self = new GetJobResponseBodyJobInfoTasksTaskSpecTaskExecutor();
            return TeaModel.build(map, self);
        }

        public GetJobResponseBodyJobInfoTasksTaskSpecTaskExecutor setVM(GetJobResponseBodyJobInfoTasksTaskSpecTaskExecutorVM VM) {
            this.VM = VM;
            return this;
        }
        public GetJobResponseBodyJobInfoTasksTaskSpecTaskExecutorVM getVM() {
            return this.VM;
        }

    }

    public static class GetJobResponseBodyJobInfoTasksTaskSpecVolumeMount extends TeaModel {
        /**
         * <p>The list of mount parameters for the data volume. The parameters are in key-value pair format and passed in JSON.</p>
         * <ul>
         * <li><p>Sample format for mounting a NAS file system: {&quot;server&quot;:&quot;xxxxx-xxxxx.cn-heyuan.nas.aliyuncs.com&quot;,&quot;vers&quot;:&quot;3&quot;,&quot;path&quot;:&quot;/data&quot;,&quot;options&quot;:&quot;nolock,tcp,noresvport&quot;}</p>
         * <blockquote>
         * <p>server indicates the mount target address of the NAS file system. path indicates the subdirectory under the NAS path, which must start with a forward slash (/) and already exist. vers indicates the NFS protocol version used to mount the NAS file system. We recommend that you use v3. options indicates the custom parameters used when mounting the NAS file system, in the format of &quot;xxx,xxx,xxx&quot;.</p>
         * </blockquote>
         * </li>
         * <li><p>Sample format for mounting an OSS bucket: {&quot;bucket&quot;:&quot;xxxxx&quot;, &quot;url&quot;:&quot;oss-cn-heyuan-internal.aliyuncs.com&quot;,&quot;path&quot;:&quot;/data&quot;,&quot;akId&quot;:&quot;xxxxx&quot;,&quot;akSecret&quot;:&quot;xxxxx&quot;}</p>
         * <blockquote>
         * <p>bucket indicates the name of the OSS bucket. url indicates the endpoint of the OSS bucket. You can log on to the OSS console and obtain the endpoint on the Overview page of the bucket. path indicates the directory structure relative to the root directory of the bucket when mounting. The default value is /, and the directory must already exist. akId indicates the AccessKey ID used for direct authorization. akSecret indicates the AccessKey secret used for direct authorization.</p>
         * </blockquote>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>{&quot;bucket&quot;:&quot;demo-bucket&quot;,&quot;otherOpts&quot;:&quot;-o allow_other&quot;,&quot;url&quot;:&quot;oss-cn-hangzhou.aliyuncs.com&quot;}</p>
         */
        @NameInMap("MountOptions")
        public String mountOptions;

        /**
         * <p>The directory where the data volume is mounted.</p>
         * <blockquote>
         * <p>The content in the mount directory is directly overwritten by the content of the volume. Use this parameter with caution.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>/cromwell_inputs/1234abcd</p>
         */
        @NameInMap("MountPath")
        public String mountPath;

        /**
         * <p>The supported data volume types. Valid values:</p>
         * <ul>
         * <li>alicloud/nas: mounts a NAS file system.</li>
         * <li>alicloud/oss: mounts an OSS bucket.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>alicloud/nas</p>
         */
        @NameInMap("VolumeDriver")
        public String volumeDriver;

        public static GetJobResponseBodyJobInfoTasksTaskSpecVolumeMount build(java.util.Map<String, ?> map) throws Exception {
            GetJobResponseBodyJobInfoTasksTaskSpecVolumeMount self = new GetJobResponseBodyJobInfoTasksTaskSpecVolumeMount();
            return TeaModel.build(map, self);
        }

        public GetJobResponseBodyJobInfoTasksTaskSpecVolumeMount setMountOptions(String mountOptions) {
            this.mountOptions = mountOptions;
            return this;
        }
        public String getMountOptions() {
            return this.mountOptions;
        }

        public GetJobResponseBodyJobInfoTasksTaskSpecVolumeMount setMountPath(String mountPath) {
            this.mountPath = mountPath;
            return this;
        }
        public String getMountPath() {
            return this.mountPath;
        }

        public GetJobResponseBodyJobInfoTasksTaskSpecVolumeMount setVolumeDriver(String volumeDriver) {
            this.volumeDriver = volumeDriver;
            return this;
        }
        public String getVolumeDriver() {
            return this.volumeDriver;
        }

    }

    public static class GetJobResponseBodyJobInfoTasksTaskSpec extends TeaModel {
        /**
         * <p>The list of dataset IDs.</p>
         */
        @NameInMap("DatasetIds")
        public java.util.List<String> datasetIds;

        /**
         * <p>The resource information.</p>
         */
        @NameInMap("Resource")
        public GetJobResponseBodyJobInfoTasksTaskSpecResource resource;

        /**
         * <p>The task retry policy.</p>
         */
        @NameInMap("RetryPolicy")
        public GetJobResponseBodyJobInfoTasksTaskSpecRetryPolicy retryPolicy;

        /**
         * <p>The task execution configuration.</p>
         */
        @NameInMap("TaskExecutor")
        public java.util.List<GetJobResponseBodyJobInfoTasksTaskSpecTaskExecutor> taskExecutor;

        /**
         * <p>The list of data volumes mounted to the task. A maximum of 10 data volumes are supported.</p>
         */
        @NameInMap("VolumeMount")
        public java.util.List<GetJobResponseBodyJobInfoTasksTaskSpecVolumeMount> volumeMount;

        public static GetJobResponseBodyJobInfoTasksTaskSpec build(java.util.Map<String, ?> map) throws Exception {
            GetJobResponseBodyJobInfoTasksTaskSpec self = new GetJobResponseBodyJobInfoTasksTaskSpec();
            return TeaModel.build(map, self);
        }

        public GetJobResponseBodyJobInfoTasksTaskSpec setDatasetIds(java.util.List<String> datasetIds) {
            this.datasetIds = datasetIds;
            return this;
        }
        public java.util.List<String> getDatasetIds() {
            return this.datasetIds;
        }

        public GetJobResponseBodyJobInfoTasksTaskSpec setResource(GetJobResponseBodyJobInfoTasksTaskSpecResource resource) {
            this.resource = resource;
            return this;
        }
        public GetJobResponseBodyJobInfoTasksTaskSpecResource getResource() {
            return this.resource;
        }

        public GetJobResponseBodyJobInfoTasksTaskSpec setRetryPolicy(GetJobResponseBodyJobInfoTasksTaskSpecRetryPolicy retryPolicy) {
            this.retryPolicy = retryPolicy;
            return this;
        }
        public GetJobResponseBodyJobInfoTasksTaskSpecRetryPolicy getRetryPolicy() {
            return this.retryPolicy;
        }

        public GetJobResponseBodyJobInfoTasksTaskSpec setTaskExecutor(java.util.List<GetJobResponseBodyJobInfoTasksTaskSpecTaskExecutor> taskExecutor) {
            this.taskExecutor = taskExecutor;
            return this;
        }
        public java.util.List<GetJobResponseBodyJobInfoTasksTaskSpecTaskExecutor> getTaskExecutor() {
            return this.taskExecutor;
        }

        public GetJobResponseBodyJobInfoTasksTaskSpec setVolumeMount(java.util.List<GetJobResponseBodyJobInfoTasksTaskSpecVolumeMount> volumeMount) {
            this.volumeMount = volumeMount;
            return this;
        }
        public java.util.List<GetJobResponseBodyJobInfoTasksTaskSpecVolumeMount> getVolumeMount() {
            return this.volumeMount;
        }

    }

    public static class GetJobResponseBodyJobInfoTasks extends TeaModel {
        /**
         * <p>The task execution policy.</p>
         */
        @NameInMap("ExecutorPolicy")
        public GetJobResponseBodyJobInfoTasksExecutorPolicy executorPolicy;

        /**
         * <p>The task execution status.</p>
         */
        @NameInMap("ExecutorStatus")
        public java.util.List<GetJobResponseBodyJobInfoTasksExecutorStatus> executorStatus;

        /**
         * <p>The task name.</p>
         * 
         * <strong>example:</strong>
         * <p>task0</p>
         */
        @NameInMap("TaskName")
        public String taskName;

        /**
         * <p>The task specification details.</p>
         */
        @NameInMap("TaskSpec")
        public GetJobResponseBodyJobInfoTasksTaskSpec taskSpec;

        /**
         * <p>Specifies whether the job is a long-running job.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("TaskSustainable")
        public Boolean taskSustainable;

        public static GetJobResponseBodyJobInfoTasks build(java.util.Map<String, ?> map) throws Exception {
            GetJobResponseBodyJobInfoTasks self = new GetJobResponseBodyJobInfoTasks();
            return TeaModel.build(map, self);
        }

        public GetJobResponseBodyJobInfoTasks setExecutorPolicy(GetJobResponseBodyJobInfoTasksExecutorPolicy executorPolicy) {
            this.executorPolicy = executorPolicy;
            return this;
        }
        public GetJobResponseBodyJobInfoTasksExecutorPolicy getExecutorPolicy() {
            return this.executorPolicy;
        }

        public GetJobResponseBodyJobInfoTasks setExecutorStatus(java.util.List<GetJobResponseBodyJobInfoTasksExecutorStatus> executorStatus) {
            this.executorStatus = executorStatus;
            return this;
        }
        public java.util.List<GetJobResponseBodyJobInfoTasksExecutorStatus> getExecutorStatus() {
            return this.executorStatus;
        }

        public GetJobResponseBodyJobInfoTasks setTaskName(String taskName) {
            this.taskName = taskName;
            return this;
        }
        public String getTaskName() {
            return this.taskName;
        }

        public GetJobResponseBodyJobInfoTasks setTaskSpec(GetJobResponseBodyJobInfoTasksTaskSpec taskSpec) {
            this.taskSpec = taskSpec;
            return this;
        }
        public GetJobResponseBodyJobInfoTasksTaskSpec getTaskSpec() {
            return this.taskSpec;
        }

        public GetJobResponseBodyJobInfoTasks setTaskSustainable(Boolean taskSustainable) {
            this.taskSustainable = taskSustainable;
            return this;
        }
        public Boolean getTaskSustainable() {
            return this.taskSustainable;
        }

    }

    public static class GetJobResponseBodyJobInfo extends TeaModel {
        /**
         * <p>The additional information about the application.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;xxx&quot;: &quot;xxxxx&quot;}</p>
         */
        @NameInMap("AppExtraInfo")
        public String appExtraInfo;

        /**
         * <p>The time when the job was submitted. The time is in the YYYY-MM-DD HH:mm:ss format.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-03-05 20:00:46</p>
         */
        @NameInMap("CreateTime")
        public String createTime;

        /**
         * <p>The dependency policy.</p>
         */
        @NameInMap("DependencyPolicy")
        public GetJobResponseBodyJobInfoDependencyPolicy dependencyPolicy;

        /**
         * <p>The resource deployment policy.</p>
         */
        @NameInMap("DeploymentPolicy")
        public GetJobResponseBodyJobInfoDeploymentPolicy deploymentPolicy;

        /**
         * <p>The time when the job ended. The time is in the YYYY-MM-DD HH:mm:ss format.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-03-05 20:01:48</p>
         */
        @NameInMap("EndTime")
        public String endTime;

        /**
         * <p>The job description.</p>
         * 
         * <strong>example:</strong>
         * <p>Demo</p>
         */
        @NameInMap("JobDescription")
        public String jobDescription;

        /**
         * <p>The job ID.</p>
         * 
         * <strong>example:</strong>
         * <p>job-xxxx</p>
         */
        @NameInMap("JobId")
        public String jobId;

        /**
         * <p>The job name.</p>
         * 
         * <strong>example:</strong>
         * <p>testJob</p>
         */
        @NameInMap("JobName")
        public String jobName;

        @NameInMap("JobScheduler")
        public String jobScheduler;

        /**
         * <p>The security policy.</p>
         */
        @NameInMap("SecurityPolicy")
        public GetJobResponseBodyJobInfoSecurityPolicy securityPolicy;

        /**
         * <p>The time when the job started. The time is in the YYYY-MM-DD HH:mm:ss format.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-03-05 20:00:48</p>
         */
        @NameInMap("StartTime")
        public String startTime;

        /**
         * <p>The job status. Valid values:</p>
         * <ul>
         * <li>Pending: The job is queued.</li>
         * <li>Initing: The job is being initialized.</li>
         * <li>Succeed: The job completed successfully.</li>
         * <li>Failed: The job failed.</li>
         * <li>Running: The job is running.</li>
         * <li>Exception: A scheduling exception occurred.</li>
         * <li>Retrying: The job is being retried.</li>
         * <li>Expired: The job timed out.</li>
         * <li>Deleted: The job is deleted.</li>
         * <li>Suspended: The job is suspended.</li>
         * <li>Restarting: The job is being restarted.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Succeeded</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The list of tasks. Currently, only one task is supported.</p>
         */
        @NameInMap("Tasks")
        public java.util.List<GetJobResponseBodyJobInfoTasks> tasks;

        public static GetJobResponseBodyJobInfo build(java.util.Map<String, ?> map) throws Exception {
            GetJobResponseBodyJobInfo self = new GetJobResponseBodyJobInfo();
            return TeaModel.build(map, self);
        }

        public GetJobResponseBodyJobInfo setAppExtraInfo(String appExtraInfo) {
            this.appExtraInfo = appExtraInfo;
            return this;
        }
        public String getAppExtraInfo() {
            return this.appExtraInfo;
        }

        public GetJobResponseBodyJobInfo setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public GetJobResponseBodyJobInfo setDependencyPolicy(GetJobResponseBodyJobInfoDependencyPolicy dependencyPolicy) {
            this.dependencyPolicy = dependencyPolicy;
            return this;
        }
        public GetJobResponseBodyJobInfoDependencyPolicy getDependencyPolicy() {
            return this.dependencyPolicy;
        }

        public GetJobResponseBodyJobInfo setDeploymentPolicy(GetJobResponseBodyJobInfoDeploymentPolicy deploymentPolicy) {
            this.deploymentPolicy = deploymentPolicy;
            return this;
        }
        public GetJobResponseBodyJobInfoDeploymentPolicy getDeploymentPolicy() {
            return this.deploymentPolicy;
        }

        public GetJobResponseBodyJobInfo setEndTime(String endTime) {
            this.endTime = endTime;
            return this;
        }
        public String getEndTime() {
            return this.endTime;
        }

        public GetJobResponseBodyJobInfo setJobDescription(String jobDescription) {
            this.jobDescription = jobDescription;
            return this;
        }
        public String getJobDescription() {
            return this.jobDescription;
        }

        public GetJobResponseBodyJobInfo setJobId(String jobId) {
            this.jobId = jobId;
            return this;
        }
        public String getJobId() {
            return this.jobId;
        }

        public GetJobResponseBodyJobInfo setJobName(String jobName) {
            this.jobName = jobName;
            return this;
        }
        public String getJobName() {
            return this.jobName;
        }

        public GetJobResponseBodyJobInfo setJobScheduler(String jobScheduler) {
            this.jobScheduler = jobScheduler;
            return this;
        }
        public String getJobScheduler() {
            return this.jobScheduler;
        }

        public GetJobResponseBodyJobInfo setSecurityPolicy(GetJobResponseBodyJobInfoSecurityPolicy securityPolicy) {
            this.securityPolicy = securityPolicy;
            return this;
        }
        public GetJobResponseBodyJobInfoSecurityPolicy getSecurityPolicy() {
            return this.securityPolicy;
        }

        public GetJobResponseBodyJobInfo setStartTime(String startTime) {
            this.startTime = startTime;
            return this;
        }
        public String getStartTime() {
            return this.startTime;
        }

        public GetJobResponseBodyJobInfo setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetJobResponseBodyJobInfo setTasks(java.util.List<GetJobResponseBodyJobInfoTasks> tasks) {
            this.tasks = tasks;
            return this;
        }
        public java.util.List<GetJobResponseBodyJobInfoTasks> getTasks() {
            return this.tasks;
        }

    }

}
