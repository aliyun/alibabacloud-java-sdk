// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class MarketingContentTodo extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>article_example001</p>
     */
    @NameInMap("ArticleId")
    public String articleId;

    /**
     * <strong>example:</strong>
     * <p>conversation_example001</p>
     */
    @NameInMap("ConversationId")
    public String conversationId;

    /**
     * <strong>example:</strong>
     * <p>plan_example001</p>
     */
    @NameInMap("PlanId")
    public String planId;

    /**
     * <strong>example:</strong>
     * <p>AW20261126000000000001</p>
     */
    @NameInMap("ProjectId")
    public String projectId;

    /**
     * <strong>example:</strong>
     * <p>WEBSITE_PUBLISH_FAILED</p>
     */
    @NameInMap("Reason")
    public String reason;

    /**
     * <strong>example:</strong>
     * <p>2026-11-26</p>
     */
    @NameInMap("ScheduledAt")
    public String scheduledAt;

    /**
     * <strong>example:</strong>
     * <p>PENDING</p>
     */
    @NameInMap("SocialStatus")
    public String socialStatus;

    /**
     * <strong>example:</strong>
     * <p>关于示例科技</p>
     */
    @NameInMap("Title")
    public String title;

    /**
     * <strong>example:</strong>
     * <p>topic_example001</p>
     */
    @NameInMap("TopicId")
    public String topicId;

    /**
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("WebsiteStatus")
    public String websiteStatus;

    public static MarketingContentTodo build(java.util.Map<String, ?> map) throws Exception {
        MarketingContentTodo self = new MarketingContentTodo();
        return TeaModel.build(map, self);
    }

    public MarketingContentTodo setArticleId(String articleId) {
        this.articleId = articleId;
        return this;
    }
    public String getArticleId() {
        return this.articleId;
    }

    public MarketingContentTodo setConversationId(String conversationId) {
        this.conversationId = conversationId;
        return this;
    }
    public String getConversationId() {
        return this.conversationId;
    }

    public MarketingContentTodo setPlanId(String planId) {
        this.planId = planId;
        return this;
    }
    public String getPlanId() {
        return this.planId;
    }

    public MarketingContentTodo setProjectId(String projectId) {
        this.projectId = projectId;
        return this;
    }
    public String getProjectId() {
        return this.projectId;
    }

    public MarketingContentTodo setReason(String reason) {
        this.reason = reason;
        return this;
    }
    public String getReason() {
        return this.reason;
    }

    public MarketingContentTodo setScheduledAt(String scheduledAt) {
        this.scheduledAt = scheduledAt;
        return this;
    }
    public String getScheduledAt() {
        return this.scheduledAt;
    }

    public MarketingContentTodo setSocialStatus(String socialStatus) {
        this.socialStatus = socialStatus;
        return this;
    }
    public String getSocialStatus() {
        return this.socialStatus;
    }

    public MarketingContentTodo setTitle(String title) {
        this.title = title;
        return this;
    }
    public String getTitle() {
        return this.title;
    }

    public MarketingContentTodo setTopicId(String topicId) {
        this.topicId = topicId;
        return this;
    }
    public String getTopicId() {
        return this.topicId;
    }

    public MarketingContentTodo setWebsiteStatus(String websiteStatus) {
        this.websiteStatus = websiteStatus;
        return this;
    }
    public String getWebsiteStatus() {
        return this.websiteStatus;
    }

}
