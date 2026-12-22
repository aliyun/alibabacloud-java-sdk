// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.polardb20170801.models;

import com.aliyun.tea.*;

public class DescribeApikeyAttributeResponseBody extends TeaModel {
    /**
     * <p>The list of consumer objects.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;consumer&quot;:{&quot;consumerId&quot;:&quot;c-2ze3x6i1d7g5rto28&quot;,&quot;gwClusterId&quot;:&quot;pg-example&quot;,&quot;name&quot;:&quot;campaign-user-1&quot;,&quot;consumerGroupId&quot;:&quot;cg-example&quot;,&quot;consumerTag&quot;:&quot;campaign-user-1&quot;,&quot;apiKey&quot;:&quot;sk-****&quot;,&quot;status&quot;:&quot;Active&quot;,&quot;gmtCreated&quot;:&quot;2026-12-15 10:00:00&quot;,&quot;gmtModified&quot;:&quot;2026-12-15 10:00:00&quot;,&quot;expireTime&quot;:&quot;2026-12-21T09:42:13Z&quot;,&quot;budgetLimit&quot;:12345,&quot;budgetUsed&quot;:271,&quot;budgetRemaining&quot;:12074},&quot;usageStatistics&quot;:[{&quot;gwClusterId&quot;:&quot;pg-example&quot;,&quot;dimensionType&quot;:&quot;Consumer&quot;,&quot;dimensionRefId&quot;:&quot;c-2ze3x6i1d7g5rto28&quot;,&quot;totalInputToken&quot;:&quot;1200&quot;,&quot;totalOutputToken&quot;:&quot;300&quot;,&quot;totalCacheToken&quot;:&quot;0&quot;,&quot;totalCostPoints&quot;:&quot;271&quot;,&quot;monthlyInputToken&quot;:&quot;1200&quot;,&quot;monthlyOutputToken&quot;:&quot;300&quot;,&quot;monthlyCacheToken&quot;:&quot;0&quot;,&quot;monthlyCostPoints&quot;:&quot;271&quot;,&quot;totalToken&quot;:&quot;1500&quot;,&quot;monthlyToken&quot;:&quot;1500&quot;}]}]</p>
     */
    @NameInMap("Items")
    public java.util.List<DescribeApikeyAttributeResponseBodyItems> items;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>F3322AFE-083E-4D77-A074-421301******</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DescribeApikeyAttributeResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeApikeyAttributeResponseBody self = new DescribeApikeyAttributeResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeApikeyAttributeResponseBody setItems(java.util.List<DescribeApikeyAttributeResponseBodyItems> items) {
        this.items = items;
        return this;
    }
    public java.util.List<DescribeApikeyAttributeResponseBodyItems> getItems() {
        return this.items;
    }

    public DescribeApikeyAttributeResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class DescribeApikeyAttributeResponseBodyItemsConsumer extends TeaModel {
        /**
         * <p>The API key.</p>
         * 
         * <strong>example:</strong>
         * <p>6c4b1f0317cd4fd7a5b446d3503d**</p>
         */
        @NameInMap("ApiKey")
        public String apiKey;

        /**
         * <p>The total quota of the current API key, in points. This parameter is not returned if the API key does not have an independent quota or the quota cannot be queried.</p>
         * 
         * <strong>example:</strong>
         * <p>12345</p>
         */
        @NameInMap("BudgetLimit")
        public Long budgetLimit;

        /**
         * <p>The remaining quota of the current API key, in points. The remaining quota is calculated by subtracting the used quota from the total quota, with a minimum value of 0. This parameter is not returned if any quota is unknown.</p>
         * 
         * <strong>example:</strong>
         * <p>12074</p>
         */
        @NameInMap("BudgetRemaining")
        public Long budgetRemaining;

        /**
         * <p>The used quota of the current API key, in points. Quota control takes effect asynchronously, so the used quota may exceed the total quota. This parameter is not returned if the quota cannot be queried.</p>
         * 
         * <strong>example:</strong>
         * <p>271</p>
         */
        @NameInMap("BudgetUsed")
        public Long budgetUsed;

        /**
         * <p>The ID of the consumer group.</p>
         * 
         * <strong>example:</strong>
         * <p>cg-bq6rcdjp02vt</p>
         */
        @NameInMap("ConsumerGroupId")
        public String consumerGroupId;

        /**
         * <p>The consumer ID.</p>
         * 
         * <strong>example:</strong>
         * <p>c-71qh3pscbd3i</p>
         */
        @NameInMap("ConsumerId")
        public String consumerId;

        /**
         * <p>The tag of the consumer.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        @NameInMap("ConsumerTag")
        public String consumerTag;

        /**
         * <p>The time when the consumer was created. The time follows the ISO 8601 standard in the YYYY-MM-DDTHH:mm:ssZ format. The time is displayed in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2021-07-18T07:32:30Z</p>
         */
        @NameInMap("CreateTime")
        public String createTime;

        /**
         * <p>The expiration time of the prepaid API key. The time follows the ISO 8601 standard and includes the time zone. This parameter is not returned if the expiration time is not set or cannot be queried.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-21T09:42:13Z</p>
         */
        @NameInMap("ExpireTime")
        public String expireTime;

        /**
         * <p>The gateway instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>pg-2ze5n62ef4s165***</p>
         */
        @NameInMap("GwClusterId")
        public String gwClusterId;

        /**
         * <p>The time when the consumer was last updated. The time follows the ISO 8601 standard in the YYYY-MM-DDTHH:mm:ssZ format. The time is displayed in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-04-10T01:48:25Z</p>
         */
        @NameInMap("ModifyTime")
        public String modifyTime;

        /**
         * <p>The name of the consumer.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The status of the consumer.</p>
         * 
         * <strong>example:</strong>
         * <p>Enabled</p>
         */
        @NameInMap("Status")
        public String status;

        public static DescribeApikeyAttributeResponseBodyItemsConsumer build(java.util.Map<String, ?> map) throws Exception {
            DescribeApikeyAttributeResponseBodyItemsConsumer self = new DescribeApikeyAttributeResponseBodyItemsConsumer();
            return TeaModel.build(map, self);
        }

        public DescribeApikeyAttributeResponseBodyItemsConsumer setApiKey(String apiKey) {
            this.apiKey = apiKey;
            return this;
        }
        public String getApiKey() {
            return this.apiKey;
        }

        public DescribeApikeyAttributeResponseBodyItemsConsumer setBudgetLimit(Long budgetLimit) {
            this.budgetLimit = budgetLimit;
            return this;
        }
        public Long getBudgetLimit() {
            return this.budgetLimit;
        }

        public DescribeApikeyAttributeResponseBodyItemsConsumer setBudgetRemaining(Long budgetRemaining) {
            this.budgetRemaining = budgetRemaining;
            return this;
        }
        public Long getBudgetRemaining() {
            return this.budgetRemaining;
        }

        public DescribeApikeyAttributeResponseBodyItemsConsumer setBudgetUsed(Long budgetUsed) {
            this.budgetUsed = budgetUsed;
            return this;
        }
        public Long getBudgetUsed() {
            return this.budgetUsed;
        }

        public DescribeApikeyAttributeResponseBodyItemsConsumer setConsumerGroupId(String consumerGroupId) {
            this.consumerGroupId = consumerGroupId;
            return this;
        }
        public String getConsumerGroupId() {
            return this.consumerGroupId;
        }

        public DescribeApikeyAttributeResponseBodyItemsConsumer setConsumerId(String consumerId) {
            this.consumerId = consumerId;
            return this;
        }
        public String getConsumerId() {
            return this.consumerId;
        }

        public DescribeApikeyAttributeResponseBodyItemsConsumer setConsumerTag(String consumerTag) {
            this.consumerTag = consumerTag;
            return this;
        }
        public String getConsumerTag() {
            return this.consumerTag;
        }

        public DescribeApikeyAttributeResponseBodyItemsConsumer setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public DescribeApikeyAttributeResponseBodyItemsConsumer setExpireTime(String expireTime) {
            this.expireTime = expireTime;
            return this;
        }
        public String getExpireTime() {
            return this.expireTime;
        }

        public DescribeApikeyAttributeResponseBodyItemsConsumer setGwClusterId(String gwClusterId) {
            this.gwClusterId = gwClusterId;
            return this;
        }
        public String getGwClusterId() {
            return this.gwClusterId;
        }

        public DescribeApikeyAttributeResponseBodyItemsConsumer setModifyTime(String modifyTime) {
            this.modifyTime = modifyTime;
            return this;
        }
        public String getModifyTime() {
            return this.modifyTime;
        }

        public DescribeApikeyAttributeResponseBodyItemsConsumer setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public DescribeApikeyAttributeResponseBodyItemsConsumer setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class DescribeApikeyAttributeResponseBodyItemsUsageStatistics extends TeaModel {
        /**
         * <p>The dimension reference ID, which is the consumer ID.</p>
         * 
         * <strong>example:</strong>
         * <p>c-xxxxxx</p>
         */
        @NameInMap("DimensionRefId")
        public String dimensionRefId;

        /**
         * <p>The statistical dimension, which is typically Consumer.</p>
         * 
         * <strong>example:</strong>
         * <p>Consumer</p>
         */
        @NameInMap("DimensionType")
        public String dimensionType;

        /**
         * <p>The gateway instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>pg-bp1ln7w98yrhzz7i2</p>
         */
        @NameInMap("GwClusterId")
        public String gwClusterId;

        /**
         * <p>The number of cached tokens in the current month.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("MonthlyCacheToken")
        public String monthlyCacheToken;

        /**
         * <p>The number of consumed points in the current month.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("MonthlyCostPoints")
        public String monthlyCostPoints;

        /**
         * <p>The number of input tokens in the current month.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("MonthlyInputToken")
        public String monthlyInputToken;

        /**
         * <p>The number of output tokens in the current month.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("MonthlyOutputToken")
        public String monthlyOutputToken;

        /**
         * <p>The number of tokens in the current month.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("MonthlyToken")
        public String monthlyToken;

        /**
         * <p>The total number of cached tokens.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("TotalCacheToken")
        public String totalCacheToken;

        /**
         * <p>The total number of consumed points.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("TotalCostPoints")
        public String totalCostPoints;

        /**
         * <p>The total number of input tokens.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("TotalInputToken")
        public String totalInputToken;

        /**
         * <p>The total number of output tokens.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("TotalOutputToken")
        public String totalOutputToken;

        /**
         * <p>The total number of tokens.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("TotalToken")
        public String totalToken;

        public static DescribeApikeyAttributeResponseBodyItemsUsageStatistics build(java.util.Map<String, ?> map) throws Exception {
            DescribeApikeyAttributeResponseBodyItemsUsageStatistics self = new DescribeApikeyAttributeResponseBodyItemsUsageStatistics();
            return TeaModel.build(map, self);
        }

        public DescribeApikeyAttributeResponseBodyItemsUsageStatistics setDimensionRefId(String dimensionRefId) {
            this.dimensionRefId = dimensionRefId;
            return this;
        }
        public String getDimensionRefId() {
            return this.dimensionRefId;
        }

        public DescribeApikeyAttributeResponseBodyItemsUsageStatistics setDimensionType(String dimensionType) {
            this.dimensionType = dimensionType;
            return this;
        }
        public String getDimensionType() {
            return this.dimensionType;
        }

        public DescribeApikeyAttributeResponseBodyItemsUsageStatistics setGwClusterId(String gwClusterId) {
            this.gwClusterId = gwClusterId;
            return this;
        }
        public String getGwClusterId() {
            return this.gwClusterId;
        }

        public DescribeApikeyAttributeResponseBodyItemsUsageStatistics setMonthlyCacheToken(String monthlyCacheToken) {
            this.monthlyCacheToken = monthlyCacheToken;
            return this;
        }
        public String getMonthlyCacheToken() {
            return this.monthlyCacheToken;
        }

        public DescribeApikeyAttributeResponseBodyItemsUsageStatistics setMonthlyCostPoints(String monthlyCostPoints) {
            this.monthlyCostPoints = monthlyCostPoints;
            return this;
        }
        public String getMonthlyCostPoints() {
            return this.monthlyCostPoints;
        }

        public DescribeApikeyAttributeResponseBodyItemsUsageStatistics setMonthlyInputToken(String monthlyInputToken) {
            this.monthlyInputToken = monthlyInputToken;
            return this;
        }
        public String getMonthlyInputToken() {
            return this.monthlyInputToken;
        }

        public DescribeApikeyAttributeResponseBodyItemsUsageStatistics setMonthlyOutputToken(String monthlyOutputToken) {
            this.monthlyOutputToken = monthlyOutputToken;
            return this;
        }
        public String getMonthlyOutputToken() {
            return this.monthlyOutputToken;
        }

        public DescribeApikeyAttributeResponseBodyItemsUsageStatistics setMonthlyToken(String monthlyToken) {
            this.monthlyToken = monthlyToken;
            return this;
        }
        public String getMonthlyToken() {
            return this.monthlyToken;
        }

        public DescribeApikeyAttributeResponseBodyItemsUsageStatistics setTotalCacheToken(String totalCacheToken) {
            this.totalCacheToken = totalCacheToken;
            return this;
        }
        public String getTotalCacheToken() {
            return this.totalCacheToken;
        }

        public DescribeApikeyAttributeResponseBodyItemsUsageStatistics setTotalCostPoints(String totalCostPoints) {
            this.totalCostPoints = totalCostPoints;
            return this;
        }
        public String getTotalCostPoints() {
            return this.totalCostPoints;
        }

        public DescribeApikeyAttributeResponseBodyItemsUsageStatistics setTotalInputToken(String totalInputToken) {
            this.totalInputToken = totalInputToken;
            return this;
        }
        public String getTotalInputToken() {
            return this.totalInputToken;
        }

        public DescribeApikeyAttributeResponseBodyItemsUsageStatistics setTotalOutputToken(String totalOutputToken) {
            this.totalOutputToken = totalOutputToken;
            return this;
        }
        public String getTotalOutputToken() {
            return this.totalOutputToken;
        }

        public DescribeApikeyAttributeResponseBodyItemsUsageStatistics setTotalToken(String totalToken) {
            this.totalToken = totalToken;
            return this;
        }
        public String getTotalToken() {
            return this.totalToken;
        }

    }

    public static class DescribeApikeyAttributeResponseBodyItems extends TeaModel {
        /**
         * <p>The consumer information.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;consumerId&quot;:&quot;c-2ze3x6i1d7g5rto28&quot;,&quot;gwClusterId&quot;:&quot;pg-example&quot;,&quot;name&quot;:&quot;campaign-user-1&quot;,&quot;consumerGroupId&quot;:&quot;cg-example&quot;,&quot;consumerTag&quot;:&quot;campaign-user-1&quot;,&quot;apiKey&quot;:&quot;sk-****&quot;,&quot;status&quot;:&quot;Active&quot;,&quot;gmtCreated&quot;:&quot;2026-12-15 10:00:00&quot;,&quot;gmtModified&quot;:&quot;2026-12-15 10:00:00&quot;,&quot;expireTime&quot;:&quot;2026-12-21T09:42:13Z&quot;,&quot;budgetLimit&quot;:12345,&quot;budgetUsed&quot;:271,&quot;budgetRemaining&quot;:12074}</p>
         */
        @NameInMap("Consumer")
        public DescribeApikeyAttributeResponseBodyItemsConsumer consumer;

        /**
         * <p>The usage statistics records of the consumer.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;gwClusterId&quot;:&quot;pg-example&quot;,&quot;dimensionType&quot;:&quot;Consumer&quot;,&quot;dimensionRefId&quot;:&quot;c-2ze3x6i1d7g5rto28&quot;,&quot;totalInputToken&quot;:&quot;1200&quot;,&quot;totalOutputToken&quot;:&quot;300&quot;,&quot;totalCacheToken&quot;:&quot;0&quot;,&quot;totalCostPoints&quot;:&quot;271&quot;,&quot;monthlyInputToken&quot;:&quot;1200&quot;,&quot;monthlyOutputToken&quot;:&quot;300&quot;,&quot;monthlyCacheToken&quot;:&quot;0&quot;,&quot;monthlyCostPoints&quot;:&quot;271&quot;,&quot;totalToken&quot;:&quot;1500&quot;,&quot;monthlyToken&quot;:&quot;1500&quot;}]</p>
         */
        @NameInMap("UsageStatistics")
        public java.util.List<DescribeApikeyAttributeResponseBodyItemsUsageStatistics> usageStatistics;

        public static DescribeApikeyAttributeResponseBodyItems build(java.util.Map<String, ?> map) throws Exception {
            DescribeApikeyAttributeResponseBodyItems self = new DescribeApikeyAttributeResponseBodyItems();
            return TeaModel.build(map, self);
        }

        public DescribeApikeyAttributeResponseBodyItems setConsumer(DescribeApikeyAttributeResponseBodyItemsConsumer consumer) {
            this.consumer = consumer;
            return this;
        }
        public DescribeApikeyAttributeResponseBodyItemsConsumer getConsumer() {
            return this.consumer;
        }

        public DescribeApikeyAttributeResponseBodyItems setUsageStatistics(java.util.List<DescribeApikeyAttributeResponseBodyItemsUsageStatistics> usageStatistics) {
            this.usageStatistics = usageStatistics;
            return this;
        }
        public java.util.List<DescribeApikeyAttributeResponseBodyItemsUsageStatistics> getUsageStatistics() {
            return this.usageStatistics;
        }

    }

}
