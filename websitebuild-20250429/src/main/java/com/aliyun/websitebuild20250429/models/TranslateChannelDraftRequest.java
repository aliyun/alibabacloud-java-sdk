// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class TranslateChannelDraftRequest extends TeaModel {
    /**
     * <p>The ID of the channel draft.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>draft-789</p>
     */
    @NameInMap("DraftId")
    public String draftId;

    /**
     * <p>The expected version of the website draft. Set this parameter to 0 for the first request, and use the most recently retrieved value for subsequent requests.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("ExpectedWebsiteDraftVersion")
    public Long expectedWebsiteDraftVersion;

    /**
     * <p>The ID of the target website for the current website draft.</p>
     * 
     * <strong>example:</strong>
     * <p>WS20261126000000000001</p>
     */
    @NameInMap("WebsiteId")
    public String websiteId;

    public static TranslateChannelDraftRequest build(java.util.Map<String, ?> map) throws Exception {
        TranslateChannelDraftRequest self = new TranslateChannelDraftRequest();
        return TeaModel.build(map, self);
    }

    public TranslateChannelDraftRequest setDraftId(String draftId) {
        this.draftId = draftId;
        return this;
    }
    public String getDraftId() {
        return this.draftId;
    }

    public TranslateChannelDraftRequest setExpectedWebsiteDraftVersion(Long expectedWebsiteDraftVersion) {
        this.expectedWebsiteDraftVersion = expectedWebsiteDraftVersion;
        return this;
    }
    public Long getExpectedWebsiteDraftVersion() {
        return this.expectedWebsiteDraftVersion;
    }

    public TranslateChannelDraftRequest setWebsiteId(String websiteId) {
        this.websiteId = websiteId;
        return this;
    }
    public String getWebsiteId() {
        return this.websiteId;
    }

}
