// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeRiskCheckResultRequest extends TeaModel {
    /**
     * <p>Specifies the type of the Alibaba Cloud service to query. For more information about the risk check items corresponding to each service type, see the risk check item table after the response parameters in this topic.</p>
     * 
     * <strong>example:</strong>
     * <p>RDS</p>
     */
    @NameInMap("AssetType")
    public String assetType;

    /**
     * <p>Specifies the page number of the returned page. Default value: <strong>1</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("CurrentPage")
    public Integer currentPage;

    /**
     * <p>Specifies the type of the check item to query. Valid values:</p>
     * <ul>
     * <li><strong>1</strong>: Identity authentication and permissions</li>
     * <li><strong>2</strong>: Network access control</li>
     * <li><strong>3</strong>: Log audit</li>
     * <li><strong>4</strong>: Data security</li>
     * <li><strong>5</strong>: Monitoring and alerting</li>
     * <li><strong>6</strong>: Basic security protection</li>
     * </ul>
     * <blockquote>
     * <p>If you do not specify the check item type, all check item types are queried by default.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("GroupId")
    public Long groupId;

    /**
     * <p>The IDs of the check items. For more information about the risk check items corresponding to the IDs, see the risk check item table after the response parameters in this topic.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("ItemIds")
    public java.util.List<String> itemIds;

    /**
     * <p>Specifies the language of the request and response. Default value: <strong>zh</strong>. Valid values:</p>
     * <ul>
     * <li><strong>zh</strong>: Chinese</li>
     * <li><strong>en</strong>: English</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The name of the check item. For more information about the check item names and the corresponding risk check items, see the risk check item table after the response parameters in this topic.</p>
     * 
     * <strong>example:</strong>
     * <p>ALB_NetWorkAccessControl</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The number of check results to display on each page during a paged query. Default value: <strong>20</strong>, which indicates that 20 check results are displayed on each page.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>Specifies the enabling status of the check item. Valid values:</p>
     * <ul>
     * <li><strong>enabled</strong>: Enabled</li>
     * <li><strong>disabled</strong>: Disabled</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>enabled</p>
     */
    @NameInMap("QueryFlag")
    public String queryFlag;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    /**
     * <p>Specifies the risk level of the check item to query. Valid values:</p>
     * <ul>
     * <li><strong>high</strong>: High</li>
     * <li><strong>medium</strong>: Medium</li>
     * <li><strong>low</strong>: Low</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>high</p>
     */
    @NameInMap("RiskLevel")
    public String riskLevel;

    /**
     * <p>The IP address of the access source.</p>
     * 
     * <strong>example:</strong>
     * <p>1.2.XX.XX</p>
     */
    @NameInMap("SourceIp")
    public String sourceIp;

    /**
     * <p>Specifies the status of the check result. Valid values:</p>
     * <ul>
     * <li><strong>pass</strong>: Passed  </li>
     * <li><strong>failed</strong>: Failed </li>
     * <li><strong>running</strong>: Running  </li>
     * <li><strong>waiting</strong>: Waiting </li>
     * <li><strong>ignored</strong>: Ignored  </li>
     * <li><strong>falsePositive</strong>: Marked as false positive</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>pass</p>
     */
    @NameInMap("Status")
    public String status;

    public static DescribeRiskCheckResultRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeRiskCheckResultRequest self = new DescribeRiskCheckResultRequest();
        return TeaModel.build(map, self);
    }

    public DescribeRiskCheckResultRequest setAssetType(String assetType) {
        this.assetType = assetType;
        return this;
    }
    public String getAssetType() {
        return this.assetType;
    }

    public DescribeRiskCheckResultRequest setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
        return this;
    }
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    public DescribeRiskCheckResultRequest setGroupId(Long groupId) {
        this.groupId = groupId;
        return this;
    }
    public Long getGroupId() {
        return this.groupId;
    }

    public DescribeRiskCheckResultRequest setItemIds(java.util.List<String> itemIds) {
        this.itemIds = itemIds;
        return this;
    }
    public java.util.List<String> getItemIds() {
        return this.itemIds;
    }

    public DescribeRiskCheckResultRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public DescribeRiskCheckResultRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public DescribeRiskCheckResultRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeRiskCheckResultRequest setQueryFlag(String queryFlag) {
        this.queryFlag = queryFlag;
        return this;
    }
    public String getQueryFlag() {
        return this.queryFlag;
    }

    public DescribeRiskCheckResultRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public DescribeRiskCheckResultRequest setRiskLevel(String riskLevel) {
        this.riskLevel = riskLevel;
        return this;
    }
    public String getRiskLevel() {
        return this.riskLevel;
    }

    public DescribeRiskCheckResultRequest setSourceIp(String sourceIp) {
        this.sourceIp = sourceIp;
        return this;
    }
    public String getSourceIp() {
        return this.sourceIp;
    }

    public DescribeRiskCheckResultRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

}
