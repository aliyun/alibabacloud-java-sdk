// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.alidns20150109.models;

import com.aliyun.tea.*;

public class PausePdnsServiceRequest extends TeaModel {
    /**
     * <p>Sets the language for requests and responses. Valid values: zh for Chinese and en for English. Default value: zh.</p>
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

    public static PausePdnsServiceRequest build(java.util.Map<String, ?> map) throws Exception {
        PausePdnsServiceRequest self = new PausePdnsServiceRequest();
        return TeaModel.build(map, self);
    }

    public PausePdnsServiceRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public PausePdnsServiceRequest setServiceType(String serviceType) {
        this.serviceType = serviceType;
        return this;
    }
    public String getServiceType() {
        return this.serviceType;
    }

}
