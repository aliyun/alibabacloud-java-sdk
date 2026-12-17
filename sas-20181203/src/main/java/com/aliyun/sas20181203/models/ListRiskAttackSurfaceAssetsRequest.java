// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ListRiskAttackSurfaceAssetsRequest extends TeaModel {
    /**
     * <p>The advanced filter conditions in JSON string format. The structure is {&quot;combinator&quot;:&quot;AND or OR&quot;,&quot;rules&quot;:[{&quot;name&quot;:&quot;filter key&quot;,&quot;value&quot;:&quot;filter value&quot;}]}. Rules can be nested. Supported filter keys:</p>
     * <ul>
     * <li><strong>publicIpConnection</strong>: The public IP address connection.</li>
     * <li><strong>vendor</strong>: The vendor code.</li>
     * <li><strong>instanceName</strong>: The instance name. Fuzzy match is supported.</li>
     * <li><strong>instanceId</strong>: The instance ID. Fuzzy match is supported.</li>
     * <li><strong>AssetTypeKey</strong>: The asset type key in the format of vendor_@_assetType.</li>
     * <li><strong>regionId</strong>: The region ID.</li>
     * <li><strong>Tags</strong>: The risk tag names. Separate multiple tags with commas (,).</li>
     * <li><strong>id</strong>: The ID of the risky asset record.</li>
     * <li><strong>vertexPkey</strong>: The primary key of the graph vertex.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>{&quot;combinator&quot;:&quot;AND&quot;,&quot;rules&quot;:[{&quot;name&quot;:&quot;vendor&quot;,&quot;value&quot;:&quot;0&quot;}]}</p>
     */
    @NameInMap("Criteria")
    public String criteria;

    /**
     * <p>The number of the page to return. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("CurrentPage")
    public Integer currentPage;

    /**
     * <p>The reserved parameter. The server does not use this parameter in the current version. Specifying this parameter does not take effect or affect the filtering results.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("EndTime")
    public Long endTime;

    /**
     * <p>The sort order. This parameter is used together with OrderBy. Valid values:</p>
     * <ul>
     * <li><strong>ASC</strong>: Ascending order.</li>
     * <li><strong>DESC</strong>: Descending order.
     * Values are case-insensitive. If OrderBy or Order is empty or invalid, the default sort order applies. The default sort order sorts results by asset score in descending order and then by record ID in ascending order.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>DESC</p>
     */
    @NameInMap("Order")
    public String order;

    /**
     * <p>The sort field. Only <strong>PathCnt</strong> is supported. This value sorts results by the number of reachable attack paths. Other values fall back to the default sort order, which sorts results by asset score in descending order and then by record ID in ascending order.</p>
     * 
     * <strong>example:</strong>
     * <p>PathCnt</p>
     */
    @NameInMap("OrderBy")
    public String orderBy;

    /**
     * <p>The maximum number of entries to return per page in a paging query. Default value: <strong>10</strong>. Maximum value: 200.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The reserved parameter. The server does not use this parameter in the current version. Specifying this parameter does not take effect or affect the filtering results.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("StartTime")
    public Long startTime;

    public static ListRiskAttackSurfaceAssetsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListRiskAttackSurfaceAssetsRequest self = new ListRiskAttackSurfaceAssetsRequest();
        return TeaModel.build(map, self);
    }

    public ListRiskAttackSurfaceAssetsRequest setCriteria(String criteria) {
        this.criteria = criteria;
        return this;
    }
    public String getCriteria() {
        return this.criteria;
    }

    public ListRiskAttackSurfaceAssetsRequest setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
        return this;
    }
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    public ListRiskAttackSurfaceAssetsRequest setEndTime(Long endTime) {
        this.endTime = endTime;
        return this;
    }
    public Long getEndTime() {
        return this.endTime;
    }

    public ListRiskAttackSurfaceAssetsRequest setOrder(String order) {
        this.order = order;
        return this;
    }
    public String getOrder() {
        return this.order;
    }

    public ListRiskAttackSurfaceAssetsRequest setOrderBy(String orderBy) {
        this.orderBy = orderBy;
        return this;
    }
    public String getOrderBy() {
        return this.orderBy;
    }

    public ListRiskAttackSurfaceAssetsRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListRiskAttackSurfaceAssetsRequest setStartTime(Long startTime) {
        this.startTime = startTime;
        return this;
    }
    public Long getStartTime() {
        return this.startTime;
    }

}
