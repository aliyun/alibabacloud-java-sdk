// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.airticketopen20230117.models;

import com.aliyun.tea.*;

public class ApplyRefundResponseBody extends TeaModel {
    /**
     * <p>The business data.</p>
     */
    @NameInMap("Data")
    public ApplyRefundResponseBodyData data;

    /**
     * <p>The error code.</p>
     * 
     * <strong>example:</strong>
     * <p>CreateOrderFailed</p>
     */
    @NameInMap("ErrorCode")
    public String errorCode;

    /**
     * <p>The error message.</p>
     * 
     * <strong>example:</strong>
     * <p>Failed to create the order</p>
     */
    @NameInMap("ErrorMsg")
    public String errorMsg;

    /**
     * <p>The unique identifier of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>260E4F99-983D-1919-834C-5C42E98E5B2B</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request was successful.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    /**
     * <p>TraceId</p>
     * 
     * <strong>example:</strong>
     * <p>TraceId</p>
     */
    @NameInMap("TracerId")
    public String tracerId;

    public static ApplyRefundResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ApplyRefundResponseBody self = new ApplyRefundResponseBody();
        return TeaModel.build(map, self);
    }

    public ApplyRefundResponseBody setData(ApplyRefundResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ApplyRefundResponseBodyData getData() {
        return this.data;
    }

    public ApplyRefundResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public ApplyRefundResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public ApplyRefundResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ApplyRefundResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public ApplyRefundResponseBody setTracerId(String tracerId) {
        this.tracerId = tracerId;
        return this;
    }
    public String getTracerId() {
        return this.tracerId;
    }

    public static class ApplyRefundResponseBodyDataTotalPenaltyAmount extends TeaModel {
        /**
         * <p>The amount expressed in the smallest currency unit.</p>
         * 
         * <strong>example:</strong>
         * <p>10000</p>
         */
        @NameInMap("Amount")
        public String amount;

        /**
         * <p>The currency code in ISO 4217 format.</p>
         * 
         * <strong>example:</strong>
         * <p>USD</p>
         */
        @NameInMap("Currency")
        public String currency;

        /**
         * <p>TraceId</p>
         * 
         * <strong>example:</strong>
         * <p>TraceId</p>
         */
        @NameInMap("TracerId")
        public String tracerId;

        public static ApplyRefundResponseBodyDataTotalPenaltyAmount build(java.util.Map<String, ?> map) throws Exception {
            ApplyRefundResponseBodyDataTotalPenaltyAmount self = new ApplyRefundResponseBodyDataTotalPenaltyAmount();
            return TeaModel.build(map, self);
        }

        public ApplyRefundResponseBodyDataTotalPenaltyAmount setAmount(String amount) {
            this.amount = amount;
            return this;
        }
        public String getAmount() {
            return this.amount;
        }

        public ApplyRefundResponseBodyDataTotalPenaltyAmount setCurrency(String currency) {
            this.currency = currency;
            return this;
        }
        public String getCurrency() {
            return this.currency;
        }

        public ApplyRefundResponseBodyDataTotalPenaltyAmount setTracerId(String tracerId) {
            this.tracerId = tracerId;
            return this;
        }
        public String getTracerId() {
            return this.tracerId;
        }

    }

    public static class ApplyRefundResponseBodyDataTotalRefundAmount extends TeaModel {
        /**
         * <p>The amount expressed in the smallest currency unit.</p>
         * 
         * <strong>example:</strong>
         * <p>10000</p>
         */
        @NameInMap("Amount")
        public String amount;

        /**
         * <p>The currency code in ISO 4217 format.</p>
         * 
         * <strong>example:</strong>
         * <p>USD</p>
         */
        @NameInMap("Currency")
        public String currency;

        /**
         * <p>TraceId</p>
         * 
         * <strong>example:</strong>
         * <p>TraceId</p>
         */
        @NameInMap("TracerId")
        public String tracerId;

        public static ApplyRefundResponseBodyDataTotalRefundAmount build(java.util.Map<String, ?> map) throws Exception {
            ApplyRefundResponseBodyDataTotalRefundAmount self = new ApplyRefundResponseBodyDataTotalRefundAmount();
            return TeaModel.build(map, self);
        }

        public ApplyRefundResponseBodyDataTotalRefundAmount setAmount(String amount) {
            this.amount = amount;
            return this;
        }
        public String getAmount() {
            return this.amount;
        }

        public ApplyRefundResponseBodyDataTotalRefundAmount setCurrency(String currency) {
            this.currency = currency;
            return this;
        }
        public String getCurrency() {
            return this.currency;
        }

        public ApplyRefundResponseBodyDataTotalRefundAmount setTracerId(String tracerId) {
            this.tracerId = tracerId;
            return this;
        }
        public String getTracerId() {
            return this.tracerId;
        }

    }

    public static class ApplyRefundResponseBodyData extends TeaModel {
        /**
         * <p>The ID of the after-sales refund order.</p>
         * 
         * <strong>example:</strong>
         * <p>100001</p>
         */
        @NameInMap("SellRefundOrderId")
        public Long sellRefundOrderId;

        /**
         * <p>The total penalty amount.</p>
         */
        @NameInMap("TotalPenaltyAmount")
        public ApplyRefundResponseBodyDataTotalPenaltyAmount totalPenaltyAmount;

        /**
         * <p>The total refund amount.</p>
         */
        @NameInMap("TotalRefundAmount")
        public ApplyRefundResponseBodyDataTotalRefundAmount totalRefundAmount;

        /**
         * <p>TraceId</p>
         * 
         * <strong>example:</strong>
         * <p>TraceId</p>
         */
        @NameInMap("TracerId")
        public String tracerId;

        public static ApplyRefundResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ApplyRefundResponseBodyData self = new ApplyRefundResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ApplyRefundResponseBodyData setSellRefundOrderId(Long sellRefundOrderId) {
            this.sellRefundOrderId = sellRefundOrderId;
            return this;
        }
        public Long getSellRefundOrderId() {
            return this.sellRefundOrderId;
        }

        public ApplyRefundResponseBodyData setTotalPenaltyAmount(ApplyRefundResponseBodyDataTotalPenaltyAmount totalPenaltyAmount) {
            this.totalPenaltyAmount = totalPenaltyAmount;
            return this;
        }
        public ApplyRefundResponseBodyDataTotalPenaltyAmount getTotalPenaltyAmount() {
            return this.totalPenaltyAmount;
        }

        public ApplyRefundResponseBodyData setTotalRefundAmount(ApplyRefundResponseBodyDataTotalRefundAmount totalRefundAmount) {
            this.totalRefundAmount = totalRefundAmount;
            return this;
        }
        public ApplyRefundResponseBodyDataTotalRefundAmount getTotalRefundAmount() {
            return this.totalRefundAmount;
        }

        public ApplyRefundResponseBodyData setTracerId(String tracerId) {
            this.tracerId = tracerId;
            return this;
        }
        public String getTracerId() {
            return this.tracerId;
        }

    }

}
