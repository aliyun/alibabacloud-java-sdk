// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class BrandKnowledgeInitialImport extends TeaModel {
    @NameInMap("Analysis")
    public BrandKnowledgeProfileAnalysis analysis;

    /**
     * <strong>example:</strong>
     * <p>3</p>
     */
    @NameInMap("CompletedCount")
    public Integer completedCount;

    @NameInMap("DocumentIds")
    public java.util.List<String> documentIds;

    /**
     * <strong>example:</strong>
     * <p>BrandKnowledge.ImportFailed</p>
     */
    @NameInMap("ErrorCode")
    public String errorCode;

    /**
     * <strong>example:</strong>
     * <p>网页读取失败</p>
     */
    @NameInMap("ErrorMessage")
    public String errorMessage;

    /**
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("ExpectedVersion")
    public Long expectedVersion;

    /**
     * <strong>example:</strong>
     * <p>bkb_example001</p>
     */
    @NameInMap("KnowledgeBaseId")
    public String knowledgeBaseId;

    /**
     * <strong>example:</strong>
     * <p>COMPLETE</p>
     */
    @NameInMap("Phase")
    public String phase;

    /**
     * <strong>example:</strong>
     * <p>SUCCEEDED</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <strong>example:</strong>
     * <p>bki_example001</p>
     */
    @NameInMap("TaskId")
    public String taskId;

    /**
     * <strong>example:</strong>
     * <p>4</p>
     */
    @NameInMap("TotalCount")
    public Integer totalCount;

    @NameInMap("Urls")
    public java.util.List<String> urls;

    /**
     * <strong>example:</strong>
     * <p>WS20261126000000000001</p>
     */
    @NameInMap("WebsiteId")
    public String websiteId;

    public static BrandKnowledgeInitialImport build(java.util.Map<String, ?> map) throws Exception {
        BrandKnowledgeInitialImport self = new BrandKnowledgeInitialImport();
        return TeaModel.build(map, self);
    }

    public BrandKnowledgeInitialImport setAnalysis(BrandKnowledgeProfileAnalysis analysis) {
        this.analysis = analysis;
        return this;
    }
    public BrandKnowledgeProfileAnalysis getAnalysis() {
        return this.analysis;
    }

    public BrandKnowledgeInitialImport setCompletedCount(Integer completedCount) {
        this.completedCount = completedCount;
        return this;
    }
    public Integer getCompletedCount() {
        return this.completedCount;
    }

    public BrandKnowledgeInitialImport setDocumentIds(java.util.List<String> documentIds) {
        this.documentIds = documentIds;
        return this;
    }
    public java.util.List<String> getDocumentIds() {
        return this.documentIds;
    }

    public BrandKnowledgeInitialImport setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public BrandKnowledgeInitialImport setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }
    public String getErrorMessage() {
        return this.errorMessage;
    }

    public BrandKnowledgeInitialImport setExpectedVersion(Long expectedVersion) {
        this.expectedVersion = expectedVersion;
        return this;
    }
    public Long getExpectedVersion() {
        return this.expectedVersion;
    }

    public BrandKnowledgeInitialImport setKnowledgeBaseId(String knowledgeBaseId) {
        this.knowledgeBaseId = knowledgeBaseId;
        return this;
    }
    public String getKnowledgeBaseId() {
        return this.knowledgeBaseId;
    }

    public BrandKnowledgeInitialImport setPhase(String phase) {
        this.phase = phase;
        return this;
    }
    public String getPhase() {
        return this.phase;
    }

    public BrandKnowledgeInitialImport setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public BrandKnowledgeInitialImport setTaskId(String taskId) {
        this.taskId = taskId;
        return this;
    }
    public String getTaskId() {
        return this.taskId;
    }

    public BrandKnowledgeInitialImport setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public BrandKnowledgeInitialImport setUrls(java.util.List<String> urls) {
        this.urls = urls;
        return this;
    }
    public java.util.List<String> getUrls() {
        return this.urls;
    }

    public BrandKnowledgeInitialImport setWebsiteId(String websiteId) {
        this.websiteId = websiteId;
        return this;
    }
    public String getWebsiteId() {
        return this.websiteId;
    }

}
