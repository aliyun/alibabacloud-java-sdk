// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class BrandKnowledgeDocument extends TeaModel {
    @NameInMap("ContentSufficient")
    public Boolean contentSufficient;

    @NameInMap("ContentType")
    public String contentType;

    @NameInMap("CreatedAt")
    public Long createdAt;

    @NameInMap("Deletable")
    public Boolean deletable;

    @NameInMap("DisplayTitle")
    public String displayTitle;

    @NameInMap("DocCategory")
    public String docCategory;

    @NameInMap("DocumentId")
    public String documentId;

    @NameInMap("Enabled")
    public Boolean enabled;

    @NameInMap("ErrorCode")
    public String errorCode;

    @NameInMap("ErrorMessage")
    public String errorMessage;

    @NameInMap("FileSize")
    public Long fileSize;

    @NameInMap("KeyTopics")
    public java.util.List<String> keyTopics;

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

    @NameInMap("OneLineSummary")
    public String oneLineSummary;

    @NameInMap("OriginalName")
    public String originalName;

    @NameInMap("ProjectId")
    public String projectId;

    @NameInMap("ReadyAt")
    public Long readyAt;

    @NameInMap("Status")
    public String status;

    @NameInMap("StatusMessage")
    public String statusMessage;

    @NameInMap("SummaryErrorCode")
    public String summaryErrorCode;

    @NameInMap("SummaryStatus")
    public String summaryStatus;

    @NameInMap("UpdatedAt")
    public Long updatedAt;

    public static BrandKnowledgeDocument build(java.util.Map<String, ?> map) throws Exception {
        BrandKnowledgeDocument self = new BrandKnowledgeDocument();
        return TeaModel.build(map, self);
    }

    public BrandKnowledgeDocument setContentSufficient(Boolean contentSufficient) {
        this.contentSufficient = contentSufficient;
        return this;
    }
    public Boolean getContentSufficient() {
        return this.contentSufficient;
    }

    public BrandKnowledgeDocument setContentType(String contentType) {
        this.contentType = contentType;
        return this;
    }
    public String getContentType() {
        return this.contentType;
    }

    public BrandKnowledgeDocument setCreatedAt(Long createdAt) {
        this.createdAt = createdAt;
        return this;
    }
    public Long getCreatedAt() {
        return this.createdAt;
    }

    public BrandKnowledgeDocument setDeletable(Boolean deletable) {
        this.deletable = deletable;
        return this;
    }
    public Boolean getDeletable() {
        return this.deletable;
    }

    public BrandKnowledgeDocument setDisplayTitle(String displayTitle) {
        this.displayTitle = displayTitle;
        return this;
    }
    public String getDisplayTitle() {
        return this.displayTitle;
    }

    public BrandKnowledgeDocument setDocCategory(String docCategory) {
        this.docCategory = docCategory;
        return this;
    }
    public String getDocCategory() {
        return this.docCategory;
    }

    public BrandKnowledgeDocument setDocumentId(String documentId) {
        this.documentId = documentId;
        return this;
    }
    public String getDocumentId() {
        return this.documentId;
    }

    public BrandKnowledgeDocument setEnabled(Boolean enabled) {
        this.enabled = enabled;
        return this;
    }
    public Boolean getEnabled() {
        return this.enabled;
    }

    public BrandKnowledgeDocument setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public BrandKnowledgeDocument setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }
    public String getErrorMessage() {
        return this.errorMessage;
    }

    public BrandKnowledgeDocument setFileSize(Long fileSize) {
        this.fileSize = fileSize;
        return this;
    }
    public Long getFileSize() {
        return this.fileSize;
    }

    public BrandKnowledgeDocument setKeyTopics(java.util.List<String> keyTopics) {
        this.keyTopics = keyTopics;
        return this;
    }
    public java.util.List<String> getKeyTopics() {
        return this.keyTopics;
    }

    public BrandKnowledgeDocument setKnowledgeBaseId(String knowledgeBaseId) {
        this.knowledgeBaseId = knowledgeBaseId;
        return this;
    }
    public String getKnowledgeBaseId() {
        return this.knowledgeBaseId;
    }

    public BrandKnowledgeDocument setMaterialId(String materialId) {
        this.materialId = materialId;
        return this;
    }
    public String getMaterialId() {
        return this.materialId;
    }

    public BrandKnowledgeDocument setOneLineSummary(String oneLineSummary) {
        this.oneLineSummary = oneLineSummary;
        return this;
    }
    public String getOneLineSummary() {
        return this.oneLineSummary;
    }

    public BrandKnowledgeDocument setOriginalName(String originalName) {
        this.originalName = originalName;
        return this;
    }
    public String getOriginalName() {
        return this.originalName;
    }

    public BrandKnowledgeDocument setProjectId(String projectId) {
        this.projectId = projectId;
        return this;
    }
    public String getProjectId() {
        return this.projectId;
    }

    public BrandKnowledgeDocument setReadyAt(Long readyAt) {
        this.readyAt = readyAt;
        return this;
    }
    public Long getReadyAt() {
        return this.readyAt;
    }

    public BrandKnowledgeDocument setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public BrandKnowledgeDocument setStatusMessage(String statusMessage) {
        this.statusMessage = statusMessage;
        return this;
    }
    public String getStatusMessage() {
        return this.statusMessage;
    }

    public BrandKnowledgeDocument setSummaryErrorCode(String summaryErrorCode) {
        this.summaryErrorCode = summaryErrorCode;
        return this;
    }
    public String getSummaryErrorCode() {
        return this.summaryErrorCode;
    }

    public BrandKnowledgeDocument setSummaryStatus(String summaryStatus) {
        this.summaryStatus = summaryStatus;
        return this;
    }
    public String getSummaryStatus() {
        return this.summaryStatus;
    }

    public BrandKnowledgeDocument setUpdatedAt(Long updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }
    public Long getUpdatedAt() {
        return this.updatedAt;
    }

}
