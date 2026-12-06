// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class BrandKnowledgeProfileEvidence extends TeaModel {
    /**
     * <p>The excerpt from the original text used to support brand analysis.</p>
     * 
     * <strong>example:</strong>
     * <p>Provides enterprise collaboration software and implementation services</p>
     */
    @NameInMap("Excerpt")
    public String excerpt;

    /**
     * <p>The brand profile field corresponding to the evidence.</p>
     * 
     * <strong>example:</strong>
     * <p>positioning</p>
     */
    @NameInMap("Field")
    public String field;

    /**
     * <p>The ID of the web page in the collection batch.</p>
     * 
     * <strong>example:</strong>
     * <p>bwp_example001</p>
     */
    @NameInMap("PageId")
    public String pageId;

    /**
     * <p>The original web address.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://example.com/about">https://example.com/about</a></p>
     */
    @NameInMap("Url")
    public String url;

    public static BrandKnowledgeProfileEvidence build(java.util.Map<String, ?> map) throws Exception {
        BrandKnowledgeProfileEvidence self = new BrandKnowledgeProfileEvidence();
        return TeaModel.build(map, self);
    }

    public BrandKnowledgeProfileEvidence setExcerpt(String excerpt) {
        this.excerpt = excerpt;
        return this;
    }
    public String getExcerpt() {
        return this.excerpt;
    }

    public BrandKnowledgeProfileEvidence setField(String field) {
        this.field = field;
        return this;
    }
    public String getField() {
        return this.field;
    }

    public BrandKnowledgeProfileEvidence setPageId(String pageId) {
        this.pageId = pageId;
        return this;
    }
    public String getPageId() {
        return this.pageId;
    }

    public BrandKnowledgeProfileEvidence setUrl(String url) {
        this.url = url;
        return this;
    }
    public String getUrl() {
        return this.url;
    }

}
