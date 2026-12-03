// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20170525.models;

import com.aliyun.tea.*;

public class SendRCSRequest extends TeaModel {
    /**
     * <p>The fallback configuration for 5G messages. Pass a JSON string to specify the time threshold, target template, and template variables for falling back to text messages.</p>
     * <p>If <code>FallbackStrategy</code> is omitted, the message does not fall back to a text message after a 5G message sending failure.</p>
     * <ul>
     * <li><code>fallbackTimeThreshold</code> (Object, optional): The fallback time threshold. If <code>FallbackStrategy</code> is passed but this field is omitted, the default relative time of 120 minutes is used. If this field is passed, both <code>type</code> and <code>value</code> are required.<ul>
     * <li><code>type</code> (String): Set to <code>RELATIVE</code> for relative time, or <code>ABSOLUTE</code> for absolute time.</li>
     * <li><code>value</code>: If <code>type</code> is <code>RELATIVE</code>, pass an integer from 1 to 4320, in minutes. If <code>type</code> is <code>ABSOLUTE</code>, pass a string in the <code>yyyy-MM-dd HH:mm:ss</code> format.</li>
     * </ul>
     * </li>
     * <li><code>fallbackPolicies</code> (Array, required): The fallback policies. The current list length must be 1. List elements contain the following fields:<ul>
     * <li><code>priority</code> (Integer, optional): The fallback priority. Currently fixed to 1. Other values are processed as 1.</li>
     * <li><code>targetSmsType</code> (String, required): The target fallback type. Currently, only <code>SMS</code> (text message) is supported.</li>
     * <li><code>targetTemplateCode</code> (String, required): The code of the text message template used for fallback.</li>
     * <li><code>templateVariables</code> (Object, optional): The key-value pairs of the fallback template variables. The key names must match the variable names in the template. The system passes them through with the original key names.</li>
     * <li><code>extraParams</code> (Object, optional): The extended parameters. For example, provide the signature name through <code>signName</code>.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>{
     *   &quot;fallbackTimeThreshold&quot;: {
     *     &quot;type&quot;: &quot;RELATIVE&quot;,
     *     &quot;value&quot;: 120
     *   },
     *   &quot;fallbackPolicies&quot;: [
     *     {
     *       &quot;priority&quot;: 1,
     *       &quot;targetSmsType&quot;: &quot;SMS&quot;,
     *       &quot;targetTemplateCode&quot;: &quot;SMS_123456&quot;,
     *       &quot;templateVariables&quot;: {
     *         &quot;code&quot;: &quot;1234&quot;
     *       }
     *     }
     *   ]
     * }</p>
     */
    @NameInMap("FallbackStrategy")
    public String fallbackStrategy;

    /**
     * <p>The external transaction extension field, which is carried in the receipt message.</p>
     * 
     * <strong>example:</strong>
     * <p>12391244932857</p>
     */
    @NameInMap("OutId")
    public String outId;

    /**
     * <p>The 11-digit mobile phone number.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>13500001234</p>
     */
    @NameInMap("PhoneNumbers")
    public String phoneNumbers;

    /**
     * <p>The name of the SMS signature.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Alibaba Cloud 5G Message</p>
     */
    @NameInMap("SignName")
    public String signName;

    /**
     * <p>The template code.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>RCS_SMS_10001052</p>
     */
    @NameInMap("TemplateCode")
    public String templateCode;

    /**
     * <p>The template parameters in JSON format, such as {&quot;username&quot;:&quot;Li&quot;,&quot;account&quot;:&quot;1001112&quot;}.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;username&quot;:&quot;Li&quot;,&quot;account&quot;:&quot;1001112&quot;}</p>
     */
    @NameInMap("TemplateParam")
    public String templateParam;

    public static SendRCSRequest build(java.util.Map<String, ?> map) throws Exception {
        SendRCSRequest self = new SendRCSRequest();
        return TeaModel.build(map, self);
    }

    public SendRCSRequest setFallbackStrategy(String fallbackStrategy) {
        this.fallbackStrategy = fallbackStrategy;
        return this;
    }
    public String getFallbackStrategy() {
        return this.fallbackStrategy;
    }

    public SendRCSRequest setOutId(String outId) {
        this.outId = outId;
        return this;
    }
    public String getOutId() {
        return this.outId;
    }

    public SendRCSRequest setPhoneNumbers(String phoneNumbers) {
        this.phoneNumbers = phoneNumbers;
        return this;
    }
    public String getPhoneNumbers() {
        return this.phoneNumbers;
    }

    public SendRCSRequest setSignName(String signName) {
        this.signName = signName;
        return this;
    }
    public String getSignName() {
        return this.signName;
    }

    public SendRCSRequest setTemplateCode(String templateCode) {
        this.templateCode = templateCode;
        return this;
    }
    public String getTemplateCode() {
        return this.templateCode;
    }

    public SendRCSRequest setTemplateParam(String templateParam) {
        this.templateParam = templateParam;
        return this;
    }
    public String getTemplateParam() {
        return this.templateParam;
    }

}
