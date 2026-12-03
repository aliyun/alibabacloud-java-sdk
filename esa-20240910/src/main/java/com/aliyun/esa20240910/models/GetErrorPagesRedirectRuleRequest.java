// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class GetErrorPagesRedirectRuleRequest extends TeaModel {
    /**
     * <p>The configuration ID. You can obtain the configuration ID by calling the <a href="https://help.aliyun.com/document_detail/2867498.html">ListCompressionRules</a> operation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>352816096987136</p>
     */
    @NameInMap("ConfigId")
    public Long configId;

    /**
     * <p>The site ID. You can obtain the site ID by calling the <a href="https://help.aliyun.com/document_detail/2850189.html">ListSites</a> operation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>11223</p>
     */
    @NameInMap("SiteId")
    public Long siteId;

    public static GetErrorPagesRedirectRuleRequest build(java.util.Map<String, ?> map) throws Exception {
        GetErrorPagesRedirectRuleRequest self = new GetErrorPagesRedirectRuleRequest();
        return TeaModel.build(map, self);
    }

    public GetErrorPagesRedirectRuleRequest setConfigId(Long configId) {
        this.configId = configId;
        return this;
    }
    public Long getConfigId() {
        return this.configId;
    }

    public GetErrorPagesRedirectRuleRequest setSiteId(Long siteId) {
        this.siteId = siteId;
        return this;
    }
    public Long getSiteId() {
        return this.siteId;
    }

}
