// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dlfnext20250310.models;

import com.aliyun.tea.*;

public class AskDlfUsageSummary extends TeaModel {
    /**
     * <p>本次查询时间，Unix 毫秒。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1796227200000</p>
     */
    @NameInMap("dataAsOf")
    public Long dataAsOf;

    /**
     * <p>已确认用量的分组明细。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("groups")
    public java.util.List<AskDlfUsageSummaryGroups> groups;

    public static AskDlfUsageSummary build(java.util.Map<String, ?> map) throws Exception {
        AskDlfUsageSummary self = new AskDlfUsageSummary();
        return TeaModel.build(map, self);
    }

    public AskDlfUsageSummary setDataAsOf(Long dataAsOf) {
        this.dataAsOf = dataAsOf;
        return this;
    }
    public Long getDataAsOf() {
        return this.dataAsOf;
    }

    public AskDlfUsageSummary setGroups(java.util.List<AskDlfUsageSummaryGroups> groups) {
        this.groups = groups;
        return this;
    }
    public java.util.List<AskDlfUsageSummaryGroups> getGroups() {
        return this.groups;
    }

    public static class AskDlfUsageSummaryGroups extends TeaModel {
        /**
         * <p>缓存写入输入 Token，十进制整数字符串。未知时可为空。</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("cacheCreationTokens")
        public String cacheCreationTokens;

        /**
         * <p>缓存模式。</p>
         * 
         * <strong>example:</strong>
         * <p>IMPLICIT</p>
         */
        @NameInMap("cacheMode")
        public String cacheMode;

        /**
         * <p>缓存命中输入 Token，十进制整数字符串。未知时可为空。</p>
         * 
         * <strong>example:</strong>
         * <p>256</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("cachedTokens")
        public String cachedTokens;

        /**
         * <p>按日分组时返回 UTC+8 的自然日，格式为 YYYY-MM-DD。</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-02</p>
         */
        @NameInMap("date")
        public String date;

        /**
         * <p>百炼部署范围。</p>
         * 
         * <strong>example:</strong>
         * <p>MAINLAND_CHINA</p>
         */
        @NameInMap("deploymentScope")
        public String deploymentScope;

        /**
         * <p>图像输入 Token，十进制整数字符串。未知时可为空。</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("imageTokens")
        public String imageTokens;

        /**
         * <p>单次调用的输入量区间。</p>
         * 
         * <strong>example:</strong>
         * <p>0_TO_1M</p>
         */
        @NameInMap("inputTier")
        public String inputTier;

        /**
         * <p>总输入 Token，十进制整数字符串。未知时可为空。</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("inputTokens")
        public String inputTokens;

        /**
         * <p>回包模型名，缺省时使用请求模型名。</p>
         * 
         * <strong>example:</strong>
         * <p>qwen3.8-max</p>
         */
        @NameInMap("model")
        public String model;

        /**
         * <p>输出 Token，十进制整数字符串。未知时可为空。</p>
         * 
         * <strong>example:</strong>
         * <p>128</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("outputTokens")
        public String outputTokens;

        /**
         * <p>调用协议。</p>
         * 
         * <strong>example:</strong>
         * <p>CHAT</p>
         */
        @NameInMap("protocol")
        public String protocol;

        /**
         * <p>百炼服务地域。</p>
         * 
         * <strong>example:</strong>
         * <p>cn-beijing</p>
         */
        @NameInMap("providerRegion")
        public String providerRegion;

        /**
         * <p>普通输入 Token，十进制整数字符串，未知时可为空。</p>
         * 
         * <strong>example:</strong>
         * <p>768</p>
         */
        @NameInMap("regularInputTokens")
        public String regularInputTokens;

        /**
         * <p>此分组的确认调用次数，十进制整数字符串。</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("requestCount")
        public String requestCount;

        /**
         * <p>使用百炼的服务来源。</p>
         * 
         * <strong>example:</strong>
         * <p>MORAX</p>
         */
        @NameInMap("sourceSystem")
        public String sourceSystem;

        /**
         * <p>文本输入 Token，十进制整数字符串。未知时可为空。</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("textTokens")
        public String textTokens;

        /**
         * <p>按场景分组时返回业务场景，未分类返回 UNCLASSIFIED。</p>
         * 
         * <strong>example:</strong>
         * <p>CHAT</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("usageScene")
        public String usageScene;

        public static AskDlfUsageSummaryGroups build(java.util.Map<String, ?> map) throws Exception {
            AskDlfUsageSummaryGroups self = new AskDlfUsageSummaryGroups();
            return TeaModel.build(map, self);
        }

        public AskDlfUsageSummaryGroups setCacheCreationTokens(String cacheCreationTokens) {
            this.cacheCreationTokens = cacheCreationTokens;
            return this;
        }
        public String getCacheCreationTokens() {
            return this.cacheCreationTokens;
        }

        public AskDlfUsageSummaryGroups setCacheMode(String cacheMode) {
            this.cacheMode = cacheMode;
            return this;
        }
        public String getCacheMode() {
            return this.cacheMode;
        }

        public AskDlfUsageSummaryGroups setCachedTokens(String cachedTokens) {
            this.cachedTokens = cachedTokens;
            return this;
        }
        public String getCachedTokens() {
            return this.cachedTokens;
        }

        public AskDlfUsageSummaryGroups setDate(String date) {
            this.date = date;
            return this;
        }
        public String getDate() {
            return this.date;
        }

        public AskDlfUsageSummaryGroups setDeploymentScope(String deploymentScope) {
            this.deploymentScope = deploymentScope;
            return this;
        }
        public String getDeploymentScope() {
            return this.deploymentScope;
        }

        public AskDlfUsageSummaryGroups setImageTokens(String imageTokens) {
            this.imageTokens = imageTokens;
            return this;
        }
        public String getImageTokens() {
            return this.imageTokens;
        }

        public AskDlfUsageSummaryGroups setInputTier(String inputTier) {
            this.inputTier = inputTier;
            return this;
        }
        public String getInputTier() {
            return this.inputTier;
        }

        public AskDlfUsageSummaryGroups setInputTokens(String inputTokens) {
            this.inputTokens = inputTokens;
            return this;
        }
        public String getInputTokens() {
            return this.inputTokens;
        }

        public AskDlfUsageSummaryGroups setModel(String model) {
            this.model = model;
            return this;
        }
        public String getModel() {
            return this.model;
        }

        public AskDlfUsageSummaryGroups setOutputTokens(String outputTokens) {
            this.outputTokens = outputTokens;
            return this;
        }
        public String getOutputTokens() {
            return this.outputTokens;
        }

        public AskDlfUsageSummaryGroups setProtocol(String protocol) {
            this.protocol = protocol;
            return this;
        }
        public String getProtocol() {
            return this.protocol;
        }

        public AskDlfUsageSummaryGroups setProviderRegion(String providerRegion) {
            this.providerRegion = providerRegion;
            return this;
        }
        public String getProviderRegion() {
            return this.providerRegion;
        }

        public AskDlfUsageSummaryGroups setRegularInputTokens(String regularInputTokens) {
            this.regularInputTokens = regularInputTokens;
            return this;
        }
        public String getRegularInputTokens() {
            return this.regularInputTokens;
        }

        public AskDlfUsageSummaryGroups setRequestCount(String requestCount) {
            this.requestCount = requestCount;
            return this;
        }
        public String getRequestCount() {
            return this.requestCount;
        }

        public AskDlfUsageSummaryGroups setSourceSystem(String sourceSystem) {
            this.sourceSystem = sourceSystem;
            return this;
        }
        public String getSourceSystem() {
            return this.sourceSystem;
        }

        public AskDlfUsageSummaryGroups setTextTokens(String textTokens) {
            this.textTokens = textTokens;
            return this;
        }
        public String getTextTokens() {
            return this.textTokens;
        }

        public AskDlfUsageSummaryGroups setUsageScene(String usageScene) {
            this.usageScene = usageScene;
            return this;
        }
        public String getUsageScene() {
            return this.usageScene;
        }

    }

}
