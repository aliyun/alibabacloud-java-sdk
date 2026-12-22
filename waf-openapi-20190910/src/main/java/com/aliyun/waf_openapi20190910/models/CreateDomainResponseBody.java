// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20190910.models;

import com.aliyun.tea.*;

public class CreateDomainResponseBody extends TeaModel {
    /**
     * <p>The CNAME address assigned by WAF to the domain name.</p>
     * <blockquote>
     * <p>This parameter is returned only when the domain name is added to WAF in CNAME mode, which means the <strong>AccessType</strong> request parameter is set to <strong>waf-cloud-dns</strong>.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>mmspx7qhfvnfzggheh1g2wnbhog66vcv.****.com</p>
     */
    @NameInMap("Cname")
    public String cname;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>D7861F61-5B61-46CE-A47C-6B19****5EB0</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static CreateDomainResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateDomainResponseBody self = new CreateDomainResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateDomainResponseBody setCname(String cname) {
        this.cname = cname;
        return this;
    }
    public String getCname() {
        return this.cname;
    }

    public CreateDomainResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
