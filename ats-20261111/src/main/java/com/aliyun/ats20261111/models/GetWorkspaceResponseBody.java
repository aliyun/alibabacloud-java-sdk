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

    public static class GetWorkspaceResponseBodyDataProvisioningPeeringIssueConflicts extends TeaModel {
        /**
         * <p>发生重叠的 IPv4 网段。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>10.0.0.0/8</p>
         */
        @NameInMap("Cidr")
        public String cidr;

        /**
         * <p>冲突网段的来源：VPC、路由或已占用的地址段。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ROUTE</p>
         */
        @NameInMap("Source")
        public String source;

        /**
         * <p>产生该路由的路由表 ID。</p>
         * 
         * <strong>example:</strong>
         * <p>vtb-bp1example00000000001</p>
         */
        @NameInMap("TableId")
        public String tableId;

        public static GetWorkspaceResponseBodyDataProvisioningPeeringIssueConflicts build(java.util.Map<String, ?> map) throws Exception {
            GetWorkspaceResponseBodyDataProvisioningPeeringIssueConflicts self = new GetWorkspaceResponseBodyDataProvisioningPeeringIssueConflicts();
            return TeaModel.build(map, self);
        }

        public GetWorkspaceResponseBodyDataProvisioningPeeringIssueConflicts setCidr(String cidr) {
            this.cidr = cidr;
            return this;
        }
        public String getCidr() {
            return this.cidr;
        }

        public GetWorkspaceResponseBodyDataProvisioningPeeringIssueConflicts setSource(String source) {
            this.source = source;
            return this;
        }
        public String getSource() {
            return this.source;
        }

        public GetWorkspaceResponseBodyDataProvisioningPeeringIssueConflicts setTableId(String tableId) {
            this.tableId = tableId;
            return this;
        }
        public String getTableId() {
            return this.tableId;
        }

    }

    public static class GetWorkspaceResponseBodyDataProvisioningPeeringIssue extends TeaModel {
        /**
         * <p>发生错误时执行的操作。</p>
         * 
         * <strong>example:</strong>
         * <p>ALLOCATE_CIDR</p>
         */
        @NameInMap("Action")
        public String action;

        /**
         * <p>本次操作的诊断错误码。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>CIDR_CONFLICT</p>
         */
        @NameInMap("Code")
        public String code;

        /**
         * <p>与候选网段重叠的地址段及其来源。</p>
         */
        @NameInMap("Conflicts")
        public java.util.List<GetWorkspaceResponseBodyDataProvisioningPeeringIssueConflicts> conflicts;

        /**
         * <p>用于查询本次故障的诊断编号。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>9a8f246e-2767-4c38-bf44-b20b617a51c6</p>
         */
        @NameInMap("DiagnosticId")
        public String diagnosticId;

        /**
         * <p>操作失败的时间。</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-01T08:15:00Z</p>
         */
        @NameInMap("FailedAt")
        public String failedAt;

        /**
         * <p>发生错误的操作子项标识。</p>
         * 
         * <strong>example:</strong>
         * <p>MODEL_CONNECTION</p>
         */
        @NameInMap("Item")
        public String item;

        /**
         * <p>分配中转网段所需的 IPv4 CIDR 前缀长度。</p>
         * 
         * <strong>example:</strong>
         * <p>24</p>
         */
        @NameInMap("RequiredPrefix")
        public Long requiredPrefix;

        public static GetWorkspaceResponseBodyDataProvisioningPeeringIssue build(java.util.Map<String, ?> map) throws Exception {
            GetWorkspaceResponseBodyDataProvisioningPeeringIssue self = new GetWorkspaceResponseBodyDataProvisioningPeeringIssue();
            return TeaModel.build(map, self);
        }

        public GetWorkspaceResponseBodyDataProvisioningPeeringIssue setAction(String action) {
            this.action = action;
            return this;
        }
        public String getAction() {
            return this.action;
        }

        public GetWorkspaceResponseBodyDataProvisioningPeeringIssue setCode(String code) {
            this.code = code;
            return this;
        }
        public String getCode() {
            return this.code;
        }

        public GetWorkspaceResponseBodyDataProvisioningPeeringIssue setConflicts(java.util.List<GetWorkspaceResponseBodyDataProvisioningPeeringIssueConflicts> conflicts) {
            this.conflicts = conflicts;
            return this;
        }
        public java.util.List<GetWorkspaceResponseBodyDataProvisioningPeeringIssueConflicts> getConflicts() {
            return this.conflicts;
        }

        public GetWorkspaceResponseBodyDataProvisioningPeeringIssue setDiagnosticId(String diagnosticId) {
            this.diagnosticId = diagnosticId;
            return this;
        }
        public String getDiagnosticId() {
            return this.diagnosticId;
        }

        public GetWorkspaceResponseBodyDataProvisioningPeeringIssue setFailedAt(String failedAt) {
            this.failedAt = failedAt;
            return this;
        }
        public String getFailedAt() {
            return this.failedAt;
        }

        public GetWorkspaceResponseBodyDataProvisioningPeeringIssue setItem(String item) {
            this.item = item;
            return this;
        }
        public String getItem() {
            return this.item;
        }

        public GetWorkspaceResponseBodyDataProvisioningPeeringIssue setRequiredPrefix(Long requiredPrefix) {
            this.requiredPrefix = requiredPrefix;
            return this;
        }
        public Long getRequiredPrefix() {
            return this.requiredPrefix;
        }

    }

    public static class GetWorkspaceResponseBodyDataProvisioningPeeringItemsIssueConflicts extends TeaModel {
        /**
         * <p>发生重叠的 IPv4 网段。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>10.0.0.0/8</p>
         */
        @NameInMap("Cidr")
        public String cidr;

        /**
         * <p>冲突网段的来源：VPC、路由或已占用的地址段。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ROUTE</p>
         */
        @NameInMap("Source")
        public String source;

        /**
         * <p>产生该路由的路由表 ID。</p>
         * 
         * <strong>example:</strong>
         * <p>vtb-bp1example00000000001</p>
         */
        @NameInMap("TableId")
        public String tableId;

        public static GetWorkspaceResponseBodyDataProvisioningPeeringItemsIssueConflicts build(java.util.Map<String, ?> map) throws Exception {
            GetWorkspaceResponseBodyDataProvisioningPeeringItemsIssueConflicts self = new GetWorkspaceResponseBodyDataProvisioningPeeringItemsIssueConflicts();
            return TeaModel.build(map, self);
        }

        public GetWorkspaceResponseBodyDataProvisioningPeeringItemsIssueConflicts setCidr(String cidr) {
            this.cidr = cidr;
            return this;
        }
        public String getCidr() {
            return this.cidr;
        }

        public GetWorkspaceResponseBodyDataProvisioningPeeringItemsIssueConflicts setSource(String source) {
            this.source = source;
            return this;
        }
        public String getSource() {
            return this.source;
        }

        public GetWorkspaceResponseBodyDataProvisioningPeeringItemsIssueConflicts setTableId(String tableId) {
            this.tableId = tableId;
            return this;
        }
        public String getTableId() {
            return this.tableId;
        }

    }

    public static class GetWorkspaceResponseBodyDataProvisioningPeeringItemsIssue extends TeaModel {
        /**
         * <p>发生错误时执行的操作。</p>
         * 
         * <strong>example:</strong>
         * <p>ALLOCATE_CIDR</p>
         */
        @NameInMap("Action")
        public String action;

        /**
         * <p>本次操作的诊断错误码。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>CIDR_CONFLICT</p>
         */
        @NameInMap("Code")
        public String code;

        /**
         * <p>与候选网段重叠的地址段及其来源。</p>
         */
        @NameInMap("Conflicts")
        public java.util.List<GetWorkspaceResponseBodyDataProvisioningPeeringItemsIssueConflicts> conflicts;

        /**
         * <p>用于查询本次故障的诊断编号。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>9a8f246e-2767-4c38-bf44-b20b617a51c6</p>
         */
        @NameInMap("DiagnosticId")
        public String diagnosticId;

        /**
         * <p>操作失败的时间。</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-01T08:15:00Z</p>
         */
        @NameInMap("FailedAt")
        public String failedAt;

        /**
         * <p>发生错误的操作子项标识。</p>
         * 
         * <strong>example:</strong>
         * <p>MODEL_CONNECTION</p>
         */
        @NameInMap("Item")
        public String item;

        /**
         * <p>分配中转网段所需的 IPv4 CIDR 前缀长度。</p>
         * 
         * <strong>example:</strong>
         * <p>24</p>
         */
        @NameInMap("RequiredPrefix")
        public Long requiredPrefix;

        public static GetWorkspaceResponseBodyDataProvisioningPeeringItemsIssue build(java.util.Map<String, ?> map) throws Exception {
            GetWorkspaceResponseBodyDataProvisioningPeeringItemsIssue self = new GetWorkspaceResponseBodyDataProvisioningPeeringItemsIssue();
            return TeaModel.build(map, self);
        }

        public GetWorkspaceResponseBodyDataProvisioningPeeringItemsIssue setAction(String action) {
            this.action = action;
            return this;
        }
        public String getAction() {
            return this.action;
        }

        public GetWorkspaceResponseBodyDataProvisioningPeeringItemsIssue setCode(String code) {
            this.code = code;
            return this;
        }
        public String getCode() {
            return this.code;
        }

        public GetWorkspaceResponseBodyDataProvisioningPeeringItemsIssue setConflicts(java.util.List<GetWorkspaceResponseBodyDataProvisioningPeeringItemsIssueConflicts> conflicts) {
            this.conflicts = conflicts;
            return this;
        }
        public java.util.List<GetWorkspaceResponseBodyDataProvisioningPeeringItemsIssueConflicts> getConflicts() {
            return this.conflicts;
        }

        public GetWorkspaceResponseBodyDataProvisioningPeeringItemsIssue setDiagnosticId(String diagnosticId) {
            this.diagnosticId = diagnosticId;
            return this;
        }
        public String getDiagnosticId() {
            return this.diagnosticId;
        }

        public GetWorkspaceResponseBodyDataProvisioningPeeringItemsIssue setFailedAt(String failedAt) {
            this.failedAt = failedAt;
            return this;
        }
        public String getFailedAt() {
            return this.failedAt;
        }

        public GetWorkspaceResponseBodyDataProvisioningPeeringItemsIssue setItem(String item) {
            this.item = item;
            return this;
        }
        public String getItem() {
            return this.item;
        }

        public GetWorkspaceResponseBodyDataProvisioningPeeringItemsIssue setRequiredPrefix(Long requiredPrefix) {
            this.requiredPrefix = requiredPrefix;
            return this;
        }
        public Long getRequiredPrefix() {
            return this.requiredPrefix;
        }

    }

    public static class GetWorkspaceResponseBodyDataProvisioningPeeringItems extends TeaModel {
        /**
         * <p>步骤或子项失败时的诊断信息。</p>
         */
        @NameInMap("Issue")
        public GetWorkspaceResponseBodyDataProvisioningPeeringItemsIssue issue;

        /**
         * <p>执行子项的名称。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>MODEL_CONNECTION</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>当前步骤或子项的状态。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>READY</p>
         */
        @NameInMap("State")
        public String state;

        public static GetWorkspaceResponseBodyDataProvisioningPeeringItems build(java.util.Map<String, ?> map) throws Exception {
            GetWorkspaceResponseBodyDataProvisioningPeeringItems self = new GetWorkspaceResponseBodyDataProvisioningPeeringItems();
            return TeaModel.build(map, self);
        }

        public GetWorkspaceResponseBodyDataProvisioningPeeringItems setIssue(GetWorkspaceResponseBodyDataProvisioningPeeringItemsIssue issue) {
            this.issue = issue;
            return this;
        }
        public GetWorkspaceResponseBodyDataProvisioningPeeringItemsIssue getIssue() {
            return this.issue;
        }

        public GetWorkspaceResponseBodyDataProvisioningPeeringItems setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetWorkspaceResponseBodyDataProvisioningPeeringItems setState(String state) {
            this.state = state;
            return this;
        }
        public String getState() {
            return this.state;
        }

    }

    public static class GetWorkspaceResponseBodyDataProvisioningPeering extends TeaModel {
        /**
         * <p>阻塞当前步骤的前置步骤标识。</p>
         * 
         * <strong>example:</strong>
         * <p>VPC</p>
         */
        @NameInMap("BlockedBy")
        public String blockedBy;

        /**
         * <p>补充说明当前进度的状态码。</p>
         * 
         * <strong>example:</strong>
         * <p>NAMESPACE_READY</p>
         */
        @NameInMap("Detail")
        public String detail;

        /**
         * <p>步骤或子项失败时的诊断信息。</p>
         */
        @NameInMap("Issue")
        public GetWorkspaceResponseBodyDataProvisioningPeeringIssue issue;

        /**
         * <p>该步骤下各个子项的执行进度。</p>
         */
        @NameInMap("Items")
        public java.util.List<GetWorkspaceResponseBodyDataProvisioningPeeringItems> items;

        /**
         * <p>准备步骤的标识。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>WORKSPACE</p>
         */
        @NameInMap("Kind")
        public String kind;

        /**
         * <p>当前步骤或子项的状态。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>READY</p>
         */
        @NameInMap("State")
        public String state;

        /**
         * <p>ATS 是否正在核验该步骤的云端状态。</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Verifying")
        public Boolean verifying;

        public static GetWorkspaceResponseBodyDataProvisioningPeering build(java.util.Map<String, ?> map) throws Exception {
            GetWorkspaceResponseBodyDataProvisioningPeering self = new GetWorkspaceResponseBodyDataProvisioningPeering();
            return TeaModel.build(map, self);
        }

        public GetWorkspaceResponseBodyDataProvisioningPeering setBlockedBy(String blockedBy) {
            this.blockedBy = blockedBy;
            return this;
        }
        public String getBlockedBy() {
            return this.blockedBy;
        }

        public GetWorkspaceResponseBodyDataProvisioningPeering setDetail(String detail) {
            this.detail = detail;
            return this;
        }
        public String getDetail() {
            return this.detail;
        }

        public GetWorkspaceResponseBodyDataProvisioningPeering setIssue(GetWorkspaceResponseBodyDataProvisioningPeeringIssue issue) {
            this.issue = issue;
            return this;
        }
        public GetWorkspaceResponseBodyDataProvisioningPeeringIssue getIssue() {
            return this.issue;
        }

        public GetWorkspaceResponseBodyDataProvisioningPeering setItems(java.util.List<GetWorkspaceResponseBodyDataProvisioningPeeringItems> items) {
            this.items = items;
            return this;
        }
        public java.util.List<GetWorkspaceResponseBodyDataProvisioningPeeringItems> getItems() {
            return this.items;
        }

        public GetWorkspaceResponseBodyDataProvisioningPeering setKind(String kind) {
            this.kind = kind;
            return this;
        }
        public String getKind() {
            return this.kind;
        }

        public GetWorkspaceResponseBodyDataProvisioningPeering setState(String state) {
            this.state = state;
            return this;
        }
        public String getState() {
            return this.state;
        }

        public GetWorkspaceResponseBodyDataProvisioningPeering setVerifying(Boolean verifying) {
            this.verifying = verifying;
            return this;
        }
        public Boolean getVerifying() {
            return this.verifying;
        }

    }

    public static class GetWorkspaceResponseBodyDataProvisioningRuntime extends TeaModel {
        /**
         * <p>当前是否允许重新准备运行环境。</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("CanPrepare")
        public Boolean canPrepare;

        /**
         * <p>最后一次确认云端运行环境状态的时间。</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-01T08:15:00Z</p>
         */
        @NameInMap("ConfirmedAt")
        public String confirmedAt;

        /**
         * <p>用于查询本次故障的诊断编号。</p>
         * 
         * <strong>example:</strong>
         * <p>9a8f246e-2767-4c38-bf44-b20b617a51c6</p>
         */
        @NameInMap("DiagnosticId")
        public String diagnosticId;

        /**
         * <p>运行环境操作的错误码。</p>
         * 
         * <strong>example:</strong>
         * <p>NETWORK_DISABLED</p>
         */
        @NameInMap("ErrorCode")
        public String errorCode;

        /**
         * <p>失败的运行环境操作 ID。</p>
         * 
         * <strong>example:</strong>
         * <p>9a8f246e-2767-4c38-bf44-b20b617a51c6</p>
         */
        @NameInMap("FailedOperationId")
        public String failedOperationId;

        /**
         * <p>运行环境的代次。</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Generation")
        public Long generation;

        /**
         * <p>最近一次记录的云端状态。</p>
         * 
         * <strong>example:</strong>
         * <p>Initialized</p>
         */
        @NameInMap("LastStatus")
        public String lastStatus;

        /**
         * <p>当前公网工作空间的沙箱公网出口 IPv4，可用于配置被测服务的访问白名单。仅在当前运行环境的地址可核验时返回，重建后需核对地址。</p>
         * 
         * <strong>example:</strong>
         * <p>203.0.113.24</p>
         */
        @NameInMap("PublicEgressIp")
        public String publicEgressIp;

        /**
         * <p>当前步骤或子项的状态。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>READY</p>
         */
        @NameInMap("State")
        public String state;

        public static GetWorkspaceResponseBodyDataProvisioningRuntime build(java.util.Map<String, ?> map) throws Exception {
            GetWorkspaceResponseBodyDataProvisioningRuntime self = new GetWorkspaceResponseBodyDataProvisioningRuntime();
            return TeaModel.build(map, self);
        }

        public GetWorkspaceResponseBodyDataProvisioningRuntime setCanPrepare(Boolean canPrepare) {
            this.canPrepare = canPrepare;
            return this;
        }
        public Boolean getCanPrepare() {
            return this.canPrepare;
        }

        public GetWorkspaceResponseBodyDataProvisioningRuntime setConfirmedAt(String confirmedAt) {
            this.confirmedAt = confirmedAt;
            return this;
        }
        public String getConfirmedAt() {
            return this.confirmedAt;
        }

        public GetWorkspaceResponseBodyDataProvisioningRuntime setDiagnosticId(String diagnosticId) {
            this.diagnosticId = diagnosticId;
            return this;
        }
        public String getDiagnosticId() {
            return this.diagnosticId;
        }

        public GetWorkspaceResponseBodyDataProvisioningRuntime setErrorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }
        public String getErrorCode() {
            return this.errorCode;
        }

        public GetWorkspaceResponseBodyDataProvisioningRuntime setFailedOperationId(String failedOperationId) {
            this.failedOperationId = failedOperationId;
            return this;
        }
        public String getFailedOperationId() {
            return this.failedOperationId;
        }

        public GetWorkspaceResponseBodyDataProvisioningRuntime setGeneration(Long generation) {
            this.generation = generation;
            return this;
        }
        public Long getGeneration() {
            return this.generation;
        }

        public GetWorkspaceResponseBodyDataProvisioningRuntime setLastStatus(String lastStatus) {
            this.lastStatus = lastStatus;
            return this;
        }
        public String getLastStatus() {
            return this.lastStatus;
        }

        public GetWorkspaceResponseBodyDataProvisioningRuntime setPublicEgressIp(String publicEgressIp) {
            this.publicEgressIp = publicEgressIp;
            return this;
        }
        public String getPublicEgressIp() {
            return this.publicEgressIp;
        }

        public GetWorkspaceResponseBodyDataProvisioningRuntime setState(String state) {
            this.state = state;
            return this;
        }
        public String getState() {
            return this.state;
        }

    }

    public static class GetWorkspaceResponseBodyDataProvisioningStepsIssueConflicts extends TeaModel {
        /**
         * <p>发生重叠的 IPv4 网段。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>10.0.0.0/8</p>
         */
        @NameInMap("Cidr")
        public String cidr;

        /**
         * <p>冲突网段的来源：VPC、路由或已占用的地址段。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ROUTE</p>
         */
        @NameInMap("Source")
        public String source;

        /**
         * <p>产生该路由的路由表 ID。</p>
         * 
         * <strong>example:</strong>
         * <p>vtb-bp1example00000000001</p>
         */
        @NameInMap("TableId")
        public String tableId;

        public static GetWorkspaceResponseBodyDataProvisioningStepsIssueConflicts build(java.util.Map<String, ?> map) throws Exception {
            GetWorkspaceResponseBodyDataProvisioningStepsIssueConflicts self = new GetWorkspaceResponseBodyDataProvisioningStepsIssueConflicts();
            return TeaModel.build(map, self);
        }

        public GetWorkspaceResponseBodyDataProvisioningStepsIssueConflicts setCidr(String cidr) {
            this.cidr = cidr;
            return this;
        }
        public String getCidr() {
            return this.cidr;
        }

        public GetWorkspaceResponseBodyDataProvisioningStepsIssueConflicts setSource(String source) {
            this.source = source;
            return this;
        }
        public String getSource() {
            return this.source;
        }

        public GetWorkspaceResponseBodyDataProvisioningStepsIssueConflicts setTableId(String tableId) {
            this.tableId = tableId;
            return this;
        }
        public String getTableId() {
            return this.tableId;
        }

    }

    public static class GetWorkspaceResponseBodyDataProvisioningStepsIssue extends TeaModel {
        /**
         * <p>发生错误时执行的操作。</p>
         * 
         * <strong>example:</strong>
         * <p>ALLOCATE_CIDR</p>
         */
        @NameInMap("Action")
        public String action;

        /**
         * <p>本次操作的诊断错误码。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>CIDR_CONFLICT</p>
         */
        @NameInMap("Code")
        public String code;

        /**
         * <p>与候选网段重叠的地址段及其来源。</p>
         */
        @NameInMap("Conflicts")
        public java.util.List<GetWorkspaceResponseBodyDataProvisioningStepsIssueConflicts> conflicts;

        /**
         * <p>用于查询本次故障的诊断编号。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>9a8f246e-2767-4c38-bf44-b20b617a51c6</p>
         */
        @NameInMap("DiagnosticId")
        public String diagnosticId;

        /**
         * <p>操作失败的时间。</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-01T08:15:00Z</p>
         */
        @NameInMap("FailedAt")
        public String failedAt;

        /**
         * <p>发生错误的操作子项标识。</p>
         * 
         * <strong>example:</strong>
         * <p>MODEL_CONNECTION</p>
         */
        @NameInMap("Item")
        public String item;

        /**
         * <p>分配中转网段所需的 IPv4 CIDR 前缀长度。</p>
         * 
         * <strong>example:</strong>
         * <p>24</p>
         */
        @NameInMap("RequiredPrefix")
        public Long requiredPrefix;

        public static GetWorkspaceResponseBodyDataProvisioningStepsIssue build(java.util.Map<String, ?> map) throws Exception {
            GetWorkspaceResponseBodyDataProvisioningStepsIssue self = new GetWorkspaceResponseBodyDataProvisioningStepsIssue();
            return TeaModel.build(map, self);
        }

        public GetWorkspaceResponseBodyDataProvisioningStepsIssue setAction(String action) {
            this.action = action;
            return this;
        }
        public String getAction() {
            return this.action;
        }

        public GetWorkspaceResponseBodyDataProvisioningStepsIssue setCode(String code) {
            this.code = code;
            return this;
        }
        public String getCode() {
            return this.code;
        }

        public GetWorkspaceResponseBodyDataProvisioningStepsIssue setConflicts(java.util.List<GetWorkspaceResponseBodyDataProvisioningStepsIssueConflicts> conflicts) {
            this.conflicts = conflicts;
            return this;
        }
        public java.util.List<GetWorkspaceResponseBodyDataProvisioningStepsIssueConflicts> getConflicts() {
            return this.conflicts;
        }

        public GetWorkspaceResponseBodyDataProvisioningStepsIssue setDiagnosticId(String diagnosticId) {
            this.diagnosticId = diagnosticId;
            return this;
        }
        public String getDiagnosticId() {
            return this.diagnosticId;
        }

        public GetWorkspaceResponseBodyDataProvisioningStepsIssue setFailedAt(String failedAt) {
            this.failedAt = failedAt;
            return this;
        }
        public String getFailedAt() {
            return this.failedAt;
        }

        public GetWorkspaceResponseBodyDataProvisioningStepsIssue setItem(String item) {
            this.item = item;
            return this;
        }
        public String getItem() {
            return this.item;
        }

        public GetWorkspaceResponseBodyDataProvisioningStepsIssue setRequiredPrefix(Long requiredPrefix) {
            this.requiredPrefix = requiredPrefix;
            return this;
        }
        public Long getRequiredPrefix() {
            return this.requiredPrefix;
        }

    }

    public static class GetWorkspaceResponseBodyDataProvisioningStepsItemsIssueConflicts extends TeaModel {
        /**
         * <p>发生重叠的 IPv4 网段。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>10.0.0.0/8</p>
         */
        @NameInMap("Cidr")
        public String cidr;

        /**
         * <p>冲突网段的来源：VPC、路由或已占用的地址段。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ROUTE</p>
         */
        @NameInMap("Source")
        public String source;

        /**
         * <p>产生该路由的路由表 ID。</p>
         * 
         * <strong>example:</strong>
         * <p>vtb-bp1example00000000001</p>
         */
        @NameInMap("TableId")
        public String tableId;

        public static GetWorkspaceResponseBodyDataProvisioningStepsItemsIssueConflicts build(java.util.Map<String, ?> map) throws Exception {
            GetWorkspaceResponseBodyDataProvisioningStepsItemsIssueConflicts self = new GetWorkspaceResponseBodyDataProvisioningStepsItemsIssueConflicts();
            return TeaModel.build(map, self);
        }

        public GetWorkspaceResponseBodyDataProvisioningStepsItemsIssueConflicts setCidr(String cidr) {
            this.cidr = cidr;
            return this;
        }
        public String getCidr() {
            return this.cidr;
        }

        public GetWorkspaceResponseBodyDataProvisioningStepsItemsIssueConflicts setSource(String source) {
            this.source = source;
            return this;
        }
        public String getSource() {
            return this.source;
        }

        public GetWorkspaceResponseBodyDataProvisioningStepsItemsIssueConflicts setTableId(String tableId) {
            this.tableId = tableId;
            return this;
        }
        public String getTableId() {
            return this.tableId;
        }

    }

    public static class GetWorkspaceResponseBodyDataProvisioningStepsItemsIssue extends TeaModel {
        /**
         * <p>发生错误时执行的操作。</p>
         * 
         * <strong>example:</strong>
         * <p>ALLOCATE_CIDR</p>
         */
        @NameInMap("Action")
        public String action;

        /**
         * <p>本次操作的诊断错误码。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>CIDR_CONFLICT</p>
         */
        @NameInMap("Code")
        public String code;

        /**
         * <p>与候选网段重叠的地址段及其来源。</p>
         */
        @NameInMap("Conflicts")
        public java.util.List<GetWorkspaceResponseBodyDataProvisioningStepsItemsIssueConflicts> conflicts;

        /**
         * <p>用于查询本次故障的诊断编号。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>9a8f246e-2767-4c38-bf44-b20b617a51c6</p>
         */
        @NameInMap("DiagnosticId")
        public String diagnosticId;

        /**
         * <p>操作失败的时间。</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-01T08:15:00Z</p>
         */
        @NameInMap("FailedAt")
        public String failedAt;

        /**
         * <p>发生错误的操作子项标识。</p>
         * 
         * <strong>example:</strong>
         * <p>MODEL_CONNECTION</p>
         */
        @NameInMap("Item")
        public String item;

        /**
         * <p>分配中转网段所需的 IPv4 CIDR 前缀长度。</p>
         * 
         * <strong>example:</strong>
         * <p>24</p>
         */
        @NameInMap("RequiredPrefix")
        public Long requiredPrefix;

        public static GetWorkspaceResponseBodyDataProvisioningStepsItemsIssue build(java.util.Map<String, ?> map) throws Exception {
            GetWorkspaceResponseBodyDataProvisioningStepsItemsIssue self = new GetWorkspaceResponseBodyDataProvisioningStepsItemsIssue();
            return TeaModel.build(map, self);
        }

        public GetWorkspaceResponseBodyDataProvisioningStepsItemsIssue setAction(String action) {
            this.action = action;
            return this;
        }
        public String getAction() {
            return this.action;
        }

        public GetWorkspaceResponseBodyDataProvisioningStepsItemsIssue setCode(String code) {
            this.code = code;
            return this;
        }
        public String getCode() {
            return this.code;
        }

        public GetWorkspaceResponseBodyDataProvisioningStepsItemsIssue setConflicts(java.util.List<GetWorkspaceResponseBodyDataProvisioningStepsItemsIssueConflicts> conflicts) {
            this.conflicts = conflicts;
            return this;
        }
        public java.util.List<GetWorkspaceResponseBodyDataProvisioningStepsItemsIssueConflicts> getConflicts() {
            return this.conflicts;
        }

        public GetWorkspaceResponseBodyDataProvisioningStepsItemsIssue setDiagnosticId(String diagnosticId) {
            this.diagnosticId = diagnosticId;
            return this;
        }
        public String getDiagnosticId() {
            return this.diagnosticId;
        }

        public GetWorkspaceResponseBodyDataProvisioningStepsItemsIssue setFailedAt(String failedAt) {
            this.failedAt = failedAt;
            return this;
        }
        public String getFailedAt() {
            return this.failedAt;
        }

        public GetWorkspaceResponseBodyDataProvisioningStepsItemsIssue setItem(String item) {
            this.item = item;
            return this;
        }
        public String getItem() {
            return this.item;
        }

        public GetWorkspaceResponseBodyDataProvisioningStepsItemsIssue setRequiredPrefix(Long requiredPrefix) {
            this.requiredPrefix = requiredPrefix;
            return this;
        }
        public Long getRequiredPrefix() {
            return this.requiredPrefix;
        }

    }

    public static class GetWorkspaceResponseBodyDataProvisioningStepsItems extends TeaModel {
        /**
         * <p>步骤或子项失败时的诊断信息。</p>
         */
        @NameInMap("Issue")
        public GetWorkspaceResponseBodyDataProvisioningStepsItemsIssue issue;

        /**
         * <p>执行子项的名称。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>MODEL_CONNECTION</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>当前步骤或子项的状态。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>READY</p>
         */
        @NameInMap("State")
        public String state;

        public static GetWorkspaceResponseBodyDataProvisioningStepsItems build(java.util.Map<String, ?> map) throws Exception {
            GetWorkspaceResponseBodyDataProvisioningStepsItems self = new GetWorkspaceResponseBodyDataProvisioningStepsItems();
            return TeaModel.build(map, self);
        }

        public GetWorkspaceResponseBodyDataProvisioningStepsItems setIssue(GetWorkspaceResponseBodyDataProvisioningStepsItemsIssue issue) {
            this.issue = issue;
            return this;
        }
        public GetWorkspaceResponseBodyDataProvisioningStepsItemsIssue getIssue() {
            return this.issue;
        }

        public GetWorkspaceResponseBodyDataProvisioningStepsItems setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetWorkspaceResponseBodyDataProvisioningStepsItems setState(String state) {
            this.state = state;
            return this;
        }
        public String getState() {
            return this.state;
        }

    }

    public static class GetWorkspaceResponseBodyDataProvisioningSteps extends TeaModel {
        /**
         * <p>阻塞当前步骤的前置步骤标识。</p>
         * 
         * <strong>example:</strong>
         * <p>VPC</p>
         */
        @NameInMap("BlockedBy")
        public String blockedBy;

        /**
         * <p>补充说明当前进度的状态码。</p>
         * 
         * <strong>example:</strong>
         * <p>NAMESPACE_READY</p>
         */
        @NameInMap("Detail")
        public String detail;

        /**
         * <p>步骤或子项失败时的诊断信息。</p>
         */
        @NameInMap("Issue")
        public GetWorkspaceResponseBodyDataProvisioningStepsIssue issue;

        /**
         * <p>该步骤下各个子项的执行进度。</p>
         */
        @NameInMap("Items")
        public java.util.List<GetWorkspaceResponseBodyDataProvisioningStepsItems> items;

        /**
         * <p>准备步骤的标识。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>WORKSPACE</p>
         */
        @NameInMap("Kind")
        public String kind;

        /**
         * <p>当前步骤或子项的状态。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>READY</p>
         */
        @NameInMap("State")
        public String state;

        /**
         * <p>ATS 是否正在核验该步骤的云端状态。</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Verifying")
        public Boolean verifying;

        public static GetWorkspaceResponseBodyDataProvisioningSteps build(java.util.Map<String, ?> map) throws Exception {
            GetWorkspaceResponseBodyDataProvisioningSteps self = new GetWorkspaceResponseBodyDataProvisioningSteps();
            return TeaModel.build(map, self);
        }

        public GetWorkspaceResponseBodyDataProvisioningSteps setBlockedBy(String blockedBy) {
            this.blockedBy = blockedBy;
            return this;
        }
        public String getBlockedBy() {
            return this.blockedBy;
        }

        public GetWorkspaceResponseBodyDataProvisioningSteps setDetail(String detail) {
            this.detail = detail;
            return this;
        }
        public String getDetail() {
            return this.detail;
        }

        public GetWorkspaceResponseBodyDataProvisioningSteps setIssue(GetWorkspaceResponseBodyDataProvisioningStepsIssue issue) {
            this.issue = issue;
            return this;
        }
        public GetWorkspaceResponseBodyDataProvisioningStepsIssue getIssue() {
            return this.issue;
        }

        public GetWorkspaceResponseBodyDataProvisioningSteps setItems(java.util.List<GetWorkspaceResponseBodyDataProvisioningStepsItems> items) {
            this.items = items;
            return this;
        }
        public java.util.List<GetWorkspaceResponseBodyDataProvisioningStepsItems> getItems() {
            return this.items;
        }

        public GetWorkspaceResponseBodyDataProvisioningSteps setKind(String kind) {
            this.kind = kind;
            return this;
        }
        public String getKind() {
            return this.kind;
        }

        public GetWorkspaceResponseBodyDataProvisioningSteps setState(String state) {
            this.state = state;
            return this;
        }
        public String getState() {
            return this.state;
        }

        public GetWorkspaceResponseBodyDataProvisioningSteps setVerifying(Boolean verifying) {
            this.verifying = verifying;
            return this;
        }
        public Boolean getVerifying() {
            return this.verifying;
        }

    }

    public static class GetWorkspaceResponseBodyDataProvisioning extends TeaModel {
        /**
         * <p>是否仍有准备步骤在执行或等待执行。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Active")
        public Boolean active;

        /**
         * <p>这条准备记录是否已归档。</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Archived")
        public Boolean archived;

        /**
         * <p>VPC 对等连接的准备进度。</p>
         */
        @NameInMap("Peering")
        public GetWorkspaceResponseBodyDataProvisioningPeering peering;

        /**
         * <p>运行环境最近一次核验的结果。</p>
         */
        @NameInMap("Runtime")
        public GetWorkspaceResponseBodyDataProvisioningRuntime runtime;

        /**
         * <p>本次创建过程的主要步骤。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("Steps")
        public java.util.List<GetWorkspaceResponseBodyDataProvisioningSteps> steps;

        public static GetWorkspaceResponseBodyDataProvisioning build(java.util.Map<String, ?> map) throws Exception {
            GetWorkspaceResponseBodyDataProvisioning self = new GetWorkspaceResponseBodyDataProvisioning();
            return TeaModel.build(map, self);
        }

        public GetWorkspaceResponseBodyDataProvisioning setActive(Boolean active) {
            this.active = active;
            return this;
        }
        public Boolean getActive() {
            return this.active;
        }

        public GetWorkspaceResponseBodyDataProvisioning setArchived(Boolean archived) {
            this.archived = archived;
            return this;
        }
        public Boolean getArchived() {
            return this.archived;
        }

        public GetWorkspaceResponseBodyDataProvisioning setPeering(GetWorkspaceResponseBodyDataProvisioningPeering peering) {
            this.peering = peering;
            return this;
        }
        public GetWorkspaceResponseBodyDataProvisioningPeering getPeering() {
            return this.peering;
        }

        public GetWorkspaceResponseBodyDataProvisioning setRuntime(GetWorkspaceResponseBodyDataProvisioningRuntime runtime) {
            this.runtime = runtime;
            return this;
        }
        public GetWorkspaceResponseBodyDataProvisioningRuntime getRuntime() {
            return this.runtime;
        }

        public GetWorkspaceResponseBodyDataProvisioning setSteps(java.util.List<GetWorkspaceResponseBodyDataProvisioningSteps> steps) {
            this.steps = steps;
            return this;
        }
        public java.util.List<GetWorkspaceResponseBodyDataProvisioningSteps> getSteps() {
            return this.steps;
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
         * <p>当前运行环境的准备进度和云端状态。</p>
         */
        @NameInMap("Provisioning")
        public GetWorkspaceResponseBodyDataProvisioning provisioning;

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
         * <p>工作空间运行环境的汇总状态。</p>
         * 
         * <strong>example:</strong>
         * <p>READY</p>
         */
        @NameInMap("RuntimeStatus")
        public String runtimeStatus;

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

        public GetWorkspaceResponseBodyData setProvisioning(GetWorkspaceResponseBodyDataProvisioning provisioning) {
            this.provisioning = provisioning;
            return this;
        }
        public GetWorkspaceResponseBodyDataProvisioning getProvisioning() {
            return this.provisioning;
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

        public GetWorkspaceResponseBodyData setRuntimeStatus(String runtimeStatus) {
            this.runtimeStatus = runtimeStatus;
            return this;
        }
        public String getRuntimeStatus() {
            return this.runtimeStatus;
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
