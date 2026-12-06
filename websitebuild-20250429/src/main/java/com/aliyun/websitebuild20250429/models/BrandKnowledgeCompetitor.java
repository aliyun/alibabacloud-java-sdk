// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class BrandKnowledgeCompetitor extends TeaModel {
    /**
     * <p>The competitor aliases.</p>
     */
    @NameInMap("IdentifierList")
    public java.util.List<String> identifierList;

    /**
     * <p>The competitor name.</p>
     * 
     * <strong>example:</strong>
     * <p>Sample collaboration</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The competitor official website.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://example.com">https://example.com</a></p>
     */
    @NameInMap("Url")
    public String url;

    public static BrandKnowledgeCompetitor build(java.util.Map<String, ?> map) throws Exception {
        BrandKnowledgeCompetitor self = new BrandKnowledgeCompetitor();
        return TeaModel.build(map, self);
    }

    public BrandKnowledgeCompetitor setIdentifierList(java.util.List<String> identifierList) {
        this.identifierList = identifierList;
        return this;
    }
    public java.util.List<String> getIdentifierList() {
        return this.identifierList;
    }

    public BrandKnowledgeCompetitor setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public BrandKnowledgeCompetitor setUrl(String url) {
        this.url = url;
        return this;
    }
    public String getUrl() {
        return this.url;
    }

}
