// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class ContentPlanTopic extends TeaModel {
    /**
     * <p>The session ID for article generation.</p>
     * 
     * <strong>example:</strong>
     * <p>conv_8a2b3c</p>
     */
    @NameInMap("ArticleConversationId")
    public String articleConversationId;

    /**
     * <p>The ID of the generated article.</p>
     * 
     * <strong>example:</strong>
     * <p>art_9f2k3d</p>
     */
    @NameInMap("ArticleId")
    public String articleId;

    /**
     * <p>The status of the associated article. Valid values: DRAFT, PUBLISHED, and PUBLISH_FAILED. This field is empty if no article is generated.</p>
     * 
     * <strong>example:</strong>
     * <p>PUBLISHED</p>
     */
    @NameInMap("ArticleStatus")
    public String articleStatus;

    /**
     * <p>The delivery mode inherited from the plan. Valid values: SOCIAL, WEBSITE, and BOTH. Historical and unplanned manual entries default to SOCIAL.</p>
     * 
     * <strong>example:</strong>
     * <p>BOTH</p>
     */
    @NameInMap("DeliveryMode")
    public String deliveryMode;

    /**
     * <p>The GEO diagnostic references.</p>
     */
    @NameInMap("DiagnosisReferences")
    public java.util.List<String> diagnosisReferences;

    /**
     * <p>The content direction.</p>
     * 
     * <strong>example:</strong>
     * <p>Introduction to product capabilities</p>
     */
    @NameInMap("Direction")
    public String direction;

    /**
     * <p>The reason for execution failure.</p>
     * 
     * <strong>example:</strong>
     * <p>Article generation failed. Try again later</p>
     */
    @NameInMap("FailReason")
    public String failReason;

    /**
     * <p>Specifies whether user action is still required. Ignored or successful channels are not counted as pending tasks.</p>
     */
    @NameInMap("NeedsAttention")
    public Boolean needsAttention;

    /**
     * <p>The origin type. Valid values: PLAN for full-term plans and MANUAL for manual scheduling.</p>
     * 
     * <strong>example:</strong>
     * <p>PLAN</p>
     */
    @NameInMap("OriginType")
    public String originType;

    /**
     * <p>The content plan ID.</p>
     * 
     * <strong>example:</strong>
     * <p>plan_3f7a1c2e9b7d4a5f8c0e1d2b3a4c5d6e</p>
     */
    @NameInMap("PlanId")
    public String planId;

    /**
     * <p>The workspace ID, which refers to the appWorkspaceId for GEO workspaces of the brand marketing type.</p>
     * 
     * <strong>example:</strong>
     * <p>d4e5f60718293a4b5c6d7e8f90a1b2c3</p>
     */
    @NameInMap("ProjectId")
    public String projectId;

    /**
     * <p>The topic rationale.</p>
     * 
     * <strong>example:</strong>
     * <p>Users show high interest in the capabilities of AI website building products, making it a suitable entry point for brand awareness</p>
     */
    @NameInMap("Rationale")
    public String rationale;

    /**
     * <p>The recommended publishing channels.</p>
     */
    @NameInMap("RecommendedChannels")
    public java.util.List<String> recommendedChannels;

    /**
     * <p>The scheduled publish date in the yyyy-MM-dd format.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-10-12</p>
     */
    @NameInMap("ScheduledAt")
    public String scheduledAt;

    /**
     * <p>The reason for skipping.</p>
     * 
     * <strong>example:</strong>
     * <p>This topic is a duplicate of a published article and has been skipped</p>
     */
    @NameInMap("SkipReason")
    public String skipReason;

    /**
     * <p>The social media delivery status. Valid values: PENDING, RUNNING, FAILED, SUCCESS, and IGNORED. This field is empty if no record exists. Platform drafts are not considered successful.</p>
     * 
     * <strong>example:</strong>
     * <p>PENDING</p>
     */
    @NameInMap("SocialStatus")
    public String socialStatus;

    /**
     * <p>The topic status.</p>
     * 
     * <strong>example:</strong>
     * <p>PENDING</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <p>The content title.</p>
     * 
     * <strong>example:</strong>
     * <p>Core capabilities of the Wanxiaozhi AI website builder</p>
     */
    @NameInMap("Title")
    public String title;

    /**
     * <p>The topic ID.</p>
     * 
     * <strong>example:</strong>
     * <p>topic_3f7a1c2e9b7d4a5f8c0e1d2b3a4c5d6e</p>
     */
    @NameInMap("TopicId")
    public String topicId;

    /**
     * <p>The channel draft ID bound to the website delivery. This field is empty if no draft is created or no record exists.</p>
     * 
     * <strong>example:</strong>
     * <p>draft_example001</p>
     */
    @NameInMap("WebsiteDraftId")
    public String websiteDraftId;

    /**
     * <p>The website target ID for the entry. If delivery exists, the bound website is used. If no article is generated, the plan configuration is inherited.</p>
     * 
     * <strong>example:</strong>
     * <p>WS20261126000000000001</p>
     */
    @NameInMap("WebsiteId")
    public String websiteId;

    /**
     * <p>The website delivery status. Valid values: PENDING, RUNNING, UNKNOWN, FAILED, SUCCESS, and IGNORED. This field is empty if no record exists.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("WebsiteStatus")
    public String websiteStatus;

    /**
     * <p>The writing direction, which describes only the structure and perspective.</p>
     * 
     * <strong>example:</strong>
     * <p>Start with an overview of the product positioning, introduce the core capabilities in bullet points, and conclude with applicable scenarios</p>
     */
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
