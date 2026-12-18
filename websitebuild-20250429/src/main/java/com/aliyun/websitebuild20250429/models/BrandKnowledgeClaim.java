// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class BrandKnowledgeClaim extends TeaModel {
    /**
     * <p>The claim in the material.</p>
     * 
     * <strong>example:</strong>
     * <p>Standard Edition service starts at 2,000 CNY per month</p>
     */
    @NameInMap("Claim")
    public String claim;

    /**
     * <p>The source text excerpt.</p>
     * 
     * <strong>example:</strong>
     * <p>Standard Edition service starts at 2,000 CNY per month, including basic implementation support</p>
     */
    @NameInMap("Excerpt")
    public String excerpt;

    /**
     * <p>The source material ID.</p>
     * 
     * <strong>example:</strong>
     * <p>bkd_example001</p>
     */
    @NameInMap("SourceId")
    public String sourceId;

    /**
     * <p>The source material name.</p>
     * 
     * <strong>example:</strong>
     * <p>Standard Edition service manual</p>
     */
    @NameInMap("SourceTitle")
    public String sourceTitle;

    public static BrandKnowledgeClaim build(java.util.Map<String, ?> map) throws Exception {
        BrandKnowledgeClaim self = new BrandKnowledgeClaim();
        return TeaModel.build(map, self);
    }

    public BrandKnowledgeClaim setClaim(String claim) {
        this.claim = claim;
        return this;
    }
    public String getClaim() {
        return this.claim;
    }

    public BrandKnowledgeClaim setExcerpt(String excerpt) {
        this.excerpt = excerpt;
        return this;
    }
    public String getExcerpt() {
        return this.excerpt;
    }

    public BrandKnowledgeClaim setSourceId(String sourceId) {
        this.sourceId = sourceId;
        return this;
    }
    public String getSourceId() {
        return this.sourceId;
    }

    public BrandKnowledgeClaim setSourceTitle(String sourceTitle) {
        this.sourceTitle = sourceTitle;
        return this;
    }
    public String getSourceTitle() {
        return this.sourceTitle;
    }

}
