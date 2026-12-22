// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.alidns20150109.models;

import com.aliyun.tea.*;

public class ResumePdnsServiceRequest extends TeaModel {
    /**
     * <p>Specifies the language of the request and response. Valid values: zh: Chinese. en: English. Default value: zh.</p>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The type of the public DNS service. Valid values: UDP_TCP, HTTP, HTTPS, and DOH_DOT.</p>
     * 
     * <strong>example:</strong>
     * <p>HTTP</p>
     */
    @NameInMap("ServiceType")
    public String serviceType;

    public static ResumePdnsServiceRequest build(java.util.Map<String, ?> map) throws Exception {
        ResumePdnsServiceRequest self = new ResumePdnsServiceRequest();
        return TeaModel.build(map, self);
    }

    public ResumePdnsServiceRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public ResumePdnsServiceRequest setServiceType(String serviceType) {
        this.serviceType = serviceType;
        return this;
    }
    public String getServiceType() {
        return this.serviceType;
    }

}
