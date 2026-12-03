// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class GetWorkspaceResponseBody extends TeaModel {
    /**
     * <p>本次操作返回的业务数据，字段含义见下级参数。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Data")
    public GetWorkspaceResponseBodyData data;

    /**
     * <p>请求的唯一标识，可用于定位本次调用。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>072a44b4-39bf-52c5-8427-55e9e2636c18</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetWorkspaceResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetWorkspaceResponseBody self = new GetWorkspaceResponseBody();
        return TeaModel.build(map, self);
    }

    public GetWorkspaceResponseBody setData(GetWorkspaceResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetWorkspaceResponseBodyData getData() {
        return this.data;
    }

    public GetWorkspaceResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetWorkspaceResponseBodyDataCapabilitiesObjectTypes extends TeaModel {
        /**
         * <p>测试对象所属类型，用于区分 Web 应用、服务、智能体或技能。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>web_app</p>
         */
        @NameInMap("ObjectType")
        public String objectType;

        /**
         * <p>是否支持基于该对象生成测试用例。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("SupportsCaseGeneration")
        public Boolean supportsCaseGeneration;

        /**
         * <p>是否支持通过对话发起测试。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("SupportsConversationTesting")
        public Boolean supportsConversationTesting;

        /**
         * <p>是否支持使用结构化测试任务。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("SupportsStructuredTesting")
        public Boolean supportsStructuredTesting;

        public static GetWorkspaceResponseBodyDataCapabilitiesObjectTypes build(java.util.Map<String, ?> map) throws Exception {
            GetWorkspaceResponseBodyDataCapabilitiesObjectTypes self = new GetWorkspaceResponseBodyDataCapabilitiesObjectTypes();
            return TeaModel.build(map, self);
        }

        public GetWorkspaceResponseBodyDataCapabilitiesObjectTypes setObjectType(String objectType) {
            this.objectType = objectType;
            return this;
        }
        public String getObjectType() {
            return this.objectType;
        }

        public GetWorkspaceResponseBodyDataCapabilitiesObjectTypes setSupportsCaseGeneration(Boolean supportsCaseGeneration) {
            this.supportsCaseGeneration = supportsCaseGeneration;
            return this;
        }
        public Boolean getSupportsCaseGeneration() {
            return this.supportsCaseGeneration;
        }

        public GetWorkspaceResponseBodyDataCapabilitiesObjectTypes setSupportsConversationTesting(Boolean supportsConversationTesting) {
            this.supportsConversationTesting = supportsConversationTesting;
            return this;
        }
        public Boolean getSupportsConversationTesting() {
            return this.supportsConversationTesting;
        }

        public GetWorkspaceResponseBodyDataCapabilitiesObjectTypes setSupportsStructuredTesting(Boolean supportsStructuredTesting) {
            this.supportsStructuredTesting = supportsStructuredTesting;
            return this;
        }
        public Boolean getSupportsStructuredTesting() {
            return this.supportsStructuredTesting;
        }

    }

    public static class GetWorkspaceResponseBodyDataCapabilities extends TeaModel {
        /**
         * <p>操作列表。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("Actions")
        public java.util.List<String> actions;

        /**
         * <p>对象类型列表。</p>
         */
        @NameInMap("ObjectTypes")
        public java.util.List<GetWorkspaceResponseBodyDataCapabilitiesObjectTypes> objectTypes;

        /**
         * <p>协议版本。</p>
         * 
         * <strong>example:</strong>
         * <p>1.0</p>
         */
        @NameInMap("ProtocolVersion")
        public String protocolVersion;

        /**
         * <p>运行时输入版本。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("RuntimeInputVersion")
        public Long runtimeInputVersion;

        /**
         * <p>是否支持事件恢复。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("SupportsEventResume")
        public Boolean supportsEventResume;

        /**
         * <p>上传用途列表。</p>
         */
        @NameInMap("UploadPurposes")
        public java.util.List<String> uploadPurposes;

        public static GetWorkspaceResponseBodyDataCapabilities build(java.util.Map<String, ?> map) throws Exception {
            GetWorkspaceResponseBodyDataCapabilities self = new GetWorkspaceResponseBodyDataCapabilities();
            return TeaModel.build(map, self);
        }

        public GetWorkspaceResponseBodyDataCapabilities setActions(java.util.List<String> actions) {
            this.actions = actions;
            return this;
        }
        public java.util.List<String> getActions() {
            return this.actions;
        }

        public GetWorkspaceResponseBodyDataCapabilities setObjectTypes(java.util.List<GetWorkspaceResponseBodyDataCapabilitiesObjectTypes> objectTypes) {
            this.objectTypes = objectTypes;
            return this;
        }
        public java.util.List<GetWorkspaceResponseBodyDataCapabilitiesObjectTypes> getObjectTypes() {
            return this.objectTypes;
        }

        public GetWorkspaceResponseBodyDataCapabilities setProtocolVersion(String protocolVersion) {
            this.protocolVersion = protocolVersion;
            return this;
        }
        public String getProtocolVersion() {
            return this.protocolVersion;
        }

        public GetWorkspaceResponseBodyDataCapabilities setRuntimeInputVersion(Long runtimeInputVersion) {
            this.runtimeInputVersion = runtimeInputVersion;
            return this;
        }
        public Long getRuntimeInputVersion() {
            return this.runtimeInputVersion;
        }

        public GetWorkspaceResponseBodyDataCapabilities setSupportsEventResume(Boolean supportsEventResume) {
            this.supportsEventResume = supportsEventResume;
            return this;
        }
        public Boolean getSupportsEventResume() {
            return this.supportsEventResume;
        }

        public GetWorkspaceResponseBodyDataCapabilities setUploadPurposes(java.util.List<String> uploadPurposes) {
            this.uploadPurposes = uploadPurposes;
            return this;
        }
        public java.util.List<String> getUploadPurposes() {
            return this.uploadPurposes;
        }

    }

    public static class GetWorkspaceResponseBodyDataLimits extends TeaModel {
        /**
         * <p>最大输入字符数。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("MaxInputCharacters")
        public Long maxInputCharacters;

        /**
         * <p>最大响应字节数，单位为字节。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("MaxResponseBytes")
        public Long maxResponseBytes;

        /**
         * <p>单页最多返回的记录数。</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("MaxResults")
        public Long maxResults;

        /**
         * <p>流最大秒数，单位为秒。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>60</p>
         */
        @NameInMap("StreamMaxSeconds")
        public Long streamMaxSeconds;

        public static GetWorkspaceResponseBodyDataLimits build(java.util.Map<String, ?> map) throws Exception {
            GetWorkspaceResponseBodyDataLimits self = new GetWorkspaceResponseBodyDataLimits();
            return TeaModel.build(map, self);
        }

        public GetWorkspaceResponseBodyDataLimits setMaxInputCharacters(Long maxInputCharacters) {
            this.maxInputCharacters = maxInputCharacters;
            return this;
        }
        public Long getMaxInputCharacters() {
            return this.maxInputCharacters;
        }

        public GetWorkspaceResponseBodyDataLimits setMaxResponseBytes(Long maxResponseBytes) {
            this.maxResponseBytes = maxResponseBytes;
            return this;
        }
        public Long getMaxResponseBytes() {
            return this.maxResponseBytes;
        }

        public GetWorkspaceResponseBodyDataLimits setMaxResults(Long maxResults) {
            this.maxResults = maxResults;
            return this;
        }
        public Long getMaxResults() {
            return this.maxResults;
        }

        public GetWorkspaceResponseBodyDataLimits setStreamMaxSeconds(Long streamMaxSeconds) {
            this.streamMaxSeconds = streamMaxSeconds;
            return this;
        }
        public Long getStreamMaxSeconds() {
            return this.streamMaxSeconds;
        }

    }

    public static class GetWorkspaceResponseBodyDataPrivateNetworkSetup extends TeaModel {
        /**
         * <p>探测或业务流量使用的源地址网段，采用 CIDR 表示。</p>
         */
        @NameInMap("SourceCidrs")
        public java.util.List<String> sourceCidrs;

        /**
         * <p>状态。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>PREPARING</p>
         */
        @NameInMap("State")
        public String state;

        public static GetWorkspaceResponseBodyDataPrivateNetworkSetup build(java.util.Map<String, ?> map) throws Exception {
            GetWorkspaceResponseBodyDataPrivateNetworkSetup self = new GetWorkspaceResponseBodyDataPrivateNetworkSetup();
            return TeaModel.build(map, self);
        }

        public GetWorkspaceResponseBodyDataPrivateNetworkSetup setSourceCidrs(java.util.List<String> sourceCidrs) {
            this.sourceCidrs = sourceCidrs;
            return this;
        }
        public java.util.List<String> getSourceCidrs() {
            return this.sourceCidrs;
        }

        public GetWorkspaceResponseBodyDataPrivateNetworkSetup setState(String state) {
            this.state = state;
            return this;
        }
        public String getState() {
            return this.state;
        }

    }

    public static class GetWorkspaceResponseBodyDataTestNetworkAffectedTasks extends TeaModel {
        /**
         * <p>名称。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>登录回归</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>任务 ID。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>f627f57a-8eda-5120-aa65-a5548a5e21f1</p>
         */
        @NameInMap("TaskId")
        public String taskId;

        public static GetWorkspaceResponseBodyDataTestNetworkAffectedTasks build(java.util.Map<String, ?> map) throws Exception {
            GetWorkspaceResponseBodyDataTestNetworkAffectedTasks self = new GetWorkspaceResponseBodyDataTestNetworkAffectedTasks();
            return TeaModel.build(map, self);
        }

        public GetWorkspaceResponseBodyDataTestNetworkAffectedTasks setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetWorkspaceResponseBodyDataTestNetworkAffectedTasks setTaskId(String taskId) {
            this.taskId = taskId;
            return this;
        }
        public String getTaskId() {
            return this.taskId;
        }

    }

    public static class GetWorkspaceResponseBodyDataTestNetworkProbeTargetsLatestAttempt extends TeaModel {
        /**
         * <p>代码。</p>
         * 
         * <strong>example:</strong>
         * <p>ResourceNotFound</p>
         */
        @NameInMap("Code")
        public String code;

        /**
         * <p>结束时刻，示例使用 ISO 8601 格式。</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-12T00:00:00Z</p>
         */
        @NameInMap("FinishedAt")
        public String finishedAt;

        /**
         * <p>是否历史。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("Historical")
        public Boolean historical;

        /**
         * <p>操作 ID。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>b192404c-4acf-58b3-97d9-5012b0773661</p>
         */
        @NameInMap("OperationId")
        public String operationId;

        /**
         * <p>开始时刻，示例使用 ISO 8601 格式。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-11T00:00:00Z</p>
         */
        @NameInMap("StartedAt")
        public String startedAt;

        /**
         * <p>当前资源或操作的处理状态。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>RUNNING</p>
         */
        @NameInMap("Status")
        public String status;

        public static GetWorkspaceResponseBodyDataTestNetworkProbeTargetsLatestAttempt build(java.util.Map<String, ?> map) throws Exception {
            GetWorkspaceResponseBodyDataTestNetworkProbeTargetsLatestAttempt self = new GetWorkspaceResponseBodyDataTestNetworkProbeTargetsLatestAttempt();
            return TeaModel.build(map, self);
        }

        public GetWorkspaceResponseBodyDataTestNetworkProbeTargetsLatestAttempt setCode(String code) {
            this.code = code;
            return this;
        }
        public String getCode() {
            return this.code;
        }

        public GetWorkspaceResponseBodyDataTestNetworkProbeTargetsLatestAttempt setFinishedAt(String finishedAt) {
            this.finishedAt = finishedAt;
            return this;
        }
        public String getFinishedAt() {
            return this.finishedAt;
        }

        public GetWorkspaceResponseBodyDataTestNetworkProbeTargetsLatestAttempt setHistorical(Boolean historical) {
            this.historical = historical;
            return this;
        }
        public Boolean getHistorical() {
            return this.historical;
        }

        public GetWorkspaceResponseBodyDataTestNetworkProbeTargetsLatestAttempt setOperationId(String operationId) {
            this.operationId = operationId;
            return this;
        }
        public String getOperationId() {
            return this.operationId;
        }

        public GetWorkspaceResponseBodyDataTestNetworkProbeTargetsLatestAttempt setStartedAt(String startedAt) {
            this.startedAt = startedAt;
            return this;
        }
        public String getStartedAt() {
            return this.startedAt;
        }

        public GetWorkspaceResponseBodyDataTestNetworkProbeTargetsLatestAttempt setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class GetWorkspaceResponseBodyDataTestNetworkProbeTargets extends TeaModel {
        /**
         * <p>地址。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>app.example.com</p>
         */
        @NameInMap("Address")
        public String address;

        /**
         * <p>最新尝试。</p>
         */
        @NameInMap("LatestAttempt")
        public GetWorkspaceResponseBodyDataTestNetworkProbeTargetsLatestAttempt latestAttempt;

        /**
         * <p>TCP 探测的目标端口。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>443</p>
         */
        @NameInMap("Port")
        public Long port;

        /**
         * <p>目标 ID。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>a762c545-b02d-49e1-8ec7-5f820703b030</p>
         */
        @NameInMap("TargetId")
        public String targetId;

        public static GetWorkspaceResponseBodyDataTestNetworkProbeTargets build(java.util.Map<String, ?> map) throws Exception {
            GetWorkspaceResponseBodyDataTestNetworkProbeTargets self = new GetWorkspaceResponseBodyDataTestNetworkProbeTargets();
            return TeaModel.build(map, self);
        }

        public GetWorkspaceResponseBodyDataTestNetworkProbeTargets setAddress(String address) {
            this.address = address;
            return this;
        }
        public String getAddress() {
            return this.address;
        }

        public GetWorkspaceResponseBodyDataTestNetworkProbeTargets setLatestAttempt(GetWorkspaceResponseBodyDataTestNetworkProbeTargetsLatestAttempt latestAttempt) {
            this.latestAttempt = latestAttempt;
            return this;
        }
        public GetWorkspaceResponseBodyDataTestNetworkProbeTargetsLatestAttempt getLatestAttempt() {
            return this.latestAttempt;
        }

        public GetWorkspaceResponseBodyDataTestNetworkProbeTargets setPort(Long port) {
            this.port = port;
            return this;
        }
        public Long getPort() {
            return this.port;
        }

        public GetWorkspaceResponseBodyDataTestNetworkProbeTargets setTargetId(String targetId) {
            this.targetId = targetId;
            return this;
        }
        public String getTargetId() {
            return this.targetId;
        }

    }

    public static class GetWorkspaceResponseBodyDataTestNetworkSwitches extends TeaModel {
        /**
         * <p>网段。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>192.0.2.0/24</p>
         */
        @NameInMap("Cidr")
        public String cidr;

        /**
         * <p>所引用资源的标识，须与引用类型匹配。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>124f1851-aa33-5046-9089-7cbf1149338e</p>
         */
        @NameInMap("Id")
        public String id;

        public static GetWorkspaceResponseBodyDataTestNetworkSwitches build(java.util.Map<String, ?> map) throws Exception {
            GetWorkspaceResponseBodyDataTestNetworkSwitches self = new GetWorkspaceResponseBodyDataTestNetworkSwitches();
            return TeaModel.build(map, self);
        }

        public GetWorkspaceResponseBodyDataTestNetworkSwitches setCidr(String cidr) {
            this.cidr = cidr;
            return this;
        }
        public String getCidr() {
            return this.cidr;
        }

        public GetWorkspaceResponseBodyDataTestNetworkSwitches setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

    }

    public static class GetWorkspaceResponseBodyDataTestNetwork extends TeaModel {
        /**
         * <p>受影响的任务列表。</p>
         */
        @NameInMap("AffectedTasks")
        public java.util.List<GetWorkspaceResponseBodyDataTestNetworkAffectedTasks> affectedTasks;

        /**
         * <p>模式。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>SELECTED</p>
         */
        @NameInMap("Mode")
        public String mode;

        /**
         * <p>探测目标列表。</p>
         */
        @NameInMap("ProbeTargets")
        public java.util.List<GetWorkspaceResponseBodyDataTestNetworkProbeTargets> probeTargets;

        /**
         * <p>就绪交换机 ID 列表。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("ReadySwitchIds")
        public java.util.List<String> readySwitchIds;

        /**
         * <p>修订版本。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Revision")
        public Long revision;

        /**
         * <p>路由错误。</p>
         * 
         * <strong>example:</strong>
         * <p>目标路由尚未就绪</p>
         */
        @NameInMap("RouteError")
        public String routeError;

        /**
         * <p>路由修订版本。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("RouteRevision")
        public Long routeRevision;

        /**
         * <p>路由状态。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>READY</p>
         */
        @NameInMap("RouteState")
        public String routeState;

        /**
         * <p>安全分组 ID 列表。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("SecurityGroupIds")
        public java.util.List<String> securityGroupIds;

        /**
         * <p>交换机列表。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("Switches")
        public java.util.List<GetWorkspaceResponseBodyDataTestNetworkSwitches> switches;

        /**
         * <p>已验证路由修订版本。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("VerifiedRouteRevision")
        public Long verifiedRouteRevision;

        public static GetWorkspaceResponseBodyDataTestNetwork build(java.util.Map<String, ?> map) throws Exception {
            GetWorkspaceResponseBodyDataTestNetwork self = new GetWorkspaceResponseBodyDataTestNetwork();
            return TeaModel.build(map, self);
        }

        public GetWorkspaceResponseBodyDataTestNetwork setAffectedTasks(java.util.List<GetWorkspaceResponseBodyDataTestNetworkAffectedTasks> affectedTasks) {
            this.affectedTasks = affectedTasks;
            return this;
        }
        public java.util.List<GetWorkspaceResponseBodyDataTestNetworkAffectedTasks> getAffectedTasks() {
            return this.affectedTasks;
        }

        public GetWorkspaceResponseBodyDataTestNetwork setMode(String mode) {
            this.mode = mode;
            return this;
        }
        public String getMode() {
            return this.mode;
        }

        public GetWorkspaceResponseBodyDataTestNetwork setProbeTargets(java.util.List<GetWorkspaceResponseBodyDataTestNetworkProbeTargets> probeTargets) {
            this.probeTargets = probeTargets;
            return this;
        }
        public java.util.List<GetWorkspaceResponseBodyDataTestNetworkProbeTargets> getProbeTargets() {
            return this.probeTargets;
        }

        public GetWorkspaceResponseBodyDataTestNetwork setReadySwitchIds(java.util.List<String> readySwitchIds) {
            this.readySwitchIds = readySwitchIds;
            return this;
        }
        public java.util.List<String> getReadySwitchIds() {
            return this.readySwitchIds;
        }

        public GetWorkspaceResponseBodyDataTestNetwork setRevision(Long revision) {
            this.revision = revision;
            return this;
        }
        public Long getRevision() {
            return this.revision;
        }

        public GetWorkspaceResponseBodyDataTestNetwork setRouteError(String routeError) {
            this.routeError = routeError;
            return this;
        }
        public String getRouteError() {
            return this.routeError;
        }

        public GetWorkspaceResponseBodyDataTestNetwork setRouteRevision(Long routeRevision) {
            this.routeRevision = routeRevision;
            return this;
        }
        public Long getRouteRevision() {
            return this.routeRevision;
        }

        public GetWorkspaceResponseBodyDataTestNetwork setRouteState(String routeState) {
            this.routeState = routeState;
            return this;
        }
        public String getRouteState() {
            return this.routeState;
        }

        public GetWorkspaceResponseBodyDataTestNetwork setSecurityGroupIds(java.util.List<String> securityGroupIds) {
            this.securityGroupIds = securityGroupIds;
            return this;
        }
        public java.util.List<String> getSecurityGroupIds() {
            return this.securityGroupIds;
        }

        public GetWorkspaceResponseBodyDataTestNetwork setSwitches(java.util.List<GetWorkspaceResponseBodyDataTestNetworkSwitches> switches) {
            this.switches = switches;
            return this;
        }
        public java.util.List<GetWorkspaceResponseBodyDataTestNetworkSwitches> getSwitches() {
            return this.switches;
        }

        public GetWorkspaceResponseBodyDataTestNetwork setVerifiedRouteRevision(Long verifiedRouteRevision) {
            this.verifiedRouteRevision = verifiedRouteRevision;
            return this;
        }
        public Long getVerifiedRouteRevision() {
            return this.verifiedRouteRevision;
        }

    }

    public static class GetWorkspaceResponseBodyData extends TeaModel {
        /**
         * <p>当前对象或工作空间支持的操作能力。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("Capabilities")
        public GetWorkspaceResponseBodyDataCapabilities capabilities;

        /**
         * <p>客户VPC ID。</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-bp1example00000000001</p>
         */
        @NameInMap("CustomerVpcId")
        public String customerVpcId;

        /**
         * <p>客户VPC地域。</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("CustomerVpcRegion")
        public String customerVpcRegion;

        /**
         * <p>对该条目内容或用途的说明。</p>
         * 
         * <strong>example:</strong>
         * <p>验证测试环境中的登录功能</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>限制。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("Limits")
        public GetWorkspaceResponseBodyDataLimits limits;

        /**
         * <p>名称。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>登录回归</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>工作空间私网接入准备状态。</p>
         */
        @NameInMap("PrivateNetworkSetup")
        public GetWorkspaceResponseBodyDataPrivateNetworkSetup privateNetworkSetup;

        /**
         * <p>地域 ID。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        /**
         * <p>修订版本。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Revision")
        public String revision;

        /**
         * <p>测试网络。</p>
         */
        @NameInMap("TestNetwork")
        public GetWorkspaceResponseBodyDataTestNetwork testNetwork;

        /**
         * <p>工作空间 ID。使用目标工作空间的标识，可从 ListWorkspaces 的返回结果获取。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>de608ced-5ecb-5e84-bb6a-ce3147af80f9</p>
         */
        @NameInMap("WorkspaceId")
        public String workspaceId;

        public static GetWorkspaceResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetWorkspaceResponseBodyData self = new GetWorkspaceResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetWorkspaceResponseBodyData setCapabilities(GetWorkspaceResponseBodyDataCapabilities capabilities) {
            this.capabilities = capabilities;
            return this;
        }
        public GetWorkspaceResponseBodyDataCapabilities getCapabilities() {
            return this.capabilities;
        }

        public GetWorkspaceResponseBodyData setCustomerVpcId(String customerVpcId) {
            this.customerVpcId = customerVpcId;
            return this;
        }
        public String getCustomerVpcId() {
            return this.customerVpcId;
        }

        public GetWorkspaceResponseBodyData setCustomerVpcRegion(String customerVpcRegion) {
            this.customerVpcRegion = customerVpcRegion;
            return this;
        }
        public String getCustomerVpcRegion() {
            return this.customerVpcRegion;
        }

        public GetWorkspaceResponseBodyData setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public GetWorkspaceResponseBodyData setLimits(GetWorkspaceResponseBodyDataLimits limits) {
            this.limits = limits;
            return this;
        }
        public GetWorkspaceResponseBodyDataLimits getLimits() {
            return this.limits;
        }

        public GetWorkspaceResponseBodyData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetWorkspaceResponseBodyData setPrivateNetworkSetup(GetWorkspaceResponseBodyDataPrivateNetworkSetup privateNetworkSetup) {
            this.privateNetworkSetup = privateNetworkSetup;
            return this;
        }
        public GetWorkspaceResponseBodyDataPrivateNetworkSetup getPrivateNetworkSetup() {
            return this.privateNetworkSetup;
        }

        public GetWorkspaceResponseBodyData setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public GetWorkspaceResponseBodyData setRevision(String revision) {
            this.revision = revision;
            return this;
        }
        public String getRevision() {
            return this.revision;
        }

        public GetWorkspaceResponseBodyData setTestNetwork(GetWorkspaceResponseBodyDataTestNetwork testNetwork) {
            this.testNetwork = testNetwork;
            return this;
        }
        public GetWorkspaceResponseBodyDataTestNetwork getTestNetwork() {
            return this.testNetwork;
        }

        public GetWorkspaceResponseBodyData setWorkspaceId(String workspaceId) {
            this.workspaceId = workspaceId;
            return this;
        }
        public String getWorkspaceId() {
            return this.workspaceId;
        }

    }

}
