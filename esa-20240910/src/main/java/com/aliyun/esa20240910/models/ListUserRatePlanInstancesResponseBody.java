// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class ListUserRatePlanInstancesResponseBody extends TeaModel {
    /**
     * <p>The plan instances that meet the query conditions under the user.</p>
     */
    @NameInMap("InstanceInfo")
    public java.util.List<ListUserRatePlanInstancesResponseBodyInstanceInfo> instanceInfo;

    /**
     * <p>The current page number, which is the same as the PageNumber request parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries per page.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>CB1A380B-09F0-41BB-3C82-72F8FD6DA2FE</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of entries.</p>
     * 
     * <strong>example:</strong>
     * <p>68</p>
     */
    @NameInMap("TotalCount")
    public Integer totalCount;

    /**
     * <p>The total number of pages.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("TotalPage")
    public Integer totalPage;

    public static ListUserRatePlanInstancesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListUserRatePlanInstancesResponseBody self = new ListUserRatePlanInstancesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListUserRatePlanInstancesResponseBody setInstanceInfo(java.util.List<ListUserRatePlanInstancesResponseBodyInstanceInfo> instanceInfo) {
        this.instanceInfo = instanceInfo;
        return this;
    }
    public java.util.List<ListUserRatePlanInstancesResponseBodyInstanceInfo> getInstanceInfo() {
        return this.instanceInfo;
    }

    public ListUserRatePlanInstancesResponseBody setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListUserRatePlanInstancesResponseBody setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListUserRatePlanInstancesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListUserRatePlanInstancesResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public ListUserRatePlanInstancesResponseBody setTotalPage(Integer totalPage) {
        this.totalPage = totalPage;
        return this;
    }
    public Integer getTotalPage() {
        return this.totalPage;
    }

    public static class ListUserRatePlanInstancesResponseBodyInstanceInfoSites extends TeaModel {
        /**
         * <p>The ID of the site.</p>
         * 
         * <strong>example:</strong>
         * <p>123456****</p>
         */
        @NameInMap("SiteId")
        public Long siteId;

        /**
         * <p>The name of the site.</p>
         * 
         * <strong>example:</strong>
         * <p>example.com</p>
         */
        @NameInMap("SiteName")
        public String siteName;

        /**
         * <p>The status of the site. Valid values:</p>
         * <ul>
         * <li><strong>pending</strong>: The site is pending configuration.</li>
         * <li><strong>active</strong>: The site is activated.</li>
         * <li><strong>offline</strong>: The site is offline.</li>
         * <li><strong>moved</strong>: The site is replaced.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>pending</p>
         */
        @NameInMap("SiteStatus")
        public String siteStatus;

        public static ListUserRatePlanInstancesResponseBodyInstanceInfoSites build(java.util.Map<String, ?> map) throws Exception {
            ListUserRatePlanInstancesResponseBodyInstanceInfoSites self = new ListUserRatePlanInstancesResponseBodyInstanceInfoSites();
            return TeaModel.build(map, self);
        }

        public ListUserRatePlanInstancesResponseBodyInstanceInfoSites setSiteId(Long siteId) {
            this.siteId = siteId;
            return this;
        }
        public Long getSiteId() {
            return this.siteId;
        }

        public ListUserRatePlanInstancesResponseBodyInstanceInfoSites setSiteName(String siteName) {
            this.siteName = siteName;
            return this;
        }
        public String getSiteName() {
            return this.siteName;
        }

        public ListUserRatePlanInstancesResponseBodyInstanceInfoSites setSiteStatus(String siteStatus) {
            this.siteStatus = siteStatus;
            return this;
        }
        public String getSiteStatus() {
            return this.siteStatus;
        }

    }

    public static class ListUserRatePlanInstancesResponseBodyInstanceInfo extends TeaModel {
        /**
         * <p>The billing method. Valid values:</p>
         * <ul>
         * <li><strong>PREPAY</strong>: Subscription.</li>
         * <li><strong>POSTPAY</strong>: Pay-as-you-go.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>PREPAY</p>
         */
        @NameInMap("BillingMode")
        public String billingMode;

        /**
         * <p>The level of the bot protection instance. If this parameter is empty, no bot protection instance is purchased for the plan. If a value is returned, a bot protection instance is purchased for the plan. Valid values:</p>
         * <ul>
         * <li>enterprise_bot: Web edition.</li>
         * <li>enterprise_bot_with_app: App edition.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>enterprise_bot</p>
         */
        @NameInMap("BotInstanceLevel")
        public String botInstanceLevel;

        /**
         * <p>The prepaid bot requests in the plan. Unit: 10,000 requests.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("BotRequest")
        public String botRequest;

        /**
         * <p>The acceleration areas where sites can be attached to this plan instance. Multiple areas are separated by commas (,). Valid values:</p>
         * <ul>
         * <li><strong>domestic</strong>: China or the Chinese mainland.</li>
         * <li><strong>overseas</strong>: Global (excluding China or the Chinese mainland).</li>
         * <li><strong>global</strong>: Global (including China or the Chinese mainland).</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>domestic,overseas</p>
         */
        @NameInMap("Coverages")
        public String coverages;

        /**
         * <p>The creation time of the plan instance. The time is displayed in ISO 8601 standard in the yyyy-MM-ddTHH:mm:ssZ format. The time is displayed in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-04-19T11:15:20Z</p>
         */
        @NameInMap("CreateTime")
        public String createTime;

        /**
         * <p>The prepaid China network acceleration traffic in the plan. Unit: GB.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("CrossborderTraffic")
        public String crossborderTraffic;

        /**
         * <p>The burstable protection specifications of the Anti-DDoS instance in the Chinese mainland for the plan.</p>
         * 
         * <strong>example:</strong>
         * <p>cn_300</p>
         */
        @NameInMap("DdosBurstableDomesticProtection")
        public String ddosBurstableDomesticProtection;

        /**
         * <p>The burstable protection specifications of the Anti-DDoS instance outside the Chinese mainland for the plan.</p>
         * 
         * <strong>example:</strong>
         * <p>overseas_300</p>
         */
        @NameInMap("DdosBurstableOverseasProtection")
        public String ddosBurstableOverseasProtection;

        /**
         * <p>The level of the Anti-DDoS instance. If this parameter is empty, no Anti-DDoS instance is purchased for the plan. If a value is returned, an Anti-DDoS instance is purchased for the plan, and the value is <code>esa_ddos_instance</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>esa_ddos_instance</p>
         */
        @NameInMap("DdosInstanceLevel")
        public String ddosInstanceLevel;

        /**
         * <p>The subscription duration of the plan instance. Unit: months.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("Duration")
        public Integer duration;

        /**
         * <p>The prepaid Edge Routine (ER) requests in the plan. Unit: 10,000 requests.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("EdgeRoutineRquest")
        public String edgeRoutineRquest;

        /**
         * <p>The prepaid WAF requests in the plan. Unit: 10,000 requests.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("EdgeWafRequest")
        public String edgeWafRequest;

        /**
         * <p>The expiration time of the plan instance. The time is displayed in ISO 8601 standard in the yyyy-MM-ddTHH:mm:ssZ format. The time is displayed in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-04-19T11:15:20Z</p>
         */
        @NameInMap("ExpireTime")
        public String expireTime;

        /**
         * <p>The instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>sp-xcdn-96wblslz****</p>
         */
        @NameInMap("InstanceId")
        public String instanceId;

        /**
         * <p>The prepaid Layer 4 proxy traffic in the plan for the Chinese mainland. Unit: GB.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("Layer4Traffic")
        public String layer4Traffic;

        /**
         * <p>The prepaid Layer 4 proxy traffic in the plan for regions outside the Chinese mainland. Unit: GB.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("Layer4TrafficIntl")
        public String layer4TrafficIntl;

        /**
         * <p>The ID of the resource ownership.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890123456</p>
         */
        @NameInMap("OwnerId")
        public String ownerId;

        /**
         * <p>The name of the plan corresponding to the plan instance.</p>
         * 
         * <strong>example:</strong>
         * <p>basic</p>
         */
        @NameInMap("PlanName")
        public String planName;

        /**
         * <p>The prepaid Layer 7 acceleration traffic in the plan. Unit: GB.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("PlanTraffic")
        public String planTraffic;

        /**
         * <p>The type of the plan corresponding to the plan instance. Valid values:</p>
         * <ul>
         * <li><strong>normal</strong>: Fixed plan.</li>
         * <li><strong>enterprise</strong>: Enterprise plan.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>normal</p>
         */
        @NameInMap("PlanType")
        public String planType;

        /**
         * <p>The auto-renewal cycle. Unit: months.</p>
         * 
         * <strong>example:</strong>
         * <p>6</p>
         */
        @NameInMap("RenewalDuration")
        public Long renewalDuration;

        /**
         * <p>The auto-renewal status. Valid values:</p>
         * <ul>
         * <li>nomal: Normal.</li>
         * <li>auto_renewal: Auto-renewal.</li>
         * <li>not_renewal: Non-renewal.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>nomal</p>
         */
        @NameInMap("RenewalStatus")
        public String renewalStatus;

        /**
         * <p>The account ID of the owner of the site plan. If the plan instance is shared by another account to the current account, the account ID of the sharing party is returned. Otherwise, this parameter is empty.</p>
         * 
         * <strong>example:</strong>
         * <p>122********801267</p>
         */
        @NameInMap("ResourceOwner")
        public Long resourceOwner;

        /**
         * <p>The sharing type. Valid values:</p>
         * <ul>
         * <li><code>sharing</code>: The current account has shared the plan instance with other accounts.</li>
         * <li><code>shared</code>: Another account has shared the plan instance with the current account.</li>
         * <li>Empty: No sharing relationship.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>sharing</p>
         */
        @NameInMap("ShareType")
        public String shareType;

        /**
         * <p>The site quota of the plan instance.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("SiteQuota")
        public String siteQuota;

        /**
         * <p>The list of sites bound to the current plan instance.</p>
         */
        @NameInMap("Sites")
        public java.util.List<ListUserRatePlanInstancesResponseBodyInstanceInfoSites> sites;

        /**
         * <p>The prepaid smart routing requests in the plan. Unit: 10,000 requests.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("SmartRoutingRequest")
        public String smartRoutingRequest;

        /**
         * <p>The prepaid HTTP requests in the plan. Unit: 10,000 requests.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("StaticRequest")
        public String staticRequest;

        /**
         * <p>The instance status. Valid values:</p>
         * <ul>
         * <li><strong>online</strong>: The instance is in normal service.</li>
         * <li><strong>offline</strong>: The instance is expired but not overdue and is inactive.</li>
         * <li><strong>disable</strong>: The instance is released.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>online</p>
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

        public static ListUserRatePlanInstancesResponseBodyInstanceInfo build(java.util.Map<String, ?> map) throws Exception {
            ListUserRatePlanInstancesResponseBodyInstanceInfo self = new ListUserRatePlanInstancesResponseBodyInstanceInfo();
            return TeaModel.build(map, self);
        }

        public ListUserRatePlanInstancesResponseBodyInstanceInfo setBillingMode(String billingMode) {
            this.billingMode = billingMode;
            return this;
        }
        public String getBillingMode() {
            return this.billingMode;
        }

        public ListUserRatePlanInstancesResponseBodyInstanceInfo setBotInstanceLevel(String botInstanceLevel) {
            this.botInstanceLevel = botInstanceLevel;
            return this;
        }
        public String getBotInstanceLevel() {
            return this.botInstanceLevel;
        }

        public ListUserRatePlanInstancesResponseBodyInstanceInfo setBotRequest(String botRequest) {
            this.botRequest = botRequest;
            return this;
        }
        public String getBotRequest() {
            return this.botRequest;
        }

        public ListUserRatePlanInstancesResponseBodyInstanceInfo setCoverages(String coverages) {
            this.coverages = coverages;
            return this;
        }
        public String getCoverages() {
            return this.coverages;
        }

        public ListUserRatePlanInstancesResponseBodyInstanceInfo setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public ListUserRatePlanInstancesResponseBodyInstanceInfo setCrossborderTraffic(String crossborderTraffic) {
            this.crossborderTraffic = crossborderTraffic;
            return this;
        }
        public String getCrossborderTraffic() {
            return this.crossborderTraffic;
        }

        public ListUserRatePlanInstancesResponseBodyInstanceInfo setDdosBurstableDomesticProtection(String ddosBurstableDomesticProtection) {
            this.ddosBurstableDomesticProtection = ddosBurstableDomesticProtection;
            return this;
        }
        public String getDdosBurstableDomesticProtection() {
            return this.ddosBurstableDomesticProtection;
        }

        public ListUserRatePlanInstancesResponseBodyInstanceInfo setDdosBurstableOverseasProtection(String ddosBurstableOverseasProtection) {
            this.ddosBurstableOverseasProtection = ddosBurstableOverseasProtection;
            return this;
        }
        public String getDdosBurstableOverseasProtection() {
            return this.ddosBurstableOverseasProtection;
        }

        public ListUserRatePlanInstancesResponseBodyInstanceInfo setDdosInstanceLevel(String ddosInstanceLevel) {
            this.ddosInstanceLevel = ddosInstanceLevel;
            return this;
        }
        public String getDdosInstanceLevel() {
            return this.ddosInstanceLevel;
        }

        public ListUserRatePlanInstancesResponseBodyInstanceInfo setDuration(Integer duration) {
            this.duration = duration;
            return this;
        }
        public Integer getDuration() {
            return this.duration;
        }

        public ListUserRatePlanInstancesResponseBodyInstanceInfo setEdgeRoutineRquest(String edgeRoutineRquest) {
            this.edgeRoutineRquest = edgeRoutineRquest;
            return this;
        }
        public String getEdgeRoutineRquest() {
            return this.edgeRoutineRquest;
        }

        public ListUserRatePlanInstancesResponseBodyInstanceInfo setEdgeWafRequest(String edgeWafRequest) {
            this.edgeWafRequest = edgeWafRequest;
            return this;
        }
        public String getEdgeWafRequest() {
            return this.edgeWafRequest;
        }

        public ListUserRatePlanInstancesResponseBodyInstanceInfo setExpireTime(String expireTime) {
            this.expireTime = expireTime;
            return this;
        }
        public String getExpireTime() {
            return this.expireTime;
        }

        public ListUserRatePlanInstancesResponseBodyInstanceInfo setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public ListUserRatePlanInstancesResponseBodyInstanceInfo setLayer4Traffic(String layer4Traffic) {
            this.layer4Traffic = layer4Traffic;
            return this;
        }
        public String getLayer4Traffic() {
            return this.layer4Traffic;
        }

        public ListUserRatePlanInstancesResponseBodyInstanceInfo setLayer4TrafficIntl(String layer4TrafficIntl) {
            this.layer4TrafficIntl = layer4TrafficIntl;
            return this;
        }
        public String getLayer4TrafficIntl() {
            return this.layer4TrafficIntl;
        }

        public ListUserRatePlanInstancesResponseBodyInstanceInfo setOwnerId(String ownerId) {
            this.ownerId = ownerId;
            return this;
        }
        public String getOwnerId() {
            return this.ownerId;
        }

        public ListUserRatePlanInstancesResponseBodyInstanceInfo setPlanName(String planName) {
            this.planName = planName;
            return this;
        }
        public String getPlanName() {
            return this.planName;
        }

        public ListUserRatePlanInstancesResponseBodyInstanceInfo setPlanTraffic(String planTraffic) {
            this.planTraffic = planTraffic;
            return this;
        }
        public String getPlanTraffic() {
            return this.planTraffic;
        }

        public ListUserRatePlanInstancesResponseBodyInstanceInfo setPlanType(String planType) {
            this.planType = planType;
            return this;
        }
        public String getPlanType() {
            return this.planType;
        }

        public ListUserRatePlanInstancesResponseBodyInstanceInfo setRenewalDuration(Long renewalDuration) {
            this.renewalDuration = renewalDuration;
            return this;
        }
        public Long getRenewalDuration() {
            return this.renewalDuration;
        }

        public ListUserRatePlanInstancesResponseBodyInstanceInfo setRenewalStatus(String renewalStatus) {
            this.renewalStatus = renewalStatus;
            return this;
        }
        public String getRenewalStatus() {
            return this.renewalStatus;
        }

        public ListUserRatePlanInstancesResponseBodyInstanceInfo setResourceOwner(Long resourceOwner) {
            this.resourceOwner = resourceOwner;
            return this;
        }
        public Long getResourceOwner() {
            return this.resourceOwner;
        }

        public ListUserRatePlanInstancesResponseBodyInstanceInfo setShareType(String shareType) {
            this.shareType = shareType;
            return this;
        }
        public String getShareType() {
            return this.shareType;
        }

        public ListUserRatePlanInstancesResponseBodyInstanceInfo setSiteQuota(String siteQuota) {
            this.siteQuota = siteQuota;
            return this;
        }
        public String getSiteQuota() {
            return this.siteQuota;
        }

        public ListUserRatePlanInstancesResponseBodyInstanceInfo setSites(java.util.List<ListUserRatePlanInstancesResponseBodyInstanceInfoSites> sites) {
            this.sites = sites;
            return this;
        }
        public java.util.List<ListUserRatePlanInstancesResponseBodyInstanceInfoSites> getSites() {
            return this.sites;
        }

        public ListUserRatePlanInstancesResponseBodyInstanceInfo setSmartRoutingRequest(String smartRoutingRequest) {
            this.smartRoutingRequest = smartRoutingRequest;
            return this;
        }
        public String getSmartRoutingRequest() {
            return this.smartRoutingRequest;
        }

        public ListUserRatePlanInstancesResponseBodyInstanceInfo setStaticRequest(String staticRequest) {
            this.staticRequest = staticRequest;
            return this;
        }
        public String getStaticRequest() {
            return this.staticRequest;
        }

        public ListUserRatePlanInstancesResponseBodyInstanceInfo setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListUserRatePlanInstancesResponseBodyInstanceInfo setSubscribeType(String subscribeType) {
            this.subscribeType = subscribeType;
            return this;
        }
        public String getSubscribeType() {
            return this.subscribeType;
        }

    }

}
