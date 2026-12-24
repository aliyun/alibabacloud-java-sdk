// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class BrandKnowledgeProfile extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>按业务流程提供实施支持</p>
     */
    @NameInMap("Advantages")
    public String advantages;

    @NameInMap("Competitors")
    public java.util.List<BrandKnowledgeCompetitor> competitors;

    /**
     * <strong>example:</strong>
     * <p>主要服务需要跨部门协作的中小企业运营团队。</p>
     */
    @NameInMap("Customers")
    public String customers;

    @NameInMap("Faqs")
    public java.util.List<BrandKnowledgeFaq> faqs;

    @NameInMap("Gaps")
    public BrandKnowledgeGaps gaps;

    @NameInMap("IdentifierList")
    public java.util.List<String> identifierList;

    /**
     * <strong>example:</strong>
     * <p>示例科技是一家面向中小企业的协同软件服务商。</p>
     */
    @NameInMap("Identity")
    public String identity;

    @NameInMap("Keywords")
    public java.util.List<String> keywords;

    /**
     * <strong>example:</strong>
     * <p>提供任务协作、项目进度跟踪和线上审批功能。</p>
     */
    @NameInMap("Offerings")
    public String offerings;

    /**
     * <strong>example:</strong>
     * <p>重视易用性，强调团队协作和操作效率。</p>
     */
    @NameInMap("Perception")
    public String perception;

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

    /**
     * <strong>example:</strong>
     * <p>中小企业运营团队</p>
     */
    @NameInMap("TargetAudience")
    public String targetAudience;

    /**
     * <strong>example:</strong>
     * <p>务实、清晰</p>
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
