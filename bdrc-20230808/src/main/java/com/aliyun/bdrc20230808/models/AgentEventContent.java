// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bdrc20230808.models;

import com.aliyun.tea.*;

public class AgentEventContent extends TeaModel {
    /**
     * <p>The content text.</p>
     * 
     * <strong>example:</strong>
     * <p>Hello!</p>
     */
    @NameInMap("Text")
    public String text;

    /**
     * <p>The content type.</p>
     * 
     * <strong>example:</strong>
     * <p>text</p>
     */
    @NameInMap("Type")
    public String type;

    public static AgentEventContent build(java.util.Map<String, ?> map) throws Exception {
        AgentEventContent self = new AgentEventContent();
        return TeaModel.build(map, self);
    }

    public AgentEventContent setText(String text) {
        this.text = text;
        return this;
    }
    public String getText() {
        return this.text;
    }

    public AgentEventContent setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

}
