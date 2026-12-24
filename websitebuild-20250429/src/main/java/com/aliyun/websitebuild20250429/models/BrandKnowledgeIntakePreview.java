// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class BrandKnowledgeIntakePreview extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>示例科技提供企业软件服务。</p>
     */
    @NameInMap("Content")
    public String content;

    /**
     * <strong>example:</strong>
     * <p>面向企业提供软件服务</p>
     */
    @NameInMap("Description")
    public String description;

    @NameInMap("Pages")
    public java.util.List<BrandKnowledgePageLink> pages;

    /**
     * <strong>example:</strong>
     * <p><a href="https://example.com/about">https://example.com/about</a></p>
     */
    @NameInMap("SourceUrl")
    public String sourceUrl;

    /**
     * <strong>example:</strong>
     * <p>关于示例科技</p>
     */
    @NameInMap("Title")
    public String title;

    public static BrandKnowledgeIntakePreview build(java.util.Map<String, ?> map) throws Exception {
        BrandKnowledgeIntakePreview self = new BrandKnowledgeIntakePreview();
        return TeaModel.build(map, self);
    }

    public BrandKnowledgeIntakePreview setContent(String content) {
        this.content = content;
        return this;
    }
    public String getContent() {
        return this.content;
    }

    public BrandKnowledgeIntakePreview setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public BrandKnowledgeIntakePreview setPages(java.util.List<BrandKnowledgePageLink> pages) {
        this.pages = pages;
        return this;
    }
    public java.util.List<BrandKnowledgePageLink> getPages() {
        return this.pages;
    }

    public BrandKnowledgeIntakePreview setSourceUrl(String sourceUrl) {
        this.sourceUrl = sourceUrl;
        return this;
    }
    public String getSourceUrl() {
        return this.sourceUrl;
    }

    public BrandKnowledgeIntakePreview setTitle(String title) {
        this.title = title;
        return this;
    }
    public String getTitle() {
        return this.title;
    }

}
