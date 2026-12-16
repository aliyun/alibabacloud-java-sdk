// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.polardb20170801.models;

import com.aliyun.tea.*;

public class DescribeModelClassListResponseBody extends TeaModel {
    /**
     * <p>The list of available model specifications.</p>
     */
    @NameInMap("Items")
    public java.util.List<DescribeModelClassListResponseBodyItems> items;

    /**
     * <p>The ID of the queried region.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-beijing</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>E2E-REQUEST-ID</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DescribeModelClassListResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeModelClassListResponseBody self = new DescribeModelClassListResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeModelClassListResponseBody setItems(java.util.List<DescribeModelClassListResponseBodyItems> items) {
        this.items = items;
        return this;
    }
    public java.util.List<DescribeModelClassListResponseBodyItems> getItems() {
        return this.items;
    }

    public DescribeModelClassListResponseBody setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public DescribeModelClassListResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class DescribeModelClassListResponseBodyItems extends TeaModel {
        /**
         * <p>The code of the model deployment specification.</p>
         * 
         * <strong>example:</strong>
         * <p>polar.pg.g8.2xlarge.gu2050</p>
         */
        @NameInMap("ClassCode")
        public String classCode;

        /**
         * <p>The number of CPU cores for the specification.</p>
         * 
         * <strong>example:</strong>
         * <p>8</p>
         */
        @NameInMap("Cpu")
        public Integer cpu;

        /**
         * <p>The default model capacity of the specification.</p>
         * 
         * <strong>example:</strong>
         * <p>1000</p>
         */
        @NameInMap("DefaultCapacity")
        public Long defaultCapacity;

        /**
         * <p>The default inference engine used for the specification.</p>
         * 
         * <strong>example:</strong>
         * <p>sglang</p>
         */
        @NameInMap("DefaultEngine")
        public String defaultEngine;

        /**
         * <p>The startup configurations indexed by inference engine name.</p>
         */
        @NameInMap("EngineConfigs")
        public java.util.Map<String, ItemsEngineConfigsValue> engineConfigs;

        /**
         * <p>The hourly price converted by dividing the discounted monthly subscription price by 720, in CNY. This parameter is an empty string if the price inquiry is unavailable.</p>
         * 
         * <strong>example:</strong>
         * <p>28.75</p>
         */
        @NameInMap("HourlyConvertedPrice")
        public String hourlyConvertedPrice;

        /**
         * <p>The memory size of the specification, in GB.</p>
         * 
         * <strong>example:</strong>
         * <p>32</p>
         */
        @NameInMap("MemoryClass")
        public Integer memoryClass;

        /**
         * <p>The discounted monthly subscription price of the specification for the customer, in CNY. This parameter is an empty string if the price inquiry is unavailable.</p>
         * 
         * <strong>example:</strong>
         * <p>20700.00</p>
         */
        @NameInMap("MonthlyDiscountPrice")
        public String monthlyDiscountPrice;

        /**
         * <p>The original monthly subscription price of the specification, in CNY. This parameter is an empty string if the price inquiry is unavailable.</p>
         * 
         * <strong>example:</strong>
         * <p>20700.00</p>
         */
        @NameInMap("MonthlyOriginalPrice")
        public String monthlyOriginalPrice;

        /**
         * <p>The list of inference engines supported by the specification.</p>
         */
        @NameInMap("SupportedEngines")
        public java.util.List<String> supportedEngines;

        public static DescribeModelClassListResponseBodyItems build(java.util.Map<String, ?> map) throws Exception {
            DescribeModelClassListResponseBodyItems self = new DescribeModelClassListResponseBodyItems();
            return TeaModel.build(map, self);
        }

        public DescribeModelClassListResponseBodyItems setClassCode(String classCode) {
            this.classCode = classCode;
            return this;
        }
        public String getClassCode() {
            return this.classCode;
        }

        public DescribeModelClassListResponseBodyItems setCpu(Integer cpu) {
            this.cpu = cpu;
            return this;
        }
        public Integer getCpu() {
            return this.cpu;
        }

        public DescribeModelClassListResponseBodyItems setDefaultCapacity(Long defaultCapacity) {
            this.defaultCapacity = defaultCapacity;
            return this;
        }
        public Long getDefaultCapacity() {
            return this.defaultCapacity;
        }

        public DescribeModelClassListResponseBodyItems setDefaultEngine(String defaultEngine) {
            this.defaultEngine = defaultEngine;
            return this;
        }
        public String getDefaultEngine() {
            return this.defaultEngine;
        }

        public DescribeModelClassListResponseBodyItems setEngineConfigs(java.util.Map<String, ItemsEngineConfigsValue> engineConfigs) {
            this.engineConfigs = engineConfigs;
            return this;
        }
        public java.util.Map<String, ItemsEngineConfigsValue> getEngineConfigs() {
            return this.engineConfigs;
        }

        public DescribeModelClassListResponseBodyItems setHourlyConvertedPrice(String hourlyConvertedPrice) {
            this.hourlyConvertedPrice = hourlyConvertedPrice;
            return this;
        }
        public String getHourlyConvertedPrice() {
            return this.hourlyConvertedPrice;
        }

        public DescribeModelClassListResponseBodyItems setMemoryClass(Integer memoryClass) {
            this.memoryClass = memoryClass;
            return this;
        }
        public Integer getMemoryClass() {
            return this.memoryClass;
        }

        public DescribeModelClassListResponseBodyItems setMonthlyDiscountPrice(String monthlyDiscountPrice) {
            this.monthlyDiscountPrice = monthlyDiscountPrice;
            return this;
        }
        public String getMonthlyDiscountPrice() {
            return this.monthlyDiscountPrice;
        }

        public DescribeModelClassListResponseBodyItems setMonthlyOriginalPrice(String monthlyOriginalPrice) {
            this.monthlyOriginalPrice = monthlyOriginalPrice;
            return this;
        }
        public String getMonthlyOriginalPrice() {
            return this.monthlyOriginalPrice;
        }

        public DescribeModelClassListResponseBodyItems setSupportedEngines(java.util.List<String> supportedEngines) {
            this.supportedEngines = supportedEngines;
            return this;
        }
        public java.util.List<String> getSupportedEngines() {
            return this.supportedEngines;
        }

    }

}
