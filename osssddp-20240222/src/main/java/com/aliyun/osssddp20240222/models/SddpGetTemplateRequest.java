// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.osssddp20240222.models;

import com.aliyun.tea.*;

public class SddpGetTemplateRequest extends TeaModel {
    /**
     * <p>The language of the localizable text in the response. Common values include zh_cn for Simplified Chinese and en_us for English.</p>
     * 
     * <strong>example:</strong>
     * <p>zh_cn</p>
     */
    @NameInMap("Lang")
    public String lang;

    public static SddpGetTemplateRequest build(java.util.Map<String, ?> map) throws Exception {
        SddpGetTemplateRequest self = new SddpGetTemplateRequest();
        return TeaModel.build(map, self);
    }

    public SddpGetTemplateRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

}
