// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class PushingSetting extends TeaModel {
    /**
     * <p>The list of alert action IDs.</p>
     */
    @NameInMap("alertActionIds")
    public java.util.List<String> alertActionIds;

    /**
     * <p>The list of recovery action IDs.</p>
     */
    @NameInMap("restoreActionIds")
    public java.util.List<String> restoreActionIds;

    /**
     * <p>The UUID of the message template.</p>
     * 
     * <strong>example:</strong>
     * <p>&quot;template-abc123&quot;</p>
     */
    @NameInMap("templateUuid")
    public String templateUuid;

    public static PushingSetting build(java.util.Map<String, ?> map) throws Exception {
        PushingSetting self = new PushingSetting();
        return TeaModel.build(map, self);
    }

    public PushingSetting setAlertActionIds(java.util.List<String> alertActionIds) {
        this.alertActionIds = alertActionIds;
        return this;
    }
    public java.util.List<String> getAlertActionIds() {
        return this.alertActionIds;
    }

    public PushingSetting setRestoreActionIds(java.util.List<String> restoreActionIds) {
        this.restoreActionIds = restoreActionIds;
        return this;
    }
    public java.util.List<String> getRestoreActionIds() {
        return this.restoreActionIds;
    }

    public PushingSetting setTemplateUuid(String templateUuid) {
        this.templateUuid = templateUuid;
        return this;
    }
    public String getTemplateUuid() {
        return this.templateUuid;
    }

}
