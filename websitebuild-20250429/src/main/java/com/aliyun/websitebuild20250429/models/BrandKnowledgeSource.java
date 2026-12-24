// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class BrandKnowledgeSource extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>示例科技提供企业软件服务。</p>
     */
    @NameInMap("Content")
    public String content;

    /**
     * <strong>example:</strong>
     * <p>e3b0c44298fc1c149afbf4c8996fb92427ae41e4649b934ca495991b7852b855</p>
     */
    @NameInMap("ContentHash")
    public String contentHash;

    /**
     * <strong>example:</strong>
     * <p>bkd_example001</p>
     */
    @NameInMap("DocumentId")
    public String documentId;

    /**
     * <strong>example:</strong>
     * <p><a href="https://example.com/about">https://example.com/about</a></p>
     */
    @NameInMap("SourceUrl")
    public String sourceUrl;

    public static BrandKnowledgeSource build(java.util.Map<String, ?> map) throws Exception {
        BrandKnowledgeSource self = new BrandKnowledgeSource();
        return TeaModel.build(map, self);
    }

    public BrandKnowledgeSource setContent(String content) {
        this.content = content;
        return this;
    }
    public String getContent() {
        return this.content;
    }

    public BrandKnowledgeSource setContentHash(String contentHash) {
        this.contentHash = contentHash;
        return this;
    }
    public String getContentHash() {
        return this.contentHash;
    }

    public BrandKnowledgeSource setDocumentId(String documentId) {
        this.documentId = documentId;
        return this;
    }
    public String getDocumentId() {
        return this.documentId;
    }

    public BrandKnowledgeSource setSourceUrl(String sourceUrl) {
        this.sourceUrl = sourceUrl;
        return this;
    }
    public String getSourceUrl() {
        return this.sourceUrl;
    }

}
