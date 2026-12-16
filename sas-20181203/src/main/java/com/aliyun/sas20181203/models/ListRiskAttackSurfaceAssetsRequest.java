// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ListRiskAttackSurfaceAssetsRequest extends TeaModel {
    /**
     * <p>The advanced filter conditions. The value is a JSON string in the following format: {&quot;combinator&quot;:&quot;AND or OR&quot;,&quot;rules&quot;:[{&quot;name&quot;:&quot;Filter key&quot;,&quot;value&quot;:&quot;Filter value&quot;}]}. The rules array can be nested. Supported filter keys:</p>
     * <ul>
     * <li><strong>publicIpConnection</strong>: Public IP address connection.</li>
     * <li><strong>vendor</strong>: Vendor code.</li>
     * <li><strong>instanceName</strong>: Instance name (fuzzy match).</li>
     * <li><strong>instanceId</strong>: Instance ID (fuzzy match).</li>
     * <li><strong>AssetTypeKey</strong>: Asset type key, in the format of vendor_@_assetType.</li>
     * <li><strong>regionId</strong>: Region ID.</li>
     * <li><strong>Tags</strong>: Risk tag names. Separate multiple tags with commas (,).</li>
     * <li><strong>id</strong>: Risky asset record ID.</li>
     * <li><strong>vertexPkey</strong>: Graph vertex primary key.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>{&quot;combinator&quot;:&quot;AND&quot;,&quot;rules&quot;:[{&quot;name&quot;:&quot;vendor&quot;,&quot;value&quot;:&quot;0&quot;}]}</p>
     */
    @NameInMap("Criteria")
    public String criteria;

    /**
     * <p>The page number of the page to return. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("CurrentPage")
    public Integer currentPage;

    /**
     * <p>Reserved. The server in the current version does not use this parameter. Specifying this parameter does not take effect and is not used for filtering.</p>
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
     * The value is case-insensitive. If OrderBy or Order is empty or invalid, the default sort order is used, which sorts assets by asset score in descending order and then by record ID in ascending order.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>DESC</p>
     */
    @NameInMap("Order")
    public String order;

    /**
     * <p>The field by which to sort. Only PathCnt (sort by the number of reachable attack paths) is supported. Other values fall back to the default sort order, which sorts assets by asset score in descending order and then by record ID in ascending order.</p>
     * 
     * <strong>example:</strong>
     * <p>PathCnt</p>
     */
    @NameInMap("OrderBy")
    public String orderBy;

    /**
     * <p>The maximum number of entries to return on each page during a paged query. Default value: <strong>10</strong>. Maximum value: 200.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>Reserved. The server in the current version does not use this parameter. Specifying this parameter does not take effect and is not used for filtering.</p>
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
