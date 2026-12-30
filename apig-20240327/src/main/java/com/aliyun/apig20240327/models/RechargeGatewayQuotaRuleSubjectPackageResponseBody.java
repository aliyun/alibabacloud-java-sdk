// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class RechargeGatewayQuotaRuleSubjectPackageResponseBody extends TeaModel {
    /**
     * <p>The status code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The recharge operation record.</p>
     */
    @NameInMap("data")
    public RechargeGatewayQuotaRuleSubjectPackageResponseBodyData data;

    /**
     * <p>The response message.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>B1E6DA5D-B4CC-57B2-A4D5-8E0900000000</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static RechargeGatewayQuotaRuleSubjectPackageResponseBody build(java.util.Map<String, ?> map) throws Exception {
        RechargeGatewayQuotaRuleSubjectPackageResponseBody self = new RechargeGatewayQuotaRuleSubjectPackageResponseBody();
        return TeaModel.build(map, self);
    }

    public RechargeGatewayQuotaRuleSubjectPackageResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public RechargeGatewayQuotaRuleSubjectPackageResponseBody setData(RechargeGatewayQuotaRuleSubjectPackageResponseBodyData data) {
        this.data = data;
        return this;
    }
    public RechargeGatewayQuotaRuleSubjectPackageResponseBodyData getData() {
        return this.data;
    }

    public RechargeGatewayQuotaRuleSubjectPackageResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public RechargeGatewayQuotaRuleSubjectPackageResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class RechargeGatewayQuotaRuleSubjectPackageResponseBodyData extends TeaModel {
        /**
         * <p>The configured quota of the supplemental package after the operation, in credits. This value includes the used quota.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        @NameInMap("afterQuota")
        public String afterQuota;

        /**
         * <p>The configured quota of the supplemental package before the operation, in credits.</p>
         * 
         * <strong>example:</strong>
         * <p>30</p>
         */
        @NameInMap("beforeQuota")
        public String beforeQuota;

        /**
         * <p>The number of credits added in this operation. The value is 0 for a reset.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("delta")
        public String delta;

        /**
         * <p>The ID of the operation record. Idempotent retries return the same ID.</p>
         * 
         * <strong>example:</strong>
         * <p>123456</p>
         */
        @NameInMap("operationId")
        public String operationId;

        /**
         * <p>The time when the operation was accepted. The value is a UNIX timestamp in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1797314400</p>
         */
        @NameInMap("operationTime")
        public Long operationTime;

        /**
         * <p>The operation type. RECHARGE indicates a recharge. RESET indicates a reset.</p>
         * 
         * <strong>example:</strong>
         * <p>RECHARGE</p>
         */
        @NameInMap("operationType")
        public String operationType;

        /**
         * <p>The ID of the operator. For Alibaba Cloud accounts and RAM users, the caller UID is returned. For STS calls, the role ID is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>1000000000000000</p>
         */
        @NameInMap("operator")
        public String operator;

        /**
         * <p>The period type to which this operation belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>day</p>
         */
        @NameInMap("periodType")
        public String periodType;

        /**
         * <p>The period type before the reset. This field is related to resets and is not returned for normal recharges.</p>
         * 
         * <strong>example:</strong>
         * <p>day</p>
         */
        @NameInMap("previousPeriodType")
        public String previousPeriodType;

        /**
         * <p>The end time of the period before the reset. The value is a UNIX timestamp in seconds. This field is related to resets and is not returned for normal recharges.</p>
         * 
         * <strong>example:</strong>
         * <p>1797350400</p>
         */
        @NameInMap("previousWindowEnd")
        public Long previousWindowEnd;

        /**
         * <p>The start time of the period before the reset. The value is a UNIX timestamp in seconds. This field is related to resets and is not returned for normal recharges.</p>
         * 
         * <strong>example:</strong>
         * <p>1797264000</p>
         */
        @NameInMap("previousWindowStart")
        public Long previousWindowStart;

        /**
         * <p>The remark for this recharge. The remark can be up to 100 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>Temporarily increase test quota</p>
         */
        @NameInMap("remark")
        public String remark;

        /**
         * <p>The source of the reset. MANUAL_RESET indicates a manual reset. ENABLE_CLEAR_HISTORY indicates that historical usage is cleared upon enabling. This field is related to resets and is not returned for normal recharges.</p>
         * 
         * <strong>example:</strong>
         * <p>MANUAL_RESET</p>
         */
        @NameInMap("resetReason")
        public String resetReason;

        /**
         * <p>The delivery status. Pending indicates pending delivery. Unknown indicates that the result is pending verification. Effective indicates that the delivery is confirmed. ExpiredBeforeApply indicates that the operation expired before taking effect.</p>
         * 
         * <strong>example:</strong>
         * <p>Effective</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The end time of the period to which the operation belongs. The value is a UNIX timestamp in seconds. After a reset changes the period, the original record still returns the original period.</p>
         * 
         * <strong>example:</strong>
         * <p>1797350400</p>
         */
        @NameInMap("windowEnd")
        public Long windowEnd;

        /**
         * <p>The start time of the period to which the operation belongs. The value is a UNIX timestamp in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1797264000</p>
         */
        @NameInMap("windowStart")
        public Long windowStart;

        public static RechargeGatewayQuotaRuleSubjectPackageResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            RechargeGatewayQuotaRuleSubjectPackageResponseBodyData self = new RechargeGatewayQuotaRuleSubjectPackageResponseBodyData();
            return TeaModel.build(map, self);
        }

        public RechargeGatewayQuotaRuleSubjectPackageResponseBodyData setAfterQuota(String afterQuota) {
            this.afterQuota = afterQuota;
            return this;
        }
        public String getAfterQuota() {
            return this.afterQuota;
        }

        public RechargeGatewayQuotaRuleSubjectPackageResponseBodyData setBeforeQuota(String beforeQuota) {
            this.beforeQuota = beforeQuota;
            return this;
        }
        public String getBeforeQuota() {
            return this.beforeQuota;
        }

        public RechargeGatewayQuotaRuleSubjectPackageResponseBodyData setDelta(String delta) {
            this.delta = delta;
            return this;
        }
        public String getDelta() {
            return this.delta;
        }

        public RechargeGatewayQuotaRuleSubjectPackageResponseBodyData setOperationId(String operationId) {
            this.operationId = operationId;
            return this;
        }
        public String getOperationId() {
            return this.operationId;
        }

        public RechargeGatewayQuotaRuleSubjectPackageResponseBodyData setOperationTime(Long operationTime) {
            this.operationTime = operationTime;
            return this;
        }
        public Long getOperationTime() {
            return this.operationTime;
        }

        public RechargeGatewayQuotaRuleSubjectPackageResponseBodyData setOperationType(String operationType) {
            this.operationType = operationType;
            return this;
        }
        public String getOperationType() {
            return this.operationType;
        }

        public RechargeGatewayQuotaRuleSubjectPackageResponseBodyData setOperator(String operator) {
            this.operator = operator;
            return this;
        }
        public String getOperator() {
            return this.operator;
        }

        public RechargeGatewayQuotaRuleSubjectPackageResponseBodyData setPeriodType(String periodType) {
            this.periodType = periodType;
            return this;
        }
        public String getPeriodType() {
            return this.periodType;
        }

        public RechargeGatewayQuotaRuleSubjectPackageResponseBodyData setPreviousPeriodType(String previousPeriodType) {
            this.previousPeriodType = previousPeriodType;
            return this;
        }
        public String getPreviousPeriodType() {
            return this.previousPeriodType;
        }

        public RechargeGatewayQuotaRuleSubjectPackageResponseBodyData setPreviousWindowEnd(Long previousWindowEnd) {
            this.previousWindowEnd = previousWindowEnd;
            return this;
        }
        public Long getPreviousWindowEnd() {
            return this.previousWindowEnd;
        }

        public RechargeGatewayQuotaRuleSubjectPackageResponseBodyData setPreviousWindowStart(Long previousWindowStart) {
            this.previousWindowStart = previousWindowStart;
            return this;
        }
        public Long getPreviousWindowStart() {
            return this.previousWindowStart;
        }

        public RechargeGatewayQuotaRuleSubjectPackageResponseBodyData setRemark(String remark) {
            this.remark = remark;
            return this;
        }
        public String getRemark() {
            return this.remark;
        }

        public RechargeGatewayQuotaRuleSubjectPackageResponseBodyData setResetReason(String resetReason) {
            this.resetReason = resetReason;
            return this;
        }
        public String getResetReason() {
            return this.resetReason;
        }

        public RechargeGatewayQuotaRuleSubjectPackageResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public RechargeGatewayQuotaRuleSubjectPackageResponseBodyData setWindowEnd(Long windowEnd) {
            this.windowEnd = windowEnd;
            return this;
        }
        public Long getWindowEnd() {
            return this.windowEnd;
        }

        public RechargeGatewayQuotaRuleSubjectPackageResponseBodyData setWindowStart(Long windowStart) {
            this.windowStart = windowStart;
            return this;
        }
        public Long getWindowStart() {
            return this.windowStart;
        }

    }

}
