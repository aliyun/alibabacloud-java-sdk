// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.polardb20170801.models;

import com.aliyun.tea.*;

public class ResizeAIDBClusterModelResponseBody extends TeaModel {
    /**
     * <p>The current measured capacity of the instance. This parameter is returned only when DryRun is set to true.</p>
     * 
     * <strong>example:</strong>
     * <p>8000</p>
     */
    @NameInMap("CurrentCapacity")
    public Long currentCapacity;

    /**
     * <p>The ID of the PolarDB AI 3.0 logical instance.</p>
     * 
     * <strong>example:</strong>
     * <p>pm-2ze4x2mwo81knj08a</p>
     */
    @NameInMap("DBClusterId")
    public String DBClusterId;

    /**
     * <p>Indicates whether the current request performs a capacity trial run only.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("DryRun")
    public Boolean dryRun;

    /**
     * <p>The total planned capacity. This parameter may be returned for both trial runs and formal submissions. A null value indicates that planning is unavailable.</p>
     * 
     * <strong>example:</strong>
     * <p>12500</p>
     */
    @NameInMap("PlannedCapacity")
    public Long plannedCapacity;

    /**
     * <p>The capacity that can be directly borrowed from the resource pool without reshaping. This parameter is returned only when DryRun is set to true.</p>
     * 
     * <strong>example:</strong>
     * <p>3000</p>
     */
    @NameInMap("PoolHitCapacity")
    public Long poolHitCapacity;

    /**
     * <p>The direct hit ratio of the resource pool. Valid values: 0 to 1. This parameter is returned only when DryRun is set to true.</p>
     * 
     * <strong>example:</strong>
     * <p>0.75</p>
     */
    @NameInMap("PoolHitRatio")
    public Double poolHitRatio;

    /**
     * <p>The monthly pricing preview for the current and planned capacities. This parameter is returned only when DryRun is set to true and a reliable quote is available.</p>
     */
    @NameInMap("PricingPreview")
    public ResizeAIDBClusterModelResponseBodyPricingPreview pricingPreview;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>3AA6E0E4-1234-5678-90AB-1234567890AB</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The positive difference between the target capacity and the current capacity. This parameter is returned only when DryRun is set to true.</p>
     * 
     * <strong>example:</strong>
     * <p>4000</p>
     */
    @NameInMap("RequiredDelta")
    public Long requiredDelta;

    /**
     * <p>The target total capacity.</p>
     * 
     * <strong>example:</strong>
     * <p>12000</p>
     */
    @NameInMap("TargetCapacity")
    public Long targetCapacity;

    public static ResizeAIDBClusterModelResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ResizeAIDBClusterModelResponseBody self = new ResizeAIDBClusterModelResponseBody();
        return TeaModel.build(map, self);
    }

    public ResizeAIDBClusterModelResponseBody setCurrentCapacity(Long currentCapacity) {
        this.currentCapacity = currentCapacity;
        return this;
    }
    public Long getCurrentCapacity() {
        return this.currentCapacity;
    }

    public ResizeAIDBClusterModelResponseBody setDBClusterId(String DBClusterId) {
        this.DBClusterId = DBClusterId;
        return this;
    }
    public String getDBClusterId() {
        return this.DBClusterId;
    }

    public ResizeAIDBClusterModelResponseBody setDryRun(Boolean dryRun) {
        this.dryRun = dryRun;
        return this;
    }
    public Boolean getDryRun() {
        return this.dryRun;
    }

    public ResizeAIDBClusterModelResponseBody setPlannedCapacity(Long plannedCapacity) {
        this.plannedCapacity = plannedCapacity;
        return this;
    }
    public Long getPlannedCapacity() {
        return this.plannedCapacity;
    }

    public ResizeAIDBClusterModelResponseBody setPoolHitCapacity(Long poolHitCapacity) {
        this.poolHitCapacity = poolHitCapacity;
        return this;
    }
    public Long getPoolHitCapacity() {
        return this.poolHitCapacity;
    }

    public ResizeAIDBClusterModelResponseBody setPoolHitRatio(Double poolHitRatio) {
        this.poolHitRatio = poolHitRatio;
        return this;
    }
    public Double getPoolHitRatio() {
        return this.poolHitRatio;
    }

    public ResizeAIDBClusterModelResponseBody setPricingPreview(ResizeAIDBClusterModelResponseBodyPricingPreview pricingPreview) {
        this.pricingPreview = pricingPreview;
        return this;
    }
    public ResizeAIDBClusterModelResponseBodyPricingPreview getPricingPreview() {
        return this.pricingPreview;
    }

    public ResizeAIDBClusterModelResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ResizeAIDBClusterModelResponseBody setRequiredDelta(Long requiredDelta) {
        this.requiredDelta = requiredDelta;
        return this;
    }
    public Long getRequiredDelta() {
        return this.requiredDelta;
    }

    public ResizeAIDBClusterModelResponseBody setTargetCapacity(Long targetCapacity) {
        this.targetCapacity = targetCapacity;
        return this;
    }
    public Long getTargetCapacity() {
        return this.targetCapacity;
    }

    public static class ResizeAIDBClusterModelResponseBodyPricingPreview extends TeaModel {
        /**
         * <p>The currency of the quote.</p>
         * 
         * <strong>example:</strong>
         * <p>CNY</p>
         */
        @NameInMap("Currency")
        public String currency;

        /**
         * <p>The discounted monthly price for the current capacity, in CNY.</p>
         * 
         * <strong>example:</strong>
         * <p>20700.00</p>
         */
        @NameInMap("CurrentPrice")
        public String currentPrice;

        /**
         * <p>The discounted monthly price for the planned capacity, in CNY.</p>
         * 
         * <strong>example:</strong>
         * <p>20700.00</p>
         */
        @NameInMap("PlannedPrice")
        public String plannedPrice;

        /**
         * <p>The pricing cycle.</p>
         * 
         * <strong>example:</strong>
         * <p>month</p>
         */
        @NameInMap("PricingCycle")
        public String pricingCycle;

        public static ResizeAIDBClusterModelResponseBodyPricingPreview build(java.util.Map<String, ?> map) throws Exception {
            ResizeAIDBClusterModelResponseBodyPricingPreview self = new ResizeAIDBClusterModelResponseBodyPricingPreview();
            return TeaModel.build(map, self);
        }

        public ResizeAIDBClusterModelResponseBodyPricingPreview setCurrency(String currency) {
            this.currency = currency;
            return this;
        }
        public String getCurrency() {
            return this.currency;
        }

        public ResizeAIDBClusterModelResponseBodyPricingPreview setCurrentPrice(String currentPrice) {
            this.currentPrice = currentPrice;
            return this;
        }
        public String getCurrentPrice() {
            return this.currentPrice;
        }

        public ResizeAIDBClusterModelResponseBodyPricingPreview setPlannedPrice(String plannedPrice) {
            this.plannedPrice = plannedPrice;
            return this;
        }
        public String getPlannedPrice() {
            return this.plannedPrice;
        }

        public ResizeAIDBClusterModelResponseBodyPricingPreview setPricingCycle(String pricingCycle) {
            this.pricingCycle = pricingCycle;
            return this;
        }
        public String getPricingCycle() {
            return this.pricingCycle;
        }

    }

}
