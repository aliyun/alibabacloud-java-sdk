// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetEffectivePlanResponseBody extends TeaModel {
    /**
     * <p>The information about the currently active quota plan.</p>
     */
    @NameInMap("data")
    public GetEffectivePlanResponseBodyData data;

    /**
     * <p>The error code returned when the call fails.</p>
     * 
     * <strong>example:</strong>
     * <p>InvalidParameter</p>
     */
    @NameInMap("errorCode")
    public String errorCode;

    /**
     * <p>The error message returned when the call fails.</p>
     * 
     * <strong>example:</strong>
     * <p>The specified parameter is invalid.</p>
     */
    @NameInMap("errorMsg")
    public String errorMsg;

    /**
     * <p>The HTTP status code.</p>
     * 
     * <strong>example:</strong>
     * <p>400</p>
     */
    @NameInMap("httpCode")
    public Integer httpCode;

    /**
     * <p>The request ID, which can be used to locate server-side call logs.</p>
     * 
     * <strong>example:</strong>
     * <p>EFAB5AA9-394A-5B28-81FB-A32F03C4DD13</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static GetEffectivePlanResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetEffectivePlanResponseBody self = new GetEffectivePlanResponseBody();
        return TeaModel.build(map, self);
    }

    public GetEffectivePlanResponseBody setData(GetEffectivePlanResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetEffectivePlanResponseBodyData getData() {
        return this.data;
    }

    public GetEffectivePlanResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public GetEffectivePlanResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public GetEffectivePlanResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public GetEffectivePlanResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetEffectivePlanResponseBodyDataQuotaBillingPolicy extends TeaModel {
        /**
         * <p>The billable methods of the quota. A value of PAYASYOUGO indicates the pay-as-you-go billing method.</p>
         * 
         * <strong>example:</strong>
         * <p>PAYASYOUGO</p>
         */
        @NameInMap("billingMethod")
        public String billingMethod;

        /**
         * <p>The ID of the associated billing instance.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890</p>
         */
        @NameInMap("instanceId")
        public String instanceId;

        /**
         * <p>The specification code of the MaxCompute order.</p>
         * 
         * <strong>example:</strong>
         * <p>example_spec</p>
         */
        @NameInMap("odpsSpecCode")
        public String odpsSpecCode;

        /**
         * <p>The ID of the associated order.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890</p>
         */
        @NameInMap("orderId")
        public String orderId;

        public static GetEffectivePlanResponseBodyDataQuotaBillingPolicy build(java.util.Map<String, ?> map) throws Exception {
            GetEffectivePlanResponseBodyDataQuotaBillingPolicy self = new GetEffectivePlanResponseBodyDataQuotaBillingPolicy();
            return TeaModel.build(map, self);
        }

        public GetEffectivePlanResponseBodyDataQuotaBillingPolicy setBillingMethod(String billingMethod) {
            this.billingMethod = billingMethod;
            return this;
        }
        public String getBillingMethod() {
            return this.billingMethod;
        }

        public GetEffectivePlanResponseBodyDataQuotaBillingPolicy setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public GetEffectivePlanResponseBodyDataQuotaBillingPolicy setOdpsSpecCode(String odpsSpecCode) {
            this.odpsSpecCode = odpsSpecCode;
            return this;
        }
        public String getOdpsSpecCode() {
            return this.odpsSpecCode;
        }

        public GetEffectivePlanResponseBodyDataQuotaBillingPolicy setOrderId(String orderId) {
            this.orderId = orderId;
            return this;
        }
        public String getOrderId() {
            return this.orderId;
        }

    }

    public static class GetEffectivePlanResponseBodyDataQuotaSaleTag extends TeaModel {
        /**
         * <p>The list of IDs of the associated purchased resources.</p>
         */
        @NameInMap("resourceIds")
        public java.util.List<String> resourceIds;

        /**
         * <p>The type of the purchased resource.</p>
         * 
         * <strong>example:</strong>
         * <p>example_resource_type</p>
         */
        @NameInMap("resourceType")
        public String resourceType;

        public static GetEffectivePlanResponseBodyDataQuotaSaleTag build(java.util.Map<String, ?> map) throws Exception {
            GetEffectivePlanResponseBodyDataQuotaSaleTag self = new GetEffectivePlanResponseBodyDataQuotaSaleTag();
            return TeaModel.build(map, self);
        }

        public GetEffectivePlanResponseBodyDataQuotaSaleTag setResourceIds(java.util.List<String> resourceIds) {
            this.resourceIds = resourceIds;
            return this;
        }
        public java.util.List<String> getResourceIds() {
            return this.resourceIds;
        }

        public GetEffectivePlanResponseBodyDataQuotaSaleTag setResourceType(String resourceType) {
            this.resourceType = resourceType;
            return this;
        }
        public String getResourceType() {
            return this.resourceType;
        }

    }

    public static class GetEffectivePlanResponseBodyDataQuotaScheduleInfo extends TeaModel {
        /**
         * <p>The name of the quota plan that is currently in effect based on the scheduling rule.</p>
         * 
         * <strong>example:</strong>
         * <p>daytime_plan</p>
         */
        @NameInMap("currPlan")
        public String currPlan;

        /**
         * <p>The effective time of the current scheduling plan, in the 24-hour HH:mm:ss format.</p>
         * 
         * <strong>example:</strong>
         * <p>08:00:00</p>
         */
        @NameInMap("currTime")
        public String currTime;

        /**
         * <p>The name of the quota plan that will take effect in the next scheduling.</p>
         * 
         * <strong>example:</strong>
         * <p>night_plan</p>
         */
        @NameInMap("nextPlan")
        public String nextPlan;

        /**
         * <p>The effective time of the next scheduling plan, in the 24-hour HH:mm:ss format.</p>
         * 
         * <strong>example:</strong>
         * <p>20:00:00</p>
         */
        @NameInMap("nextTime")
        public String nextTime;

        /**
         * <p>The name of the quota plan that is manually triggered to take effect.</p>
         * 
         * <strong>example:</strong>
         * <p>manual_plan</p>
         */
        @NameInMap("oncePlan")
        public String oncePlan;

        /**
         * <p>The time when the quota plan is manually triggered to take effect, in the 24-hour HH:mm:ss format.</p>
         * 
         * <strong>example:</strong>
         * <p>12:00:00</p>
         */
        @NameInMap("onceTime")
        public String onceTime;

        /**
         * <p>The name of the operator who manually triggers the quota plan to take effect.</p>
         * 
         * <strong>example:</strong>
         * <p>example_operator</p>
         */
        @NameInMap("operatorName")
        public String operatorName;

        /**
         * <p>The time zone identifier used for the scheduling time.</p>
         * 
         * <strong>example:</strong>
         * <p>Asia/Shanghai</p>
         */
        @NameInMap("timezone")
        public String timezone;

        public static GetEffectivePlanResponseBodyDataQuotaScheduleInfo build(java.util.Map<String, ?> map) throws Exception {
            GetEffectivePlanResponseBodyDataQuotaScheduleInfo self = new GetEffectivePlanResponseBodyDataQuotaScheduleInfo();
            return TeaModel.build(map, self);
        }

        public GetEffectivePlanResponseBodyDataQuotaScheduleInfo setCurrPlan(String currPlan) {
            this.currPlan = currPlan;
            return this;
        }
        public String getCurrPlan() {
            return this.currPlan;
        }

        public GetEffectivePlanResponseBodyDataQuotaScheduleInfo setCurrTime(String currTime) {
            this.currTime = currTime;
            return this;
        }
        public String getCurrTime() {
            return this.currTime;
        }

        public GetEffectivePlanResponseBodyDataQuotaScheduleInfo setNextPlan(String nextPlan) {
            this.nextPlan = nextPlan;
            return this;
        }
        public String getNextPlan() {
            return this.nextPlan;
        }

        public GetEffectivePlanResponseBodyDataQuotaScheduleInfo setNextTime(String nextTime) {
            this.nextTime = nextTime;
            return this;
        }
        public String getNextTime() {
            return this.nextTime;
        }

        public GetEffectivePlanResponseBodyDataQuotaScheduleInfo setOncePlan(String oncePlan) {
            this.oncePlan = oncePlan;
            return this;
        }
        public String getOncePlan() {
            return this.oncePlan;
        }

        public GetEffectivePlanResponseBodyDataQuotaScheduleInfo setOnceTime(String onceTime) {
            this.onceTime = onceTime;
            return this;
        }
        public String getOnceTime() {
            return this.onceTime;
        }

        public GetEffectivePlanResponseBodyDataQuotaScheduleInfo setOperatorName(String operatorName) {
            this.operatorName = operatorName;
            return this;
        }
        public String getOperatorName() {
            return this.operatorName;
        }

        public GetEffectivePlanResponseBodyDataQuotaScheduleInfo setTimezone(String timezone) {
            this.timezone = timezone;
            return this;
        }
        public String getTimezone() {
            return this.timezone;
        }

    }

    public static class GetEffectivePlanResponseBodyDataQuotaSubQuotaInfoListBillingPolicy extends TeaModel {
        /**
         * <p>The billable methods of the quota. A value of PAYASYOUGO indicates the pay-as-you-go billing method.</p>
         * 
         * <strong>example:</strong>
         * <p>PAYASYOUGO</p>
         */
        @NameInMap("billingMethod")
        public String billingMethod;

        /**
         * <p>The ID of the associated billing instance.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890</p>
         */
        @NameInMap("instanceId")
        public String instanceId;

        /**
         * <p>The specification code of the MaxCompute order.</p>
         * 
         * <strong>example:</strong>
         * <p>example_spec</p>
         */
        @NameInMap("odpsSpecCode")
        public String odpsSpecCode;

        /**
         * <p>The ID of the associated order.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890</p>
         */
        @NameInMap("orderId")
        public String orderId;

        public static GetEffectivePlanResponseBodyDataQuotaSubQuotaInfoListBillingPolicy build(java.util.Map<String, ?> map) throws Exception {
            GetEffectivePlanResponseBodyDataQuotaSubQuotaInfoListBillingPolicy self = new GetEffectivePlanResponseBodyDataQuotaSubQuotaInfoListBillingPolicy();
            return TeaModel.build(map, self);
        }

        public GetEffectivePlanResponseBodyDataQuotaSubQuotaInfoListBillingPolicy setBillingMethod(String billingMethod) {
            this.billingMethod = billingMethod;
            return this;
        }
        public String getBillingMethod() {
            return this.billingMethod;
        }

        public GetEffectivePlanResponseBodyDataQuotaSubQuotaInfoListBillingPolicy setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public GetEffectivePlanResponseBodyDataQuotaSubQuotaInfoListBillingPolicy setOdpsSpecCode(String odpsSpecCode) {
            this.odpsSpecCode = odpsSpecCode;
            return this;
        }
        public String getOdpsSpecCode() {
            return this.odpsSpecCode;
        }

        public GetEffectivePlanResponseBodyDataQuotaSubQuotaInfoListBillingPolicy setOrderId(String orderId) {
            this.orderId = orderId;
            return this;
        }
        public String getOrderId() {
            return this.orderId;
        }

    }

    public static class GetEffectivePlanResponseBodyDataQuotaSubQuotaInfoListSaleTag extends TeaModel {
        /**
         * <p>The list of IDs of the associated purchased resources.</p>
         */
        @NameInMap("resourceIds")
        public java.util.List<String> resourceIds;

        /**
         * <p>The type of the purchased resource.</p>
         * 
         * <strong>example:</strong>
         * <p>example_resource_type</p>
         */
        @NameInMap("resourceType")
        public String resourceType;

        public static GetEffectivePlanResponseBodyDataQuotaSubQuotaInfoListSaleTag build(java.util.Map<String, ?> map) throws Exception {
            GetEffectivePlanResponseBodyDataQuotaSubQuotaInfoListSaleTag self = new GetEffectivePlanResponseBodyDataQuotaSubQuotaInfoListSaleTag();
            return TeaModel.build(map, self);
        }

        public GetEffectivePlanResponseBodyDataQuotaSubQuotaInfoListSaleTag setResourceIds(java.util.List<String> resourceIds) {
            this.resourceIds = resourceIds;
            return this;
        }
        public java.util.List<String> getResourceIds() {
            return this.resourceIds;
        }

        public GetEffectivePlanResponseBodyDataQuotaSubQuotaInfoListSaleTag setResourceType(String resourceType) {
            this.resourceType = resourceType;
            return this;
        }
        public String getResourceType() {
            return this.resourceType;
        }

    }

    public static class GetEffectivePlanResponseBodyDataQuotaSubQuotaInfoListScheduleInfo extends TeaModel {
        /**
         * <p>The name of the quota plan that is currently in effect based on the scheduling rule.</p>
         * 
         * <strong>example:</strong>
         * <p>daytime_plan</p>
         */
        @NameInMap("currPlan")
        public String currPlan;

        /**
         * <p>The effective time of the current scheduling plan, in the 24-hour HH:mm:ss format.</p>
         * 
         * <strong>example:</strong>
         * <p>08:00:00</p>
         */
        @NameInMap("currTime")
        public String currTime;

        /**
         * <p>The name of the quota plan that will take effect in the next scheduling.</p>
         * 
         * <strong>example:</strong>
         * <p>night_plan</p>
         */
        @NameInMap("nextPlan")
        public String nextPlan;

        /**
         * <p>The effective time of the next scheduling plan, in the 24-hour HH:mm:ss format.</p>
         * 
         * <strong>example:</strong>
         * <p>20:00:00</p>
         */
        @NameInMap("nextTime")
        public String nextTime;

        /**
         * <p>The name of the quota plan that is manually triggered to take effect.</p>
         * 
         * <strong>example:</strong>
         * <p>manual_plan</p>
         */
        @NameInMap("oncePlan")
        public String oncePlan;

        /**
         * <p>The time when the quota plan is manually triggered to take effect, in the 24-hour HH:mm:ss format.</p>
         * 
         * <strong>example:</strong>
         * <p>12:00:00</p>
         */
        @NameInMap("onceTime")
        public String onceTime;

        /**
         * <p>The name of the operator who manually triggers the quota plan to take effect.</p>
         * 
         * <strong>example:</strong>
         * <p>example_operator</p>
         */
        @NameInMap("operatorName")
        public String operatorName;

        /**
         * <p>The time zone identifier used for the scheduling time.</p>
         * 
         * <strong>example:</strong>
         * <p>Asia/Shanghai</p>
         */
        @NameInMap("timezone")
        public String timezone;

        public static GetEffectivePlanResponseBodyDataQuotaSubQuotaInfoListScheduleInfo build(java.util.Map<String, ?> map) throws Exception {
            GetEffectivePlanResponseBodyDataQuotaSubQuotaInfoListScheduleInfo self = new GetEffectivePlanResponseBodyDataQuotaSubQuotaInfoListScheduleInfo();
            return TeaModel.build(map, self);
        }

        public GetEffectivePlanResponseBodyDataQuotaSubQuotaInfoListScheduleInfo setCurrPlan(String currPlan) {
            this.currPlan = currPlan;
            return this;
        }
        public String getCurrPlan() {
            return this.currPlan;
        }

        public GetEffectivePlanResponseBodyDataQuotaSubQuotaInfoListScheduleInfo setCurrTime(String currTime) {
            this.currTime = currTime;
            return this;
        }
        public String getCurrTime() {
            return this.currTime;
        }

        public GetEffectivePlanResponseBodyDataQuotaSubQuotaInfoListScheduleInfo setNextPlan(String nextPlan) {
            this.nextPlan = nextPlan;
            return this;
        }
        public String getNextPlan() {
            return this.nextPlan;
        }

        public GetEffectivePlanResponseBodyDataQuotaSubQuotaInfoListScheduleInfo setNextTime(String nextTime) {
            this.nextTime = nextTime;
            return this;
        }
        public String getNextTime() {
            return this.nextTime;
        }

        public GetEffectivePlanResponseBodyDataQuotaSubQuotaInfoListScheduleInfo setOncePlan(String oncePlan) {
            this.oncePlan = oncePlan;
            return this;
        }
        public String getOncePlan() {
            return this.oncePlan;
        }

        public GetEffectivePlanResponseBodyDataQuotaSubQuotaInfoListScheduleInfo setOnceTime(String onceTime) {
            this.onceTime = onceTime;
            return this;
        }
        public String getOnceTime() {
            return this.onceTime;
        }

        public GetEffectivePlanResponseBodyDataQuotaSubQuotaInfoListScheduleInfo setOperatorName(String operatorName) {
            this.operatorName = operatorName;
            return this;
        }
        public String getOperatorName() {
            return this.operatorName;
        }

        public GetEffectivePlanResponseBodyDataQuotaSubQuotaInfoListScheduleInfo setTimezone(String timezone) {
            this.timezone = timezone;
            return this;
        }
        public String getTimezone() {
            return this.timezone;
        }

    }

    public static class GetEffectivePlanResponseBodyDataQuotaSubQuotaInfoList extends TeaModel {
        /**
         * <p>The billing configuration of the quota.</p>
         */
        @NameInMap("billingPolicy")
        public GetEffectivePlanResponseBodyDataQuotaSubQuotaInfoListBillingPolicy billingPolicy;

        /**
         * <p>The name of the compute cluster to which the quota belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>example_cluster</p>
         */
        @NameInMap("cluster")
        public String cluster;

        /**
         * <p>The UNIX timestamp when the quota was created, in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1793520000000</p>
         */
        @NameInMap("createTime")
        public Long createTime;

        /**
         * <p>The ID of the user who created the quota.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890123456</p>
         */
        @NameInMap("creatorId")
        public String creatorId;

        /**
         * <p>The name of the resource group to which the quota belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>example_group</p>
         */
        @NameInMap("groupName")
        public String groupName;

        /**
         * <p>The quota identifier.</p>
         * 
         * <strong>example:</strong>
         * <p>quota_example_001</p>
         */
        @NameInMap("id")
        public String id;

        /**
         * <p>The quota name in the quota configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>example_quota</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The display name of the quota.</p>
         * 
         * <strong>example:</strong>
         * <p>example_quota</p>
         */
        @NameInMap("nickName")
        public String nickName;

        /**
         * <p>The extended configuration, which depends on the quota type.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        @NameInMap("parameter")
        public Object parameter;

        /**
         * <p>The ID of the parent quota to which the quota belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>quota_example_001</p>
         */
        @NameInMap("parentId")
        public String parentId;

        /**
         * <p>The ID of the region where the quota resides.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("regionId")
        public String regionId;

        /**
         * <p>The sales tag information associated with the purchased resources.</p>
         */
        @NameInMap("saleTag")
        public GetEffectivePlanResponseBodyDataQuotaSubQuotaInfoListSaleTag saleTag;

        /**
         * <p>The scheduling status of the quota plan, including the current plan and the next plan.</p>
         */
        @NameInMap("scheduleInfo")
        public GetEffectivePlanResponseBodyDataQuotaSubQuotaInfoListScheduleInfo scheduleInfo;

        /**
         * <p>The quota status. ON indicates that the quota is enabled, and OFF indicates that the quota is disabled.</p>
         * 
         * <strong>example:</strong>
         * <p>ON</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The quota preference tag of the scheduler.</p>
         * 
         * <strong>example:</strong>
         * <p>example_tag</p>
         */
        @NameInMap("tag")
        public String tag;

        /**
         * <p>The ID of the MaxCompute tenant to which the quota belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>123456</p>
         */
        @NameInMap("tenantId")
        public String tenantId;

        /**
         * <p>The compute resource system type corresponding to the quota.</p>
         * 
         * <strong>example:</strong>
         * <p>FUXI_OFFLINE</p>
         */
        @NameInMap("type")
        public String type;

        /**
         * <p>The configuration version of the quota.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("version")
        public String version;

        public static GetEffectivePlanResponseBodyDataQuotaSubQuotaInfoList build(java.util.Map<String, ?> map) throws Exception {
            GetEffectivePlanResponseBodyDataQuotaSubQuotaInfoList self = new GetEffectivePlanResponseBodyDataQuotaSubQuotaInfoList();
            return TeaModel.build(map, self);
        }

        public GetEffectivePlanResponseBodyDataQuotaSubQuotaInfoList setBillingPolicy(GetEffectivePlanResponseBodyDataQuotaSubQuotaInfoListBillingPolicy billingPolicy) {
            this.billingPolicy = billingPolicy;
            return this;
        }
        public GetEffectivePlanResponseBodyDataQuotaSubQuotaInfoListBillingPolicy getBillingPolicy() {
            return this.billingPolicy;
        }

        public GetEffectivePlanResponseBodyDataQuotaSubQuotaInfoList setCluster(String cluster) {
            this.cluster = cluster;
            return this;
        }
        public String getCluster() {
            return this.cluster;
        }

        public GetEffectivePlanResponseBodyDataQuotaSubQuotaInfoList setCreateTime(Long createTime) {
            this.createTime = createTime;
            return this;
        }
        public Long getCreateTime() {
            return this.createTime;
        }

        public GetEffectivePlanResponseBodyDataQuotaSubQuotaInfoList setCreatorId(String creatorId) {
            this.creatorId = creatorId;
            return this;
        }
        public String getCreatorId() {
            return this.creatorId;
        }

        public GetEffectivePlanResponseBodyDataQuotaSubQuotaInfoList setGroupName(String groupName) {
            this.groupName = groupName;
            return this;
        }
        public String getGroupName() {
            return this.groupName;
        }

        public GetEffectivePlanResponseBodyDataQuotaSubQuotaInfoList setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public GetEffectivePlanResponseBodyDataQuotaSubQuotaInfoList setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetEffectivePlanResponseBodyDataQuotaSubQuotaInfoList setNickName(String nickName) {
            this.nickName = nickName;
            return this;
        }
        public String getNickName() {
            return this.nickName;
        }

        public GetEffectivePlanResponseBodyDataQuotaSubQuotaInfoList setParameter(Object parameter) {
            this.parameter = parameter;
            return this;
        }
        public Object getParameter() {
            return this.parameter;
        }

        public GetEffectivePlanResponseBodyDataQuotaSubQuotaInfoList setParentId(String parentId) {
            this.parentId = parentId;
            return this;
        }
        public String getParentId() {
            return this.parentId;
        }

        public GetEffectivePlanResponseBodyDataQuotaSubQuotaInfoList setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public GetEffectivePlanResponseBodyDataQuotaSubQuotaInfoList setSaleTag(GetEffectivePlanResponseBodyDataQuotaSubQuotaInfoListSaleTag saleTag) {
            this.saleTag = saleTag;
            return this;
        }
        public GetEffectivePlanResponseBodyDataQuotaSubQuotaInfoListSaleTag getSaleTag() {
            return this.saleTag;
        }

        public GetEffectivePlanResponseBodyDataQuotaSubQuotaInfoList setScheduleInfo(GetEffectivePlanResponseBodyDataQuotaSubQuotaInfoListScheduleInfo scheduleInfo) {
            this.scheduleInfo = scheduleInfo;
            return this;
        }
        public GetEffectivePlanResponseBodyDataQuotaSubQuotaInfoListScheduleInfo getScheduleInfo() {
            return this.scheduleInfo;
        }

        public GetEffectivePlanResponseBodyDataQuotaSubQuotaInfoList setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetEffectivePlanResponseBodyDataQuotaSubQuotaInfoList setTag(String tag) {
            this.tag = tag;
            return this;
        }
        public String getTag() {
            return this.tag;
        }

        public GetEffectivePlanResponseBodyDataQuotaSubQuotaInfoList setTenantId(String tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public String getTenantId() {
            return this.tenantId;
        }

        public GetEffectivePlanResponseBodyDataQuotaSubQuotaInfoList setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public GetEffectivePlanResponseBodyDataQuotaSubQuotaInfoList setVersion(String version) {
            this.version = version;
            return this;
        }
        public String getVersion() {
            return this.version;
        }

    }

    public static class GetEffectivePlanResponseBodyDataQuota extends TeaModel {
        /**
         * <p>The billing configuration of the quota.</p>
         */
        @NameInMap("billingPolicy")
        public GetEffectivePlanResponseBodyDataQuotaBillingPolicy billingPolicy;

        /**
         * <p>The name of the compute cluster to which the quota belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>example_cluster</p>
         */
        @NameInMap("cluster")
        public String cluster;

        /**
         * <p>The UNIX timestamp when the quota was created, in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1793520000000</p>
         */
        @NameInMap("createTime")
        public Long createTime;

        /**
         * <p>The ID of the user who created the quota.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890123456</p>
         */
        @NameInMap("creatorId")
        public String creatorId;

        /**
         * <p>The name of the resource group to which the quota belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>example_group</p>
         */
        @NameInMap("groupName")
        public String groupName;

        /**
         * <p>The quota identifier.</p>
         * 
         * <strong>example:</strong>
         * <p>quota_example_001</p>
         */
        @NameInMap("id")
        public String id;

        /**
         * <p>The quota name in the quota configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>example_quota</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The display name of the quota.</p>
         * 
         * <strong>example:</strong>
         * <p>example_quota</p>
         */
        @NameInMap("nickName")
        public String nickName;

        /**
         * <p>The extended configuration, which depends on the quota type.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        @NameInMap("parameter")
        public Object parameter;

        /**
         * <p>The ID of the parent quota to which the quota belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>quota_example_001</p>
         */
        @NameInMap("parentId")
        public String parentId;

        /**
         * <p>The ID of the region where the quota resides.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("regionId")
        public String regionId;

        /**
         * <p>The sales tag information associated with the purchased resources.</p>
         */
        @NameInMap("saleTag")
        public GetEffectivePlanResponseBodyDataQuotaSaleTag saleTag;

        /**
         * <p>The scheduling status of the quota plan, including the current plan and the next plan.</p>
         */
        @NameInMap("scheduleInfo")
        public GetEffectivePlanResponseBodyDataQuotaScheduleInfo scheduleInfo;

        /**
         * <p>The quota status. ON indicates that the quota is enabled, and OFF indicates that the quota is disabled.</p>
         * 
         * <strong>example:</strong>
         * <p>ON</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The configurations of each sub-quota in the quota group.</p>
         */
        @NameInMap("subQuotaInfoList")
        public java.util.List<GetEffectivePlanResponseBodyDataQuotaSubQuotaInfoList> subQuotaInfoList;

        /**
         * <p>The quota preference tag of the scheduler.</p>
         * 
         * <strong>example:</strong>
         * <p>example_tag</p>
         */
        @NameInMap("tag")
        public String tag;

        /**
         * <p>The ID of the MaxCompute tenant to which the quota belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>123456</p>
         */
        @NameInMap("tenantId")
        public String tenantId;

        /**
         * <p>The compute resource system type corresponding to the quota.</p>
         * 
         * <strong>example:</strong>
         * <p>FUXI_OFFLINE</p>
         */
        @NameInMap("type")
        public String type;

        /**
         * <p>The configuration version of the quota.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("version")
        public String version;

        public static GetEffectivePlanResponseBodyDataQuota build(java.util.Map<String, ?> map) throws Exception {
            GetEffectivePlanResponseBodyDataQuota self = new GetEffectivePlanResponseBodyDataQuota();
            return TeaModel.build(map, self);
        }

        public GetEffectivePlanResponseBodyDataQuota setBillingPolicy(GetEffectivePlanResponseBodyDataQuotaBillingPolicy billingPolicy) {
            this.billingPolicy = billingPolicy;
            return this;
        }
        public GetEffectivePlanResponseBodyDataQuotaBillingPolicy getBillingPolicy() {
            return this.billingPolicy;
        }

        public GetEffectivePlanResponseBodyDataQuota setCluster(String cluster) {
            this.cluster = cluster;
            return this;
        }
        public String getCluster() {
            return this.cluster;
        }

        public GetEffectivePlanResponseBodyDataQuota setCreateTime(Long createTime) {
            this.createTime = createTime;
            return this;
        }
        public Long getCreateTime() {
            return this.createTime;
        }

        public GetEffectivePlanResponseBodyDataQuota setCreatorId(String creatorId) {
            this.creatorId = creatorId;
            return this;
        }
        public String getCreatorId() {
            return this.creatorId;
        }

        public GetEffectivePlanResponseBodyDataQuota setGroupName(String groupName) {
            this.groupName = groupName;
            return this;
        }
        public String getGroupName() {
            return this.groupName;
        }

        public GetEffectivePlanResponseBodyDataQuota setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public GetEffectivePlanResponseBodyDataQuota setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetEffectivePlanResponseBodyDataQuota setNickName(String nickName) {
            this.nickName = nickName;
            return this;
        }
        public String getNickName() {
            return this.nickName;
        }

        public GetEffectivePlanResponseBodyDataQuota setParameter(Object parameter) {
            this.parameter = parameter;
            return this;
        }
        public Object getParameter() {
            return this.parameter;
        }

        public GetEffectivePlanResponseBodyDataQuota setParentId(String parentId) {
            this.parentId = parentId;
            return this;
        }
        public String getParentId() {
            return this.parentId;
        }

        public GetEffectivePlanResponseBodyDataQuota setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public GetEffectivePlanResponseBodyDataQuota setSaleTag(GetEffectivePlanResponseBodyDataQuotaSaleTag saleTag) {
            this.saleTag = saleTag;
            return this;
        }
        public GetEffectivePlanResponseBodyDataQuotaSaleTag getSaleTag() {
            return this.saleTag;
        }

        public GetEffectivePlanResponseBodyDataQuota setScheduleInfo(GetEffectivePlanResponseBodyDataQuotaScheduleInfo scheduleInfo) {
            this.scheduleInfo = scheduleInfo;
            return this;
        }
        public GetEffectivePlanResponseBodyDataQuotaScheduleInfo getScheduleInfo() {
            return this.scheduleInfo;
        }

        public GetEffectivePlanResponseBodyDataQuota setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetEffectivePlanResponseBodyDataQuota setSubQuotaInfoList(java.util.List<GetEffectivePlanResponseBodyDataQuotaSubQuotaInfoList> subQuotaInfoList) {
            this.subQuotaInfoList = subQuotaInfoList;
            return this;
        }
        public java.util.List<GetEffectivePlanResponseBodyDataQuotaSubQuotaInfoList> getSubQuotaInfoList() {
            return this.subQuotaInfoList;
        }

        public GetEffectivePlanResponseBodyDataQuota setTag(String tag) {
            this.tag = tag;
            return this;
        }
        public String getTag() {
            return this.tag;
        }

        public GetEffectivePlanResponseBodyDataQuota setTenantId(String tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public String getTenantId() {
            return this.tenantId;
        }

        public GetEffectivePlanResponseBodyDataQuota setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public GetEffectivePlanResponseBodyDataQuota setVersion(String version) {
            this.version = version;
            return this;
        }
        public String getVersion() {
            return this.version;
        }

    }

    public static class GetEffectivePlanResponseBodyData extends TeaModel {
        /**
         * <p>The time when the plan was created, in the yyyy-MM-dd HH:mm:ss format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-01 08:00:00</p>
         */
        @NameInMap("createTime")
        public String createTime;

        /**
         * <p>The name of the currently active quota plan.</p>
         * 
         * <strong>example:</strong>
         * <p>daytime_plan</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The quota groups and their configurations in the quota plan.</p>
         */
        @NameInMap("quota")
        public GetEffectivePlanResponseBodyDataQuota quota;

        public static GetEffectivePlanResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetEffectivePlanResponseBodyData self = new GetEffectivePlanResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetEffectivePlanResponseBodyData setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public GetEffectivePlanResponseBodyData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetEffectivePlanResponseBodyData setQuota(GetEffectivePlanResponseBodyDataQuota quota) {
            this.quota = quota;
            return this;
        }
        public GetEffectivePlanResponseBodyDataQuota getQuota() {
            return this.quota;
        }

    }

}
