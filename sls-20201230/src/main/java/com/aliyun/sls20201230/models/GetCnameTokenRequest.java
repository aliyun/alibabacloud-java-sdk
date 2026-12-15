// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class GetCnameTokenRequest extends TeaModel {
    /**
     * <p>The custom domain name for which you want to query the verification token. Only standard lowercase ASCII domain names are supported. Uppercase letters and trailing periods (<code>.</code>) are not supported.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>logs.example.com</p>
     */
    @NameInMap("cname")
    public String cname;

    public static GetCnameTokenRequest build(java.util.Map<String, ?> map) throws Exception {
        GetCnameTokenRequest self = new GetCnameTokenRequest();
        return TeaModel.build(map, self);
    }

    public GetCnameTokenRequest setCname(String cname) {
        this.cname = cname;
        return this;
    }
    public String getCname() {
        return this.cname;
    }

}
