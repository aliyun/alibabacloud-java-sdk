// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20170525.models;

import com.aliyun.tea.*;

public class AddRcsSignMenuRequest extends TeaModel {
    /**
     * <p>The menu content in JSON format. For more information about the menu format, see the MenuContent fixed menu syntax description below.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;menu&quot;:{&quot;entries&quot;:[{&quot;reply&quot;:{&quot;displayText&quot;:&quot;reply1&quot;,&quot;postback&quot;:{&quot;data&quot;:&quot;set_by_chatbot_reply1&quot;}}}]}}</p>
     */
    @NameInMap("MenuContent")
    public String menuContent;

    /**
     * <p>The name of the text message signature.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Alibaba Cloud</p>
     */
    @NameInMap("SignName")
    public String signName;

    public static AddRcsSignMenuRequest build(java.util.Map<String, ?> map) throws Exception {
        AddRcsSignMenuRequest self = new AddRcsSignMenuRequest();
        return TeaModel.build(map, self);
    }

    public AddRcsSignMenuRequest setMenuContent(String menuContent) {
        this.menuContent = menuContent;
        return this;
    }
    public String getMenuContent() {
        return this.menuContent;
    }

    public AddRcsSignMenuRequest setSignName(String signName) {
        this.signName = signName;
        return this;
    }
    public String getSignName() {
        return this.signName;
    }

}
