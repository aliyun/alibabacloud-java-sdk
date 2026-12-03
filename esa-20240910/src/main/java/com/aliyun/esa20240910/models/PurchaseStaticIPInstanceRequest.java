// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class PurchaseStaticIPInstanceRequest extends TeaModel {
    /**
     * <p>The site instance ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>esa-site-23kde*****</p>
     */
    @NameInMap("SiteInstanceId")
    public String siteInstanceId;

    public static PurchaseStaticIPInstanceRequest build(java.util.Map<String, ?> map) throws Exception {
        PurchaseStaticIPInstanceRequest self = new PurchaseStaticIPInstanceRequest();
        return TeaModel.build(map, self);
    }

    public PurchaseStaticIPInstanceRequest setSiteInstanceId(String siteInstanceId) {
        this.siteInstanceId = siteInstanceId;
        return this;
    }
    public String getSiteInstanceId() {
        return this.siteInstanceId;
    }

}
