// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ExportAlertRulesRequest extends TeaModel {
    /**
     * <p>The list of alert rule IDs to be exported. The query parameter uses a JSON array, and each element is a string.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("alertRuleIds")
    public java.util.List<String> alertRuleIds;

    /**
     * <p>The export format of the alert rules. The value is case-insensitive. By default, <code>json</code> is used to export rules. If you set this parameter to <code>yaml</code>, an empty list is returned. Other values result in a parameter error.</p>
     * 
     * <strong>example:</strong>
     * <p>json</p>
     */
    @NameInMap("format")
    public String format;

    public static ExportAlertRulesRequest build(java.util.Map<String, ?> map) throws Exception {
        ExportAlertRulesRequest self = new ExportAlertRulesRequest();
        return TeaModel.build(map, self);
    }

    public ExportAlertRulesRequest setAlertRuleIds(java.util.List<String> alertRuleIds) {
        this.alertRuleIds = alertRuleIds;
        return this;
    }
    public java.util.List<String> getAlertRuleIds() {
        return this.alertRuleIds;
    }

    public ExportAlertRulesRequest setFormat(String format) {
        this.format = format;
        return this;
    }
    public String getFormat() {
        return this.format;
    }

}
