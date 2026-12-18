// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class BrandKnowledgeProfile extends TeaModel {
    /**
     * <p>The differentiated advantages of the brand.</p>
     * 
     * <strong>example:</strong>
     * <p>Provides implementation support based on business processes</p>
     */
    @NameInMap("Advantages")
    public String advantages;

    /**
     * <p>The confirmed competitors.</p>
     */
    @NameInMap("Competitors")
    public java.util.List<BrandKnowledgeCompetitor> competitors;

    /**
     * <p>The target customer description.</p>
     * 
     * <strong>example:</strong>
     * <p>Primarily serves operations teams of small and medium-sized enterprises that require cross-departmental collaboration</p>
     */
    @NameInMap("Customers")
    public String customers;

    /**
     * <p>The list of brand FAQs with answers.</p>
     */
    @NameInMap("Faqs")
    public java.util.List<BrandKnowledgeFaq> faqs;

    /**
     * <p>The profile gaps and obvious conflicts.</p>
     */
    @NameInMap("Gaps")
    public BrandKnowledgeGaps gaps;

    /**
     * <p>The confirmed brand aliases.</p>
     */
    @NameInMap("IdentifierList")
    public java.util.List<String> identifierList;

    /**
     * <p>The brand identity description.</p>
     * 
     * <strong>example:</strong>
     * <p>Example Technology is a collaborative software service provider for small and medium-sized enterprises</p>
     */
    @NameInMap("Identity")
    public String identity;

    /**
     * <p>The list of core brand keywords.</p>
     */
    @NameInMap("Keywords")
    public java.util.List<String> keywords;

    /**
     * <p>The products and services description.</p>
     * 
     * <strong>example:</strong>
     * <p>Provides task collaboration, project progress tracking, and online approval features</p>
     */
    @NameInMap("Offerings")
    public String offerings;

    /**
     * <p>The brand perception based on the profile.</p>
     * 
     * <strong>example:</strong>
     * <p>Values ease of use and emphasizes team collaboration and operational efficiency</p>
     */
    @NameInMap("Perception")
    public String perception;

    /**
     * <p>The one-sentence brand positioning.</p>
     * 
     * <strong>example:</strong>
     * <p>Software service provider for small and medium-sized enterprises</p>
     */
    @NameInMap("Positioning")
    public String positioning;

    /**
     * <p>The main brand products and services.</p>
     * 
     * <strong>example:</strong>
     * <p>Enterprise collaboration software and implementation services</p>
     */
    @NameInMap("Products")
    public String products;

    /**
     * <p>The target audience of the brand.</p>
     * 
     * <strong>example:</strong>
     * <p>Operations teams of small and medium-sized enterprises</p>
     */
    @NameInMap("TargetAudience")
    public String targetAudience;

    /**
     * <p>The writing tone for content creation.</p>
     * 
     * <strong>example:</strong>
     * <p>Pragmatic and clear</p>
     */
    @NameInMap("WritingTone")
    public String writingTone;

    public static BrandKnowledgeProfile build(java.util.Map<String, ?> map) throws Exception {
        BrandKnowledgeProfile self = new BrandKnowledgeProfile();
        return TeaModel.build(map, self);
    }

    public BrandKnowledgeProfile setAdvantages(String advantages) {
        this.advantages = advantages;
        return this;
    }
    public String getAdvantages() {
        return this.advantages;
    }

    public BrandKnowledgeProfile setCompetitors(java.util.List<BrandKnowledgeCompetitor> competitors) {
        this.competitors = competitors;
        return this;
    }
    public java.util.List<BrandKnowledgeCompetitor> getCompetitors() {
        return this.competitors;
    }

    public BrandKnowledgeProfile setCustomers(String customers) {
        this.customers = customers;
        return this;
    }
    public String getCustomers() {
        return this.customers;
    }

    public BrandKnowledgeProfile setFaqs(java.util.List<BrandKnowledgeFaq> faqs) {
        this.faqs = faqs;
        return this;
    }
    public java.util.List<BrandKnowledgeFaq> getFaqs() {
        return this.faqs;
    }

    public BrandKnowledgeProfile setGaps(BrandKnowledgeGaps gaps) {
        this.gaps = gaps;
        return this;
    }
    public BrandKnowledgeGaps getGaps() {
        return this.gaps;
    }

    public BrandKnowledgeProfile setIdentifierList(java.util.List<String> identifierList) {
        this.identifierList = identifierList;
        return this;
    }
    public java.util.List<String> getIdentifierList() {
        return this.identifierList;
    }

    public BrandKnowledgeProfile setIdentity(String identity) {
        this.identity = identity;
        return this;
    }
    public String getIdentity() {
        return this.identity;
    }

    public BrandKnowledgeProfile setKeywords(java.util.List<String> keywords) {
        this.keywords = keywords;
        return this;
    }
    public java.util.List<String> getKeywords() {
        return this.keywords;
    }

    public BrandKnowledgeProfile setOfferings(String offerings) {
        this.offerings = offerings;
        return this;
    }
    public String getOfferings() {
        return this.offerings;
    }

    public BrandKnowledgeProfile setPerception(String perception) {
        this.perception = perception;
        return this;
    }
    public String getPerception() {
        return this.perception;
    }

    public BrandKnowledgeProfile setPositioning(String positioning) {
        this.positioning = positioning;
        return this;
    }
    public String getPositioning() {
        return this.positioning;
    }

    public BrandKnowledgeProfile setProducts(String products) {
        this.products = products;
        return this;
    }
    public String getProducts() {
        return this.products;
    }

    public BrandKnowledgeProfile setTargetAudience(String targetAudience) {
        this.targetAudience = targetAudience;
        return this;
    }
    public String getTargetAudience() {
        return this.targetAudience;
    }

    public BrandKnowledgeProfile setWritingTone(String writingTone) {
        this.writingTone = writingTone;
        return this;
    }
    public String getWritingTone() {
        return this.writingTone;
    }

}
