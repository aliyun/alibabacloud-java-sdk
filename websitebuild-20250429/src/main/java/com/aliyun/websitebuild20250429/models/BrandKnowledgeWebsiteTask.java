// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class BrandKnowledgeWebsiteTask extends TeaModel {
    @NameInMap("Analysis")
    public BrandKnowledgeProfileAnalysis analysis;

    /**
     * <strong>example:</strong>
     * <p>SUCCEEDED</p>
     */
    @NameInMap("AnalysisStatus")
    public String analysisStatus;

    /**
     * <strong>example:</strong>
     * <p>示例科技</p>
     */
    @NameInMap("BrandName")
    public String brandName;

    /**
     * <strong>example:</strong>
     * <p>SPECIFIED_URLS</p>
     */
    @NameInMap("CaptureScope")
    public String captureScope;

    /**
     * <strong>example:</strong>
     * <p>2026-12-11T04:00:00Z</p>
     */
    @NameInMap("DeadlineAt")
    public String deadlineAt;

    /**
     * <strong>example:</strong>
     * <p>面向企业提供软件服务</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <strong>example:</strong>
     * <p>GEO_BRAND_OFFICIAL_SITE_UNREADABLE</p>
     */
    @NameInMap("ErrorCode")
    public String errorCode;

    /**
     * <strong>example:</strong>
     * <p>网页读取失败</p>
     */
    @NameInMap("ErrorMessage")
    public String errorMessage;

    @NameInMap("Evidence")
    public java.util.List<BrandKnowledgeProfileEvidence> evidence;

    /**
     * <strong>example:</strong>
     * <p>[&quot;示例科技&quot;]</p>
     */
    @NameInMap("IdentifierList")
    public java.util.List<String> identifierList;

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
     * <p>SUCCEEDED</p>
     */
    @NameInMap("LatestAnalysisStatus")
    public String latestAnalysisStatus;

    /**
     * <strong>example:</strong>
     * <p>SUCCEEDED</p>
     */
    @NameInMap("LatestFetchStatus")
    public String latestFetchStatus;

    /**
     * <strong>example:</strong>
     * <p>SUCCEEDED</p>
     */
    @NameInMap("LatestImportStatus")
    public String latestImportStatus;

    @NameInMap("Pages")
    public java.util.List<BrandKnowledgeWebsitePage> pages;

    /**
     * <strong>example:</strong>
     * <p>COMPLETE</p>
     */
    @NameInMap("Phase")
    public String phase;

    @NameInMap("PlatformFallback")
    public Boolean platformFallback;

    /**
     * <strong>example:</strong>
     * <p>bkm_example001</p>
     */
    @NameInMap("RefreshMaterialId")
    public String refreshMaterialId;

    /**
     * <strong>example:</strong>
     * <p>{&quot;brandName&quot;:&quot;示例科技&quot;,&quot;description&quot;:&quot;面向企业提供协同软件&quot;,&quot;competitors&quot;:[],&quot;unknowns&quot;:[],&quot;sourcePageIds&quot;:[&quot;page_example001&quot;]}</p>
     */
    @NameInMap("ResearchJson")
    public String researchJson;

    /**
     * <strong>example:</strong>
     * <p>已确认主营业务，暂未找到可核实的公司主体名称。</p>
     */
    @NameInMap("ResearchReason")
    public String researchReason;

    /**
     * <strong>example:</strong>
     * <p>PARTIAL</p>
     */
    @NameInMap("ResearchStatus")
    public String researchStatus;

    /**
     * <strong>example:</strong>
     * <p>CUSTOM</p>
     */
    @NameInMap("SourceDomainType")
    public String sourceDomainType;

    /**
     * <strong>example:</strong>
     * <p><a href="https://example.com/about">https://example.com/about</a></p>
     */
    @NameInMap("SourceUrl")
    public String sourceUrl;

    /**
     * <strong>example:</strong>
     * <p>SUCCEEDED</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <strong>example:</strong>
     * <p>bwb_example001</p>
     */
    @NameInMap("TaskId")
    public String taskId;

    public static BrandKnowledgeWebsiteTask build(java.util.Map<String, ?> map) throws Exception {
        BrandKnowledgeWebsiteTask self = new BrandKnowledgeWebsiteTask();
        return TeaModel.build(map, self);
    }

    public BrandKnowledgeWebsiteTask setAnalysis(BrandKnowledgeProfileAnalysis analysis) {
        this.analysis = analysis;
        return this;
    }
    public BrandKnowledgeProfileAnalysis getAnalysis() {
        return this.analysis;
    }

    public BrandKnowledgeWebsiteTask setAnalysisStatus(String analysisStatus) {
        this.analysisStatus = analysisStatus;
        return this;
    }
    public String getAnalysisStatus() {
        return this.analysisStatus;
    }

    public BrandKnowledgeWebsiteTask setBrandName(String brandName) {
        this.brandName = brandName;
        return this;
    }
    public String getBrandName() {
        return this.brandName;
    }

    public BrandKnowledgeWebsiteTask setCaptureScope(String captureScope) {
        this.captureScope = captureScope;
        return this;
    }
    public String getCaptureScope() {
        return this.captureScope;
    }

    public BrandKnowledgeWebsiteTask setDeadlineAt(String deadlineAt) {
        this.deadlineAt = deadlineAt;
        return this;
    }
    public String getDeadlineAt() {
        return this.deadlineAt;
    }

    public BrandKnowledgeWebsiteTask setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public BrandKnowledgeWebsiteTask setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public BrandKnowledgeWebsiteTask setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }
    public String getErrorMessage() {
        return this.errorMessage;
    }

    public BrandKnowledgeWebsiteTask setEvidence(java.util.List<BrandKnowledgeProfileEvidence> evidence) {
        this.evidence = evidence;
        return this;
    }
    public java.util.List<BrandKnowledgeProfileEvidence> getEvidence() {
        return this.evidence;
    }

    public BrandKnowledgeWebsiteTask setIdentifierList(java.util.List<String> identifierList) {
        this.identifierList = identifierList;
        return this;
    }
    public java.util.List<String> getIdentifierList() {
        return this.identifierList;
    }

    public BrandKnowledgeWebsiteTask setImportStatus(String importStatus) {
        this.importStatus = importStatus;
        return this;
    }
    public String getImportStatus() {
        return this.importStatus;
    }

    public BrandKnowledgeWebsiteTask setKnowledgeBaseId(String knowledgeBaseId) {
        this.knowledgeBaseId = knowledgeBaseId;
        return this;
    }
    public String getKnowledgeBaseId() {
        return this.knowledgeBaseId;
    }

    public BrandKnowledgeWebsiteTask setLatestAnalysisStatus(String latestAnalysisStatus) {
        this.latestAnalysisStatus = latestAnalysisStatus;
        return this;
    }
    public String getLatestAnalysisStatus() {
        return this.latestAnalysisStatus;
    }

    public BrandKnowledgeWebsiteTask setLatestFetchStatus(String latestFetchStatus) {
        this.latestFetchStatus = latestFetchStatus;
        return this;
    }
    public String getLatestFetchStatus() {
        return this.latestFetchStatus;
    }

    public BrandKnowledgeWebsiteTask setLatestImportStatus(String latestImportStatus) {
        this.latestImportStatus = latestImportStatus;
        return this;
    }
    public String getLatestImportStatus() {
        return this.latestImportStatus;
    }

    public BrandKnowledgeWebsiteTask setPages(java.util.List<BrandKnowledgeWebsitePage> pages) {
        this.pages = pages;
        return this;
    }
    public java.util.List<BrandKnowledgeWebsitePage> getPages() {
        return this.pages;
    }

    public BrandKnowledgeWebsiteTask setPhase(String phase) {
        this.phase = phase;
        return this;
    }
    public String getPhase() {
        return this.phase;
    }

    public BrandKnowledgeWebsiteTask setPlatformFallback(Boolean platformFallback) {
        this.platformFallback = platformFallback;
        return this;
    }
    public Boolean getPlatformFallback() {
        return this.platformFallback;
    }

    public BrandKnowledgeWebsiteTask setRefreshMaterialId(String refreshMaterialId) {
        this.refreshMaterialId = refreshMaterialId;
        return this;
    }
    public String getRefreshMaterialId() {
        return this.refreshMaterialId;
    }

    public BrandKnowledgeWebsiteTask setResearchJson(String researchJson) {
        this.researchJson = researchJson;
        return this;
    }
    public String getResearchJson() {
        return this.researchJson;
    }

    public BrandKnowledgeWebsiteTask setResearchReason(String researchReason) {
        this.researchReason = researchReason;
        return this;
    }
    public String getResearchReason() {
        return this.researchReason;
    }

    public BrandKnowledgeWebsiteTask setResearchStatus(String researchStatus) {
        this.researchStatus = researchStatus;
        return this;
    }
    public String getResearchStatus() {
        return this.researchStatus;
    }

    public BrandKnowledgeWebsiteTask setSourceDomainType(String sourceDomainType) {
        this.sourceDomainType = sourceDomainType;
        return this;
    }
    public String getSourceDomainType() {
        return this.sourceDomainType;
    }

    public BrandKnowledgeWebsiteTask setSourceUrl(String sourceUrl) {
        this.sourceUrl = sourceUrl;
        return this;
    }
    public String getSourceUrl() {
        return this.sourceUrl;
    }

    public BrandKnowledgeWebsiteTask setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public BrandKnowledgeWebsiteTask setTaskId(String taskId) {
        this.taskId = taskId;
        return this;
    }
    public String getTaskId() {
        return this.taskId;
    }

}
