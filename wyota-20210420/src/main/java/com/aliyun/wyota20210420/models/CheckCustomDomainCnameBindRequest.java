// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class CheckCustomDomainCnameBindRequest extends TeaModel {
    /**
     * <p>The domain name whose binding status is to be checked.</p>
     * 
     * <strong>example:</strong>
     * <p>desktop.example.com</p>
     */
    @NameInMap("CustomDomain")
    public String customDomain;

    /**
     * <p>The primary business type.</p>
     * 
     * <strong>example:</strong>
     * <p>enterprise</p>
     */
    @NameInMap("MainBizType")
    public String mainBizType;

    public static CheckCustomDomainCnameBindRequest build(java.util.Map<String, ?> map) throws Exception {
        CheckCustomDomainCnameBindRequest self = new CheckCustomDomainCnameBindRequest();
        return TeaModel.build(map, self);
    }

    public CheckCustomDomainCnameBindRequest setCustomDomain(String customDomain) {
        this.customDomain = customDomain;
        return this;
    }
    public String getCustomDomain() {
        return this.customDomain;
    }

    public CheckCustomDomainCnameBindRequest setMainBizType(String mainBizType) {
        this.mainBizType = mainBizType;
        return this;
    }
    public String getMainBizType() {
        return this.mainBizType;
    }

}
