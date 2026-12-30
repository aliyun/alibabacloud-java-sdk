// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aisc20260101.models;

import com.aliyun.tea.*;

public class ListAIAgentEventRequest extends TeaModel {
    /**
     * <p>The ID of the agent application.</p>
     * 
     * <strong>example:</strong>
     * <p>99f30e6b-8374-4a45-8830-439f178c5463</p>
     */
    @NameInMap("AppId")
    public String appId;

    /**
     * <p>Filters the agent list by application name.</p>
     * 
     * <strong>example:</strong>
     * <p>erH</p>
     */
    @NameInMap("AppName")
    public String appName;

    /**
     * <p>The asset name.</p>
     * 
     * <strong>example:</strong>
     * <p>13.115.192.70</p>
     */
    @NameInMap("AssetName")
    public String assetName;

    /**
     * <p>The type of the agent asset. Valid values:</p>
     * <ul>
     * <li>rag</li>
     * <li>internet</li>
     * <li>datasets</li>
     * <li>tool</li>
     * <li>model</li>
     * <li>skill</li>
     * <li>app</li>
     * <li>identity</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>identity</p>
     */
    @NameInMap("AssetType")
    public String assetType;

    /**
     * <p>The current page number.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("CurrentPage")
    public Integer currentPage;

    /**
     * <p>The instance ID of the basic Settings.</p>
     * 
     * <strong>example:</strong>
     * <p>i-test</p>
     */
    @NameInMap("InfraInstanceId")
    public String infraInstanceId;

    /**
     * <p>The name of the infrastructure.</p>
     * 
     * <strong>example:</strong>
     * <p>test</p>
     */
    @NameInMap("InfraName")
    public String infraName;

    /**
     * <p>The region of the infrastructure.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-shanghai</p>
     */
    @NameInMap("InfraRegionId")
    public String infraRegionId;

    /**
     * <p>The language of the notification message. Valid values:</p>
     * <ul>
     * <li><strong>zh</strong>: Chinese. This is the default value.</li>
     * <li><strong>en</strong>: English.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The sort order. Valid values:</p>
     * <ul>
     * <li>asc: ascending order</li>
     * <li>desc: descending order</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>asc</p>
     */
    @NameInMap("Order")
    public String order;

    /**
     * <p>The field by which to sort the results. Currently, only sorting by check time is supported.</p>
     * 
     * <strong>example:</strong>
     * <p>CheckTime</p>
     */
    @NameInMap("OrderBy")
    public String orderBy;

    /**
     * <p>The number of entries per page.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The ID of the member account in the resource directory (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>You can call the <a href="https://api.aliyun.com/document/Sas/2018-12-03/DescribeMonitorAccounts">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>1460245082233792</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The risk level of the check item to query. Valid values:</p>
     * <ul>
     * <li><strong>high</strong>: High risk.</li>
     * <li><strong>medium</strong>: Medium risk.</li>
     * <li><strong>low</strong>: Low risk.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>high</p>
     */
    @NameInMap("RiskLevel")
    public String riskLevel;

    /**
     * <p>The risk name. Fuzzy match is supported.</p>
     * 
     * <strong>example:</strong>
     * <p>Defense</p>
     */
    @NameInMap("RiskName")
    public String riskName;

    /**
     * <p>The event source. Valid values:</p>
     * <ul>
     * <li>cspm</li>
     * <li>aiguard</li>
     * <li>SASE</li>
     * <li>SAS </li>
     * <li>Agent-Runtime-Guard</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>CSPM</p>
     */
    @NameInMap("Source")
    public String source;

    /**
     * <p>The event status. Valid values:</p>
     * <ul>
     * <li>unhandled: pending</li>
     * <li>handling: processing</li>
     * <li>fixed: fixed</li>
     * <li>ignored: ignored</li>
     * <li>rescanned: rescanned</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>fixed</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <p>The list of statuses.</p>
     */
    @NameInMap("StatusList")
    public java.util.List<String> statusList;

    /**
     * <p>The cloud asset vendor. Valid values:</p>
     * <ul>
     * <li>** DIFY**: DIFY</li>
     * <li>** BAILIAN**: BAILIAN</li>
     * <li>** VOLCAI**: VOLCAI</li>
     * <li>** AGENTRUN**: AGENTRUN</li>
     * <li>** PAI**: PAI</li>
     * <li>** OpenClaw**: OpenClaw</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>DIFY</p>
     */
    @NameInMap("Vendor")
    public String vendor;

    /**
     * <p>The ID of the workspace to which the associated agent belongs. If you specify this parameter, only events in the specified workspace are returned. If you do not specify this parameter, events are not filtered by workspace.</p>
     * 
     * <strong>example:</strong>
     * <p>ws-0123456789abcdef</p>
     */
    @NameInMap("WorkspaceId")
    public String workspaceId;

    public static ListAIAgentEventRequest build(java.util.Map<String, ?> map) throws Exception {
        ListAIAgentEventRequest self = new ListAIAgentEventRequest();
        return TeaModel.build(map, self);
    }

    public ListAIAgentEventRequest setAppId(String appId) {
        this.appId = appId;
        return this;
    }
    public String getAppId() {
        return this.appId;
    }

    public ListAIAgentEventRequest setAppName(String appName) {
        this.appName = appName;
        return this;
    }
    public String getAppName() {
        return this.appName;
    }

    public ListAIAgentEventRequest setAssetName(String assetName) {
        this.assetName = assetName;
        return this;
    }
    public String getAssetName() {
        return this.assetName;
    }

    public ListAIAgentEventRequest setAssetType(String assetType) {
        this.assetType = assetType;
        return this;
    }
    public String getAssetType() {
        return this.assetType;
    }

    public ListAIAgentEventRequest setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
        return this;
    }
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    public ListAIAgentEventRequest setInfraInstanceId(String infraInstanceId) {
        this.infraInstanceId = infraInstanceId;
        return this;
    }
    public String getInfraInstanceId() {
        return this.infraInstanceId;
    }

    public ListAIAgentEventRequest setInfraName(String infraName) {
        this.infraName = infraName;
        return this;
    }
    public String getInfraName() {
        return this.infraName;
    }

    public ListAIAgentEventRequest setInfraRegionId(String infraRegionId) {
        this.infraRegionId = infraRegionId;
        return this;
    }
    public String getInfraRegionId() {
        return this.infraRegionId;
    }

    public ListAIAgentEventRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public ListAIAgentEventRequest setOrder(String order) {
        this.order = order;
        return this;
    }
    public String getOrder() {
        return this.order;
    }

    public ListAIAgentEventRequest setOrderBy(String orderBy) {
        this.orderBy = orderBy;
        return this;
    }
    public String getOrderBy() {
        return this.orderBy;
    }

    public ListAIAgentEventRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListAIAgentEventRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public ListAIAgentEventRequest setRiskLevel(String riskLevel) {
        this.riskLevel = riskLevel;
        return this;
    }
    public String getRiskLevel() {
        return this.riskLevel;
    }

    public ListAIAgentEventRequest setRiskName(String riskName) {
        this.riskName = riskName;
        return this;
    }
    public String getRiskName() {
        return this.riskName;
    }

    public ListAIAgentEventRequest setSource(String source) {
        this.source = source;
        return this;
    }
    public String getSource() {
        return this.source;
    }

    public ListAIAgentEventRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public ListAIAgentEventRequest setStatusList(java.util.List<String> statusList) {
        this.statusList = statusList;
        return this;
    }
    public java.util.List<String> getStatusList() {
        return this.statusList;
    }

    public ListAIAgentEventRequest setVendor(String vendor) {
        this.vendor = vendor;
        return this;
    }
    public String getVendor() {
        return this.vendor;
    }

    public ListAIAgentEventRequest setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

}
