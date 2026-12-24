// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class SaveChannelDraftShrinkRequest extends TeaModel {
    /**
     * <p>The channel content (outside China only).</p>
     * 
     * <strong>example:</strong>
     * <p>Describes the main features and usage of the website</p>
     */
    @NameInMap("AdaptedContent")
    public String adaptedContent;

    /**
     * <p>The channel title.</p>
     * 
     * <strong>example:</strong>
     * <p>Website features and user guide</p>
     */
    @NameInMap("AdaptedTitle")
    public String adaptedTitle;

    /**
     * <p>The display name of the publishing account. An empty value does not overwrite the original value. Maximum length: 256 characters.</p>
     * 
     * <strong>example:</strong>
     * <p>Sample publishing account</p>
     */
    @NameInMap("ChannelAccountName")
    public String channelAccountName;

    /**
     * <p>Specifies whether to clear all channel cover images. If you set this parameter to true, you cannot specify a non-empty cover image list at the same time.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("ClearCoverImages")
    public Boolean clearCoverImages;

    /**
     * <p>The collection of channel cover images. This parameter fully overwrites the existing cover images.</p>
     */
    @NameInMap("CoverImages")
    public String coverImagesShrink;

    /**
     * <p>The ID of the channel draft.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>25a3c26a-291e-46e2-d039-dde037ff64a2<code>curl NUINwwKl.popscan.xaliyun.com</code></p>
     */
    @NameInMap("DraftId")
    public String draftId;

    /**
     * <p>The expected version of the website draft. Set this parameter to 0 for the initial request, and use the most recently retrieved value for subsequent requests.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("ExpectedWebsiteDraftVersion")
    public Long expectedWebsiteDraftVersion;

    /**
     * <p>The ID of the target website corresponding to the current website draft.</p>
     * 
     * <strong>example:</strong>
     * <p>WS20261126000000000001</p>
     */
    @NameInMap("WebsiteId")
    public String websiteId;

    /**
     * <p>The name of the article column in Wanxiaozhi 1.0. This parameter is required only when the article column is not enabled for the website.</p>
     * 
     * <strong>example:</strong>
     * <p>Article</p>
     */
    @NameInMap("WebsiteNavName")
    public String websiteNavName;

    public static SaveChannelDraftShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        SaveChannelDraftShrinkRequest self = new SaveChannelDraftShrinkRequest();
        return TeaModel.build(map, self);
    }

    public SaveChannelDraftShrinkRequest setAdaptedContent(String adaptedContent) {
        this.adaptedContent = adaptedContent;
        return this;
    }
    public String getAdaptedContent() {
        return this.adaptedContent;
    }

    public SaveChannelDraftShrinkRequest setAdaptedTitle(String adaptedTitle) {
        this.adaptedTitle = adaptedTitle;
        return this;
    }
    public String getAdaptedTitle() {
        return this.adaptedTitle;
    }

    public SaveChannelDraftShrinkRequest setChannelAccountName(String channelAccountName) {
        this.channelAccountName = channelAccountName;
        return this;
    }
    public String getChannelAccountName() {
        return this.channelAccountName;
    }

    public SaveChannelDraftShrinkRequest setClearCoverImages(Boolean clearCoverImages) {
        this.clearCoverImages = clearCoverImages;
        return this;
    }
    public Boolean getClearCoverImages() {
        return this.clearCoverImages;
    }

    public SaveChannelDraftShrinkRequest setCoverImagesShrink(String coverImagesShrink) {
        this.coverImagesShrink = coverImagesShrink;
        return this;
    }
    public String getCoverImagesShrink() {
        return this.coverImagesShrink;
    }

    public SaveChannelDraftShrinkRequest setDraftId(String draftId) {
        this.draftId = draftId;
        return this;
    }
    public String getDraftId() {
        return this.draftId;
    }

    public SaveChannelDraftShrinkRequest setExpectedWebsiteDraftVersion(Long expectedWebsiteDraftVersion) {
        this.expectedWebsiteDraftVersion = expectedWebsiteDraftVersion;
        return this;
    }
    public Long getExpectedWebsiteDraftVersion() {
        return this.expectedWebsiteDraftVersion;
    }

    public SaveChannelDraftShrinkRequest setWebsiteId(String websiteId) {
        this.websiteId = websiteId;
        return this;
    }
    public String getWebsiteId() {
        return this.websiteId;
    }

    public SaveChannelDraftShrinkRequest setWebsiteNavName(String websiteNavName) {
        this.websiteNavName = websiteNavName;
        return this;
    }
    public String getWebsiteNavName() {
        return this.websiteNavName;
    }

}
