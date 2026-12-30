// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.milvus20231012.models;

import com.aliyun.tea.*;

public class PriceInfo extends TeaModel {
    @NameInMap("currency")
    public String currency;

    @NameInMap("discountAmount")
    public String discountAmount;

    /**
     * <strong>example:</strong>
     * <p>52</p>
     */
    @NameInMap("maxCu")
    public Integer maxCu;

    /**
     * <strong>example:</strong>
     * <p>0.0000</p>
     */
    @NameInMap("maxDiscountAmount")
    public String maxDiscountAmount;

    /**
     * <strong>example:</strong>
     * <p>17.0144</p>
     */
    @NameInMap("maxOriginalAmount")
    public String maxOriginalAmount;

    @NameInMap("maxPriceModules")
    public java.util.List<PriceInfoMaxPriceModules> maxPriceModules;

    /**
     * <strong>example:</strong>
     * <p>0.0000</p>
     */
    @NameInMap("maxTaxAmount")
    public String maxTaxAmount;

    /**
     * <strong>example:</strong>
     * <p>17.0144</p>
     */
    @NameInMap("maxTradeAmount")
    public String maxTradeAmount;

    /**
     * <strong>example:</strong>
     * <p>24</p>
     */
    @NameInMap("minCu")
    public Integer minCu;

    @NameInMap("optionalPromotions")
    public java.util.List<PromotionInfo> optionalPromotions;

    @NameInMap("originalAmount")
    public String originalAmount;

    @NameInMap("priceModules")
    public java.util.List<PriceInfoPriceModules> priceModules;

    /**
     * <p>自动询价返回 UPGRADE、DOWNGRADE、MIXED、EQUAL_PRICE 或 NO_CHANGE。混合升降需拆分提交。</p>
     * 
     * <strong>example:</strong>
     * <p>UPGRADE</p>
     */
    @NameInMap("resizeDirection")
    public String resizeDirection;

    /**
     * <p>按组件或计费项返回方向，例如 query 表示 Query Node。</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;query&quot;:&quot;UPGRADE&quot;}</p>
     */
    @NameInMap("resizeItems")
    public java.util.Map<String, String> resizeItems;

    /**
     * <p>仅在自动询价可提交时返回。提交相同变配方案时传给 UpdateInstance。</p>
     * 
     * <strong>example:</strong>
     * <p>68ae2188-35ca-44a5-8a08-1caecf789d31</p>
     */
    @NameInMap("resizePreviewId")
    public String resizePreviewId;

    @NameInMap("rules")
    public java.util.List<PriceInfoRules> rules;

    @NameInMap("taxAmount")
    public String taxAmount;

    @NameInMap("tradeAmount")
    public String tradeAmount;

    public static PriceInfo build(java.util.Map<String, ?> map) throws Exception {
        PriceInfo self = new PriceInfo();
        return TeaModel.build(map, self);
    }

    public PriceInfo setCurrency(String currency) {
        this.currency = currency;
        return this;
    }
    public String getCurrency() {
        return this.currency;
    }

    public PriceInfo setDiscountAmount(String discountAmount) {
        this.discountAmount = discountAmount;
        return this;
    }
    public String getDiscountAmount() {
        return this.discountAmount;
    }

    public PriceInfo setMaxCu(Integer maxCu) {
        this.maxCu = maxCu;
        return this;
    }
    public Integer getMaxCu() {
        return this.maxCu;
    }

    public PriceInfo setMaxDiscountAmount(String maxDiscountAmount) {
        this.maxDiscountAmount = maxDiscountAmount;
        return this;
    }
    public String getMaxDiscountAmount() {
        return this.maxDiscountAmount;
    }

    public PriceInfo setMaxOriginalAmount(String maxOriginalAmount) {
        this.maxOriginalAmount = maxOriginalAmount;
        return this;
    }
    public String getMaxOriginalAmount() {
        return this.maxOriginalAmount;
    }

    public PriceInfo setMaxPriceModules(java.util.List<PriceInfoMaxPriceModules> maxPriceModules) {
        this.maxPriceModules = maxPriceModules;
        return this;
    }
    public java.util.List<PriceInfoMaxPriceModules> getMaxPriceModules() {
        return this.maxPriceModules;
    }

    public PriceInfo setMaxTaxAmount(String maxTaxAmount) {
        this.maxTaxAmount = maxTaxAmount;
        return this;
    }
    public String getMaxTaxAmount() {
        return this.maxTaxAmount;
    }

    public PriceInfo setMaxTradeAmount(String maxTradeAmount) {
        this.maxTradeAmount = maxTradeAmount;
        return this;
    }
    public String getMaxTradeAmount() {
        return this.maxTradeAmount;
    }

    public PriceInfo setMinCu(Integer minCu) {
        this.minCu = minCu;
        return this;
    }
    public Integer getMinCu() {
        return this.minCu;
    }

    public PriceInfo setOptionalPromotions(java.util.List<PromotionInfo> optionalPromotions) {
        this.optionalPromotions = optionalPromotions;
        return this;
    }
    public java.util.List<PromotionInfo> getOptionalPromotions() {
        return this.optionalPromotions;
    }

    public PriceInfo setOriginalAmount(String originalAmount) {
        this.originalAmount = originalAmount;
        return this;
    }
    public String getOriginalAmount() {
        return this.originalAmount;
    }

    public PriceInfo setPriceModules(java.util.List<PriceInfoPriceModules> priceModules) {
        this.priceModules = priceModules;
        return this;
    }
    public java.util.List<PriceInfoPriceModules> getPriceModules() {
        return this.priceModules;
    }

    public PriceInfo setResizeDirection(String resizeDirection) {
        this.resizeDirection = resizeDirection;
        return this;
    }
    public String getResizeDirection() {
        return this.resizeDirection;
    }

    public PriceInfo setResizeItems(java.util.Map<String, String> resizeItems) {
        this.resizeItems = resizeItems;
        return this;
    }
    public java.util.Map<String, String> getResizeItems() {
        return this.resizeItems;
    }

    public PriceInfo setResizePreviewId(String resizePreviewId) {
        this.resizePreviewId = resizePreviewId;
        return this;
    }
    public String getResizePreviewId() {
        return this.resizePreviewId;
    }

    public PriceInfo setRules(java.util.List<PriceInfoRules> rules) {
        this.rules = rules;
        return this;
    }
    public java.util.List<PriceInfoRules> getRules() {
        return this.rules;
    }

    public PriceInfo setTaxAmount(String taxAmount) {
        this.taxAmount = taxAmount;
        return this;
    }
    public String getTaxAmount() {
        return this.taxAmount;
    }

    public PriceInfo setTradeAmount(String tradeAmount) {
        this.tradeAmount = tradeAmount;
        return this;
    }
    public String getTradeAmount() {
        return this.tradeAmount;
    }

    public static class PriceInfoMaxPriceModules extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>17.0144</p>
         */
        @NameInMap("originalAmount")
        public String originalAmount;

        /**
         * <strong>example:</strong>
         * <p>compute</p>
         */
        @NameInMap("type")
        public String type;

        public static PriceInfoMaxPriceModules build(java.util.Map<String, ?> map) throws Exception {
            PriceInfoMaxPriceModules self = new PriceInfoMaxPriceModules();
            return TeaModel.build(map, self);
        }

        public PriceInfoMaxPriceModules setOriginalAmount(String originalAmount) {
            this.originalAmount = originalAmount;
            return this;
        }
        public String getOriginalAmount() {
            return this.originalAmount;
        }

        public PriceInfoMaxPriceModules setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class PriceInfoPriceModules extends TeaModel {
        @NameInMap("originalAmount")
        public String originalAmount;

        @NameInMap("type")
        public String type;

        public static PriceInfoPriceModules build(java.util.Map<String, ?> map) throws Exception {
            PriceInfoPriceModules self = new PriceInfoPriceModules();
            return TeaModel.build(map, self);
        }

        public PriceInfoPriceModules setOriginalAmount(String originalAmount) {
            this.originalAmount = originalAmount;
            return this;
        }
        public String getOriginalAmount() {
            return this.originalAmount;
        }

        public PriceInfoPriceModules setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class PriceInfoRules extends TeaModel {
        @NameInMap("amount")
        public String amount;

        @NameInMap("name")
        public String name;

        @NameInMap("ruleId")
        public String ruleId;

        public static PriceInfoRules build(java.util.Map<String, ?> map) throws Exception {
            PriceInfoRules self = new PriceInfoRules();
            return TeaModel.build(map, self);
        }

        public PriceInfoRules setAmount(String amount) {
            this.amount = amount;
            return this;
        }
        public String getAmount() {
            return this.amount;
        }

        public PriceInfoRules setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public PriceInfoRules setRuleId(String ruleId) {
            this.ruleId = ruleId;
            return this;
        }
        public String getRuleId() {
            return this.ruleId;
        }

    }

}
