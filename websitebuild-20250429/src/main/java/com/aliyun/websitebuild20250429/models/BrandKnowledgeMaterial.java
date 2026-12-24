// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class BrandKnowledgeMaterial extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>bkd_example001</p>
     */
    @NameInMap("CurrentDocumentId")
    public String currentDocumentId;

    @NameInMap("Enabled")
    public Boolean enabled;

    /**
     * <strong>example:</strong>
     * <p>资料额度已满</p>
     */
    @NameInMap("ImportErrorMessage")
    public String importErrorMessage;

    /**
     * <strong>example:</strong>
     * <p>SUCCEEDED</p>
     */
    @NameInMap("ImportStatus")
    public String importStatus;

    /**
     * <strong>example:</strong>
     * <p>bkb_example001</p>
     */
    @NameInMap("KnowledgeBaseId")
    public String knowledgeBaseId;

    /**
     * <strong>example:</strong>
     * <p>bkm_example001</p>
     */
    @NameInMap("MaterialId")
    public String materialId;

    /**
     * <strong>example:</strong>
     * <p>官网产品介绍</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <strong>example:</strong>
     * <p>bkd_example002</p>
     */
    @NameInMap("PendingDocumentId")
    public String pendingDocumentId;

    /**
     * <strong>example:</strong>
     * <p>WEB</p>
     */
    @NameInMap("SourceType")
    public String sourceType;

    /**
     * <strong>example:</strong>
     * <p><a href="https://example.com/about">https://example.com/about</a></p>
     */
    @NameInMap("SourceUrl")
    public String sourceUrl;

    /**
     * <strong>example:</strong>
     * <p>ACTIVE</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("Version")
    public Long version;

    /**
     * <strong>example:</strong>
     * <p>WS20261126000000000001</p>
     */
    @NameInMap("WebsiteId")
    public String websiteId;

    public static BrandKnowledgeMaterial build(java.util.Map<String, ?> map) throws Exception {
        BrandKnowledgeMaterial self = new BrandKnowledgeMaterial();
        return TeaModel.build(map, self);
    }

    public BrandKnowledgeMaterial setCurrentDocumentId(String currentDocumentId) {
        this.currentDocumentId = currentDocumentId;
        return this;
    }
    public String getCurrentDocumentId() {
        return this.currentDocumentId;
    }

    public BrandKnowledgeMaterial setEnabled(Boolean enabled) {
        this.enabled = enabled;
        return this;
    }
    public Boolean getEnabled() {
        return this.enabled;
    }

    public BrandKnowledgeMaterial setImportErrorMessage(String importErrorMessage) {
        this.importErrorMessage = importErrorMessage;
        return this;
    }
    public String getImportErrorMessage() {
        return this.importErrorMessage;
    }

    public BrandKnowledgeMaterial setImportStatus(String importStatus) {
        this.importStatus = importStatus;
        return this;
    }
    public String getImportStatus() {
        return this.importStatus;
    }

    public BrandKnowledgeMaterial setKnowledgeBaseId(String knowledgeBaseId) {
        this.knowledgeBaseId = knowledgeBaseId;
        return this;
    }
    public String getKnowledgeBaseId() {
        return this.knowledgeBaseId;
    }

    public BrandKnowledgeMaterial setMaterialId(String materialId) {
        this.materialId = materialId;
        return this;
    }
    public String getMaterialId() {
        return this.materialId;
    }

    public BrandKnowledgeMaterial setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public BrandKnowledgeMaterial setPendingDocumentId(String pendingDocumentId) {
        this.pendingDocumentId = pendingDocumentId;
        return this;
    }
    public String getPendingDocumentId() {
        return this.pendingDocumentId;
    }

    public BrandKnowledgeMaterial setSourceType(String sourceType) {
        this.sourceType = sourceType;
        return this;
    }
    public String getSourceType() {
        return this.sourceType;
    }

    public BrandKnowledgeMaterial setSourceUrl(String sourceUrl) {
        this.sourceUrl = sourceUrl;
        return this;
    }
    public String getSourceUrl() {
        return this.sourceUrl;
    }

    public BrandKnowledgeMaterial setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public BrandKnowledgeMaterial setVersion(Long version) {
        this.version = version;
        return this;
    }
    public Long getVersion() {
        return this.version;
    }

    public BrandKnowledgeMaterial setWebsiteId(String websiteId) {
        this.websiteId = websiteId;
        return this;
    }
    public String getWebsiteId() {
        return this.websiteId;
    }

}
