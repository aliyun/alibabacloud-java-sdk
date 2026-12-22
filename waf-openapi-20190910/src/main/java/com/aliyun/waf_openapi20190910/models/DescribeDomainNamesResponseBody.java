// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20190910.models;

import com.aliyun.tea.*;

public class DescribeDomainNamesResponseBody extends TeaModel {
    /**
     * <p>The list of added domain names.</p>
     */
    @NameInMap("DomainNames")
    public java.util.List<String> domainNames;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>D7861F61-5B61-46CE-A47C-6B19160D5EB0</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DescribeDomainNamesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeDomainNamesResponseBody self = new DescribeDomainNamesResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeDomainNamesResponseBody setDomainNames(java.util.List<String> domainNames) {
        this.domainNames = domainNames;
        return this;
    }
    public java.util.List<String> getDomainNames() {
        return this.domainNames;
    }

    public DescribeDomainNamesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
