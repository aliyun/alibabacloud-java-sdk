// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class BrandKnowledgeIntakePreview extends TeaModel {
    /**
     * <p>The extracted or parsed body text.</p>
     * 
     * <strong>example:</strong>
     * <p>Example Technology provides enterprise software services</p>
     */
    @NameInMap("Content")
    public String content;

    /**
     * <p>The brand or collection target profile.</p>
     * 
     * <strong>example:</strong>
     * <p>Provides software services to enterprises</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The list of web pages discovered or processed.</p>
     */
    @NameInMap("Pages")
    public java.util.List<BrandKnowledgePageLink> pages;

    /**
     * <p>The source web address of the data.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://example.com/about">https://example.com/about</a></p>
     */
    @NameInMap("SourceUrl")
    public String sourceUrl;

    /**
     * <p>The web page or content title.</p>
     * 
     * <strong>example:</strong>
     * <p>About Example Technology</p>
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
