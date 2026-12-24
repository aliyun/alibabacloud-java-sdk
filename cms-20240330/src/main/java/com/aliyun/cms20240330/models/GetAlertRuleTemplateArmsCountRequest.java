// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class GetAlertRuleTemplateArmsCountRequest extends TeaModel {
    /**
     * <p>The optional language identifier. The number of templates is calculated based on the current account and the ARMS source region.</p>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("lang")
    public String lang;

    /**
     * <p>The ID of the source region where the ARMS alert rule templates to be queried are located. If this parameter is not specified, <code>cn-hangzhou</code> is used.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("syncRegionId")
    public String syncRegionId;

    public static GetAlertRuleTemplateArmsCountRequest build(java.util.Map<String, ?> map) throws Exception {
        GetAlertRuleTemplateArmsCountRequest self = new GetAlertRuleTemplateArmsCountRequest();
        return TeaModel.build(map, self);
    }

    public GetAlertRuleTemplateArmsCountRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public GetAlertRuleTemplateArmsCountRequest setSyncRegionId(String syncRegionId) {
        this.syncRegionId = syncRegionId;
        return this;
    }
    public String getSyncRegionId() {
        return this.syncRegionId;
    }

}
