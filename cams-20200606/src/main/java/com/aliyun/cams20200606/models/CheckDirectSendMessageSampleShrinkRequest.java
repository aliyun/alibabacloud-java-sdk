// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cams20200606.models;

import com.aliyun.tea.*;

public class CheckDirectSendMessageSampleShrinkRequest extends TeaModel {
    /**
     * <p>The space ID of the ISV sub-customer or the instance ID of the direct customer.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cams-xx**</p>
     */
    @NameInMap("CustSpaceId")
    public String custSpaceId;

    /**
     * <p>The message body of the interactive type.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;type&quot;: &quot;cta_url&quot;, &quot;header&quot;: { &quot;type&quot;: &quot;text&quot;,&quot;text&quot;: &quot;Order Update&quot;}, &quot;body&quot;: { &quot;text&quot;: &quot;Your order is ready.&quot;}, &quot;action&quot;: { &quot;name&quot;: &quot;cta_url&quot;, &quot;parameters&quot;: { &quot;display_text&quot;: &quot;View Order&quot;,&quot;url&quot;: &quot;<a href="https://example.com">https://example.com</a>&quot;  } } }</p>
     */
    @NameInMap("Interactive")
    public String interactiveShrink;

    /**
     * <p>The message body of the text content.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;text&quot;: &quot;This is a direct send message&quot;}</p>
     */
    @NameInMap("Text")
    public String textShrink;

    /**
     * <p>The direct-send content type. Valid values:</p>
     * <ul>
     * <li>interactive</li>
     * <li>text</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>interactive</p>
     */
    @NameInMap("Type")
    public String type;

    public static CheckDirectSendMessageSampleShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        CheckDirectSendMessageSampleShrinkRequest self = new CheckDirectSendMessageSampleShrinkRequest();
        return TeaModel.build(map, self);
    }

    public CheckDirectSendMessageSampleShrinkRequest setCustSpaceId(String custSpaceId) {
        this.custSpaceId = custSpaceId;
        return this;
    }
    public String getCustSpaceId() {
        return this.custSpaceId;
    }

    public CheckDirectSendMessageSampleShrinkRequest setInteractiveShrink(String interactiveShrink) {
        this.interactiveShrink = interactiveShrink;
        return this;
    }
    public String getInteractiveShrink() {
        return this.interactiveShrink;
    }

    public CheckDirectSendMessageSampleShrinkRequest setTextShrink(String textShrink) {
        this.textShrink = textShrink;
        return this;
    }
    public String getTextShrink() {
        return this.textShrink;
    }

    public CheckDirectSendMessageSampleShrinkRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

}
