// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class DeleteSitePairRequest extends TeaModel {
    @NameInMap("SecurityToken")
    public String securityToken;

    /**
     * <p>The ID of the site pair.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>s-0003obqyc8f8a6u3bfw4</p>
     */
    @NameInMap("SitePairId")
    public String sitePairId;

    public static DeleteSitePairRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteSitePairRequest self = new DeleteSitePairRequest();
        return TeaModel.build(map, self);
    }

    public DeleteSitePairRequest setSecurityToken(String securityToken) {
        this.securityToken = securityToken;
        return this;
    }
    public String getSecurityToken() {
        return this.securityToken;
    }

    public DeleteSitePairRequest setSitePairId(String sitePairId) {
        this.sitePairId = sitePairId;
        return this;
    }
    public String getSitePairId() {
        return this.sitePairId;
    }

}
