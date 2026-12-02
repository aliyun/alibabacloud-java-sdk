// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20170525.models;

import com.aliyun.tea.*;

public class DeleteTemplateSignRelRequest extends TeaModel {
    /**
     * <p>The signature names. Separate multiple signature names with commas (,).</p>
     * 
     * <strong>example:</strong>
     * <p>Alibaba Cloud</p>
     */
    @NameInMap("SignNames")
    public String signNames;

    /**
     * <p>The template code.</p>
     * 
     * <strong>example:</strong>
     * <p>SMS_10000****</p>
     */
    @NameInMap("TemplateCode")
    public String templateCode;

    public static DeleteTemplateSignRelRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteTemplateSignRelRequest self = new DeleteTemplateSignRelRequest();
        return TeaModel.build(map, self);
    }

    public DeleteTemplateSignRelRequest setSignNames(String signNames) {
        this.signNames = signNames;
        return this;
    }
    public String getSignNames() {
        return this.signNames;
    }

    public DeleteTemplateSignRelRequest setTemplateCode(String templateCode) {
        this.templateCode = templateCode;
        return this;
    }
    public String getTemplateCode() {
        return this.templateCode;
    }

}
