// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetQuotaPlanResponseBody extends TeaModel {
    /**
     * <p>The returned data.</p>
     */
    @NameInMap("data")
    public GetQuotaPlanResponseBodyData data;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>0be3e0aa16667684362147582e038f</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static GetQuotaPlanResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetQuotaPlanResponseBody self = new GetQuotaPlanResponseBody();
        return TeaModel.build(map, self);
    }

    public GetQuotaPlanResponseBody setData(GetQuotaPlanResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetQuotaPlanResponseBodyData getData() {
        return this.data;
    }

    public GetQuotaPlanResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetQuotaPlanResponseBodyDataQuotaBillingPolicy extends TeaModel {
        /**
         * <p>The billing method. Valid values:</p>
         * <ul>
         * <li>subscription: Indicates a prepaid quota.</li>
         * <li>payasyougo: Indicates a pay-as-you-go quota.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>subscription</p>
         */
        @NameInMap("billingMethod")
        public String billingMethod;

        /**
         * <p>The order specifications.</p>
         * 
         * <strong>example:</strong>
         * <p>OdpsStandard</p>
         */
        @NameInMap("odpsSpecCode")
        public String odpsSpecCode;

        /**
         * <p>The order ID.</p>
         * 
         * <strong>example:</strong>
         * <p>45245678</p>
         */
        @NameInMap("orderId")
        public String orderId;

        public static GetQuotaPlanResponseBodyDataQuotaBillingPolicy build(java.util.Map<String, ?> map) throws Exception {
            GetQuotaPlanResponseBodyDataQuotaBillingPolicy self = new GetQuotaPlanResponseBodyDataQuotaBillingPolicy();
            return TeaModel.build(map, self);
        }

        public GetQuotaPlanResponseBodyDataQuotaBillingPolicy setBillingMethod(String billingMethod) {
            this.billingMethod = billingMethod;
            return this;
        }
        public String getBillingMethod() {
            return this.billingMethod;
        }

        public GetQuotaPlanResponseBodyDataQuotaBillingPolicy setOdpsSpecCode(String odpsSpecCode) {
            this.odpsSpecCode = odpsSpecCode;
            return this;
        }
        public String getOdpsSpecCode() {
            return this.odpsSpecCode;
        }

        public GetQuotaPlanResponseBodyDataQuotaBillingPolicy setOrderId(String orderId) {
            this.orderId = orderId;
            return this;
        }
        public String getOrderId() {
            return this.orderId;
        }

    }

    public static class GetQuotaPlanResponseBodyDataQuotaScheduleInfo extends TeaModel {
        /**
         * <p>The quota plan that takes effect according to the schedule.</p>
         * 
         * <strong>example:</strong>
         * <p>planA</p>
         */
        @NameInMap("currPlan")
        public String currPlan;

        /**
         * <p>The schedule time of the current plan in the HH:mm:ss format (24-hour clock).</p>
         * 
         * <strong>example:</strong>
         * <p>08:00:00</p>
         */
        @NameInMap("currTime")
        public String currTime;

        /**
         * <p>The quota plan that will take effect according to the schedule.</p>
         * 
         * <strong>example:</strong>
         * <p>planB</p>
         */
        @NameInMap("nextPlan")
        public String nextPlan;

        /**
         * <p>The schedule time of the next plan in the HH:mm:ss format (24-hour clock).</p>
         * 
         * <strong>example:</strong>
         * <p>17:00:00</p>
         */
        @NameInMap("nextTime")
        public String nextTime;

        /**
         * <p>The immediate plan. This parameter is not empty if the user triggers a plan to take effect immediately and it is different from the current plan.</p>
         * 
         * <strong>example:</strong>
         * <p>planC</p>
         */
        @NameInMap("oncePlan")
        public String oncePlan;

        /**
         * <p>The trigger time of the immediate plan in the HH:mm:ss format (24-hour clock).</p>
         * 
         * <strong>example:</strong>
         * <p>15:00:00</p>
         */
        @NameInMap("onceTime")
        public String onceTime;

        /**
         * <p>The operator name.</p>
         * 
         * <strong>example:</strong>
         * <p>userA</p>
         */
        @NameInMap("operatorName")
        public String operatorName;

        public static GetQuotaPlanResponseBodyDataQuotaScheduleInfo build(java.util.Map<String, ?> map) throws Exception {
            GetQuotaPlanResponseBodyDataQuotaScheduleInfo self = new GetQuotaPlanResponseBodyDataQuotaScheduleInfo();
            return TeaModel.build(map, self);
        }

        public GetQuotaPlanResponseBodyDataQuotaScheduleInfo setCurrPlan(String currPlan) {
            this.currPlan = currPlan;
            return this;
        }
        public String getCurrPlan() {
            return this.currPlan;
        }

        public GetQuotaPlanResponseBodyDataQuotaScheduleInfo setCurrTime(String currTime) {
            this.currTime = currTime;
            return this;
        }
        public String getCurrTime() {
            return this.currTime;
        }

        public GetQuotaPlanResponseBodyDataQuotaScheduleInfo setNextPlan(String nextPlan) {
            this.nextPlan = nextPlan;
            return this;
        }
        public String getNextPlan() {
            return this.nextPlan;
        }

        public GetQuotaPlanResponseBodyDataQuotaScheduleInfo setNextTime(String nextTime) {
            this.nextTime = nextTime;
            return this;
        }
        public String getNextTime() {
            return this.nextTime;
        }

        public GetQuotaPlanResponseBodyDataQuotaScheduleInfo setOncePlan(String oncePlan) {
            this.oncePlan = oncePlan;
            return this;
        }
        public String getOncePlan() {
            return this.oncePlan;
        }

        public GetQuotaPlanResponseBodyDataQuotaScheduleInfo setOnceTime(String onceTime) {
            this.onceTime = onceTime;
            return this;
        }
        public String getOnceTime() {
            return this.onceTime;
        }

        public GetQuotaPlanResponseBodyDataQuotaScheduleInfo setOperatorName(String operatorName) {
            this.operatorName = operatorName;
            return this;
        }
        public String getOperatorName() {
            return this.operatorName;
        }

    }

    public static class GetQuotaPlanResponseBodyDataQuotaSubQuotaInfoListBillingPolicy extends TeaModel {
        /**
         * <p>The billing method. Valid values:</p>
         * <ul>
         * <li>subscription: Indicates a prepaid quota.</li>
         * <li>payasyougo: Indicates a pay-as-you-go quota.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>subscription</p>
         */
        @NameInMap("billingMethod")
        public String billingMethod;

        /**
         * <p>The order specifications.</p>
         * 
         * <strong>example:</strong>
         * <p>OdpsStandard</p>
         */
        @NameInMap("odpsSpecCode")
        public String odpsSpecCode;

        /**
         * <p>The order ID.</p>
         * 
         * <strong>example:</strong>
         * <p>45245678</p>
         */
        @NameInMap("orderId")
        public String orderId;

        public static GetQuotaPlanResponseBodyDataQuotaSubQuotaInfoListBillingPolicy build(java.util.Map<String, ?> map) throws Exception {
            GetQuotaPlanResponseBodyDataQuotaSubQuotaInfoListBillingPolicy self = new GetQuotaPlanResponseBodyDataQuotaSubQuotaInfoListBillingPolicy();
            return TeaModel.build(map, self);
        }

        public GetQuotaPlanResponseBodyDataQuotaSubQuotaInfoListBillingPolicy setBillingMethod(String billingMethod) {
            this.billingMethod = billingMethod;
            return this;
        }
        public String getBillingMethod() {
            return this.billingMethod;
        }

        public GetQuotaPlanResponseBodyDataQuotaSubQuotaInfoListBillingPolicy setOdpsSpecCode(String odpsSpecCode) {
            this.odpsSpecCode = odpsSpecCode;
            return this;
        }
        public String getOdpsSpecCode() {
            return this.odpsSpecCode;
        }

        public GetQuotaPlanResponseBodyDataQuotaSubQuotaInfoListBillingPolicy setOrderId(String orderId) {
            this.orderId = orderId;
            return this;
        }
        public String getOrderId() {
            return this.orderId;
        }

    }

    public static class GetQuotaPlanResponseBodyDataQuotaSubQuotaInfoListScheduleInfo extends TeaModel {
        /**
         * <p>The quota plan that takes effect according to the schedule.</p>
         * 
         * <strong>example:</strong>
         * <p>planA</p>
         */
        @NameInMap("currPlan")
        public String currPlan;

        /**
         * <p>The schedule time of the current plan in the HH:mm:ss format (24-hour clock).</p>
         * 
         * <strong>example:</strong>
         * <p>08:00:00</p>
         */
        @NameInMap("currTime")
        public String currTime;

        /**
         * <p>The quota plan that will take effect.</p>
         * 
         * <strong>example:</strong>
         * <p>planB</p>
         */
        @NameInMap("nextPlan")
        public String nextPlan;

        /**
         * <p>The schedule time of the next plan in the HH:mm:ss format (24-hour clock).</p>
         * 
         * <strong>example:</strong>
         * <p>17:00:00</p>
         */
        @NameInMap("nextTime")
        public String nextTime;

        /**
         * <p>The immediate plan. This parameter is not empty if the user triggers a plan to take effect immediately and it is different from the current plan.</p>
         * 
         * <strong>example:</strong>
         * <p>planC</p>
         */
        @NameInMap("oncePlan")
        public String oncePlan;

        /**
         * <p>The trigger time of the immediate plan in the HH:mm:ss format (24-hour clock).</p>
         * 
         * <strong>example:</strong>
         * <p>15:00:00</p>
         */
        @NameInMap("onceTime")
        public String onceTime;

        /**
         * <p>The operator name.</p>
         * 
         * <strong>example:</strong>
         * <p>userA</p>
         */
        @NameInMap("operatorName")
        public String operatorName;

        public static GetQuotaPlanResponseBodyDataQuotaSubQuotaInfoListScheduleInfo build(java.util.Map<String, ?> map) throws Exception {
            GetQuotaPlanResponseBodyDataQuotaSubQuotaInfoListScheduleInfo self = new GetQuotaPlanResponseBodyDataQuotaSubQuotaInfoListScheduleInfo();
            return TeaModel.build(map, self);
        }

        public GetQuotaPlanResponseBodyDataQuotaSubQuotaInfoListScheduleInfo setCurrPlan(String currPlan) {
            this.currPlan = currPlan;
            return this;
        }
        public String getCurrPlan() {
            return this.currPlan;
        }

        public GetQuotaPlanResponseBodyDataQuotaSubQuotaInfoListScheduleInfo setCurrTime(String currTime) {
            this.currTime = currTime;
            return this;
        }
        public String getCurrTime() {
            return this.currTime;
        }

        public GetQuotaPlanResponseBodyDataQuotaSubQuotaInfoListScheduleInfo setNextPlan(String nextPlan) {
            this.nextPlan = nextPlan;
            return this;
        }
        public String getNextPlan() {
            return this.nextPlan;
        }

        public GetQuotaPlanResponseBodyDataQuotaSubQuotaInfoListScheduleInfo setNextTime(String nextTime) {
            this.nextTime = nextTime;
            return this;
        }
        public String getNextTime() {
            return this.nextTime;
        }

        public GetQuotaPlanResponseBodyDataQuotaSubQuotaInfoListScheduleInfo setOncePlan(String oncePlan) {
            this.oncePlan = oncePlan;
            return this;
        }
        public String getOncePlan() {
            return this.oncePlan;
        }

        public GetQuotaPlanResponseBodyDataQuotaSubQuotaInfoListScheduleInfo setOnceTime(String onceTime) {
            this.onceTime = onceTime;
            return this;
        }
        public String getOnceTime() {
            return this.onceTime;
        }

        public GetQuotaPlanResponseBodyDataQuotaSubQuotaInfoListScheduleInfo setOperatorName(String operatorName) {
            this.operatorName = operatorName;
            return this;
        }
        public String getOperatorName() {
            return this.operatorName;
        }

    }

    public static class GetQuotaPlanResponseBodyDataQuotaSubQuotaInfoList extends TeaModel {
        /**
         * <p>The order information.</p>
         */
        @NameInMap("billingPolicy")
        public GetQuotaPlanResponseBodyDataQuotaSubQuotaInfoListBillingPolicy billingPolicy;

        /**
         * <p>The cluster ID.</p>
         * 
         * <strong>example:</strong>
         * <p>AT-120N</p>
         */
        @NameInMap("cluster")
        public String cluster;

        /**
         * <p>The resource creation time. The time is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1662430484000</p>
         */
        @NameInMap("createTime")
        public Long createTime;

        /**
         * <p>The creator ID.</p>
         * 
         * <strong>example:</strong>
         * <p>672863518</p>
         */
        @NameInMap("creatorId")
        public String creatorId;

        /**
         * <p>The sub-quota ID.</p>
         * 
         * <strong>example:</strong>
         * <p>1000048</p>
         */
        @NameInMap("id")
        public String id;

        /**
         * <p>The sub-quota name.</p>
         * 
         * <strong>example:</strong>
         * <p>subquotaA</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The sub-quota alias.</p>
         * 
         * <strong>example:</strong>
         * <p>subquotaA</p>
         */
        @NameInMap("nickName")
        public String nickName;

        /**
         * <p>The description of the quota.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;minCU&quot;:100,&quot;maxCU&quot;:100,&quot;adhocCU&quot;:0,&quot;schedulerType&quot;:&quot;Fifo&quot;}</p>
         */
        @NameInMap("parameter")
        public java.util.Map<String, ?> parameter;

        /**
         * <p>The parent resource ID.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("parentId")
        public String parentId;

        /**
         * <p>The region ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-beijing</p>
         */
        @NameInMap("regionId")
        public String regionId;

        /**
         * <p>The time-sharing information.</p>
         */
        @NameInMap("scheduleInfo")
        public GetQuotaPlanResponseBodyDataQuotaSubQuotaInfoListScheduleInfo scheduleInfo;

        /**
         * <p>The resource status.</p>
         * 
         * <strong>example:</strong>
         * <p>ON</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The resource tags of the quota.</p>
         * 
         * <strong>example:</strong>
         * <p>abc</p>
         */
        @NameInMap("tag")
        public String tag;

        /**
         * <p>The tenant ID.</p>
         * 
         * <strong>example:</strong>
         * <p>478403690625249</p>
         */
        @NameInMap("tenantId")
        public String tenantId;

        /**
         * <p>The resourceSystemType field of the control cluster.</p>
         * 
         * <strong>example:</strong>
         * <p>FUXI_ONLINE</p>
         */
        @NameInMap("type")
        public String type;

        /**
         * <p>The version number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("version")
        public String version;

        public static GetQuotaPlanResponseBodyDataQuotaSubQuotaInfoList build(java.util.Map<String, ?> map) throws Exception {
            GetQuotaPlanResponseBodyDataQuotaSubQuotaInfoList self = new GetQuotaPlanResponseBodyDataQuotaSubQuotaInfoList();
            return TeaModel.build(map, self);
        }

        public GetQuotaPlanResponseBodyDataQuotaSubQuotaInfoList setBillingPolicy(GetQuotaPlanResponseBodyDataQuotaSubQuotaInfoListBillingPolicy billingPolicy) {
            this.billingPolicy = billingPolicy;
            return this;
        }
        public GetQuotaPlanResponseBodyDataQuotaSubQuotaInfoListBillingPolicy getBillingPolicy() {
            return this.billingPolicy;
        }

        public GetQuotaPlanResponseBodyDataQuotaSubQuotaInfoList setCluster(String cluster) {
            this.cluster = cluster;
            return this;
        }
        public String getCluster() {
            return this.cluster;
        }

        public GetQuotaPlanResponseBodyDataQuotaSubQuotaInfoList setCreateTime(Long createTime) {
            this.createTime = createTime;
            return this;
        }
        public Long getCreateTime() {
            return this.createTime;
        }

        public GetQuotaPlanResponseBodyDataQuotaSubQuotaInfoList setCreatorId(String creatorId) {
            this.creatorId = creatorId;
            return this;
        }
        public String getCreatorId() {
            return this.creatorId;
        }

        public GetQuotaPlanResponseBodyDataQuotaSubQuotaInfoList setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public GetQuotaPlanResponseBodyDataQuotaSubQuotaInfoList setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetQuotaPlanResponseBodyDataQuotaSubQuotaInfoList setNickName(String nickName) {
            this.nickName = nickName;
            return this;
        }
        public String getNickName() {
            return this.nickName;
        }

        public GetQuotaPlanResponseBodyDataQuotaSubQuotaInfoList setParameter(java.util.Map<String, ?> parameter) {
            this.parameter = parameter;
            return this;
        }
        public java.util.Map<String, ?> getParameter() {
            return this.parameter;
        }

        public GetQuotaPlanResponseBodyDataQuotaSubQuotaInfoList setParentId(String parentId) {
            this.parentId = parentId;
            return this;
        }
        public String getParentId() {
            return this.parentId;
        }

        public GetQuotaPlanResponseBodyDataQuotaSubQuotaInfoList setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public GetQuotaPlanResponseBodyDataQuotaSubQuotaInfoList setScheduleInfo(GetQuotaPlanResponseBodyDataQuotaSubQuotaInfoListScheduleInfo scheduleInfo) {
            this.scheduleInfo = scheduleInfo;
            return this;
        }
        public GetQuotaPlanResponseBodyDataQuotaSubQuotaInfoListScheduleInfo getScheduleInfo() {
            return this.scheduleInfo;
        }

        public GetQuotaPlanResponseBodyDataQuotaSubQuotaInfoList setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetQuotaPlanResponseBodyDataQuotaSubQuotaInfoList setTag(String tag) {
            this.tag = tag;
            return this;
        }
        public String getTag() {
            return this.tag;
        }

        public GetQuotaPlanResponseBodyDataQuotaSubQuotaInfoList setTenantId(String tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public String getTenantId() {
            return this.tenantId;
        }

        public GetQuotaPlanResponseBodyDataQuotaSubQuotaInfoList setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public GetQuotaPlanResponseBodyDataQuotaSubQuotaInfoList setVersion(String version) {
            this.version = version;
            return this;
        }
        public String getVersion() {
            return this.version;
        }

    }

    public static class GetQuotaPlanResponseBodyDataQuota extends TeaModel {
        /**
         * <p>The order information.</p>
         */
        @NameInMap("billingPolicy")
        public GetQuotaPlanResponseBodyDataQuotaBillingPolicy billingPolicy;

        /**
         * <p>The cluster ID.</p>
         * 
         * <strong>example:</strong>
         * <p>AT-120N</p>
         */
        @NameInMap("cluster")
        public String cluster;

        /**
         * <p>The resource creation time. The time is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1662430484000</p>
         */
        @NameInMap("createTime")
        public Long createTime;

        /**
         * <p>The resource creator. The value is the UID of the Alibaba Cloud account.</p>
         * 
         * <strong>example:</strong>
         * <p>672863518</p>
         */
        @NameInMap("creatorId")
        public String creatorId;

        /**
         * <p>quota ID</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("id")
        public String id;

        /**
         * <p>The quota name.</p>
         * 
         * <strong>example:</strong>
         * <p>quota_a</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The quota alias.</p>
         * 
         * <strong>example:</strong>
         * <p>quota_nickname</p>
         */
        @NameInMap("nickName")
        public String nickName;

        /**
         * <p>The description of the quota.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;minCU&quot;:100,&quot;maxCU&quot;:100,&quot;adhocCU&quot;:0,&quot;schedulerType&quot;:&quot;Fifo&quot;}</p>
         */
        @NameInMap("parameter")
        public java.util.Map<String, ?> parameter;

        /**
         * <p>The parent resource ID.</p>
         * 
         * <strong>example:</strong>
         * <p>null</p>
         */
        @NameInMap("parentId")
        public String parentId;

        /**
         * <p>The region ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-beijing</p>
         */
        @NameInMap("regionId")
        public String regionId;

        /**
         * <p>The time-sharing information.</p>
         */
        @NameInMap("scheduleInfo")
        public GetQuotaPlanResponseBodyDataQuotaScheduleInfo scheduleInfo;

        /**
         * <p>The resource status.</p>
         * 
         * <strong>example:</strong>
         * <p>ON</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The sub-quota information.</p>
         */
        @NameInMap("subQuotaInfoList")
        public java.util.List<GetQuotaPlanResponseBodyDataQuotaSubQuotaInfoList> subQuotaInfoList;

        /**
         * <p>The resource tags of the quota.</p>
         * 
         * <strong>example:</strong>
         * <p>abc</p>
         */
        @NameInMap("tag")
        public String tag;

        /**
         * <p>The tenant ID.</p>
         * 
         * <strong>example:</strong>
         * <p>478403690625249</p>
         */
        @NameInMap("tenantId")
        public String tenantId;

        /**
         * <p>The resourceSystemType field of the control cluster.</p>
         * 
         * <strong>example:</strong>
         * <p>FUXI_ONLINE</p>
         */
        @NameInMap("type")
        public String type;

        /**
         * <p>The version number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("version")
        public String version;

        public static GetQuotaPlanResponseBodyDataQuota build(java.util.Map<String, ?> map) throws Exception {
            GetQuotaPlanResponseBodyDataQuota self = new GetQuotaPlanResponseBodyDataQuota();
            return TeaModel.build(map, self);
        }

        public GetQuotaPlanResponseBodyDataQuota setBillingPolicy(GetQuotaPlanResponseBodyDataQuotaBillingPolicy billingPolicy) {
            this.billingPolicy = billingPolicy;
            return this;
        }
        public GetQuotaPlanResponseBodyDataQuotaBillingPolicy getBillingPolicy() {
            return this.billingPolicy;
        }

        public GetQuotaPlanResponseBodyDataQuota setCluster(String cluster) {
            this.cluster = cluster;
            return this;
        }
        public String getCluster() {
            return this.cluster;
        }

        public GetQuotaPlanResponseBodyDataQuota setCreateTime(Long createTime) {
            this.createTime = createTime;
            return this;
        }
        public Long getCreateTime() {
            return this.createTime;
        }

        public GetQuotaPlanResponseBodyDataQuota setCreatorId(String creatorId) {
            this.creatorId = creatorId;
            return this;
        }
        public String getCreatorId() {
            return this.creatorId;
        }

        public GetQuotaPlanResponseBodyDataQuota setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public GetQuotaPlanResponseBodyDataQuota setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetQuotaPlanResponseBodyDataQuota setNickName(String nickName) {
            this.nickName = nickName;
            return this;
        }
        public String getNickName() {
            return this.nickName;
        }

        public GetQuotaPlanResponseBodyDataQuota setParameter(java.util.Map<String, ?> parameter) {
            this.parameter = parameter;
            return this;
        }
        public java.util.Map<String, ?> getParameter() {
            return this.parameter;
        }

        public GetQuotaPlanResponseBodyDataQuota setParentId(String parentId) {
            this.parentId = parentId;
            return this;
        }
        public String getParentId() {
            return this.parentId;
        }

        public GetQuotaPlanResponseBodyDataQuota setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public GetQuotaPlanResponseBodyDataQuota setScheduleInfo(GetQuotaPlanResponseBodyDataQuotaScheduleInfo scheduleInfo) {
            this.scheduleInfo = scheduleInfo;
            return this;
        }
        public GetQuotaPlanResponseBodyDataQuotaScheduleInfo getScheduleInfo() {
            return this.scheduleInfo;
        }

        public GetQuotaPlanResponseBodyDataQuota setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetQuotaPlanResponseBodyDataQuota setSubQuotaInfoList(java.util.List<GetQuotaPlanResponseBodyDataQuotaSubQuotaInfoList> subQuotaInfoList) {
            this.subQuotaInfoList = subQuotaInfoList;
            return this;
        }
        public java.util.List<GetQuotaPlanResponseBodyDataQuotaSubQuotaInfoList> getSubQuotaInfoList() {
            return this.subQuotaInfoList;
        }

        public GetQuotaPlanResponseBodyDataQuota setTag(String tag) {
            this.tag = tag;
            return this;
        }
        public String getTag() {
            return this.tag;
        }

        public GetQuotaPlanResponseBodyDataQuota setTenantId(String tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public String getTenantId() {
            return this.tenantId;
        }

        public GetQuotaPlanResponseBodyDataQuota setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public GetQuotaPlanResponseBodyDataQuota setVersion(String version) {
            this.version = version;
            return this;
        }
        public String getVersion() {
            return this.version;
        }

    }

    public static class GetQuotaPlanResponseBodyData extends TeaModel {
        /**
         * <p>The plan creation time. The example uses the ISO 8601 format in the UTC time zone.</p>
         * 
         * <strong>example:</strong>
         * <p>2022-05-16T06:07:45Z</p>
         */
        @NameInMap("createTime")
        public String createTime;

        /**
         * <p>The quota plan name.</p>
         * 
         * <strong>example:</strong>
         * <p>planA</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The quota details.</p>
         */
        @NameInMap("quota")
        public GetQuotaPlanResponseBodyDataQuota quota;

        public static GetQuotaPlanResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetQuotaPlanResponseBodyData self = new GetQuotaPlanResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetQuotaPlanResponseBodyData setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public GetQuotaPlanResponseBodyData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetQuotaPlanResponseBodyData setQuota(GetQuotaPlanResponseBodyDataQuota quota) {
            this.quota = quota;
            return this;
        }
        public GetQuotaPlanResponseBodyDataQuota getQuota() {
            return this.quota;
        }

    }

}
