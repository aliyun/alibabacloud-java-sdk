// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.foasconsole20211028.models;

import com.aliyun.tea.*;

public class BuyLxCommodityRequest extends TeaModel {
    /**
     * <p>The request parameters for purchasing Lingxiao resources.</p>
     */
    @NameInMap("BuyLxCommodityRequest")
    public BuyLxCommodityRequestBuyLxCommodityRequest buyLxCommodityRequest;

    public static BuyLxCommodityRequest build(java.util.Map<String, ?> map) throws Exception {
        BuyLxCommodityRequest self = new BuyLxCommodityRequest();
        return TeaModel.build(map, self);
    }

    public BuyLxCommodityRequest setBuyLxCommodityRequest(BuyLxCommodityRequestBuyLxCommodityRequest buyLxCommodityRequest) {
        this.buyLxCommodityRequest = buyLxCommodityRequest;
        return this;
    }
    public BuyLxCommodityRequestBuyLxCommodityRequest getBuyLxCommodityRequest() {
        return this.buyLxCommodityRequest;
    }

    public static class BuyLxCommodityRequestBuyLxCommodityRequest extends TeaModel {
        /**
         * <p>The commodity name.</p>
         * 
         * <strong>example:</strong>
         * <p>RESOURCE_UDR</p>
         */
        @NameInMap("CommodityName")
        public String commodityName;

        /**
         * <p>The purchase quantity.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("CommodityNum")
        public Integer commodityNum;

        /**
         * <p>The commodity specifications.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("CommoditySpec")
        public String commoditySpec;

        /**
         * <p>The commodity type.</p>
         * 
         * <strong>example:</strong>
         * <p>sc_flinkserverlessudr_dp_cn_20230331141844_0883</p>
         */
        @NameInMap("CommodityType")
        public String commodityType;

        /**
         * <p>The number of cycles.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Duration")
        public Integer duration;

        /**
         * <p>The billing cycle.</p>
         * 
         * <strong>example:</strong>
         * <p>Month</p>
         */
        @NameInMap("PricingCycle")
        public String pricingCycle;

        public static BuyLxCommodityRequestBuyLxCommodityRequest build(java.util.Map<String, ?> map) throws Exception {
            BuyLxCommodityRequestBuyLxCommodityRequest self = new BuyLxCommodityRequestBuyLxCommodityRequest();
            return TeaModel.build(map, self);
        }

        public BuyLxCommodityRequestBuyLxCommodityRequest setCommodityName(String commodityName) {
            this.commodityName = commodityName;
            return this;
        }
        public String getCommodityName() {
            return this.commodityName;
        }

        public BuyLxCommodityRequestBuyLxCommodityRequest setCommodityNum(Integer commodityNum) {
            this.commodityNum = commodityNum;
            return this;
        }
        public Integer getCommodityNum() {
            return this.commodityNum;
        }

        public BuyLxCommodityRequestBuyLxCommodityRequest setCommoditySpec(String commoditySpec) {
            this.commoditySpec = commoditySpec;
            return this;
        }
        public String getCommoditySpec() {
            return this.commoditySpec;
        }

        public BuyLxCommodityRequestBuyLxCommodityRequest setCommodityType(String commodityType) {
            this.commodityType = commodityType;
            return this;
        }
        public String getCommodityType() {
            return this.commodityType;
        }

        public BuyLxCommodityRequestBuyLxCommodityRequest setDuration(Integer duration) {
            this.duration = duration;
            return this;
        }
        public Integer getDuration() {
            return this.duration;
        }

        public BuyLxCommodityRequestBuyLxCommodityRequest setPricingCycle(String pricingCycle) {
            this.pricingCycle = pricingCycle;
            return this;
        }
        public String getPricingCycle() {
            return this.pricingCycle;
        }

    }

}
