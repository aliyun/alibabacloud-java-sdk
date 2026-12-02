// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20170525.models;

import com.aliyun.tea.*;

public class QueryCardSmsTemplateRequest extends TeaModel {
    /**
     * <p>The code of the card message template. Valid values:</p>
     * <ul>
     * <li><p>The value of the <strong>TemplateCode</strong> response parameter returned after you call the <a href="~~CreateCardSmsTemplate~~">CreateCardSmsTemplate</a> operation is the code of the newly created card message template.</p>
     * </li>
     * <li><p>You can also log on to the console and go to the <a href="https://dysms.console.aliyun.com/domestic/card">China Card Messages</a> page to view the card message template code on the <strong>Template Management</strong> tab.</p>
     * </li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>CARD_SMS_2****</p>
     */
    @NameInMap("TemplateCode")
    public String templateCode;

    public static QueryCardSmsTemplateRequest build(java.util.Map<String, ?> map) throws Exception {
        QueryCardSmsTemplateRequest self = new QueryCardSmsTemplateRequest();
        return TeaModel.build(map, self);
    }

    public QueryCardSmsTemplateRequest setTemplateCode(String templateCode) {
        this.templateCode = templateCode;
        return this;
    }
    public String getTemplateCode() {
        return this.templateCode;
    }

}
