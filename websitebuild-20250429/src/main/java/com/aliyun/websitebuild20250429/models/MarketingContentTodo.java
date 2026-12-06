// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class MarketingContentTodo extends TeaModel {
    /**
     * <p>The article ID.</p>
     * 
     * <strong>example:</strong>
     * <p>article_example001</p>
     */
    @NameInMap("ArticleId")
    public String articleId;

    /**
     * <p>The article creation session ID.</p>
     * 
     * <strong>example:</strong>
     * <p>conversation_example001</p>
     */
    @NameInMap("ConversationId")
    public String conversationId;

    /**
     * <p>The content creation plan ID.</p>
     * 
     * <strong>example:</strong>
     * <p>plan_example001</p>
     */
    @NameInMap("PlanId")
    public String planId;

    /**
     * <p>The GEO project ID.</p>
     * 
     * <strong>example:</strong>
     * <p>AW20261126000000000001</p>
     */
    @NameInMap("ProjectId")
    public String projectId;

    /**
     * <p>The reason for adding the entry to the to-do list.</p>
     * 
     * <strong>example:</strong>
     * <p>WEBSITE_PUBLISH_FAILED</p>
     */
    @NameInMap("Reason")
    public String reason;

    /**
     * <p>The scheduled publication date of the entry in yyyy-MM-dd format.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-11-26</p>
     */
    @NameInMap("ScheduledAt")
    public String scheduledAt;

    /**
     * <p>The distribution status of the social media channel.</p>
     * 
     * <strong>example:</strong>
     * <p>PENDING</p>
     */
    @NameInMap("SocialStatus")
    public String socialStatus;

    /**
     * <p>The web page or content title.</p>
     * 
     * <strong>example:</strong>
     * <p>About Example Technology</p>
     */
    @NameInMap("Title")
    public String title;

    /**
     * <p>The calendar topic ID.</p>
     * 
     * <strong>example:</strong>
     * <p>topic_example001</p>
     */
    @NameInMap("TopicId")
    public String topicId;

    /**
     * <p>The distribution status of the official website channel.</p>
     * 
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
