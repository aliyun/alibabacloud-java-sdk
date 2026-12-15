// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class CreateCnameTokenRequest extends TeaModel {
    /**
     * <p>The custom domain name for which ownership is to be verified.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>logs.example.com</p>
     */
    @NameInMap("cname")
    public String cname;

    public static CreateCnameTokenRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateCnameTokenRequest self = new CreateCnameTokenRequest();
        return TeaModel.build(map, self);
    }

    public CreateCnameTokenRequest setCname(String cname) {
        this.cname = cname;
        return this;
    }
    public String getCname() {
        return this.cname;
    }

}
