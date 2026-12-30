// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class DeleteAlertRuleTemplateRequest extends TeaModel {
    /**
     * <p>Specifies whether to force delete the custom alert rule template. If this parameter is set to <code>false</code>, the deletion is blocked if alert rule application records exist. If this parameter is set to <code>true</code>, this restriction is bypassed.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("forceDelete")
    public String forceDelete;

    /**
     * <p>The primary key ID of the custom alert rule template to be deleted. The value must be a positive integer.</p>
     * 
     * <strong>example:</strong>
     * <p>12345</p>
     */
    @NameInMap("id")
    public Long id;

    /**
     * <p>The business source (monitoring type). Valid values:</p>
     * <ul>
     * <li>CI: CloudInsight.</li>
     * <li>CMS_ENT: Hybrid Cloud Monitoring.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>CI</p>
     */
    @NameInMap("lang")
    public String lang;

    /**
     * <p>The template UUID.</p>
     * 
     * <strong>example:</strong>
     * <p>template-12345678-1234-4abc-8def-123456789abc</p>
     */
    @NameInMap("uuid")
    public String uuid;

    public static DeleteAlertRuleTemplateRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteAlertRuleTemplateRequest self = new DeleteAlertRuleTemplateRequest();
        return TeaModel.build(map, self);
    }

    public DeleteAlertRuleTemplateRequest setForceDelete(String forceDelete) {
        this.forceDelete = forceDelete;
        return this;
    }
    public String getForceDelete() {
        return this.forceDelete;
    }

    public DeleteAlertRuleTemplateRequest setId(Long id) {
        this.id = id;
        return this;
    }
    public Long getId() {
        return this.id;
    }

    public DeleteAlertRuleTemplateRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public DeleteAlertRuleTemplateRequest setUuid(String uuid) {
        this.uuid = uuid;
        return this;
    }
    public String getUuid() {
        return this.uuid;
    }

}
