// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class EnqueueCustomEventRequest extends TeaModel {
    /**
     * <p>The raw event content to report. Use a non-empty JSON object for a single event, or an array of non-empty JSON objects for batch events. Event fields are transformed according to the mapping rules of the selected event integration.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;type&quot;:&quot;ALERT&quot;,&quot;source&quot;:&quot;regression-test&quot;,&quot;subject&quot;:&quot;Regression test event&quot;,&quot;severity&quot;:&quot;WARNING&quot;,&quot;status&quot;:&quot;OCCURRED&quot;,&quot;data&quot;:{&quot;test&quot;:true}}</p>
     */
    @NameInMap("body")
    public String body;

    /**
     * <p>Specifies whether to return the transformed event details in the response to verify the field mapping results of the event integration.</p>
     */
    @NameInMap("debug")
    public Boolean debug;

    /**
     * <p>The request signature to pass when an event integration signature key is configured. Concatenate the timestamp, a line feed (
     * ), and the integration signature key in sequence. Calculate the HMAC-SHA256 hash using this key, with the input encoded in UTF-8 and the result encoded in Base64. When appending the signature to the request URL, URL-encode the query parameter value.</p>
     * 
     * <strong>example:</strong>
     * <p>4kFwVxOoHHd2sIrATw9l4JMkW3XsQiFfCsSIl9PjM7s=</p>
     */
    @NameInMap("sign")
    public String sign;

    /**
     * <p>The timestamp string used for signing. If an event integration signature key is configured, pass a timestamp that matches the signature calculation. You can use a Unix timestamp in milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1798002000000</p>
     */
    @NameInMap("timestamp")
    public String timestamp;

    public static EnqueueCustomEventRequest build(java.util.Map<String, ?> map) throws Exception {
        EnqueueCustomEventRequest self = new EnqueueCustomEventRequest();
        return TeaModel.build(map, self);
    }

    public EnqueueCustomEventRequest setBody(String body) {
        this.body = body;
        return this;
    }
    public String getBody() {
        return this.body;
    }

    public EnqueueCustomEventRequest setDebug(Boolean debug) {
        this.debug = debug;
        return this;
    }
    public Boolean getDebug() {
        return this.debug;
    }

    public EnqueueCustomEventRequest setSign(String sign) {
        this.sign = sign;
        return this;
    }
    public String getSign() {
        return this.sign;
    }

    public EnqueueCustomEventRequest setTimestamp(String timestamp) {
        this.timestamp = timestamp;
        return this;
    }
    public String getTimestamp() {
        return this.timestamp;
    }

}
