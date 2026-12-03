// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class DeleteOriginRuleRequest extends TeaModel {
    /**
     * <p>The configuration ID. You can call the <a href="~~ListOriginRules~~">ListOriginRules</a> operation to obtain the configuration ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>33793140540****</p>
     */
    @NameInMap("ConfigId")
    public Long configId;

    /**
     * <p>The site ID. You can call the <a href="~~ListSites~~">ListSites</a> operation to obtain the site ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>3400350********</p>
     */
    @NameInMap("SiteId")
    public Long siteId;

    public static DeleteOriginRuleRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteOriginRuleRequest self = new DeleteOriginRuleRequest();
        return TeaModel.build(map, self);
    }

    public DeleteOriginRuleRequest setConfigId(Long configId) {
        this.configId = configId;
        return this;
    }
    public Long getConfigId() {
        return this.configId;
    }

    public DeleteOriginRuleRequest setSiteId(Long siteId) {
        this.siteId = siteId;
        return this;
    }
    public Long getSiteId() {
        return this.siteId;
    }

}
