// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class MarketingOverview extends TeaModel {
    /**
     * <p>The number of articles distributed, aggregated by channel.</p>
     */
    @NameInMap("ChannelDistribution")
    public java.util.List<MarketingChannelDistribution> channelDistribution;

    /**
     * <p>The number of items for which content generation failed.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("ContentGenerationFailedCount")
    public Long contentGenerationFailedCount;

    /**
     * <p>The number of content to-do items.</p>
     * 
     * <strong>example:</strong>
     * <p>3</p>
     */
    @NameInMap("ContentTodoCount")
    public Long contentTodoCount;

    /**
     * <p>The number of distributed articles.</p>
     * 
     * <strong>example:</strong>
     * <p>4</p>
     */
    @NameInMap("DistributedArticles")
    public Long distributedArticles;

    /**
     * <p>The number of ended creation plans.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("EndedPlanCount")
    public Long endedPlanCount;

    /**
     * <p>The list of ended creation plans.</p>
     */
    @NameInMap("EndedPlans")
    public java.util.List<MarketingEndedPlan> endedPlans;

    /**
     * <p>The number of tasks for which articles have been generated.</p>
     * 
     * <strong>example:</strong>
     * <p>5</p>
     */
    @NameInMap("GeneratedArticleTasks")
    public Long generatedArticleTasks;

    /**
     * <p>The number of tasks for which images have been generated.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("GeneratedImageTasks")
    public Long generatedImageTasks;

    /**
     * <p>The number of tasks for which videos have been generated.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("GeneratedVideoTasks")
    public Long generatedVideoTasks;

    /**
     * <p>The daily content generation trend.</p>
     */
    @NameInMap("GenerationTrend")
    public java.util.List<MarketingGenerationDay> generationTrend;

    /**
     * <p>The list of recently completed single diagnoses.</p>
     */
    @NameInMap("LatestSingleDiagnoses")
    public java.util.List<MarketingDiagnosisSummary> latestSingleDiagnoses;

    /**
     * <p>The number of items pending distribution.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("PendingDistributionCount")
    public Long pendingDistributionCount;

    /**
     * <p>The number of pending plan drafts.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("PendingPlanDrafts")
    public Long pendingPlanDrafts;

    /**
     * <p>The cumulative number of completed single GEO diagnostic nodes, which is not limited by the 30-day window and excludes project monitoring.</p>
     * 
     * <strong>example:</strong>
     * <p>8</p>
     */
    @NameInMap("SingleDiagnosisCount")
    public Long singleDiagnosisCount;

    /**
     * <p>The IANA time zone used for the statistical window.</p>
     * 
     * <strong>example:</strong>
     * <p>Asia/Shanghai</p>
     */
    @NameInMap("Timezone")
    public String timezone;

    /**
     * <p>The number of records that are missing an available generation time.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("UnknownGeneratedTimeCount")
    public Long unknownGeneratedTimeCount;

    /**
     * <p>The number of records that are missing an available publish time.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("UnknownPublishedTimeCount")
    public Long unknownPublishedTimeCount;

    /**
     * <p>The list of unread diagnoses.</p>
     */
    @NameInMap("UnreadDiagnoses")
    public java.util.List<MarketingDiagnosisSummary> unreadDiagnoses;

    /**
     * <p>The number of unread diagnosis records.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("UnreadDiagnosisCount")
    public Long unreadDiagnosisCount;

    /**
     * <p>The number of items for which publishing to the official website failed.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("WebsitePublishFailedCount")
    public Long websitePublishFailedCount;

    /**
     * <p>The end time of the statistical window, as a Unix timestamp in milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1795737600000</p>
     */
    @NameInMap("WindowEnd")
    public Long windowEnd;

    /**
     * <p>The start time of the statistical window, as a Unix timestamp in milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1795651200000</p>
     */
    @NameInMap("WindowStart")
    public Long windowStart;

    public static MarketingOverview build(java.util.Map<String, ?> map) throws Exception {
        MarketingOverview self = new MarketingOverview();
        return TeaModel.build(map, self);
    }

    public MarketingOverview setChannelDistribution(java.util.List<MarketingChannelDistribution> channelDistribution) {
        this.channelDistribution = channelDistribution;
        return this;
    }
    public java.util.List<MarketingChannelDistribution> getChannelDistribution() {
        return this.channelDistribution;
    }

    public MarketingOverview setContentGenerationFailedCount(Long contentGenerationFailedCount) {
        this.contentGenerationFailedCount = contentGenerationFailedCount;
        return this;
    }
    public Long getContentGenerationFailedCount() {
        return this.contentGenerationFailedCount;
    }

    public MarketingOverview setContentTodoCount(Long contentTodoCount) {
        this.contentTodoCount = contentTodoCount;
        return this;
    }
    public Long getContentTodoCount() {
        return this.contentTodoCount;
    }

    public MarketingOverview setDistributedArticles(Long distributedArticles) {
        this.distributedArticles = distributedArticles;
        return this;
    }
    public Long getDistributedArticles() {
        return this.distributedArticles;
    }

    public MarketingOverview setEndedPlanCount(Long endedPlanCount) {
        this.endedPlanCount = endedPlanCount;
        return this;
    }
    public Long getEndedPlanCount() {
        return this.endedPlanCount;
    }

    public MarketingOverview setEndedPlans(java.util.List<MarketingEndedPlan> endedPlans) {
        this.endedPlans = endedPlans;
        return this;
    }
    public java.util.List<MarketingEndedPlan> getEndedPlans() {
        return this.endedPlans;
    }

    public MarketingOverview setGeneratedArticleTasks(Long generatedArticleTasks) {
        this.generatedArticleTasks = generatedArticleTasks;
        return this;
    }
    public Long getGeneratedArticleTasks() {
        return this.generatedArticleTasks;
    }

    public MarketingOverview setGeneratedImageTasks(Long generatedImageTasks) {
        this.generatedImageTasks = generatedImageTasks;
        return this;
    }
    public Long getGeneratedImageTasks() {
        return this.generatedImageTasks;
    }

    public MarketingOverview setGeneratedVideoTasks(Long generatedVideoTasks) {
        this.generatedVideoTasks = generatedVideoTasks;
        return this;
    }
    public Long getGeneratedVideoTasks() {
        return this.generatedVideoTasks;
    }

    public MarketingOverview setGenerationTrend(java.util.List<MarketingGenerationDay> generationTrend) {
        this.generationTrend = generationTrend;
        return this;
    }
    public java.util.List<MarketingGenerationDay> getGenerationTrend() {
        return this.generationTrend;
    }

    public MarketingOverview setLatestSingleDiagnoses(java.util.List<MarketingDiagnosisSummary> latestSingleDiagnoses) {
        this.latestSingleDiagnoses = latestSingleDiagnoses;
        return this;
    }
    public java.util.List<MarketingDiagnosisSummary> getLatestSingleDiagnoses() {
        return this.latestSingleDiagnoses;
    }

    public MarketingOverview setPendingDistributionCount(Long pendingDistributionCount) {
        this.pendingDistributionCount = pendingDistributionCount;
        return this;
    }
    public Long getPendingDistributionCount() {
        return this.pendingDistributionCount;
    }

    public MarketingOverview setPendingPlanDrafts(Long pendingPlanDrafts) {
        this.pendingPlanDrafts = pendingPlanDrafts;
        return this;
    }
    public Long getPendingPlanDrafts() {
        return this.pendingPlanDrafts;
    }

    public MarketingOverview setSingleDiagnosisCount(Long singleDiagnosisCount) {
        this.singleDiagnosisCount = singleDiagnosisCount;
        return this;
    }
    public Long getSingleDiagnosisCount() {
        return this.singleDiagnosisCount;
    }

    public MarketingOverview setTimezone(String timezone) {
        this.timezone = timezone;
        return this;
    }
    public String getTimezone() {
        return this.timezone;
    }

    public MarketingOverview setUnknownGeneratedTimeCount(Long unknownGeneratedTimeCount) {
        this.unknownGeneratedTimeCount = unknownGeneratedTimeCount;
        return this;
    }
    public Long getUnknownGeneratedTimeCount() {
        return this.unknownGeneratedTimeCount;
    }

    public MarketingOverview setUnknownPublishedTimeCount(Long unknownPublishedTimeCount) {
        this.unknownPublishedTimeCount = unknownPublishedTimeCount;
        return this;
    }
    public Long getUnknownPublishedTimeCount() {
        return this.unknownPublishedTimeCount;
    }

    public MarketingOverview setUnreadDiagnoses(java.util.List<MarketingDiagnosisSummary> unreadDiagnoses) {
        this.unreadDiagnoses = unreadDiagnoses;
        return this;
    }
    public java.util.List<MarketingDiagnosisSummary> getUnreadDiagnoses() {
        return this.unreadDiagnoses;
    }

    public MarketingOverview setUnreadDiagnosisCount(Long unreadDiagnosisCount) {
        this.unreadDiagnosisCount = unreadDiagnosisCount;
        return this;
    }
    public Long getUnreadDiagnosisCount() {
        return this.unreadDiagnosisCount;
    }

    public MarketingOverview setWebsitePublishFailedCount(Long websitePublishFailedCount) {
        this.websitePublishFailedCount = websitePublishFailedCount;
        return this;
    }
    public Long getWebsitePublishFailedCount() {
        return this.websitePublishFailedCount;
    }

    public MarketingOverview setWindowEnd(Long windowEnd) {
        this.windowEnd = windowEnd;
        return this;
    }
    public Long getWindowEnd() {
        return this.windowEnd;
    }

    public MarketingOverview setWindowStart(Long windowStart) {
        this.windowStart = windowStart;
        return this;
    }
    public Long getWindowStart() {
        return this.windowStart;
    }

}
