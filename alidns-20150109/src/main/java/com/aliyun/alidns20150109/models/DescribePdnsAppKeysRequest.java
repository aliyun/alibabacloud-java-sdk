// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.alidns20150109.models;

import com.aliyun.tea.*;

public class DescribePdnsAppKeysRequest extends TeaModel {
    /**
     * <p>Specifies the language for the request and response. Valid values: zh for Chinese and en for English. Default value: zh.</p>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    public static DescribePdnsAppKeysRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribePdnsAppKeysRequest self = new DescribePdnsAppKeysRequest();
        return TeaModel.build(map, self);
    }

    public DescribePdnsAppKeysRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

}
