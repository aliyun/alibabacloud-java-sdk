// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class RewriteChannelTitleRequest extends TeaModel {
    /**
     * <p>The channel draft ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>7c80359e-835d-4871-a971-8400d008828b</p>
     */
    @NameInMap("DraftId")
    public String draftId;

    /**
     * <p>The expected version of the website draft. Set this parameter to 0 for the first request and use the most recently retrieved value for subsequent requests.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("ExpectedWebsiteDraftVersion")
    public Long expectedWebsiteDraftVersion;

    /**
     * <p>The custom requirement specified by the user. This parameter is optional and accepts free text.</p>
     * 
     * <strong>example:</strong>
     * <p>Highlight the main features and keep the title concise and clear</p>
     */
    @NameInMap("UserRequirement")
    public String userRequirement;

    /**
     * <p>The ID of the target website corresponding to the current website draft.</p>
     * 
     * <strong>example:</strong>
     * <p>WS20261126000000000001</p>
     */
    @NameInMap("WebsiteId")
    public String websiteId;

    public static RewriteChannelTitleRequest build(java.util.Map<String, ?> map) throws Exception {
        RewriteChannelTitleRequest self = new RewriteChannelTitleRequest();
        return TeaModel.build(map, self);
    }

    public RewriteChannelTitleRequest setDraftId(String draftId) {
        this.draftId = draftId;
        return this;
    }
    public String getDraftId() {
        return this.draftId;
    }

    public RewriteChannelTitleRequest setExpectedWebsiteDraftVersion(Long expectedWebsiteDraftVersion) {
        this.expectedWebsiteDraftVersion = expectedWebsiteDraftVersion;
        return this;
    }
    public Long getExpectedWebsiteDraftVersion() {
        return this.expectedWebsiteDraftVersion;
    }

    public RewriteChannelTitleRequest setUserRequirement(String userRequirement) {
        this.userRequirement = userRequirement;
        return this;
    }
    public String getUserRequirement() {
        return this.userRequirement;
    }

    public RewriteChannelTitleRequest setWebsiteId(String websiteId) {
        this.websiteId = websiteId;
        return this;
    }
    public String getWebsiteId() {
        return this.websiteId;
    }

}
