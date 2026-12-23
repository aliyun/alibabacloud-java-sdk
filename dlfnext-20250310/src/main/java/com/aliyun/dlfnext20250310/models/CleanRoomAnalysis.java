// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dlfnext20250310.models;

import com.aliyun.tea.*;

public class CleanRoomAnalysis extends TeaModel {
    /**
     * <p>分析唯一标识，由服务端生成，格式为 cra- 加 UUID。</p>
     * 
     * <strong>example:</strong>
     * <p>cra-123e4567-e89b-12d3-a456-426614174000</p>
     */
    @NameInMap("analysisId")
    public String analysisId;

    /**
     * <p>最新版本的审批状态，取值：PENDING_REVIEW（待审批）、APPROVED（已批准）、REJECTED（已拒绝）、SUPERSEDED（已被新版本取代）。</p>
     * 
     * <strong>example:</strong>
     * <p>APPROVED</p>
     */
    @NameInMap("approvalStatus")
    public String approvalStatus;

    /**
     * <p>分析所属 Clean Room 的 ID。</p>
     * 
     * <strong>example:</strong>
     * <p>cr-123e4567-e89b-12d3-a456-426614174000</p>
     */
    @NameInMap("cleanRoomId")
    public String cleanRoomId;

    /**
     * <p>最新版本的分析代码内容（敏感字段），仅 GetCleanRoomAnalysis 返回。</p>
     * 
     * <strong>example:</strong>
     * <p>SELECT a.city, COUNT(*) AS cnt FROM partner_a.users a JOIN partner_b.orders b ON a.uid = b.uid GROUP BY a.city</p>
     */
    @NameInMap("content")
    public String content;

    /**
     * <p>最新版本分析代码内容的 64 位小写十六进制 SHA-256 校验值。</p>
     * 
     * <strong>example:</strong>
     * <p>e3b0c44298fc1c149afbf4c8996fb92427ae41e4649b934ca495991b7852b855</p>
     */
    @NameInMap("contentSha256")
    public String contentSha256;

    /**
     * <p>分析创建时间，Unix 毫秒时间戳。</p>
     * 
     * <strong>example:</strong>
     * <p>1735689600000</p>
     */
    @NameInMap("createdAt")
    public Long createdAt;

    /**
     * <p>创建该分析的调用方主体 ARN。</p>
     * 
     * <strong>example:</strong>
     * <p>acs:ram::1234567890123456:root</p>
     */
    @NameInMap("createdBy")
    public String createdBy;

    /**
     * <p>当前最新修订版本号，从 1 开始递增，最多 10 个版本。</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("latestRevision")
    public Integer latestRevision;

    /**
     * <p>分析名称，在同一 Clean Room 内唯一，匹配 [A-Za-z][A-Za-z0-9_]{0,127}。</p>
     * 
     * <strong>example:</strong>
     * <p>daily_overlap_stats</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>最新版本声明的输出表定义，SQL 分析必须且仅声明 1 张输出表。</p>
     */
    @NameInMap("outputs")
    public java.util.List<CleanRoomAnalysisOutput> outputs;

    /**
     * <p>最新版本声明的可传入运行时参数定义，最多 50 个。</p>
     */
    @NameInMap("parameters")
    public java.util.List<CleanRoomAnalysisParameter> parameters;

    /**
     * <p>最新版本代码读取的资产列表，每项格式为 &lt;参与方别名&gt;.&lt;资产别名&gt;。</p>
     */
    @NameInMap("referencedAssets")
    public java.util.List<String> referencedAssets;

    /**
     * <p>最新版本收到的各参与方审批记录列表，仅 GetCleanRoomAnalysis 返回。</p>
     */
    @NameInMap("reviews")
    public java.util.List<CleanRoomReview> reviews;

    /**
     * <p>最新版本允许发起运行的唯一参与方别名。</p>
     * 
     * <strong>example:</strong>
     * <p>partner_a</p>
     */
    @NameInMap("runnerAlias")
    public String runnerAlias;

    /**
     * <p>最新版本指定的计算运行时类型，当前取值：MANAGED_SANDBOX。</p>
     * 
     * <strong>example:</strong>
     * <p>MANAGED_SANDBOX</p>
     */
    @NameInMap("runtimeType")
    public String runtimeType;

    /**
     * <p>分析语言类型，当前取值：SQL。</p>
     * 
     * <strong>example:</strong>
     * <p>SQL</p>
     */
    @NameInMap("type")
    public String type;

    /**
     * <p>分析最近一次更新时间，Unix 毫秒时间戳。</p>
     * 
     * <strong>example:</strong>
     * <p>1735693200000</p>
     */
    @NameInMap("updatedAt")
    public Long updatedAt;

    /**
     * <p>最近一次更新该分析的调用方主体 ARN。</p>
     * 
     * <strong>example:</strong>
     * <p>acs:ram::1234567890123456:root</p>
     */
    @NameInMap("updatedBy")
    public String updatedBy;

    /**
     * <p>创建该分析的参与方别名。</p>
     * 
     * <strong>example:</strong>
     * <p>partner_a</p>
     */
    @NameInMap("uploaderAlias")
    public String uploaderAlias;

    public static CleanRoomAnalysis build(java.util.Map<String, ?> map) throws Exception {
        CleanRoomAnalysis self = new CleanRoomAnalysis();
        return TeaModel.build(map, self);
    }

    public CleanRoomAnalysis setAnalysisId(String analysisId) {
        this.analysisId = analysisId;
        return this;
    }
    public String getAnalysisId() {
        return this.analysisId;
    }

    public CleanRoomAnalysis setApprovalStatus(String approvalStatus) {
        this.approvalStatus = approvalStatus;
        return this;
    }
    public String getApprovalStatus() {
        return this.approvalStatus;
    }

    public CleanRoomAnalysis setCleanRoomId(String cleanRoomId) {
        this.cleanRoomId = cleanRoomId;
        return this;
    }
    public String getCleanRoomId() {
        return this.cleanRoomId;
    }

    public CleanRoomAnalysis setContent(String content) {
        this.content = content;
        return this;
    }
    public String getContent() {
        return this.content;
    }

    public CleanRoomAnalysis setContentSha256(String contentSha256) {
        this.contentSha256 = contentSha256;
        return this;
    }
    public String getContentSha256() {
        return this.contentSha256;
    }

    public CleanRoomAnalysis setCreatedAt(Long createdAt) {
        this.createdAt = createdAt;
        return this;
    }
    public Long getCreatedAt() {
        return this.createdAt;
    }

    public CleanRoomAnalysis setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
        return this;
    }
    public String getCreatedBy() {
        return this.createdBy;
    }

    public CleanRoomAnalysis setLatestRevision(Integer latestRevision) {
        this.latestRevision = latestRevision;
        return this;
    }
    public Integer getLatestRevision() {
        return this.latestRevision;
    }

    public CleanRoomAnalysis setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public CleanRoomAnalysis setOutputs(java.util.List<CleanRoomAnalysisOutput> outputs) {
        this.outputs = outputs;
        return this;
    }
    public java.util.List<CleanRoomAnalysisOutput> getOutputs() {
        return this.outputs;
    }

    public CleanRoomAnalysis setParameters(java.util.List<CleanRoomAnalysisParameter> parameters) {
        this.parameters = parameters;
        return this;
    }
    public java.util.List<CleanRoomAnalysisParameter> getParameters() {
        return this.parameters;
    }

    public CleanRoomAnalysis setReferencedAssets(java.util.List<String> referencedAssets) {
        this.referencedAssets = referencedAssets;
        return this;
    }
    public java.util.List<String> getReferencedAssets() {
        return this.referencedAssets;
    }

    public CleanRoomAnalysis setReviews(java.util.List<CleanRoomReview> reviews) {
        this.reviews = reviews;
        return this;
    }
    public java.util.List<CleanRoomReview> getReviews() {
        return this.reviews;
    }

    public CleanRoomAnalysis setRunnerAlias(String runnerAlias) {
        this.runnerAlias = runnerAlias;
        return this;
    }
    public String getRunnerAlias() {
        return this.runnerAlias;
    }

    public CleanRoomAnalysis setRuntimeType(String runtimeType) {
        this.runtimeType = runtimeType;
        return this;
    }
    public String getRuntimeType() {
        return this.runtimeType;
    }

    public CleanRoomAnalysis setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

    public CleanRoomAnalysis setUpdatedAt(Long updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }
    public Long getUpdatedAt() {
        return this.updatedAt;
    }

    public CleanRoomAnalysis setUpdatedBy(String updatedBy) {
        this.updatedBy = updatedBy;
        return this;
    }
    public String getUpdatedBy() {
        return this.updatedBy;
    }

    public CleanRoomAnalysis setUploaderAlias(String uploaderAlias) {
        this.uploaderAlias = uploaderAlias;
        return this;
    }
    public String getUploaderAlias() {
        return this.uploaderAlias;
    }

}
