// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class BrandKnowledgeProfileAnalysis extends TeaModel {
    /**
     * <p>The differentiating advantages of the brand.</p>
     * 
     * <strong>example:</strong>
     * <p>Provides implementation support based on business processes</p>
     */
    @NameInMap("Advantages")
    public String advantages;

    /**
     * <p>The knowledge base version at the start of the analysis.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("BaseVersion")
    public Long baseVersion;

    /**
     * <p>The profile of the brand or collected object.</p>
     * 
     * <strong>example:</strong>
     * <p>Provides software services to enterprises</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The list of source evidence used to support the analysis results.</p>
     */
    @NameInMap("Evidence")
    public java.util.List<BrandKnowledgeProfileEvidence> evidence;

    /**
     * <p>The materials not read during this analysis and the corresponding reasons.</p>
     */
    @NameInMap("ExcludedMaterials")
    public java.util.List<String> excludedMaterials;

    /**
     * <p>The list of brand FAQs with answers.</p>
     */
    @NameInMap("Faqs")
    public java.util.List<BrandKnowledgeProfileFaq> faqs;

    /**
     * <p>The independent brand impression, saved after a successful analysis.</p>
     */
    @NameInMap("Impression")
    public BrandKnowledgeProfile impression;

    /**
     * <p>The list of core brand keywords.</p>
     */
    @NameInMap("Keywords")
    public java.util.List<String> keywords;

    /**
     * <p>The brand name.</p>
     * 
     * <strong>example:</strong>
     * <p>Sample Technology</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The one-sentence positioning statement of the brand.</p>
     * 
     * <strong>example:</strong>
     * <p>Software service provider for small and medium-sized enterprises</p>
     */
    @NameInMap("Positioning")
    public String positioning;

    /**
     * <p>The main products and services of the brand.</p>
     * 
     * <strong>example:</strong>
     * <p>Enterprise collaboration software and implementation services</p>
     */
    @NameInMap("Products")
    public String products;

    /**
     * <p>The list of suggested questions for GEO monitoring.</p>
     */
    @NameInMap("Questions")
    public java.util.List<BrandKnowledgeQuestion> questions;

    /**
     * <p>The list of web page IDs successfully read during the analysis.</p>
     */
    @NameInMap("ReadPageIds")
    public java.util.List<String> readPageIds;

    /**
     * <p>The list of source document IDs used for the analysis.</p>
     */
    @NameInMap("SourceDocumentIds")
    public java.util.List<String> sourceDocumentIds;

    /**
     * <p>The target audience of the brand.</p>
     * 
     * <strong>example:</strong>
     * <p>Operations teams of small and medium-sized enterprises</p>
     */
    @NameInMap("TargetAudience")
    public String targetAudience;

    /**
     * <p>The brand analysis batch ID.</p>
     * 
     * <strong>example:</strong>
     * <p>bwb_example001</p>
     */
    @NameInMap("TaskId")
    public String taskId;

    /**
     * <p>The list of web page IDs from which the main content was not read during the analysis.</p>
     */
    @NameInMap("UnreadPageIds")
    public java.util.List<String> unreadPageIds;

    /**
     * <p>The writing tone used for content creation.</p>
     * 
     * <strong>example:</strong>
     * <p>Pragmatic and clear</p>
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
