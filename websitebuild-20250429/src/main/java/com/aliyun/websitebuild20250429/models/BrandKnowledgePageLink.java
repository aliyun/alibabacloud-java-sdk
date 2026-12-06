// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class BrandKnowledgePageLink extends TeaModel {
    /**
     * <p>The web page or content title.</p>
     * 
     * <strong>example:</strong>
     * <p>About Sample Technology</p>
     */
    @NameInMap("Title")
    public String title;

    /**
     * <p>The original web address.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://example.com/about">https://example.com/about</a></p>
     */
    @NameInMap("Url")
    public String url;

    public static BrandKnowledgePageLink build(java.util.Map<String, ?> map) throws Exception {
        BrandKnowledgePageLink self = new BrandKnowledgePageLink();
        return TeaModel.build(map, self);
    }

    public BrandKnowledgePageLink setTitle(String title) {
        this.title = title;
        return this;
    }
    public String getTitle() {
        return this.title;
    }

    public BrandKnowledgePageLink setUrl(String url) {
        this.url = url;
        return this;
    }
    public String getUrl() {
        return this.url;
    }

}
