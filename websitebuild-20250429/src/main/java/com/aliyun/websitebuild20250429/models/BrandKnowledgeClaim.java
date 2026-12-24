// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class BrandKnowledgeClaim extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>标准版服务每月 2,000 元起。</p>
     */
    @NameInMap("Claim")
    public String claim;

    /**
     * <strong>example:</strong>
     * <p>标准版服务每月 2,000 元起，含基础实施支持。</p>
     */
    @NameInMap("Excerpt")
    public String excerpt;

    /**
     * <strong>example:</strong>
     * <p>bkd_example001</p>
     */
    @NameInMap("SourceId")
    public String sourceId;

    /**
     * <strong>example:</strong>
     * <p>标准版服务手册</p>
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
