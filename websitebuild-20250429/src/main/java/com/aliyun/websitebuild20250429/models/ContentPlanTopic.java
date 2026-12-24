// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class ContentPlanTopic extends TeaModel {
    @NameInMap("ArticleConversationId")
    public String articleConversationId;

    @NameInMap("ArticleId")
    public String articleId;

    @NameInMap("ArticleStatus")
    public String articleStatus;

    /**
     * <strong>example:</strong>
     * <p>BOTH</p>
     */
    @NameInMap("DeliveryMode")
    public String deliveryMode;

    @NameInMap("DiagnosisReferences")
    public java.util.List<String> diagnosisReferences;

    @NameInMap("Direction")
    public String direction;

    @NameInMap("FailReason")
    public String failReason;

    @NameInMap("NeedsAttention")
    public Boolean needsAttention;

    /**
     * <strong>example:</strong>
     * <p>PLAN</p>
     */
    @NameInMap("OriginType")
    public String originType;

    @NameInMap("PlanId")
    public String planId;

    /**
     * <strong>example:</strong>
     * <p>WS20261126000000000002</p>
     */
    @NameInMap("PlannedWebsiteId")
    public String plannedWebsiteId;

    @NameInMap("ProjectId")
    public String projectId;

    @NameInMap("Rationale")
    public String rationale;

    @NameInMap("RecommendedChannels")
    public java.util.List<String> recommendedChannels;

    @NameInMap("ScheduledAt")
    public String scheduledAt;

    @NameInMap("SkipReason")
    public String skipReason;

    /**
     * <strong>example:</strong>
     * <p>PENDING</p>
     */
    @NameInMap("SocialStatus")
    public String socialStatus;

    @NameInMap("Status")
    public String status;

    @NameInMap("Title")
    public String title;

    @NameInMap("TopicId")
    public String topicId;

    /**
     * <strong>example:</strong>
     * <p>draft_example001</p>
     */
    @NameInMap("WebsiteDraftId")
    public String websiteDraftId;

    /**
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("WebsiteDraftVersion")
    public Long websiteDraftVersion;

    /**
     * <strong>example:</strong>
     * <p>WS20261126000000000001</p>
     */
    @NameInMap("WebsiteId")
    public String websiteId;

    /**
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("WebsiteStatus")
    public String websiteStatus;

    @NameInMap("WritingDirection")
    public String writingDirection;

    public static ContentPlanTopic build(java.util.Map<String, ?> map) throws Exception {
        ContentPlanTopic self = new ContentPlanTopic();
        return TeaModel.build(map, self);
    }

    public ContentPlanTopic setArticleConversationId(String articleConversationId) {
        this.articleConversationId = articleConversationId;
        return this;
    }
    public String getArticleConversationId() {
        return this.articleConversationId;
    }

    public ContentPlanTopic setArticleId(String articleId) {
        this.articleId = articleId;
        return this;
    }
    public String getArticleId() {
        return this.articleId;
    }

    public ContentPlanTopic setArticleStatus(String articleStatus) {
        this.articleStatus = articleStatus;
        return this;
    }
    public String getArticleStatus() {
        return this.articleStatus;
    }

    public ContentPlanTopic setDeliveryMode(String deliveryMode) {
        this.deliveryMode = deliveryMode;
        return this;
    }
    public String getDeliveryMode() {
        return this.deliveryMode;
    }

    public ContentPlanTopic setDiagnosisReferences(java.util.List<String> diagnosisReferences) {
        this.diagnosisReferences = diagnosisReferences;
        return this;
    }
    public java.util.List<String> getDiagnosisReferences() {
        return this.diagnosisReferences;
    }

    public ContentPlanTopic setDirection(String direction) {
        this.direction = direction;
        return this;
    }
    public String getDirection() {
        return this.direction;
    }

    public ContentPlanTopic setFailReason(String failReason) {
        this.failReason = failReason;
        return this;
    }
    public String getFailReason() {
        return this.failReason;
    }

    public ContentPlanTopic setNeedsAttention(Boolean needsAttention) {
        this.needsAttention = needsAttention;
        return this;
    }
    public Boolean getNeedsAttention() {
        return this.needsAttention;
    }

    public ContentPlanTopic setOriginType(String originType) {
        this.originType = originType;
        return this;
    }
    public String getOriginType() {
        return this.originType;
    }

    public ContentPlanTopic setPlanId(String planId) {
        this.planId = planId;
        return this;
    }
    public String getPlanId() {
        return this.planId;
    }

    public ContentPlanTopic setPlannedWebsiteId(String plannedWebsiteId) {
        this.plannedWebsiteId = plannedWebsiteId;
        return this;
    }
    public String getPlannedWebsiteId() {
        return this.plannedWebsiteId;
    }

    public ContentPlanTopic setProjectId(String projectId) {
        this.projectId = projectId;
        return this;
    }
    public String getProjectId() {
        return this.projectId;
    }

    public ContentPlanTopic setRationale(String rationale) {
        this.rationale = rationale;
        return this;
    }
    public String getRationale() {
        return this.rationale;
    }

    public ContentPlanTopic setRecommendedChannels(java.util.List<String> recommendedChannels) {
        this.recommendedChannels = recommendedChannels;
        return this;
    }
    public java.util.List<String> getRecommendedChannels() {
        return this.recommendedChannels;
    }

    public ContentPlanTopic setScheduledAt(String scheduledAt) {
        this.scheduledAt = scheduledAt;
        return this;
    }
    public String getScheduledAt() {
        return this.scheduledAt;
    }

    public ContentPlanTopic setSkipReason(String skipReason) {
        this.skipReason = skipReason;
        return this;
    }
    public String getSkipReason() {
        return this.skipReason;
    }

    public ContentPlanTopic setSocialStatus(String socialStatus) {
        this.socialStatus = socialStatus;
        return this;
    }
    public String getSocialStatus() {
        return this.socialStatus;
    }

    public ContentPlanTopic setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public ContentPlanTopic setTitle(String title) {
        this.title = title;
        return this;
    }
    public String getTitle() {
        return this.title;
    }

    public ContentPlanTopic setTopicId(String topicId) {
        this.topicId = topicId;
        return this;
    }
    public String getTopicId() {
        return this.topicId;
    }

    public ContentPlanTopic setWebsiteDraftId(String websiteDraftId) {
        this.websiteDraftId = websiteDraftId;
        return this;
    }
    public String getWebsiteDraftId() {
        return this.websiteDraftId;
    }

    public ContentPlanTopic setWebsiteDraftVersion(Long websiteDraftVersion) {
        this.websiteDraftVersion = websiteDraftVersion;
        return this;
    }
    public Long getWebsiteDraftVersion() {
        return this.websiteDraftVersion;
    }

    public ContentPlanTopic setWebsiteId(String websiteId) {
        this.websiteId = websiteId;
        return this;
    }
    public String getWebsiteId() {
        return this.websiteId;
    }

    public ContentPlanTopic setWebsiteStatus(String websiteStatus) {
        this.websiteStatus = websiteStatus;
        return this;
    }
    public String getWebsiteStatus() {
        return this.websiteStatus;
    }

    public ContentPlanTopic setWritingDirection(String writingDirection) {
        this.writingDirection = writingDirection;
        return this;
    }
    public String getWritingDirection() {
        return this.writingDirection;
    }

}
