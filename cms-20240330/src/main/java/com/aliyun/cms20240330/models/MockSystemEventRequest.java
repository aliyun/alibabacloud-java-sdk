// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class MockSystemEventRequest extends TeaModel {
    /**
     * <p>The system event to simulate, passed as a JSON object string. Specify non-empty strings for <code>product</code> (the product code), <code>name</code> (the system event name, such as <code>Instance:StateChange</code>), and <code>resourceId</code> (the associated resource identifier). Provide a non-null <code>content</code> (the event details) based on the selected event. <code>regionId</code> specifies the ID of the region associated with the event, and <code>instanceName</code> specifies the name of the associated instance.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;product&quot;:&quot;ECS&quot;,&quot;name&quot;:&quot;Instance:StateChange&quot;,&quot;resourceId&quot;:&quot;acs:ecs:cn-hangzhou:1234567890123456:instance/i-bp1a2b3c4d5e6f7g8h9&quot;,&quot;regionId&quot;:&quot;cn-hangzhou&quot;,&quot;instanceName&quot;:&quot;demo-instance&quot;,&quot;content&quot;:{&quot;resourceId&quot;:&quot;i-bp1a2b3c4d5e6f7g8h9&quot;,&quot;instanceName&quot;:&quot;demo-instance&quot;,&quot;state&quot;:&quot;Stopped&quot;}}</p>
     */
    @NameInMap("body")
    public String body;

    public static MockSystemEventRequest build(java.util.Map<String, ?> map) throws Exception {
        MockSystemEventRequest self = new MockSystemEventRequest();
        return TeaModel.build(map, self);
    }

    public MockSystemEventRequest setBody(String body) {
        this.body = body;
        return this;
    }
    public String getBody() {
        return this.body;
    }

}
