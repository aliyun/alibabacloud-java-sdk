// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.airticketopen20230117.models;

import com.aliyun.tea.*;

public class ValidatePriceResponseBody extends TeaModel {
    /**
     * <p>The business data.</p>
     */
    @NameInMap("Data")
    public ValidatePriceResponseBodyData data;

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
     * <p>traceId</p>
     * 
     * <strong>example:</strong>
     * <p>traceId</p>
     */
    @NameInMap("TracerId")
    public String tracerId;

    public static ValidatePriceResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ValidatePriceResponseBody self = new ValidatePriceResponseBody();
        return TeaModel.build(map, self);
    }

    public ValidatePriceResponseBody setData(ValidatePriceResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ValidatePriceResponseBodyData getData() {
        return this.data;
    }

    public ValidatePriceResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public ValidatePriceResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public ValidatePriceResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ValidatePriceResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public ValidatePriceResponseBody setTracerId(String tracerId) {
        this.tracerId = tracerId;
        return this;
    }
    public String getTracerId() {
        return this.tracerId;
    }

    public static class ValidatePriceResponseBodyDataCancellationPoliciesPenalties extends TeaModel {
        /**
         * <p>The currency. This field has a value only when the penalty type is AMOUNT.</p>
         * 
         * <strong>example:</strong>
         * <p>USD</p>
         */
        @NameInMap("Currency")
        public String currency;

        /**
         * <p>The effective end time, expressed as a UTC millisecond timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>1672617600000</p>
         */
        @NameInMap("End")
        public Long end;

        /**
         * <p>The penalty type.</p>
         * 
         * <strong>example:</strong>
         * <p>PERCENTAGE</p>
         */
        @NameInMap("PenaltyType")
        public String penaltyType;

        /**
         * <p>The penalty value, expressed as a ratio, amount, or number of nights.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        @NameInMap("PenaltyValue")
        public String penaltyValue;

        /**
         * <p>The effective start time, expressed as a UTC millisecond timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>1672531200000</p>
         */
        @NameInMap("Start")
        public Long start;

        /**
         * <p>traceId</p>
         * 
         * <strong>example:</strong>
         * <p>traceId</p>
         */
        @NameInMap("TracerId")
        public String tracerId;

        public static ValidatePriceResponseBodyDataCancellationPoliciesPenalties build(java.util.Map<String, ?> map) throws Exception {
            ValidatePriceResponseBodyDataCancellationPoliciesPenalties self = new ValidatePriceResponseBodyDataCancellationPoliciesPenalties();
            return TeaModel.build(map, self);
        }

        public ValidatePriceResponseBodyDataCancellationPoliciesPenalties setCurrency(String currency) {
            this.currency = currency;
            return this;
        }
        public String getCurrency() {
            return this.currency;
        }

        public ValidatePriceResponseBodyDataCancellationPoliciesPenalties setEnd(Long end) {
            this.end = end;
            return this;
        }
        public Long getEnd() {
            return this.end;
        }

        public ValidatePriceResponseBodyDataCancellationPoliciesPenalties setPenaltyType(String penaltyType) {
            this.penaltyType = penaltyType;
            return this;
        }
        public String getPenaltyType() {
            return this.penaltyType;
        }

        public ValidatePriceResponseBodyDataCancellationPoliciesPenalties setPenaltyValue(String penaltyValue) {
            this.penaltyValue = penaltyValue;
            return this;
        }
        public String getPenaltyValue() {
            return this.penaltyValue;
        }

        public ValidatePriceResponseBodyDataCancellationPoliciesPenalties setStart(Long start) {
            this.start = start;
            return this;
        }
        public Long getStart() {
            return this.start;
        }

        public ValidatePriceResponseBodyDataCancellationPoliciesPenalties setTracerId(String tracerId) {
            this.tracerId = tracerId;
            return this;
        }
        public String getTracerId() {
            return this.tracerId;
        }

    }

    public static class ValidatePriceResponseBodyDataCancellationPolicies extends TeaModel {
        /**
         * <p>The list of cancellation penalty details.</p>
         */
        @NameInMap("Penalties")
        public java.util.List<ValidatePriceResponseBodyDataCancellationPoliciesPenalties> penalties;

        /**
         * <p>The cancellation policy type.</p>
         * 
         * <strong>example:</strong>
         * <p>FREE_CANCELLATION</p>
         */
        @NameInMap("PolicyType")
        public String policyType;

        /**
         * <p>traceId</p>
         * 
         * <strong>example:</strong>
         * <p>traceId</p>
         */
        @NameInMap("TracerId")
        public String tracerId;

        public static ValidatePriceResponseBodyDataCancellationPolicies build(java.util.Map<String, ?> map) throws Exception {
            ValidatePriceResponseBodyDataCancellationPolicies self = new ValidatePriceResponseBodyDataCancellationPolicies();
            return TeaModel.build(map, self);
        }

        public ValidatePriceResponseBodyDataCancellationPolicies setPenalties(java.util.List<ValidatePriceResponseBodyDataCancellationPoliciesPenalties> penalties) {
            this.penalties = penalties;
            return this;
        }
        public java.util.List<ValidatePriceResponseBodyDataCancellationPoliciesPenalties> getPenalties() {
            return this.penalties;
        }

        public ValidatePriceResponseBodyDataCancellationPolicies setPolicyType(String policyType) {
            this.policyType = policyType;
            return this;
        }
        public String getPolicyType() {
            return this.policyType;
        }

        public ValidatePriceResponseBodyDataCancellationPolicies setTracerId(String tracerId) {
            this.tracerId = tracerId;
            return this;
        }
        public String getTracerId() {
            return this.tracerId;
        }

    }

    public static class ValidatePriceResponseBodyDataPricingNightlyPrices extends TeaModel {
        /**
         * <p>The amount, expressed in the smallest currency unit.</p>
         * 
         * <strong>example:</strong>
         * <p>5000</p>
         */
        @NameInMap("Amount")
        public String amount;

        /**
         * <p>The date in yyyy-MM-dd format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-07-01</p>
         */
        @NameInMap("Date")
        public String date;

        /**
         * <p>traceId</p>
         * 
         * <strong>example:</strong>
         * <p>traceId</p>
         */
        @NameInMap("TracerId")
        public String tracerId;

        public static ValidatePriceResponseBodyDataPricingNightlyPrices build(java.util.Map<String, ?> map) throws Exception {
            ValidatePriceResponseBodyDataPricingNightlyPrices self = new ValidatePriceResponseBodyDataPricingNightlyPrices();
            return TeaModel.build(map, self);
        }

        public ValidatePriceResponseBodyDataPricingNightlyPrices setAmount(String amount) {
            this.amount = amount;
            return this;
        }
        public String getAmount() {
            return this.amount;
        }

        public ValidatePriceResponseBodyDataPricingNightlyPrices setDate(String date) {
            this.date = date;
            return this;
        }
        public String getDate() {
            return this.date;
        }

        public ValidatePriceResponseBodyDataPricingNightlyPrices setTracerId(String tracerId) {
            this.tracerId = tracerId;
            return this;
        }
        public String getTracerId() {
            return this.tracerId;
        }

    }

    public static class ValidatePriceResponseBodyDataPricing extends TeaModel {
        /**
         * <p>The currency.</p>
         * 
         * <strong>example:</strong>
         * <p>USD</p>
         */
        @NameInMap("Currency")
        public String currency;

        /**
         * <p>The nightly price breakdown.</p>
         */
        @NameInMap("NightlyPrices")
        public java.util.List<ValidatePriceResponseBodyDataPricingNightlyPrices> nightlyPrices;

        /**
         * <p>The total amount, expressed in the smallest currency unit.</p>
         * 
         * <strong>example:</strong>
         * <p>10000</p>
         */
        @NameInMap("TotalAmount")
        public String totalAmount;

        /**
         * <p>traceId</p>
         * 
         * <strong>example:</strong>
         * <p>traceId</p>
         */
        @NameInMap("TracerId")
        public String tracerId;

        public static ValidatePriceResponseBodyDataPricing build(java.util.Map<String, ?> map) throws Exception {
            ValidatePriceResponseBodyDataPricing self = new ValidatePriceResponseBodyDataPricing();
            return TeaModel.build(map, self);
        }

        public ValidatePriceResponseBodyDataPricing setCurrency(String currency) {
            this.currency = currency;
            return this;
        }
        public String getCurrency() {
            return this.currency;
        }

        public ValidatePriceResponseBodyDataPricing setNightlyPrices(java.util.List<ValidatePriceResponseBodyDataPricingNightlyPrices> nightlyPrices) {
            this.nightlyPrices = nightlyPrices;
            return this;
        }
        public java.util.List<ValidatePriceResponseBodyDataPricingNightlyPrices> getNightlyPrices() {
            return this.nightlyPrices;
        }

        public ValidatePriceResponseBodyDataPricing setTotalAmount(String totalAmount) {
            this.totalAmount = totalAmount;
            return this;
        }
        public String getTotalAmount() {
            return this.totalAmount;
        }

        public ValidatePriceResponseBodyDataPricing setTracerId(String tracerId) {
            this.tracerId = tracerId;
            return this;
        }
        public String getTracerId() {
            return this.tracerId;
        }

    }

    public static class ValidatePriceResponseBodyData extends TeaModel {
        /**
         * <p>The cancellation policies.</p>
         */
        @NameInMap("CancellationPolicies")
        public java.util.List<ValidatePriceResponseBodyDataCancellationPolicies> cancellationPolicies;

        /**
         * <p>The price validation result ID, used for subsequent order creation.</p>
         * 
         * <strong>example:</strong>
         * <p>itemOffer_123</p>
         */
        @NameInMap("ItemOfferId")
        public String itemOfferId;

        /**
         * <p>The pricing information.</p>
         */
        @NameInMap("Pricing")
        public ValidatePriceResponseBodyDataPricing pricing;

        /**
         * <p>traceId</p>
         * 
         * <strong>example:</strong>
         * <p>traceId</p>
         */
        @NameInMap("TracerId")
        public String tracerId;

        public static ValidatePriceResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ValidatePriceResponseBodyData self = new ValidatePriceResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ValidatePriceResponseBodyData setCancellationPolicies(java.util.List<ValidatePriceResponseBodyDataCancellationPolicies> cancellationPolicies) {
            this.cancellationPolicies = cancellationPolicies;
            return this;
        }
        public java.util.List<ValidatePriceResponseBodyDataCancellationPolicies> getCancellationPolicies() {
            return this.cancellationPolicies;
        }

        public ValidatePriceResponseBodyData setItemOfferId(String itemOfferId) {
            this.itemOfferId = itemOfferId;
            return this;
        }
        public String getItemOfferId() {
            return this.itemOfferId;
        }

        public ValidatePriceResponseBodyData setPricing(ValidatePriceResponseBodyDataPricing pricing) {
            this.pricing = pricing;
            return this;
        }
        public ValidatePriceResponseBodyDataPricing getPricing() {
            return this.pricing;
        }

        public ValidatePriceResponseBodyData setTracerId(String tracerId) {
            this.tracerId = tracerId;
            return this;
        }
        public String getTracerId() {
            return this.tracerId;
        }

    }

}
