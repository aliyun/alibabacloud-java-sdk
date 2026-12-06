// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class BrandKnowledgeBase extends TeaModel {
    /**
     * <p>The creation time, represented as a UNIX timestamp in milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1795658400000</p>
     */
    @NameInMap("CreatedAt")
    public Long createdAt;

    /**
     * <p>The profile of the brand or collection object.</p>
     * 
     * <strong>example:</strong>
     * <p>Provides software services to enterprises</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The ID of the brand knowledge base.</p>
     * 
     * <strong>example:</strong>
     * <p>bkb_example001</p>
     */
    @NameInMap("KnowledgeBaseId")
    public String knowledgeBaseId;

    /**
     * <p>The brand name.</p>
     * 
     * <strong>example:</strong>
     * <p>Example Technology</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The URL of the official brand website.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://example.com/">https://example.com/</a></p>
     */
    @NameInMap("OfficialSiteUrl")
    public String officialSiteUrl;

    /**
     * <p>The structured brand profile.</p>
     */
    @NameInMap("Profile")
    public BrandKnowledgeProfile profile;

    /**
     * <p>The list of suggested questions for GEO monitoring.</p>
     */
    @NameInMap("Questions")
    public java.util.List<BrandKnowledgeQuestion> questions;

    /**
     * <p>The status of the brand knowledge base.</p>
     * 
     * <strong>example:</strong>
     * <p>ACTIVE</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <p>The last update time, represented as a UNIX timestamp in milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1795658460000</p>
     */
    @NameInMap("UpdatedAt")
    public Long updatedAt;

    /**
     * <p>The record version number used to detect concurrent modifications.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("Version")
    public Long version;

    public static BrandKnowledgeBase build(java.util.Map<String, ?> map) throws Exception {
        BrandKnowledgeBase self = new BrandKnowledgeBase();
        return TeaModel.build(map, self);
    }

    public BrandKnowledgeBase setCreatedAt(Long createdAt) {
        this.createdAt = createdAt;
        return this;
    }
    public Long getCreatedAt() {
        return this.createdAt;
    }

    public BrandKnowledgeBase setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public BrandKnowledgeBase setKnowledgeBaseId(String knowledgeBaseId) {
        this.knowledgeBaseId = knowledgeBaseId;
        return this;
    }
    public String getKnowledgeBaseId() {
        return this.knowledgeBaseId;
    }

    public BrandKnowledgeBase setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public BrandKnowledgeBase setOfficialSiteUrl(String officialSiteUrl) {
        this.officialSiteUrl = officialSiteUrl;
        return this;
    }
    public String getOfficialSiteUrl() {
        return this.officialSiteUrl;
    }

    public BrandKnowledgeBase setProfile(BrandKnowledgeProfile profile) {
        this.profile = profile;
        return this;
    }
    public BrandKnowledgeProfile getProfile() {
        return this.profile;
    }

    public BrandKnowledgeBase setQuestions(java.util.List<BrandKnowledgeQuestion> questions) {
        this.questions = questions;
        return this;
    }
    public java.util.List<BrandKnowledgeQuestion> getQuestions() {
        return this.questions;
    }

    public BrandKnowledgeBase setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public BrandKnowledgeBase setUpdatedAt(Long updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }
    public Long getUpdatedAt() {
        return this.updatedAt;
    }

    public BrandKnowledgeBase setVersion(Long version) {
        this.version = version;
        return this;
    }
    public Long getVersion() {
        return this.version;
    }

}
