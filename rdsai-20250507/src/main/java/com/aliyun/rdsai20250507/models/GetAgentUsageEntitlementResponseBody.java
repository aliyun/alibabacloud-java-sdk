// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rdsai20250507.models;

import com.aliyun.tea.*;

public class GetAgentUsageEntitlementResponseBody extends TeaModel {
    /**
     * <p>The current plan, free quota, and pay-as-you-go instances. If a subscription plan is active, the plan edition is returned. Otherwise, the free quota for the current month and available pay-as-you-go instances are returned. The credit value is returned as a string with one decimal place.</p>
     */
    @NameInMap("Data")
    public GetAgentUsageEntitlementResponseBodyData data;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>20B57C06-AB61-4A87-9F43-D3AD4399319F</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetAgentUsageEntitlementResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetAgentUsageEntitlementResponseBody self = new GetAgentUsageEntitlementResponseBody();
        return TeaModel.build(map, self);
    }

    public GetAgentUsageEntitlementResponseBody setData(GetAgentUsageEntitlementResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetAgentUsageEntitlementResponseBodyData getData() {
        return this.data;
    }

    public GetAgentUsageEntitlementResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetAgentUsageEntitlementResponseBodyData extends TeaModel {
        /**
         * <p>The deducted free quota for the current month, in credits.</p>
         * 
         * <strong>example:</strong>
         * <p>162.4</p>
         */
        @NameInMap("DeductedCredits")
        public String deductedCredits;

        /**
         * <p>The list of available pay-as-you-go instance IDs.</p>
         */
        @NameInMap("InstanceIds")
        public java.util.List<String> instanceIds;

        /**
         * <p>The month to which the free quota belongs, in YYYY-MM format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12</p>
         */
        @NameInMap("Period")
        public String period;

        /**
         * <p>The edition of the currently active subscription plan. For example, PRO indicates the Professional Edition.</p>
         * 
         * <strong>example:</strong>
         * <p>PRO</p>
         */
        @NameInMap("Plan")
        public String plan;

        /**
         * <p>Indicates whether available pay-as-you-go instances exist.</p>
         */
        @NameInMap("PostpayAvailable")
        public Boolean postpayAvailable;

        /**
         * <p>The remaining available free quota for the current month, in credits.</p>
         * 
         * <strong>example:</strong>
         * <p>837.6</p>
         */
        @NameInMap("RemainingCredits")
        public String remainingCredits;

        /**
         * <p>The date when the free quota is next reset, in YYYY-MM-DD format, calculated based on the time zone specified by Timezone.</p>
         * 
         * <strong>example:</strong>
         * <p>2027-01-01</p>
         */
        @NameInMap("ResetDate")
        public String resetDate;

        /**
         * <p>The time zone used to calculate the free quota cycle.</p>
         * 
         * <strong>example:</strong>
         * <p>Asia/Shanghai</p>
         */
        @NameInMap("Timezone")
        public String timezone;

        /**
         * <p>The maximum free quota for the current month, in credits.</p>
         * 
         * <strong>example:</strong>
         * <p>1000.0</p>
         */
        @NameInMap("TotalCredits")
        public String totalCredits;

        public static GetAgentUsageEntitlementResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetAgentUsageEntitlementResponseBodyData self = new GetAgentUsageEntitlementResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetAgentUsageEntitlementResponseBodyData setDeductedCredits(String deductedCredits) {
            this.deductedCredits = deductedCredits;
            return this;
        }
        public String getDeductedCredits() {
            return this.deductedCredits;
        }

        public GetAgentUsageEntitlementResponseBodyData setInstanceIds(java.util.List<String> instanceIds) {
            this.instanceIds = instanceIds;
            return this;
        }
        public java.util.List<String> getInstanceIds() {
            return this.instanceIds;
        }

        public GetAgentUsageEntitlementResponseBodyData setPeriod(String period) {
            this.period = period;
            return this;
        }
        public String getPeriod() {
            return this.period;
        }

        public GetAgentUsageEntitlementResponseBodyData setPlan(String plan) {
            this.plan = plan;
            return this;
        }
        public String getPlan() {
            return this.plan;
        }

        public GetAgentUsageEntitlementResponseBodyData setPostpayAvailable(Boolean postpayAvailable) {
            this.postpayAvailable = postpayAvailable;
            return this;
        }
        public Boolean getPostpayAvailable() {
            return this.postpayAvailable;
        }

        public GetAgentUsageEntitlementResponseBodyData setRemainingCredits(String remainingCredits) {
            this.remainingCredits = remainingCredits;
            return this;
        }
        public String getRemainingCredits() {
            return this.remainingCredits;
        }

        public GetAgentUsageEntitlementResponseBodyData setResetDate(String resetDate) {
            this.resetDate = resetDate;
            return this;
        }
        public String getResetDate() {
            return this.resetDate;
        }

        public GetAgentUsageEntitlementResponseBodyData setTimezone(String timezone) {
            this.timezone = timezone;
            return this;
        }
        public String getTimezone() {
            return this.timezone;
        }

        public GetAgentUsageEntitlementResponseBodyData setTotalCredits(String totalCredits) {
            this.totalCredits = totalCredits;
            return this;
        }
        public String getTotalCredits() {
            return this.totalCredits;
        }

    }

}
