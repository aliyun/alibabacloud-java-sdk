// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class CreateDistributionShrinkRequest extends TeaModel {
    /**
     * <p>The article ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>28733</p>
     */
    @NameInMap("ArticleId")
    public String articleId;

    /**
     * <p>The list of selected channels.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Channels")
    public String channelsShrink;

    /**
     * <p>The website selection request token. Keep this value unchanged for retries of the same request. The length must be 1 to 128 characters.</p>
     * 
     * <strong>example:</strong>
     * <p>selection-01-f86b72f5</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>The expected website draft version. Set this parameter to 0 for the first request, and use the most recently retrieved value for subsequent requests.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("ExpectedWebsiteDraftVersion")
    public Long expectedWebsiteDraftVersion;

    /**
     * <p>Specifies whether to explicitly take over the automatic delivery of this website, which requires manual submission.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("TakeOverWebsite")
    public Boolean takeOverWebsite;

    /**
     * <p>The target website ID for the current official website distribution. This does not change the ownership of the main draft, session, or plan.</p>
     * 
     * <strong>example:</strong>
     * <p>WS123456</p>
     */
    @NameInMap("WebsiteId")
    public String websiteId;

    public static CreateDistributionShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateDistributionShrinkRequest self = new CreateDistributionShrinkRequest();
        return TeaModel.build(map, self);
    }

    public CreateDistributionShrinkRequest setArticleId(String articleId) {
        this.articleId = articleId;
        return this;
    }
    public String getArticleId() {
        return this.articleId;
    }

    public CreateDistributionShrinkRequest setChannelsShrink(String channelsShrink) {
        this.channelsShrink = channelsShrink;
        return this;
    }
    public String getChannelsShrink() {
        return this.channelsShrink;
    }

    public CreateDistributionShrinkRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public CreateDistributionShrinkRequest setExpectedWebsiteDraftVersion(Long expectedWebsiteDraftVersion) {
        this.expectedWebsiteDraftVersion = expectedWebsiteDraftVersion;
        return this;
    }
    public Long getExpectedWebsiteDraftVersion() {
        return this.expectedWebsiteDraftVersion;
    }

    public CreateDistributionShrinkRequest setTakeOverWebsite(Boolean takeOverWebsite) {
        this.takeOverWebsite = takeOverWebsite;
        return this;
    }
    public Boolean getTakeOverWebsite() {
        return this.takeOverWebsite;
    }

    public CreateDistributionShrinkRequest setWebsiteId(String websiteId) {
        this.websiteId = websiteId;
        return this;
    }
    public String getWebsiteId() {
        return this.websiteId;
    }

}
