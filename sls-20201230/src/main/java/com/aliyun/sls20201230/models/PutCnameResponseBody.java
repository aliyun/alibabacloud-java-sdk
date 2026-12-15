// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class PutCnameResponseBody extends TeaModel {
    /**
     * <p>The unique identifier of the associated certificate in Alibaba Cloud Certificate Management Service. This parameter is returned only when the managed certificate is associated through <code>certIdentifier</code> in the current request. In other modes, an empty JSON object <code>{}</code> is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>12345678-cn-hangzhou</p>
     */
    @NameInMap("certIdentifier")
    public String certIdentifier;

    public static PutCnameResponseBody build(java.util.Map<String, ?> map) throws Exception {
        PutCnameResponseBody self = new PutCnameResponseBody();
        return TeaModel.build(map, self);
    }

    public PutCnameResponseBody setCertIdentifier(String certIdentifier) {
        this.certIdentifier = certIdentifier;
        return this;
    }
    public String getCertIdentifier() {
        return this.certIdentifier;
    }

}
