// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class BrandKnowledgeWebsitePage extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>2026-11-26T08:00:00Z</p>
     */
    @NameInMap("CapturedAt")
    public String capturedAt;

    /**
     * <strong>example:</strong>
     * <p>网页读取失败</p>
     */
    @NameInMap("ErrorMessage")
    public String errorMessage;

    /**
     * <strong>example:</strong>
     * <p>bkm_example001</p>
     */
    @NameInMap("ExistingMaterialId")
    public String existingMaterialId;

    /**
     * <strong>example:</strong>
     * <p><a href="https://example.com/company/about">https://example.com/company/about</a></p>
     */
    @NameInMap("FinalUrl")
    public String finalUrl;

    /**
     * <strong>example:</strong>
     * <p>BrandKnowledge.ImportFailed</p>
     */
    @NameInMap("ImportErrorCode")
    public String importErrorCode;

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
     * <p>bwp_example001</p>
     */
    @NameInMap("PageId")
    public String pageId;

    /**
     * <strong>example:</strong>
     * <p>READY</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <strong>example:</strong>
     * <p>关于示例科技</p>
     */
    @NameInMap("Title")
    public String title;

    /**
     * <strong>example:</strong>
     * <p><a href="https://example.com/about">https://example.com/about</a></p>
     */
    @NameInMap("Url")
    public String url;

    public static BrandKnowledgeWebsitePage build(java.util.Map<String, ?> map) throws Exception {
        BrandKnowledgeWebsitePage self = new BrandKnowledgeWebsitePage();
        return TeaModel.build(map, self);
    }

    public BrandKnowledgeWebsitePage setCapturedAt(String capturedAt) {
        this.capturedAt = capturedAt;
        return this;
    }
    public String getCapturedAt() {
        return this.capturedAt;
    }

    public BrandKnowledgeWebsitePage setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }
    public String getErrorMessage() {
        return this.errorMessage;
    }

    public BrandKnowledgeWebsitePage setExistingMaterialId(String existingMaterialId) {
        this.existingMaterialId = existingMaterialId;
        return this;
    }
    public String getExistingMaterialId() {
        return this.existingMaterialId;
    }

    public BrandKnowledgeWebsitePage setFinalUrl(String finalUrl) {
        this.finalUrl = finalUrl;
        return this;
    }
    public String getFinalUrl() {
        return this.finalUrl;
    }

    public BrandKnowledgeWebsitePage setImportErrorCode(String importErrorCode) {
        this.importErrorCode = importErrorCode;
        return this;
    }
    public String getImportErrorCode() {
        return this.importErrorCode;
    }

    public BrandKnowledgeWebsitePage setImportErrorMessage(String importErrorMessage) {
        this.importErrorMessage = importErrorMessage;
        return this;
    }
    public String getImportErrorMessage() {
        return this.importErrorMessage;
    }

    public BrandKnowledgeWebsitePage setImportStatus(String importStatus) {
        this.importStatus = importStatus;
        return this;
    }
    public String getImportStatus() {
        return this.importStatus;
    }

    public BrandKnowledgeWebsitePage setPageId(String pageId) {
        this.pageId = pageId;
        return this;
    }
    public String getPageId() {
        return this.pageId;
    }

    public BrandKnowledgeWebsitePage setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public BrandKnowledgeWebsitePage setTitle(String title) {
        this.title = title;
        return this;
    }
    public String getTitle() {
        return this.title;
    }

    public BrandKnowledgeWebsitePage setUrl(String url) {
        this.url = url;
        return this;
    }
    public String getUrl() {
        return this.url;
    }

}
