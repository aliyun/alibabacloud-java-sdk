// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class BrandKnowledgeProfileAnalysis extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>按业务流程提供实施支持</p>
     */
    @NameInMap("Advantages")
    public String advantages;

    /**
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("BaseVersion")
    public Long baseVersion;

    /**
     * <strong>example:</strong>
     * <p>面向企业提供软件服务</p>
     */
    @NameInMap("Description")
    public String description;

    @NameInMap("Evidence")
    public java.util.List<BrandKnowledgeProfileEvidence> evidence;

    @NameInMap("ExcludedMaterials")
    public java.util.List<String> excludedMaterials;

    @NameInMap("Faqs")
    public java.util.List<BrandKnowledgeProfileFaq> faqs;

    @NameInMap("Impression")
    public BrandKnowledgeProfile impression;

    @NameInMap("Keywords")
    public java.util.List<String> keywords;

    /**
     * <strong>example:</strong>
     * <p>示例科技</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <strong>example:</strong>
     * <p>面向中小企业的软件服务商</p>
     */
    @NameInMap("Positioning")
    public String positioning;

    /**
     * <strong>example:</strong>
     * <p>企业协同软件及实施服务</p>
     */
    @NameInMap("Products")
    public String products;

    @NameInMap("Questions")
    public java.util.List<BrandKnowledgeQuestion> questions;

    @NameInMap("ReadPageIds")
    public java.util.List<String> readPageIds;

    @NameInMap("SourceDocumentIds")
    public java.util.List<String> sourceDocumentIds;

    /**
     * <strong>example:</strong>
     * <p>中小企业运营团队</p>
     */
    @NameInMap("TargetAudience")
    public String targetAudience;

    /**
     * <strong>example:</strong>
     * <p>bwb_example001</p>
     */
    @NameInMap("TaskId")
    public String taskId;

    @NameInMap("UnreadPageIds")
    public java.util.List<String> unreadPageIds;

    /**
     * <strong>example:</strong>
     * <p>务实、清晰</p>
     */
    @NameInMap("WritingTone")
    public String writingTone;

    public static BrandKnowledgeProfileAnalysis build(java.util.Map<String, ?> map) throws Exception {
        BrandKnowledgeProfileAnalysis self = new BrandKnowledgeProfileAnalysis();
        return TeaModel.build(map, self);
    }

    public BrandKnowledgeProfileAnalysis setAdvantages(String advantages) {
        this.advantages = advantages;
        return this;
    }
    public String getAdvantages() {
        return this.advantages;
    }

    public BrandKnowledgeProfileAnalysis setBaseVersion(Long baseVersion) {
        this.baseVersion = baseVersion;
        return this;
    }
    public Long getBaseVersion() {
        return this.baseVersion;
    }

    public BrandKnowledgeProfileAnalysis setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public BrandKnowledgeProfileAnalysis setEvidence(java.util.List<BrandKnowledgeProfileEvidence> evidence) {
        this.evidence = evidence;
        return this;
    }
    public java.util.List<BrandKnowledgeProfileEvidence> getEvidence() {
        return this.evidence;
    }

    public BrandKnowledgeProfileAnalysis setExcludedMaterials(java.util.List<String> excludedMaterials) {
        this.excludedMaterials = excludedMaterials;
        return this;
    }
    public java.util.List<String> getExcludedMaterials() {
        return this.excludedMaterials;
    }

    public BrandKnowledgeProfileAnalysis setFaqs(java.util.List<BrandKnowledgeProfileFaq> faqs) {
        this.faqs = faqs;
        return this;
    }
    public java.util.List<BrandKnowledgeProfileFaq> getFaqs() {
        return this.faqs;
    }

    public BrandKnowledgeProfileAnalysis setImpression(BrandKnowledgeProfile impression) {
        this.impression = impression;
        return this;
    }
    public BrandKnowledgeProfile getImpression() {
        return this.impression;
    }

    public BrandKnowledgeProfileAnalysis setKeywords(java.util.List<String> keywords) {
        this.keywords = keywords;
        return this;
    }
    public java.util.List<String> getKeywords() {
        return this.keywords;
    }

    public BrandKnowledgeProfileAnalysis setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public BrandKnowledgeProfileAnalysis setPositioning(String positioning) {
        this.positioning = positioning;
        return this;
    }
    public String getPositioning() {
        return this.positioning;
    }

    public BrandKnowledgeProfileAnalysis setProducts(String products) {
        this.products = products;
        return this;
    }
    public String getProducts() {
        return this.products;
    }

    public BrandKnowledgeProfileAnalysis setQuestions(java.util.List<BrandKnowledgeQuestion> questions) {
        this.questions = questions;
        return this;
    }
    public java.util.List<BrandKnowledgeQuestion> getQuestions() {
        return this.questions;
    }

    public BrandKnowledgeProfileAnalysis setReadPageIds(java.util.List<String> readPageIds) {
        this.readPageIds = readPageIds;
        return this;
    }
    public java.util.List<String> getReadPageIds() {
        return this.readPageIds;
    }

    public BrandKnowledgeProfileAnalysis setSourceDocumentIds(java.util.List<String> sourceDocumentIds) {
        this.sourceDocumentIds = sourceDocumentIds;
        return this;
    }
    public java.util.List<String> getSourceDocumentIds() {
        return this.sourceDocumentIds;
    }

    public BrandKnowledgeProfileAnalysis setTargetAudience(String targetAudience) {
        this.targetAudience = targetAudience;
        return this;
    }
    public String getTargetAudience() {
        return this.targetAudience;
    }

    public BrandKnowledgeProfileAnalysis setTaskId(String taskId) {
        this.taskId = taskId;
        return this;
    }
    public String getTaskId() {
        return this.taskId;
    }

    public BrandKnowledgeProfileAnalysis setUnreadPageIds(java.util.List<String> unreadPageIds) {
        this.unreadPageIds = unreadPageIds;
        return this;
    }
    public java.util.List<String> getUnreadPageIds() {
        return this.unreadPageIds;
    }

    public BrandKnowledgeProfileAnalysis setWritingTone(String writingTone) {
        this.writingTone = writingTone;
        return this;
    }
    public String getWritingTone() {
        return this.writingTone;
    }

}
