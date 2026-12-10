// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bssopenapi20171214.models;

import com.aliyun.tea.*;

public class GetSubscriptionPriceResponseBody extends TeaModel {
    /**
     * <p>The status code.</p>
     * 
     * <strong>example:</strong>
     * <p>InvalidConfigCod</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The product price information.</p>
     */
    @NameInMap("Data")
    public GetSubscriptionPriceResponseBodyData data;

    /**
     * <p>The error message.</p>
     * 
     * <strong>example:</strong>
     * <p>Successful</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>30E7066E-AE6F-4E59-AFE6-11386CE3AFA7</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static GetSubscriptionPriceResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetSubscriptionPriceResponseBody self = new GetSubscriptionPriceResponseBody();
        return TeaModel.build(map, self);
    }

    public GetSubscriptionPriceResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetSubscriptionPriceResponseBody setData(GetSubscriptionPriceResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetSubscriptionPriceResponseBodyData getData() {
        return this.data;
    }

    public GetSubscriptionPriceResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetSubscriptionPriceResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetSubscriptionPriceResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetSubscriptionPriceResponseBodyDataModuleDetailsModuleDetail extends TeaModel {
        @NameInMap("CostAfterDiscount")
        public Float costAfterDiscount;

        @NameInMap("InvoiceDiscount")
        public Float invoiceDiscount;

        @NameInMap("ModuleCode")
        public String moduleCode;

        @NameInMap("OriginalCost")
        public Float originalCost;

        @NameInMap("UnitPrice")
        public Float unitPrice;

        public static GetSubscriptionPriceResponseBodyDataModuleDetailsModuleDetail build(java.util.Map<String, ?> map) throws Exception {
            GetSubscriptionPriceResponseBodyDataModuleDetailsModuleDetail self = new GetSubscriptionPriceResponseBodyDataModuleDetailsModuleDetail();
            return TeaModel.build(map, self);
        }

        public GetSubscriptionPriceResponseBodyDataModuleDetailsModuleDetail setCostAfterDiscount(Float costAfterDiscount) {
            this.costAfterDiscount = costAfterDiscount;
            return this;
        }
        public Float getCostAfterDiscount() {
            return this.costAfterDiscount;
        }

        public GetSubscriptionPriceResponseBodyDataModuleDetailsModuleDetail setInvoiceDiscount(Float invoiceDiscount) {
            this.invoiceDiscount = invoiceDiscount;
            return this;
        }
        public Float getInvoiceDiscount() {
            return this.invoiceDiscount;
        }

        public GetSubscriptionPriceResponseBodyDataModuleDetailsModuleDetail setModuleCode(String moduleCode) {
            this.moduleCode = moduleCode;
            return this;
        }
        public String getModuleCode() {
            return this.moduleCode;
        }

        public GetSubscriptionPriceResponseBodyDataModuleDetailsModuleDetail setOriginalCost(Float originalCost) {
            this.originalCost = originalCost;
            return this;
        }
        public Float getOriginalCost() {
            return this.originalCost;
        }

        public GetSubscriptionPriceResponseBodyDataModuleDetailsModuleDetail setUnitPrice(Float unitPrice) {
            this.unitPrice = unitPrice;
            return this;
        }
        public Float getUnitPrice() {
            return this.unitPrice;
        }

    }

    public static class GetSubscriptionPriceResponseBodyDataModuleDetails extends TeaModel {
        @NameInMap("ModuleDetail")
        public java.util.List<GetSubscriptionPriceResponseBodyDataModuleDetailsModuleDetail> moduleDetail;

        public static GetSubscriptionPriceResponseBodyDataModuleDetails build(java.util.Map<String, ?> map) throws Exception {
            GetSubscriptionPriceResponseBodyDataModuleDetails self = new GetSubscriptionPriceResponseBodyDataModuleDetails();
            return TeaModel.build(map, self);
        }

        public GetSubscriptionPriceResponseBodyDataModuleDetails setModuleDetail(java.util.List<GetSubscriptionPriceResponseBodyDataModuleDetailsModuleDetail> moduleDetail) {
            this.moduleDetail = moduleDetail;
            return this;
        }
        public java.util.List<GetSubscriptionPriceResponseBodyDataModuleDetailsModuleDetail> getModuleDetail() {
            return this.moduleDetail;
        }

    }

    public static class GetSubscriptionPriceResponseBodyDataPaymentScheme extends TeaModel {
        /**
         * <p>The payable amount for this order. Unit: cents.</p>
         * 
         * <strong>example:</strong>
         * <p>35092</p>
         */
        @NameInMap("OrderDownPaymentFee")
        public String orderDownPaymentFee;

        /**
         * <p>The payable amount in the settlement currency for this order. Unit: cents.</p>
         * 
         * <strong>example:</strong>
         * <p>35092</p>
         */
        @NameInMap("OrderDownPaymentSettleFee")
        public String orderDownPaymentSettleFee;

        /**
         * <p>The total payable amount for the order, including the prepayment and installment parts. Unit: cents.</p>
         * 
         * <strong>example:</strong>
         * <p>70184</p>
         */
        @NameInMap("OrderTotalFee")
        public String orderTotalFee;

        /**
         * <p>The total payable amount in the settlement currency for the order, including the prepayment and installment parts. Unit: cents.</p>
         * 
         * <strong>example:</strong>
         * <p>70184</p>
         */
        @NameInMap("OrderTotalSettleFee")
        public String orderTotalSettleFee;

        /**
         * <p>The fixed-fee installment type. Valid values:</p>
         * <ul>
         * <li>PAYMENT_NORMAL: non-fixed-fee installment products.</li>
         * <li>PAYMENT_PHASED: fixed-fee installment products.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>PAYMENT_NORMAL</p>
         */
        @NameInMap("PaymentType")
        public String paymentType;

        public static GetSubscriptionPriceResponseBodyDataPaymentScheme build(java.util.Map<String, ?> map) throws Exception {
            GetSubscriptionPriceResponseBodyDataPaymentScheme self = new GetSubscriptionPriceResponseBodyDataPaymentScheme();
            return TeaModel.build(map, self);
        }

        public GetSubscriptionPriceResponseBodyDataPaymentScheme setOrderDownPaymentFee(String orderDownPaymentFee) {
            this.orderDownPaymentFee = orderDownPaymentFee;
            return this;
        }
        public String getOrderDownPaymentFee() {
            return this.orderDownPaymentFee;
        }

        public GetSubscriptionPriceResponseBodyDataPaymentScheme setOrderDownPaymentSettleFee(String orderDownPaymentSettleFee) {
            this.orderDownPaymentSettleFee = orderDownPaymentSettleFee;
            return this;
        }
        public String getOrderDownPaymentSettleFee() {
            return this.orderDownPaymentSettleFee;
        }

        public GetSubscriptionPriceResponseBodyDataPaymentScheme setOrderTotalFee(String orderTotalFee) {
            this.orderTotalFee = orderTotalFee;
            return this;
        }
        public String getOrderTotalFee() {
            return this.orderTotalFee;
        }

        public GetSubscriptionPriceResponseBodyDataPaymentScheme setOrderTotalSettleFee(String orderTotalSettleFee) {
            this.orderTotalSettleFee = orderTotalSettleFee;
            return this;
        }
        public String getOrderTotalSettleFee() {
            return this.orderTotalSettleFee;
        }

        public GetSubscriptionPriceResponseBodyDataPaymentScheme setPaymentType(String paymentType) {
            this.paymentType = paymentType;
            return this;
        }
        public String getPaymentType() {
            return this.paymentType;
        }

    }

    public static class GetSubscriptionPriceResponseBodyDataPromotionDetailsPromotionDetail extends TeaModel {
        @NameInMap("PromotionDesc")
        public String promotionDesc;

        @NameInMap("PromotionId")
        public Long promotionId;

        @NameInMap("PromotionName")
        public String promotionName;

        public static GetSubscriptionPriceResponseBodyDataPromotionDetailsPromotionDetail build(java.util.Map<String, ?> map) throws Exception {
            GetSubscriptionPriceResponseBodyDataPromotionDetailsPromotionDetail self = new GetSubscriptionPriceResponseBodyDataPromotionDetailsPromotionDetail();
            return TeaModel.build(map, self);
        }

        public GetSubscriptionPriceResponseBodyDataPromotionDetailsPromotionDetail setPromotionDesc(String promotionDesc) {
            this.promotionDesc = promotionDesc;
            return this;
        }
        public String getPromotionDesc() {
            return this.promotionDesc;
        }

        public GetSubscriptionPriceResponseBodyDataPromotionDetailsPromotionDetail setPromotionId(Long promotionId) {
            this.promotionId = promotionId;
            return this;
        }
        public Long getPromotionId() {
            return this.promotionId;
        }

        public GetSubscriptionPriceResponseBodyDataPromotionDetailsPromotionDetail setPromotionName(String promotionName) {
            this.promotionName = promotionName;
            return this;
        }
        public String getPromotionName() {
            return this.promotionName;
        }

    }

    public static class GetSubscriptionPriceResponseBodyDataPromotionDetails extends TeaModel {
        @NameInMap("PromotionDetail")
        public java.util.List<GetSubscriptionPriceResponseBodyDataPromotionDetailsPromotionDetail> promotionDetail;

        public static GetSubscriptionPriceResponseBodyDataPromotionDetails build(java.util.Map<String, ?> map) throws Exception {
            GetSubscriptionPriceResponseBodyDataPromotionDetails self = new GetSubscriptionPriceResponseBodyDataPromotionDetails();
            return TeaModel.build(map, self);
        }

        public GetSubscriptionPriceResponseBodyDataPromotionDetails setPromotionDetail(java.util.List<GetSubscriptionPriceResponseBodyDataPromotionDetailsPromotionDetail> promotionDetail) {
            this.promotionDetail = promotionDetail;
            return this;
        }
        public java.util.List<GetSubscriptionPriceResponseBodyDataPromotionDetailsPromotionDetail> getPromotionDetail() {
            return this.promotionDetail;
        }

    }

    public static class GetSubscriptionPriceResponseBodyData extends TeaModel {
        /**
         * <p>The currency. Valid values:</p>
         * <ul>
         * <li>CNY: Chinese yuan.</li>
         * <li>USD: US dollar.</li>
         * <li>JPY: Japanese yen.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>CNY</p>
         */
        @NameInMap("Currency")
        public String currency;

        /**
         * <p>The discount amount.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("DiscountPrice")
        public Float discountPrice;

        @NameInMap("ModuleDetails")
        public GetSubscriptionPriceResponseBodyDataModuleDetails moduleDetails;

        /**
         * <p>The original price.</p>
         * 
         * <strong>example:</strong>
         * <p>900</p>
         */
        @NameInMap("OriginalPrice")
        public Float originalPrice;

        /**
         * <p>The fixed-fee installment parameters.</p>
         */
        @NameInMap("PaymentScheme")
        public GetSubscriptionPriceResponseBodyDataPaymentScheme paymentScheme;

        @NameInMap("PromotionDetails")
        public GetSubscriptionPriceResponseBodyDataPromotionDetails promotionDetails;

        /**
         * <p>The quantity.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Quantity")
        public Integer quantity;

        /**
         * <p>The discounted price.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("TradePrice")
        public Float tradePrice;

        public static GetSubscriptionPriceResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetSubscriptionPriceResponseBodyData self = new GetSubscriptionPriceResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetSubscriptionPriceResponseBodyData setCurrency(String currency) {
            this.currency = currency;
            return this;
        }
        public String getCurrency() {
            return this.currency;
        }

        public GetSubscriptionPriceResponseBodyData setDiscountPrice(Float discountPrice) {
            this.discountPrice = discountPrice;
            return this;
        }
        public Float getDiscountPrice() {
            return this.discountPrice;
        }

        public GetSubscriptionPriceResponseBodyData setModuleDetails(GetSubscriptionPriceResponseBodyDataModuleDetails moduleDetails) {
            this.moduleDetails = moduleDetails;
            return this;
        }
        public GetSubscriptionPriceResponseBodyDataModuleDetails getModuleDetails() {
            return this.moduleDetails;
        }

        public GetSubscriptionPriceResponseBodyData setOriginalPrice(Float originalPrice) {
            this.originalPrice = originalPrice;
            return this;
        }
        public Float getOriginalPrice() {
            return this.originalPrice;
        }

        public GetSubscriptionPriceResponseBodyData setPaymentScheme(GetSubscriptionPriceResponseBodyDataPaymentScheme paymentScheme) {
            this.paymentScheme = paymentScheme;
            return this;
        }
        public GetSubscriptionPriceResponseBodyDataPaymentScheme getPaymentScheme() {
            return this.paymentScheme;
        }

        public GetSubscriptionPriceResponseBodyData setPromotionDetails(GetSubscriptionPriceResponseBodyDataPromotionDetails promotionDetails) {
            this.promotionDetails = promotionDetails;
            return this;
        }
        public GetSubscriptionPriceResponseBodyDataPromotionDetails getPromotionDetails() {
            return this.promotionDetails;
        }

        public GetSubscriptionPriceResponseBodyData setQuantity(Integer quantity) {
            this.quantity = quantity;
            return this;
        }
        public Integer getQuantity() {
            return this.quantity;
        }

        public GetSubscriptionPriceResponseBodyData setTradePrice(Float tradePrice) {
            this.tradePrice = tradePrice;
            return this;
        }
        public Float getTradePrice() {
            return this.tradePrice;
        }

    }

}
