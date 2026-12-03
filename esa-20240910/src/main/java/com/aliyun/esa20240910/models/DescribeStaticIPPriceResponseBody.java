// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class DescribeStaticIPPriceResponseBody extends TeaModel {
    /**
     * <p>The pricing information.</p>
     */
    @NameInMap("PriceModel")
    public DescribeStaticIPPriceResponseBodyPriceModel priceModel;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>EEEBE525-F576-1196-8DAF-2D70CA3F4D2F</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DescribeStaticIPPriceResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeStaticIPPriceResponseBody self = new DescribeStaticIPPriceResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeStaticIPPriceResponseBody setPriceModel(DescribeStaticIPPriceResponseBodyPriceModel priceModel) {
        this.priceModel = priceModel;
        return this;
    }
    public DescribeStaticIPPriceResponseBodyPriceModel getPriceModel() {
        return this.priceModel;
    }

    public DescribeStaticIPPriceResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class DescribeStaticIPPriceResponseBodyPriceModelRuleRuleList extends TeaModel {
        @NameInMap("Name")
        public String name;

        @NameInMap("RuleDescId")
        public Long ruleDescId;

        public static DescribeStaticIPPriceResponseBodyPriceModelRuleRuleList build(java.util.Map<String, ?> map) throws Exception {
            DescribeStaticIPPriceResponseBodyPriceModelRuleRuleList self = new DescribeStaticIPPriceResponseBodyPriceModelRuleRuleList();
            return TeaModel.build(map, self);
        }

        public DescribeStaticIPPriceResponseBodyPriceModelRuleRuleList setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public DescribeStaticIPPriceResponseBodyPriceModelRuleRuleList setRuleDescId(Long ruleDescId) {
            this.ruleDescId = ruleDescId;
            return this;
        }
        public Long getRuleDescId() {
            return this.ruleDescId;
        }

    }

    public static class DescribeStaticIPPriceResponseBodyPriceModelRule extends TeaModel {
        @NameInMap("RuleList")
        public java.util.List<DescribeStaticIPPriceResponseBodyPriceModelRuleRuleList> ruleList;

        public static DescribeStaticIPPriceResponseBodyPriceModelRule build(java.util.Map<String, ?> map) throws Exception {
            DescribeStaticIPPriceResponseBodyPriceModelRule self = new DescribeStaticIPPriceResponseBodyPriceModelRule();
            return TeaModel.build(map, self);
        }

        public DescribeStaticIPPriceResponseBodyPriceModelRule setRuleList(java.util.List<DescribeStaticIPPriceResponseBodyPriceModelRuleRuleList> ruleList) {
            this.ruleList = ruleList;
            return this;
        }
        public java.util.List<DescribeStaticIPPriceResponseBodyPriceModelRuleRuleList> getRuleList() {
            return this.ruleList;
        }

    }

    public static class DescribeStaticIPPriceResponseBodyPriceModel extends TeaModel {
        /**
         * <p>The currency. Valid values:</p>
         * <ul>
         * <li><p>JPY: Japanese yen</p>
         * </li>
         * <li><p>USD: US dollar</p>
         * </li>
         * <li><p>CNY: Chinese yuan</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>CNY</p>
         */
        @NameInMap("Currency")
        public String currency;

        /**
         * <p>The discount amount of the order.</p>
         * 
         * <strong>example:</strong>
         * <p>40</p>
         */
        @NameInMap("DiscountPrice")
        public Float discountPrice;

        /**
         * <p>The final price of the order, which is the actual transaction price.</p>
         * 
         * <strong>example:</strong>
         * <p>60</p>
         */
        @NameInMap("Price")
        public Float price;

        @NameInMap("Rule")
        public DescribeStaticIPPriceResponseBodyPriceModelRule rule;

        /**
         * <p>The original price of the order, which is equal to the actual transaction price plus the discount amount.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("TotalPrice")
        public Float totalPrice;

        public static DescribeStaticIPPriceResponseBodyPriceModel build(java.util.Map<String, ?> map) throws Exception {
            DescribeStaticIPPriceResponseBodyPriceModel self = new DescribeStaticIPPriceResponseBodyPriceModel();
            return TeaModel.build(map, self);
        }

        public DescribeStaticIPPriceResponseBodyPriceModel setCurrency(String currency) {
            this.currency = currency;
            return this;
        }
        public String getCurrency() {
            return this.currency;
        }

        public DescribeStaticIPPriceResponseBodyPriceModel setDiscountPrice(Float discountPrice) {
            this.discountPrice = discountPrice;
            return this;
        }
        public Float getDiscountPrice() {
            return this.discountPrice;
        }

        public DescribeStaticIPPriceResponseBodyPriceModel setPrice(Float price) {
            this.price = price;
            return this;
        }
        public Float getPrice() {
            return this.price;
        }

        public DescribeStaticIPPriceResponseBodyPriceModel setRule(DescribeStaticIPPriceResponseBodyPriceModelRule rule) {
            this.rule = rule;
            return this;
        }
        public DescribeStaticIPPriceResponseBodyPriceModelRule getRule() {
            return this.rule;
        }

        public DescribeStaticIPPriceResponseBodyPriceModel setTotalPrice(Float totalPrice) {
            this.totalPrice = totalPrice;
            return this;
        }
        public Float getTotalPrice() {
            return this.totalPrice;
        }

    }

}
