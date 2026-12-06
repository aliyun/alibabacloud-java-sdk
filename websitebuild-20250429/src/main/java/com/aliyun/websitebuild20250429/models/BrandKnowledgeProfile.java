// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class BrandKnowledgeProfile extends TeaModel {
    /**
     * <p>The differentiating advantages of the brand.</p>
     * 
     * <strong>example:</strong>
     * <p>Implementation support based on business processes</p>
     */
    @NameInMap("Advantages")
    public String advantages;

    /**
     * <p>The confirmed competitors.</p>
     */
    @NameInMap("Competitors")
    public java.util.List<BrandKnowledgeCompetitor> competitors;

    /**
     * <p>The list of brand FAQs with answers.</p>
     */
    @NameInMap("Faqs")
    public java.util.List<BrandKnowledgeFaq> faqs;

    /**
     * <p>The confirmed brand aliases.</p>
     */
    @NameInMap("IdentifierList")
    public java.util.List<String> identifierList;

    /**
     * <p>The list of core brand keywords.</p>
     */
    @NameInMap("Keywords")
    public java.util.List<String> keywords;

    /**
     * <p>The one-sentence brand positioning statement.</p>
     * 
     * <strong>example:</strong>
     * <p>Software service provider for small and medium-sized enterprises</p>
     */
    @NameInMap("Positioning")
    public String positioning;

    /**
     * <p>The core products and services of the brand.</p>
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
     * <p>The writing tone used for content creation.</p>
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

    public BrandKnowledgeProfile setFaqs(java.util.List<BrandKnowledgeFaq> faqs) {
        this.faqs = faqs;
        return this;
    }
    public java.util.List<BrandKnowledgeFaq> getFaqs() {
        return this.faqs;
    }

    public BrandKnowledgeProfile setIdentifierList(java.util.List<String> identifierList) {
        this.identifierList = identifierList;
        return this;
    }
    public java.util.List<String> getIdentifierList() {
        return this.identifierList;
    }

    public BrandKnowledgeProfile setKeywords(java.util.List<String> keywords) {
        this.keywords = keywords;
        return this;
    }
    public java.util.List<String> getKeywords() {
        return this.keywords;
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
