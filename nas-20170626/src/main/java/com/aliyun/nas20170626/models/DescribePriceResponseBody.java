// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.nas20170626.models;

import com.aliyun.tea.*;

public class DescribePriceResponseBody extends TeaModel {
    /**
     * <p>The pricing information, including the order price, commodity details, and discount rules.</p>
     */
    @NameInMap("Price")
    public DescribePriceResponseBodyPrice price;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>D4E5F6A7-B8C9-0123-DEFA-234567890123</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DescribePriceResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribePriceResponseBody self = new DescribePriceResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribePriceResponseBody setPrice(DescribePriceResponseBodyPrice price) {
        this.price = price;
        return this;
    }
    public DescribePriceResponseBodyPrice getPrice() {
        return this.price;
    }

    public DescribePriceResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class DescribePriceResponseBodyPriceOrderOrderLinesOrderLinesModuleInstanceModuleInstance extends TeaModel {
        @NameInMap("DiscountFee")
        public Double discountFee;

        @NameInMap("FinalUnitFee")
        public String finalUnitFee;

        @NameInMap("ModuleCode")
        public String moduleCode;

        @NameInMap("ModuleName")
        public String moduleName;

        @NameInMap("OriginUnitFee")
        public String originUnitFee;

        @NameInMap("PayFee")
        public Double payFee;

        @NameInMap("PriceUnit")
        public String priceUnit;

        @NameInMap("TotalProductFee")
        public Double totalProductFee;

        public static DescribePriceResponseBodyPriceOrderOrderLinesOrderLinesModuleInstanceModuleInstance build(java.util.Map<String, ?> map) throws Exception {
            DescribePriceResponseBodyPriceOrderOrderLinesOrderLinesModuleInstanceModuleInstance self = new DescribePriceResponseBodyPriceOrderOrderLinesOrderLinesModuleInstanceModuleInstance();
            return TeaModel.build(map, self);
        }

        public DescribePriceResponseBodyPriceOrderOrderLinesOrderLinesModuleInstanceModuleInstance setDiscountFee(Double discountFee) {
            this.discountFee = discountFee;
            return this;
        }
        public Double getDiscountFee() {
            return this.discountFee;
        }

        public DescribePriceResponseBodyPriceOrderOrderLinesOrderLinesModuleInstanceModuleInstance setFinalUnitFee(String finalUnitFee) {
            this.finalUnitFee = finalUnitFee;
            return this;
        }
        public String getFinalUnitFee() {
            return this.finalUnitFee;
        }

        public DescribePriceResponseBodyPriceOrderOrderLinesOrderLinesModuleInstanceModuleInstance setModuleCode(String moduleCode) {
            this.moduleCode = moduleCode;
            return this;
        }
        public String getModuleCode() {
            return this.moduleCode;
        }

        public DescribePriceResponseBodyPriceOrderOrderLinesOrderLinesModuleInstanceModuleInstance setModuleName(String moduleName) {
            this.moduleName = moduleName;
            return this;
        }
        public String getModuleName() {
            return this.moduleName;
        }

        public DescribePriceResponseBodyPriceOrderOrderLinesOrderLinesModuleInstanceModuleInstance setOriginUnitFee(String originUnitFee) {
            this.originUnitFee = originUnitFee;
            return this;
        }
        public String getOriginUnitFee() {
            return this.originUnitFee;
        }

        public DescribePriceResponseBodyPriceOrderOrderLinesOrderLinesModuleInstanceModuleInstance setPayFee(Double payFee) {
            this.payFee = payFee;
            return this;
        }
        public Double getPayFee() {
            return this.payFee;
        }

        public DescribePriceResponseBodyPriceOrderOrderLinesOrderLinesModuleInstanceModuleInstance setPriceUnit(String priceUnit) {
            this.priceUnit = priceUnit;
            return this;
        }
        public String getPriceUnit() {
            return this.priceUnit;
        }

        public DescribePriceResponseBodyPriceOrderOrderLinesOrderLinesModuleInstanceModuleInstance setTotalProductFee(Double totalProductFee) {
            this.totalProductFee = totalProductFee;
            return this;
        }
        public Double getTotalProductFee() {
            return this.totalProductFee;
        }

    }

    public static class DescribePriceResponseBodyPriceOrderOrderLinesOrderLinesModuleInstance extends TeaModel {
        @NameInMap("ModuleInstance")
        public java.util.List<DescribePriceResponseBodyPriceOrderOrderLinesOrderLinesModuleInstanceModuleInstance> moduleInstance;

        public static DescribePriceResponseBodyPriceOrderOrderLinesOrderLinesModuleInstance build(java.util.Map<String, ?> map) throws Exception {
            DescribePriceResponseBodyPriceOrderOrderLinesOrderLinesModuleInstance self = new DescribePriceResponseBodyPriceOrderOrderLinesOrderLinesModuleInstance();
            return TeaModel.build(map, self);
        }

        public DescribePriceResponseBodyPriceOrderOrderLinesOrderLinesModuleInstance setModuleInstance(java.util.List<DescribePriceResponseBodyPriceOrderOrderLinesOrderLinesModuleInstanceModuleInstance> moduleInstance) {
            this.moduleInstance = moduleInstance;
            return this;
        }
        public java.util.List<DescribePriceResponseBodyPriceOrderOrderLinesOrderLinesModuleInstanceModuleInstance> getModuleInstance() {
            return this.moduleInstance;
        }

    }

    public static class DescribePriceResponseBodyPriceOrderOrderLinesOrderLines extends TeaModel {
        @NameInMap("ChargeType")
        public String chargeType;

        @NameInMap("CommodityCode")
        public String commodityCode;

        @NameInMap("CommodityName")
        public String commodityName;

        @NameInMap("DiscountPrice")
        public Double discountPrice;

        @NameInMap("ModuleInstance")
        public DescribePriceResponseBodyPriceOrderOrderLinesOrderLinesModuleInstance moduleInstance;

        @NameInMap("TotalCostPrice")
        public Double totalCostPrice;

        @NameInMap("TotalPrice")
        public Double totalPrice;

        public static DescribePriceResponseBodyPriceOrderOrderLinesOrderLines build(java.util.Map<String, ?> map) throws Exception {
            DescribePriceResponseBodyPriceOrderOrderLinesOrderLines self = new DescribePriceResponseBodyPriceOrderOrderLinesOrderLines();
            return TeaModel.build(map, self);
        }

        public DescribePriceResponseBodyPriceOrderOrderLinesOrderLines setChargeType(String chargeType) {
            this.chargeType = chargeType;
            return this;
        }
        public String getChargeType() {
            return this.chargeType;
        }

        public DescribePriceResponseBodyPriceOrderOrderLinesOrderLines setCommodityCode(String commodityCode) {
            this.commodityCode = commodityCode;
            return this;
        }
        public String getCommodityCode() {
            return this.commodityCode;
        }

        public DescribePriceResponseBodyPriceOrderOrderLinesOrderLines setCommodityName(String commodityName) {
            this.commodityName = commodityName;
            return this;
        }
        public String getCommodityName() {
            return this.commodityName;
        }

        public DescribePriceResponseBodyPriceOrderOrderLinesOrderLines setDiscountPrice(Double discountPrice) {
            this.discountPrice = discountPrice;
            return this;
        }
        public Double getDiscountPrice() {
            return this.discountPrice;
        }

        public DescribePriceResponseBodyPriceOrderOrderLinesOrderLines setModuleInstance(DescribePriceResponseBodyPriceOrderOrderLinesOrderLinesModuleInstance moduleInstance) {
            this.moduleInstance = moduleInstance;
            return this;
        }
        public DescribePriceResponseBodyPriceOrderOrderLinesOrderLinesModuleInstance getModuleInstance() {
            return this.moduleInstance;
        }

        public DescribePriceResponseBodyPriceOrderOrderLinesOrderLines setTotalCostPrice(Double totalCostPrice) {
            this.totalCostPrice = totalCostPrice;
            return this;
        }
        public Double getTotalCostPrice() {
            return this.totalCostPrice;
        }

        public DescribePriceResponseBodyPriceOrderOrderLinesOrderLines setTotalPrice(Double totalPrice) {
            this.totalPrice = totalPrice;
            return this;
        }
        public Double getTotalPrice() {
            return this.totalPrice;
        }

    }

    public static class DescribePriceResponseBodyPriceOrderOrderLines extends TeaModel {
        @NameInMap("OrderLines")
        public java.util.List<DescribePriceResponseBodyPriceOrderOrderLinesOrderLines> orderLines;

        public static DescribePriceResponseBodyPriceOrderOrderLines build(java.util.Map<String, ?> map) throws Exception {
            DescribePriceResponseBodyPriceOrderOrderLines self = new DescribePriceResponseBodyPriceOrderOrderLines();
            return TeaModel.build(map, self);
        }

        public DescribePriceResponseBodyPriceOrderOrderLines setOrderLines(java.util.List<DescribePriceResponseBodyPriceOrderOrderLinesOrderLines> orderLines) {
            this.orderLines = orderLines;
            return this;
        }
        public java.util.List<DescribePriceResponseBodyPriceOrderOrderLinesOrderLines> getOrderLines() {
            return this.orderLines;
        }

    }

    public static class DescribePriceResponseBodyPriceOrder extends TeaModel {
        /**
         * <p>The currency unit. Valid values:</p>
         * <ul>
         * <li>CNY: Chinese Yuan.</li>
         * <li>USD: US Dollar.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>CNY</p>
         */
        @NameInMap("Currency")
        public String currency;

        @NameInMap("OrderLines")
        public DescribePriceResponseBodyPriceOrderOrderLines orderLines;

        public static DescribePriceResponseBodyPriceOrder build(java.util.Map<String, ?> map) throws Exception {
            DescribePriceResponseBodyPriceOrder self = new DescribePriceResponseBodyPriceOrder();
            return TeaModel.build(map, self);
        }

        public DescribePriceResponseBodyPriceOrder setCurrency(String currency) {
            this.currency = currency;
            return this;
        }
        public String getCurrency() {
            return this.currency;
        }

        public DescribePriceResponseBodyPriceOrder setOrderLines(DescribePriceResponseBodyPriceOrderOrderLines orderLines) {
            this.orderLines = orderLines;
            return this;
        }
        public DescribePriceResponseBodyPriceOrderOrderLines getOrderLines() {
            return this.orderLines;
        }

    }

    public static class DescribePriceResponseBodyPriceRulesRules extends TeaModel {
        @NameInMap("Name")
        public String name;

        @NameInMap("RuleDescId")
        public Long ruleDescId;

        @NameInMap("Title")
        public String title;

        public static DescribePriceResponseBodyPriceRulesRules build(java.util.Map<String, ?> map) throws Exception {
            DescribePriceResponseBodyPriceRulesRules self = new DescribePriceResponseBodyPriceRulesRules();
            return TeaModel.build(map, self);
        }

        public DescribePriceResponseBodyPriceRulesRules setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public DescribePriceResponseBodyPriceRulesRules setRuleDescId(Long ruleDescId) {
            this.ruleDescId = ruleDescId;
            return this;
        }
        public Long getRuleDescId() {
            return this.ruleDescId;
        }

        public DescribePriceResponseBodyPriceRulesRules setTitle(String title) {
            this.title = title;
            return this;
        }
        public String getTitle() {
            return this.title;
        }

    }

    public static class DescribePriceResponseBodyPriceRules extends TeaModel {
        @NameInMap("Rules")
        public java.util.List<DescribePriceResponseBodyPriceRulesRules> rules;

        public static DescribePriceResponseBodyPriceRules build(java.util.Map<String, ?> map) throws Exception {
            DescribePriceResponseBodyPriceRules self = new DescribePriceResponseBodyPriceRules();
            return TeaModel.build(map, self);
        }

        public DescribePriceResponseBodyPriceRules setRules(java.util.List<DescribePriceResponseBodyPriceRulesRules> rules) {
            this.rules = rules;
            return this;
        }
        public java.util.List<DescribePriceResponseBodyPriceRulesRules> getRules() {
            return this.rules;
        }

    }

    public static class DescribePriceResponseBodyPrice extends TeaModel {
        /**
         * <p>The order pricing information.</p>
         */
        @NameInMap("Order")
        public DescribePriceResponseBodyPriceOrder order;

        @NameInMap("Rules")
        public DescribePriceResponseBodyPriceRules rules;

        public static DescribePriceResponseBodyPrice build(java.util.Map<String, ?> map) throws Exception {
            DescribePriceResponseBodyPrice self = new DescribePriceResponseBodyPrice();
            return TeaModel.build(map, self);
        }

        public DescribePriceResponseBodyPrice setOrder(DescribePriceResponseBodyPriceOrder order) {
            this.order = order;
            return this;
        }
        public DescribePriceResponseBodyPriceOrder getOrder() {
            return this.order;
        }

        public DescribePriceResponseBodyPrice setRules(DescribePriceResponseBodyPriceRules rules) {
            this.rules = rules;
            return this;
        }
        public DescribePriceResponseBodyPriceRules getRules() {
            return this.rules;
        }

    }

}
