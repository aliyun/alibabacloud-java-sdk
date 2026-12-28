// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms20250414.models;

import com.aliyun.tea.*;

public class OneMetaKnowledgeBase extends TeaModel {
    /**
     * <p>The creator.</p>
     * 
     * <strong>example:</strong>
     * <p>20464374909***</p>
     */
    @NameInMap("Creator")
    public String creator;

    /**
     * <p>The knowledge base description.</p>
     * 
     * <strong>example:</strong>
     * <p>order knowledgebase</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The knowledge base scope.</p>
     * 
     * <strong>example:</strong>
     * <p>vehicle</p>
     */
    @NameInMap("Domain")
    public String domain;

    /**
     * <p>The additional information of the knowledge base.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;keywords&quot;:&quot;sales,vehicle brand&quot;}</p>
     */
    @NameInMap("ExtraInfo")
    public String extraInfo;

    /**
     * <p>The creation time.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-05-14 11:30:00</p>
     */
    @NameInMap("GmtCreate")
    public String gmtCreate;

    /**
     * <p>The update time.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-05-14 11:30:39</p>
     */
    @NameInMap("GmtModified")
    public String gmtModified;

    /**
     * <p>The knowledge base UUID.</p>
     * 
     * <strong>example:</strong>
     * <p>kb-***</p>
     */
    @NameInMap("KbUuid")
    public String kbUuid;

    /**
     * <p>The knowledge base name.</p>
     * 
     * <strong>example:</strong>
     * <p>order_kb</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The knowledge base status. Valid values:</p>
     * <ul>
     * <li>0: No data</li>
     * <li>1: Available</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("State")
    public Integer state;

    /**
     * <p>The knowledge base tags.</p>
     * 
     * <strong>example:</strong>
     * <p>4phsj52f81ymlm***</p>
     */
    @NameInMap("Tag")
    public String tag;

    public static OneMetaKnowledgeBase build(java.util.Map<String, ?> map) throws Exception {
        OneMetaKnowledgeBase self = new OneMetaKnowledgeBase();
        return TeaModel.build(map, self);
    }

    public OneMetaKnowledgeBase setCreator(String creator) {
        this.creator = creator;
        return this;
    }
    public String getCreator() {
        return this.creator;
    }

    public OneMetaKnowledgeBase setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public OneMetaKnowledgeBase setDomain(String domain) {
        this.domain = domain;
        return this;
    }
    public String getDomain() {
        return this.domain;
    }

    public OneMetaKnowledgeBase setExtraInfo(String extraInfo) {
        this.extraInfo = extraInfo;
        return this;
    }
    public String getExtraInfo() {
        return this.extraInfo;
    }

    public OneMetaKnowledgeBase setGmtCreate(String gmtCreate) {
        this.gmtCreate = gmtCreate;
        return this;
    }
    public String getGmtCreate() {
        return this.gmtCreate;
    }

    public OneMetaKnowledgeBase setGmtModified(String gmtModified) {
        this.gmtModified = gmtModified;
        return this;
    }
    public String getGmtModified() {
        return this.gmtModified;
    }

    public OneMetaKnowledgeBase setKbUuid(String kbUuid) {
        this.kbUuid = kbUuid;
        return this;
    }
    public String getKbUuid() {
        return this.kbUuid;
    }

    public OneMetaKnowledgeBase setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public OneMetaKnowledgeBase setState(Integer state) {
        this.state = state;
        return this;
    }
    public Integer getState() {
        return this.state;
    }

    public OneMetaKnowledgeBase setTag(String tag) {
        this.tag = tag;
        return this;
    }
    public String getTag() {
        return this.tag;
    }

}
