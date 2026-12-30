// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class ListGatewayQuotaRuleSubjectPackageOperationsResponseBody extends TeaModel {
    /**
     * <p>The status code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The paginated results of add-on package operation records.</p>
     */
    @NameInMap("data")
    public ListGatewayQuotaRuleSubjectPackageOperationsResponseBodyData data;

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

    public static ListGatewayQuotaRuleSubjectPackageOperationsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListGatewayQuotaRuleSubjectPackageOperationsResponseBody self = new ListGatewayQuotaRuleSubjectPackageOperationsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListGatewayQuotaRuleSubjectPackageOperationsResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ListGatewayQuotaRuleSubjectPackageOperationsResponseBody setData(ListGatewayQuotaRuleSubjectPackageOperationsResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListGatewayQuotaRuleSubjectPackageOperationsResponseBodyData getData() {
        return this.data;
    }

    public ListGatewayQuotaRuleSubjectPackageOperationsResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ListGatewayQuotaRuleSubjectPackageOperationsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListGatewayQuotaRuleSubjectPackageOperationsResponseBodyDataItems extends TeaModel {
        /**
         * <p>The configured quota of the add-on package after the operation, in credits. This value includes the used quota.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        @NameInMap("afterQuota")
        public String afterQuota;

        /**
         * <p>The configured quota of the add-on package before the operation, in credits.</p>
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
         * <p>The operation record ID. Idempotent retries return the same ID.</p>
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
         * <p>The operation type. RECHARGE indicates a top-up. RESET indicates a reset.</p>
         * 
         * <strong>example:</strong>
         * <p>RECHARGE</p>
         */
        @NameInMap("operationType")
        public String operationType;

        /**
         * <p>The ID of the operator. The caller UID is returned for Alibaba Cloud accounts and RAM users. The role ID is returned for STS calls.</p>
         * 
         * <strong>example:</strong>
         * <p>1000000000000000</p>
         */
        @NameInMap("operator")
        public String operator;

        /**
         * <p>The cycle type to which the operation belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>day</p>
         */
        @NameInMap("periodType")
        public String periodType;

        /**
         * <p>The cycle type before the reset. This parameter is returned only when the operation type is RESET.</p>
         * 
         * <strong>example:</strong>
         * <p>day</p>
         */
        @NameInMap("previousPeriodType")
        public String previousPeriodType;

        /**
         * <p>The end time of the cycle before the reset. The value is a UNIX timestamp in seconds. This parameter is returned only when the operation type is RESET.</p>
         * 
         * <strong>example:</strong>
         * <p>1797350400</p>
         */
        @NameInMap("previousWindowEnd")
        public Long previousWindowEnd;

        /**
         * <p>The start time of the cycle before the reset. The value is a UNIX timestamp in seconds. This parameter is returned only when the operation type is RESET.</p>
         * 
         * <strong>example:</strong>
         * <p>1797264000</p>
         */
        @NameInMap("previousWindowStart")
        public Long previousWindowStart;

        /**
         * <p>The top-up remark.</p>
         * 
         * <strong>example:</strong>
         * <p>Temporary test quota increase</p>
         */
        @NameInMap("remark")
        public String remark;

        /**
         * <p>The reset source. MANUAL_RESET indicates a manual reset. ENABLE_CLEAR_HISTORY indicates that historical usage is cleared upon enabling. This parameter is returned only when the operation type is RESET.</p>
         * 
         * <strong>example:</strong>
         * <p>MANUAL_RESET</p>
         */
        @NameInMap("resetReason")
        public String resetReason;

        /**
         * <p>The delivery status. Pending indicates that the operation is to be delivered. Unknown indicates that the result is to be verified. Effective indicates that the operation is delivered and confirmed. ExpiredBeforeApply indicates that the operation expired before taking effect.</p>
         * 
         * <strong>example:</strong>
         * <p>Effective</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The end time of the cycle to which the operation belongs. The value is a UNIX timestamp in seconds. After the cycle is reset, the original record still returns the original cycle.</p>
         * 
         * <strong>example:</strong>
         * <p>1797350400</p>
         */
        @NameInMap("windowEnd")
        public Long windowEnd;

        /**
         * <p>The start time of the cycle to which the operation belongs. The value is a UNIX timestamp in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1797264000</p>
         */
        @NameInMap("windowStart")
        public Long windowStart;

        public static ListGatewayQuotaRuleSubjectPackageOperationsResponseBodyDataItems build(java.util.Map<String, ?> map) throws Exception {
            ListGatewayQuotaRuleSubjectPackageOperationsResponseBodyDataItems self = new ListGatewayQuotaRuleSubjectPackageOperationsResponseBodyDataItems();
            return TeaModel.build(map, self);
        }

        public ListGatewayQuotaRuleSubjectPackageOperationsResponseBodyDataItems setAfterQuota(String afterQuota) {
            this.afterQuota = afterQuota;
            return this;
        }
        public String getAfterQuota() {
            return this.afterQuota;
        }

        public ListGatewayQuotaRuleSubjectPackageOperationsResponseBodyDataItems setBeforeQuota(String beforeQuota) {
            this.beforeQuota = beforeQuota;
            return this;
        }
        public String getBeforeQuota() {
            return this.beforeQuota;
        }

        public ListGatewayQuotaRuleSubjectPackageOperationsResponseBodyDataItems setDelta(String delta) {
            this.delta = delta;
            return this;
        }
        public String getDelta() {
            return this.delta;
        }

        public ListGatewayQuotaRuleSubjectPackageOperationsResponseBodyDataItems setOperationId(String operationId) {
            this.operationId = operationId;
            return this;
        }
        public String getOperationId() {
            return this.operationId;
        }

        public ListGatewayQuotaRuleSubjectPackageOperationsResponseBodyDataItems setOperationTime(Long operationTime) {
            this.operationTime = operationTime;
            return this;
        }
        public Long getOperationTime() {
            return this.operationTime;
        }

        public ListGatewayQuotaRuleSubjectPackageOperationsResponseBodyDataItems setOperationType(String operationType) {
            this.operationType = operationType;
            return this;
        }
        public String getOperationType() {
            return this.operationType;
        }

        public ListGatewayQuotaRuleSubjectPackageOperationsResponseBodyDataItems setOperator(String operator) {
            this.operator = operator;
            return this;
        }
        public String getOperator() {
            return this.operator;
        }

        public ListGatewayQuotaRuleSubjectPackageOperationsResponseBodyDataItems setPeriodType(String periodType) {
            this.periodType = periodType;
            return this;
        }
        public String getPeriodType() {
            return this.periodType;
        }

        public ListGatewayQuotaRuleSubjectPackageOperationsResponseBodyDataItems setPreviousPeriodType(String previousPeriodType) {
            this.previousPeriodType = previousPeriodType;
            return this;
        }
        public String getPreviousPeriodType() {
            return this.previousPeriodType;
        }

        public ListGatewayQuotaRuleSubjectPackageOperationsResponseBodyDataItems setPreviousWindowEnd(Long previousWindowEnd) {
            this.previousWindowEnd = previousWindowEnd;
            return this;
        }
        public Long getPreviousWindowEnd() {
            return this.previousWindowEnd;
        }

        public ListGatewayQuotaRuleSubjectPackageOperationsResponseBodyDataItems setPreviousWindowStart(Long previousWindowStart) {
            this.previousWindowStart = previousWindowStart;
            return this;
        }
        public Long getPreviousWindowStart() {
            return this.previousWindowStart;
        }

        public ListGatewayQuotaRuleSubjectPackageOperationsResponseBodyDataItems setRemark(String remark) {
            this.remark = remark;
            return this;
        }
        public String getRemark() {
            return this.remark;
        }

        public ListGatewayQuotaRuleSubjectPackageOperationsResponseBodyDataItems setResetReason(String resetReason) {
            this.resetReason = resetReason;
            return this;
        }
        public String getResetReason() {
            return this.resetReason;
        }

        public ListGatewayQuotaRuleSubjectPackageOperationsResponseBodyDataItems setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListGatewayQuotaRuleSubjectPackageOperationsResponseBodyDataItems setWindowEnd(Long windowEnd) {
            this.windowEnd = windowEnd;
            return this;
        }
        public Long getWindowEnd() {
            return this.windowEnd;
        }

        public ListGatewayQuotaRuleSubjectPackageOperationsResponseBodyDataItems setWindowStart(Long windowStart) {
            this.windowStart = windowStart;
            return this;
        }
        public Long getWindowStart() {
            return this.windowStart;
        }

    }

    public static class ListGatewayQuotaRuleSubjectPackageOperationsResponseBodyData extends TeaModel {
        /**
         * <p>The operation records on the current page.</p>
         */
        @NameInMap("items")
        public java.util.List<ListGatewayQuotaRuleSubjectPackageOperationsResponseBodyDataItems> items;

        /**
         * <p>The current page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("pageNumber")
        public Integer pageNumber;

        /**
         * <p>The number of entries per page.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("pageSize")
        public Integer pageSize;

        /**
         * <p>The total number of operation records for the current package.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("totalSize")
        public Long totalSize;

        public static ListGatewayQuotaRuleSubjectPackageOperationsResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListGatewayQuotaRuleSubjectPackageOperationsResponseBodyData self = new ListGatewayQuotaRuleSubjectPackageOperationsResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListGatewayQuotaRuleSubjectPackageOperationsResponseBodyData setItems(java.util.List<ListGatewayQuotaRuleSubjectPackageOperationsResponseBodyDataItems> items) {
            this.items = items;
            return this;
        }
        public java.util.List<ListGatewayQuotaRuleSubjectPackageOperationsResponseBodyDataItems> getItems() {
            return this.items;
        }

        public ListGatewayQuotaRuleSubjectPackageOperationsResponseBodyData setPageNumber(Integer pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }
        public Integer getPageNumber() {
            return this.pageNumber;
        }

        public ListGatewayQuotaRuleSubjectPackageOperationsResponseBodyData setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Integer getPageSize() {
            return this.pageSize;
        }

        public ListGatewayQuotaRuleSubjectPackageOperationsResponseBodyData setTotalSize(Long totalSize) {
            this.totalSize = totalSize;
            return this;
        }
        public Long getTotalSize() {
            return this.totalSize;
        }

    }

}
