// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class BrandKnowledgeMissing extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>缺少标准版与专业版的主要功能差异。</p>
     */
    @NameInMap("Missing")
    public String missing;

    /**
     * <strong>example:</strong>
     * <p>补充现有的服务版本对比表。</p>
     */
    @NameInMap("SuggestMaterial")
    public String suggestMaterial;

    public static BrandKnowledgeMissing build(java.util.Map<String, ?> map) throws Exception {
        BrandKnowledgeMissing self = new BrandKnowledgeMissing();
        return TeaModel.build(map, self);
    }

    public BrandKnowledgeMissing setMissing(String missing) {
        this.missing = missing;
        return this;
    }
    public String getMissing() {
        return this.missing;
    }

    public BrandKnowledgeMissing setSuggestMaterial(String suggestMaterial) {
        this.suggestMaterial = suggestMaterial;
        return this;
    }
    public String getSuggestMaterial() {
        return this.suggestMaterial;
    }

}
