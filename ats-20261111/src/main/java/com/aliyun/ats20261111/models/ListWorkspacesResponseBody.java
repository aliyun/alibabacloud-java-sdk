// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class ListWorkspacesResponseBody extends TeaModel {
    /**
     * <p>本次操作返回的业务数据，字段含义见下级参数。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Data")
    public ListWorkspacesResponseBodyData data;

    /**
     * <p>请求的唯一标识，可用于定位本次调用。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>072a44b4-39bf-52c5-8427-55e9e2636c18</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ListWorkspacesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListWorkspacesResponseBody self = new ListWorkspacesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListWorkspacesResponseBody setData(ListWorkspacesResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListWorkspacesResponseBodyData getData() {
        return this.data;
    }

    public ListWorkspacesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListWorkspacesResponseBodyDataItemsTestNetworkAffectedTasks extends TeaModel {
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

        public static ListWorkspacesResponseBodyDataItemsTestNetworkAffectedTasks build(java.util.Map<String, ?> map) throws Exception {
            ListWorkspacesResponseBodyDataItemsTestNetworkAffectedTasks self = new ListWorkspacesResponseBodyDataItemsTestNetworkAffectedTasks();
            return TeaModel.build(map, self);
        }

        public ListWorkspacesResponseBodyDataItemsTestNetworkAffectedTasks setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListWorkspacesResponseBodyDataItemsTestNetworkAffectedTasks setTaskId(String taskId) {
            this.taskId = taskId;
            return this;
        }
        public String getTaskId() {
            return this.taskId;
        }

    }

    public static class ListWorkspacesResponseBodyDataItemsTestNetworkProbeTargetsLatestAttempt extends TeaModel {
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

        public static ListWorkspacesResponseBodyDataItemsTestNetworkProbeTargetsLatestAttempt build(java.util.Map<String, ?> map) throws Exception {
            ListWorkspacesResponseBodyDataItemsTestNetworkProbeTargetsLatestAttempt self = new ListWorkspacesResponseBodyDataItemsTestNetworkProbeTargetsLatestAttempt();
            return TeaModel.build(map, self);
        }

        public ListWorkspacesResponseBodyDataItemsTestNetworkProbeTargetsLatestAttempt setCode(String code) {
            this.code = code;
            return this;
        }
        public String getCode() {
            return this.code;
        }

        public ListWorkspacesResponseBodyDataItemsTestNetworkProbeTargetsLatestAttempt setFinishedAt(String finishedAt) {
            this.finishedAt = finishedAt;
            return this;
        }
        public String getFinishedAt() {
            return this.finishedAt;
        }

        public ListWorkspacesResponseBodyDataItemsTestNetworkProbeTargetsLatestAttempt setHistorical(Boolean historical) {
            this.historical = historical;
            return this;
        }
        public Boolean getHistorical() {
            return this.historical;
        }

        public ListWorkspacesResponseBodyDataItemsTestNetworkProbeTargetsLatestAttempt setOperationId(String operationId) {
            this.operationId = operationId;
            return this;
        }
        public String getOperationId() {
            return this.operationId;
        }

        public ListWorkspacesResponseBodyDataItemsTestNetworkProbeTargetsLatestAttempt setStartedAt(String startedAt) {
            this.startedAt = startedAt;
            return this;
        }
        public String getStartedAt() {
            return this.startedAt;
        }

        public ListWorkspacesResponseBodyDataItemsTestNetworkProbeTargetsLatestAttempt setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class ListWorkspacesResponseBodyDataItemsTestNetworkProbeTargets extends TeaModel {
        /**
         * <p>探测目标的地址。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>10.0.1.23</p>
         */
        @NameInMap("Address")
        public String address;

        /**
         * <p>最新尝试。</p>
         */
        @NameInMap("LatestAttempt")
        public ListWorkspacesResponseBodyDataItemsTestNetworkProbeTargetsLatestAttempt latestAttempt;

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

        public static ListWorkspacesResponseBodyDataItemsTestNetworkProbeTargets build(java.util.Map<String, ?> map) throws Exception {
            ListWorkspacesResponseBodyDataItemsTestNetworkProbeTargets self = new ListWorkspacesResponseBodyDataItemsTestNetworkProbeTargets();
            return TeaModel.build(map, self);
        }

        public ListWorkspacesResponseBodyDataItemsTestNetworkProbeTargets setAddress(String address) {
            this.address = address;
            return this;
        }
        public String getAddress() {
            return this.address;
        }

        public ListWorkspacesResponseBodyDataItemsTestNetworkProbeTargets setLatestAttempt(ListWorkspacesResponseBodyDataItemsTestNetworkProbeTargetsLatestAttempt latestAttempt) {
            this.latestAttempt = latestAttempt;
            return this;
        }
        public ListWorkspacesResponseBodyDataItemsTestNetworkProbeTargetsLatestAttempt getLatestAttempt() {
            return this.latestAttempt;
        }

        public ListWorkspacesResponseBodyDataItemsTestNetworkProbeTargets setPort(Long port) {
            this.port = port;
            return this;
        }
        public Long getPort() {
            return this.port;
        }

        public ListWorkspacesResponseBodyDataItemsTestNetworkProbeTargets setTargetId(String targetId) {
            this.targetId = targetId;
            return this;
        }
        public String getTargetId() {
            return this.targetId;
        }

    }

    public static class ListWorkspacesResponseBodyDataItemsTestNetworkSwitches extends TeaModel {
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
         * <p>交换机 ID。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-bp1example00000000001</p>
         */
        @NameInMap("Id")
        public String id;

        public static ListWorkspacesResponseBodyDataItemsTestNetworkSwitches build(java.util.Map<String, ?> map) throws Exception {
            ListWorkspacesResponseBodyDataItemsTestNetworkSwitches self = new ListWorkspacesResponseBodyDataItemsTestNetworkSwitches();
            return TeaModel.build(map, self);
        }

        public ListWorkspacesResponseBodyDataItemsTestNetworkSwitches setCidr(String cidr) {
            this.cidr = cidr;
            return this;
        }
        public String getCidr() {
            return this.cidr;
        }

        public ListWorkspacesResponseBodyDataItemsTestNetworkSwitches setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

    }

    public static class ListWorkspacesResponseBodyDataItemsTestNetwork extends TeaModel {
        /**
         * <p>受影响的任务列表。</p>
         */
        @NameInMap("AffectedTasks")
        public java.util.List<ListWorkspacesResponseBodyDataItemsTestNetworkAffectedTasks> affectedTasks;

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
        public java.util.List<ListWorkspacesResponseBodyDataItemsTestNetworkProbeTargets> probeTargets;

        /**
         * <p>就绪交换机 ID 列表。</p>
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
        public java.util.List<ListWorkspacesResponseBodyDataItemsTestNetworkSwitches> switches;

        /**
         * <p>已验证路由修订版本。</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("VerifiedRouteRevision")
        public Long verifiedRouteRevision;

        public static ListWorkspacesResponseBodyDataItemsTestNetwork build(java.util.Map<String, ?> map) throws Exception {
            ListWorkspacesResponseBodyDataItemsTestNetwork self = new ListWorkspacesResponseBodyDataItemsTestNetwork();
            return TeaModel.build(map, self);
        }

        public ListWorkspacesResponseBodyDataItemsTestNetwork setAffectedTasks(java.util.List<ListWorkspacesResponseBodyDataItemsTestNetworkAffectedTasks> affectedTasks) {
            this.affectedTasks = affectedTasks;
            return this;
        }
        public java.util.List<ListWorkspacesResponseBodyDataItemsTestNetworkAffectedTasks> getAffectedTasks() {
            return this.affectedTasks;
        }

        public ListWorkspacesResponseBodyDataItemsTestNetwork setMode(String mode) {
            this.mode = mode;
            return this;
        }
        public String getMode() {
            return this.mode;
        }

        public ListWorkspacesResponseBodyDataItemsTestNetwork setProbeTargets(java.util.List<ListWorkspacesResponseBodyDataItemsTestNetworkProbeTargets> probeTargets) {
            this.probeTargets = probeTargets;
            return this;
        }
        public java.util.List<ListWorkspacesResponseBodyDataItemsTestNetworkProbeTargets> getProbeTargets() {
            return this.probeTargets;
        }

        public ListWorkspacesResponseBodyDataItemsTestNetwork setReadySwitchIds(java.util.List<String> readySwitchIds) {
            this.readySwitchIds = readySwitchIds;
            return this;
        }
        public java.util.List<String> getReadySwitchIds() {
            return this.readySwitchIds;
        }

        public ListWorkspacesResponseBodyDataItemsTestNetwork setRevision(Long revision) {
            this.revision = revision;
            return this;
        }
        public Long getRevision() {
            return this.revision;
        }

        public ListWorkspacesResponseBodyDataItemsTestNetwork setRouteError(String routeError) {
            this.routeError = routeError;
            return this;
        }
        public String getRouteError() {
            return this.routeError;
        }

        public ListWorkspacesResponseBodyDataItemsTestNetwork setRouteRevision(Long routeRevision) {
            this.routeRevision = routeRevision;
            return this;
        }
        public Long getRouteRevision() {
            return this.routeRevision;
        }

        public ListWorkspacesResponseBodyDataItemsTestNetwork setRouteState(String routeState) {
            this.routeState = routeState;
            return this;
        }
        public String getRouteState() {
            return this.routeState;
        }

        public ListWorkspacesResponseBodyDataItemsTestNetwork setSecurityGroupIds(java.util.List<String> securityGroupIds) {
            this.securityGroupIds = securityGroupIds;
            return this;
        }
        public java.util.List<String> getSecurityGroupIds() {
            return this.securityGroupIds;
        }

        public ListWorkspacesResponseBodyDataItemsTestNetwork setSwitches(java.util.List<ListWorkspacesResponseBodyDataItemsTestNetworkSwitches> switches) {
            this.switches = switches;
            return this;
        }
        public java.util.List<ListWorkspacesResponseBodyDataItemsTestNetworkSwitches> getSwitches() {
            return this.switches;
        }

        public ListWorkspacesResponseBodyDataItemsTestNetwork setVerifiedRouteRevision(Long verifiedRouteRevision) {
            this.verifiedRouteRevision = verifiedRouteRevision;
            return this;
        }
        public Long getVerifiedRouteRevision() {
            return this.verifiedRouteRevision;
        }

    }

    public static class ListWorkspacesResponseBodyDataItems extends TeaModel {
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
         * <p>名称。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>登录回归</p>
         */
        @NameInMap("Name")
        public String name;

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
        public ListWorkspacesResponseBodyDataItemsTestNetwork testNetwork;

        /**
         * <p>工作空间的唯一标识，可用于查询该空间下的测试资源。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>de608ced-5ecb-5e84-bb6a-ce3147af80f9</p>
         */
        @NameInMap("WorkspaceId")
        public String workspaceId;

        public static ListWorkspacesResponseBodyDataItems build(java.util.Map<String, ?> map) throws Exception {
            ListWorkspacesResponseBodyDataItems self = new ListWorkspacesResponseBodyDataItems();
            return TeaModel.build(map, self);
        }

        public ListWorkspacesResponseBodyDataItems setCustomerVpcId(String customerVpcId) {
            this.customerVpcId = customerVpcId;
            return this;
        }
        public String getCustomerVpcId() {
            return this.customerVpcId;
        }

        public ListWorkspacesResponseBodyDataItems setCustomerVpcRegion(String customerVpcRegion) {
            this.customerVpcRegion = customerVpcRegion;
            return this;
        }
        public String getCustomerVpcRegion() {
            return this.customerVpcRegion;
        }

        public ListWorkspacesResponseBodyDataItems setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ListWorkspacesResponseBodyDataItems setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListWorkspacesResponseBodyDataItems setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public ListWorkspacesResponseBodyDataItems setRuntimeStatus(String runtimeStatus) {
            this.runtimeStatus = runtimeStatus;
            return this;
        }
        public String getRuntimeStatus() {
            return this.runtimeStatus;
        }

        public ListWorkspacesResponseBodyDataItems setTestNetwork(ListWorkspacesResponseBodyDataItemsTestNetwork testNetwork) {
            this.testNetwork = testNetwork;
            return this;
        }
        public ListWorkspacesResponseBodyDataItemsTestNetwork getTestNetwork() {
            return this.testNetwork;
        }

        public ListWorkspacesResponseBodyDataItems setWorkspaceId(String workspaceId) {
            this.workspaceId = workspaceId;
            return this;
        }
        public String getWorkspaceId() {
            return this.workspaceId;
        }

    }

    public static class ListWorkspacesResponseBodyData extends TeaModel {
        /**
         * <p>是否还有下一页。为 true 时使用返回的 NextToken 继续查询。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("HasMore")
        public Boolean hasMore;

        /**
         * <p>本页查询返回的记录列表。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("Items")
        public java.util.List<ListWorkspacesResponseBodyDataItems> items;

        /**
         * <p>单页最多返回的记录数。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("MaxResults")
        public Integer maxResults;

        /**
         * <p>分页令牌。继续查询时沿用上一页返回的值，并保持筛选条件一致。</p>
         * 
         * <strong>example:</strong>
         * <p>eyJwYWdlIjoyfQ</p>
         */
        @NameInMap("NextToken")
        public String nextToken;

        public static ListWorkspacesResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListWorkspacesResponseBodyData self = new ListWorkspacesResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListWorkspacesResponseBodyData setHasMore(Boolean hasMore) {
            this.hasMore = hasMore;
            return this;
        }
        public Boolean getHasMore() {
            return this.hasMore;
        }

        public ListWorkspacesResponseBodyData setItems(java.util.List<ListWorkspacesResponseBodyDataItems> items) {
            this.items = items;
            return this;
        }
        public java.util.List<ListWorkspacesResponseBodyDataItems> getItems() {
            return this.items;
        }

        public ListWorkspacesResponseBodyData setMaxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }
        public Integer getMaxResults() {
            return this.maxResults;
        }

        public ListWorkspacesResponseBodyData setNextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }
        public String getNextToken() {
            return this.nextToken;
        }

    }

}
