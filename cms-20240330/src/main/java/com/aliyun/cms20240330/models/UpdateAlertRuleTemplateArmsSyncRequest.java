// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class UpdateAlertRuleTemplateArmsSyncRequest extends TeaModel {
    /**
     * <p>The business source (monitoring type). Valid values:</p>
     * <ul>
     * <li>CI: CloudInsight.</li>
     * <li>CMS_ENT: Hybrid Cloud Monitoring.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>CMS_ENT</p>
     */
    @NameInMap("lang")
    public String lang;

    /**
     * <p>The region ID used to synchronize ARMS alert rule templates.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("syncRegionId")
    public String syncRegionId;

    public static UpdateAlertRuleTemplateArmsSyncRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateAlertRuleTemplateArmsSyncRequest self = new UpdateAlertRuleTemplateArmsSyncRequest();
        return TeaModel.build(map, self);
    }

    public UpdateAlertRuleTemplateArmsSyncRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public UpdateAlertRuleTemplateArmsSyncRequest setSyncRegionId(String syncRegionId) {
        this.syncRegionId = syncRegionId;
        return this;
    }
    public String getSyncRegionId() {
        return this.syncRegionId;
    }

}
