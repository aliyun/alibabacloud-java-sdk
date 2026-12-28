// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ExportAlertRulesShrinkRequest extends TeaModel {
    /**
     * <p>The list of alert rule IDs to be exported. The query parameter uses a JSON array, and each element is a string.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("alertRuleIds")
    public String alertRuleIdsShrink;

    /**
     * <p>The export format of the alert rules. The value is case-insensitive. By default, <code>json</code> is used to export rules. If you set this parameter to <code>yaml</code>, an empty list is returned. Other values result in a parameter error.</p>
     * 
     * <strong>example:</strong>
     * <p>json</p>
     */
    @NameInMap("format")
    public String format;

    public static ExportAlertRulesShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        ExportAlertRulesShrinkRequest self = new ExportAlertRulesShrinkRequest();
        return TeaModel.build(map, self);
    }

    public ExportAlertRulesShrinkRequest setAlertRuleIdsShrink(String alertRuleIdsShrink) {
        this.alertRuleIdsShrink = alertRuleIdsShrink;
        return this;
    }
    public String getAlertRuleIdsShrink() {
        return this.alertRuleIdsShrink;
    }

    public ExportAlertRulesShrinkRequest setFormat(String format) {
        this.format = format;
        return this;
    }
    public String getFormat() {
        return this.format;
    }

}
