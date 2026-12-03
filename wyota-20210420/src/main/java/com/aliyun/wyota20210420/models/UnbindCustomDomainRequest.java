// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class UnbindCustomDomainRequest extends TeaModel {
    /**
     * <p>The custom domain name to be dissociated.</p>
     * 
     * <strong>example:</strong>
     * <p>desktop.example.com</p>
     */
    @NameInMap("CustomDomain")
    public String customDomain;

    /**
     * <p>The business type that corresponds to the custom domain name configuration.</p>
     * 
     * <strong>example:</strong>
     * <p>enterprise</p>
     */
    @NameInMap("MainBizType")
    public String mainBizType;

    public static UnbindCustomDomainRequest build(java.util.Map<String, ?> map) throws Exception {
        UnbindCustomDomainRequest self = new UnbindCustomDomainRequest();
        return TeaModel.build(map, self);
    }

    public UnbindCustomDomainRequest setCustomDomain(String customDomain) {
        this.customDomain = customDomain;
        return this;
    }
    public String getCustomDomain() {
        return this.customDomain;
    }

    public UnbindCustomDomainRequest setMainBizType(String mainBizType) {
        this.mainBizType = mainBizType;
        return this;
    }
    public String getMainBizType() {
        return this.mainBizType;
    }

}
