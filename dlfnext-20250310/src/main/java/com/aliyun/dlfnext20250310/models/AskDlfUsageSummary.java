// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dlfnext20250310.models;

import com.aliyun.tea.*;

public class AskDlfUsageSummary extends TeaModel {
    /**
     * <p>The time of this query, in UNIX milliseconds.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1796227200000</p>
     */
    @NameInMap("dataAsOf")
    public Long dataAsOf;

    /**
     * <p>The grouping details of the confirmed usage.</p>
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
         * <p>The number of cache creation input tokens, as a decimal integer string. This field can be empty if unknown.</p>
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
         * <p>The cache mode.</p>
         * 
         * <strong>example:</strong>
         * <p>IMPLICIT</p>
         */
        @NameInMap("cacheMode")
        public String cacheMode;

        /**
         * <p>The number of cache hit input tokens, as a decimal integer string. This field can be empty if unknown.</p>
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
         * <p>The calendar day in UTC+8 when grouped by day, in the YYYY-MM-DD format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-02</p>
         */
        @NameInMap("date")
        public String date;

        /**
         * <p>The deployment scope of Model Studio.</p>
         * 
         * <strong>example:</strong>
         * <p>MAINLAND_CHINA</p>
         */
        @NameInMap("deploymentScope")
        public String deploymentScope;

        /**
         * <p>The number of image input tokens, as a decimal integer string. This field can be empty if unknown.</p>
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
         * <p>The input volume range for a single call.</p>
         * 
         * <strong>example:</strong>
         * <p>0_TO_1M</p>
         */
        @NameInMap("inputTier")
        public String inputTier;

        /**
         * <p>The total number of input tokens, as a decimal integer string. This field can be empty if unknown.</p>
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
         * <p>The model name in the response. If omitted, the requested model name is used.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen3.8-max</p>
         */
        @NameInMap("model")
        public String model;

        /**
         * <p>The number of output tokens, as a decimal integer string. This field can be empty if unknown.</p>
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
         * <p>The protocol used for the call.</p>
         * 
         * <strong>example:</strong>
         * <p>CHAT</p>
         */
        @NameInMap("protocol")
        public String protocol;

        /**
         * <p>The region of the Model Studio service.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-beijing</p>
         */
        @NameInMap("providerRegion")
        public String providerRegion;

        /**
         * <p>The number of regular input tokens, as a decimal integer string. This field can be empty if unknown.</p>
         * 
         * <strong>example:</strong>
         * <p>768</p>
         */
        @NameInMap("regularInputTokens")
        public String regularInputTokens;

        /**
         * <p>The number of confirmed calls for this group, as a decimal integer string.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("requestCount")
        public String requestCount;

        /**
         * <p>The service source that uses Model Studio.</p>
         * 
         * <strong>example:</strong>
         * <p>MORAX</p>
         */
        @NameInMap("sourceSystem")
        public String sourceSystem;

        /**
         * <p>The number of text input tokens, as a decimal integer string. This field can be empty if unknown.</p>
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
         * <p>The usage scenario returned when grouped by scenario, or UNCLASSIFIED if unclassified.</p>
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
