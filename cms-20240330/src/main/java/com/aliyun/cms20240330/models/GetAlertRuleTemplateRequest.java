// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class GetAlertRuleTemplateRequest extends TeaModel {
    /**
     * <p>The numeric ID of the alert rule template. The value must be an integer greater than 0. You must specify at least one of id and uuid. If both are specified and uuid is not empty, the query is performed based on uuid.</p>
     * 
     * <strong>example:</strong>
     * <p>1234567890</p>
     */
    @NameInMap("id")
    public Long id;

    /**
     * <p>The language identifier. This parameter is optional. The language of the returned content is based on the text stored in the template.</p>
     * 
     * <strong>example:</strong>
     * <p>zh-CN</p>
     */
    @NameInMap("lang")
    public String lang;

    /**
     * <p>The unique identifier of the alert rule template, which corresponds to the returned data.uuid. You must specify at least one of id and uuid. If both are specified and uuid is not empty, the query is performed based on uuid.</p>
     * 
     * <strong>example:</strong>
     * <p>template-6f3a2d10-9c48-4b7e-8a63-5d2c0e71f924</p>
     */
    @NameInMap("uuid")
    public String uuid;

    public static GetAlertRuleTemplateRequest build(java.util.Map<String, ?> map) throws Exception {
        GetAlertRuleTemplateRequest self = new GetAlertRuleTemplateRequest();
        return TeaModel.build(map, self);
    }

    public GetAlertRuleTemplateRequest setId(Long id) {
        this.id = id;
        return this;
    }
    public Long getId() {
        return this.id;
    }

    public GetAlertRuleTemplateRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public GetAlertRuleTemplateRequest setUuid(String uuid) {
        this.uuid = uuid;
        return this;
    }
    public String getUuid() {
        return this.uuid;
    }

}
