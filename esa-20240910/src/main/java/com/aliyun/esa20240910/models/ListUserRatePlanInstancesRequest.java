// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class ListUserRatePlanInstancesRequest extends TeaModel {
    /**
     * <p>Specifies whether to filter plan instances that have remaining site quotas. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: Filters plan instances that have remaining site quotas.</li>
     * <li><strong>false</strong>: Queries all plan instances under the user.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("CheckRemainingSiteQuota")
    public String checkRemainingSiteQuota;

    /**
     * <p>Instance ID of the plan instance. You can obtain instance ID by calling the <a href="https://help.aliyun.com/document_detail/2850189.html">ListSites</a> operation.</p>
     * 
     * <strong>example:</strong>
     * <p>sp-xcdn-96wblslz****</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>Specifies whether to filter site plan instances by sharing status. Valid values:</p>
     * <ul>
     * <li><code>true</code>: Queries only shared site plan instances.</li>
     * <li><code>false</code>: Queries only site plan instances owned by the current account.</li>
     * <li>If this parameter is not specified, all site plan instances are queried.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("IsShared")
    public Boolean isShared;

    /**
     * <p>The page number for a paged query. Default value: <strong>1</strong>. Valid values: <strong>1</strong> to <strong>100000</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries per page for a paged query. Valid values: 1 to 500.</p>
     * 
     * <strong>example:</strong>
     * <p>500</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The name of the plan in English.</p>
     * 
     * <strong>example:</strong>
     * <p>entranceplan</p>
     */
    @NameInMap("PlanNameEn")
    public String planNameEn;

    /**
     * <p>The type of the plan. Valid values:</p>
     * <ul>
     * <li>normal: Fixed plan.</li>
     * <li>enterprise: Enterprise plan.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>enterprise</p>
     */
    @NameInMap("PlanType")
    public String planType;

    /**
     * <p>The specified number of days to filter plan instances by their remaining validity period. Only positive integers are supported. Unit: days.</p>
     * 
     * <strong>example:</strong>
     * <p>30</p>
     */
    @NameInMap("RemainingExpireDays")
    public Integer remainingExpireDays;

    /**
     * <p>The UID of the owner of the site plan. By default, this parameter is not required. It is required only when a site plan is shared across accounts.</p>
     * 
     * <strong>example:</strong>
     * <p>122********801267</p>
     */
    @NameInMap("ResourceOwner")
    public Long resourceOwner;

    /**
     * <p>The field by which to sort the results. By default, the results are sorted by creation time. Valid values:</p>
     * <ul>
     * <li><strong>CreateTime</strong>: Creation time.</li>
     * <li><strong>ExpireTime</strong>: Expiration time.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>CreateTime</p>
     */
    @NameInMap("SortBy")
    public String sortBy;

    /**
     * <p>The sort order. By default, the results are sorted in descending order. Valid values:</p>
     * <ul>
     * <li><strong>asc</strong>: Ascending order.</li>
     * <li><strong>desc</strong>: Descending order.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>asc</p>
     */
    @NameInMap("SortOrder")
    public String sortOrder;

    /**
     * <p>The instance status. Valid values:</p>
     * <ul>
     * <li><strong>online</strong>: The instance is in normal service.</li>
     * <li><strong>offline</strong>: The instance is expired but not overdue and is inactive.</li>
     * <li><strong>disable</strong>: The instance is released.</li>
     * <li><strong>overdue</strong>: The instance has an overdue payment.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>online</p>
     * 
     * <strong>if can be null:</strong>
     * <p>false</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <p>The subscription type of the plan. Valid values:</p>
     * <ul>
     * <li>entranceplan: Free Edition (Chinese mainland)</li>
     * <li>entranceplan_intl: Free Edition (International)</li>
     * <li>basicplan: Basic Edition</li>
     * <li>standardplan: Standard Edition</li>
     * <li>advancedplan: Advanced Edition</li>
     * <li>enterpriseplan: Enterprise Edition</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>basicplan</p>
     */
    @NameInMap("SubscribeType")
    public String subscribeType;

    public static ListUserRatePlanInstancesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListUserRatePlanInstancesRequest self = new ListUserRatePlanInstancesRequest();
        return TeaModel.build(map, self);
    }

    public ListUserRatePlanInstancesRequest setCheckRemainingSiteQuota(String checkRemainingSiteQuota) {
        this.checkRemainingSiteQuota = checkRemainingSiteQuota;
        return this;
    }
    public String getCheckRemainingSiteQuota() {
        return this.checkRemainingSiteQuota;
    }

    public ListUserRatePlanInstancesRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public ListUserRatePlanInstancesRequest setIsShared(Boolean isShared) {
        this.isShared = isShared;
        return this;
    }
    public Boolean getIsShared() {
        return this.isShared;
    }

    public ListUserRatePlanInstancesRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListUserRatePlanInstancesRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListUserRatePlanInstancesRequest setPlanNameEn(String planNameEn) {
        this.planNameEn = planNameEn;
        return this;
    }
    public String getPlanNameEn() {
        return this.planNameEn;
    }

    public ListUserRatePlanInstancesRequest setPlanType(String planType) {
        this.planType = planType;
        return this;
    }
    public String getPlanType() {
        return this.planType;
    }

    public ListUserRatePlanInstancesRequest setRemainingExpireDays(Integer remainingExpireDays) {
        this.remainingExpireDays = remainingExpireDays;
        return this;
    }
    public Integer getRemainingExpireDays() {
        return this.remainingExpireDays;
    }

    public ListUserRatePlanInstancesRequest setResourceOwner(Long resourceOwner) {
        this.resourceOwner = resourceOwner;
        return this;
    }
    public Long getResourceOwner() {
        return this.resourceOwner;
    }

    public ListUserRatePlanInstancesRequest setSortBy(String sortBy) {
        this.sortBy = sortBy;
        return this;
    }
    public String getSortBy() {
        return this.sortBy;
    }

    public ListUserRatePlanInstancesRequest setSortOrder(String sortOrder) {
        this.sortOrder = sortOrder;
        return this;
    }
    public String getSortOrder() {
        return this.sortOrder;
    }

    public ListUserRatePlanInstancesRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public ListUserRatePlanInstancesRequest setSubscribeType(String subscribeType) {
        this.subscribeType = subscribeType;
        return this;
    }
    public String getSubscribeType() {
        return this.subscribeType;
    }

}
