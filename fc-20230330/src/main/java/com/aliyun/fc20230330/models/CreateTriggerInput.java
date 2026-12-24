// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.fc20230330.models;

import com.aliyun.tea.*;

public class CreateTriggerInput extends TeaModel {
    /**
     * <p>The description of the trigger.</p>
     * 
     * <strong>example:</strong>
     * <p>trigger for test</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>The role required for an event source, such as OSS, to invoke the function.</p>
     * 
     * <strong>example:</strong>
     * <p>acs:ram::1234567890:role/fc-test</p>
     */
    @NameInMap("invocationRole")
    public String invocationRole;

    /**
     * <p>The version or alias of the function.</p>
     * 
     * <strong>example:</strong>
     * <p>LATEST</p>
     */
    @NameInMap("qualifier")
    public String qualifier;

    /**
     * <p>The Alibaba Cloud Resource Name (ARN) of the event source for the trigger.</p>
     * 
     * <strong>example:</strong>
     * <p>acs:oss:cn-shanghai:12345:mybucket</p>
     */
    @NameInMap("sourceArn")
    public String sourceArn;

    /**
     * <p>The trigger configuration. The configuration varies based on the trigger type. For specific formats, refer to the following data structures:</p>
     * <ul>
     * <li>OSS trigger: Refer to <a href="https://help.aliyun.com/document_detail/2766465.html">OSSTriggerConfig</a>.</li>
     * <li>Log Service trigger: Refer to SLSTriggerConfig.</li>
     * <li>Time trigger: Refer to <a href="https://help.aliyun.com/document_detail/2754638.html">TimerTriggerConfig</a>.</li>
     * <li>HTTP trigger: Refer to <a href="https://help.aliyun.com/document_detail/2766461.html">HTTPTriggerConfig</a>.</li>
     * <li>Tablestore trigger: You only need to specify the complete <strong>SourceArn</strong> parameter. No additional configuration is required. Set this parameter to an empty JSON object {}.</li>
     * <li>CDN event trigger: Refer to <a href="https://help.aliyun.com/document_detail/2766462.html">CDNTriggerConfig</a>.</li>
     * <li>MNS topic trigger: Refer to <a href="https://help.aliyun.com/document_detail/2766464.html">MNSTopicTriggerConfig</a>.</li>
     * <li>EventBridge trigger: Refer to <a href="https://help.aliyun.com/document_detail/2766447.html">EventBridgeTriggerConfig</a>.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;events&quot;:[&quot;oss:ObjectCreated:*&quot;],&quot;filter&quot;:{&quot;key&quot;:{&quot;prefix&quot;:&quot;/prefix&quot;,&quot;suffix&quot;:&quot;.zip&quot;}}}</p>
     */
    @NameInMap("triggerConfig")
    public String triggerConfig;

    /**
     * <p>The name of the trigger. The name can contain only letters, digits, underscores (_), and hyphens (-). It cannot start with a digit or a hyphen (-) and must be 1 to 128 characters in length.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>oss_create_object_demo</p>
     */
    @NameInMap("triggerName")
    public String triggerName;

    /**
     * <p>The type of the trigger. Valid values:</p>
     * <ul>
     * <li><strong>oss</strong>: OSS trigger. For more information, see <a href="https://help.aliyun.com/document_detail/2513613.html">OSS trigger overview</a>.</li>
     * <li><strong>log</strong>: Log Service trigger. For more information, see <a href="https://help.aliyun.com/document_detail/2513638.html">Log Service trigger overview</a>.</li>
     * <li><strong>timer</strong>: Time trigger. For more information, see <a href="https://help.aliyun.com/document_detail/2513611.html">Time trigger overview</a>.</li>
     * <li><strong>http</strong>: HTTP trigger. For more information, see <a href="https://help.aliyun.com/document_detail/2513634.html">HTTP trigger overview</a>.</li>
     * <li><strong>tablestore</strong>: Tablestore trigger. For more information, see <a href="https://help.aliyun.com/document_detail/2513640.html">Tablestore trigger overview</a>.</li>
     * <li><strong>cdn_events</strong>: CDN event trigger. For more information, see <a href="https://help.aliyun.com/document_detail/2513636.html">CDN event trigger overview</a>.</li>
     * <li><strong>mns_topic</strong>: MNS topic trigger. For more information, see <a href="https://help.aliyun.com/document_detail/2513641.html">MNS topic trigger overview</a>.</li>
     * <li><strong>eventbridge</strong>: EventBridge trigger.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>oss</p>
     */
    @NameInMap("triggerType")
    public String triggerType;

    public static CreateTriggerInput build(java.util.Map<String, ?> map) throws Exception {
        CreateTriggerInput self = new CreateTriggerInput();
        return TeaModel.build(map, self);
    }

    public CreateTriggerInput setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public CreateTriggerInput setInvocationRole(String invocationRole) {
        this.invocationRole = invocationRole;
        return this;
    }
    public String getInvocationRole() {
        return this.invocationRole;
    }

    public CreateTriggerInput setQualifier(String qualifier) {
        this.qualifier = qualifier;
        return this;
    }
    public String getQualifier() {
        return this.qualifier;
    }

    public CreateTriggerInput setSourceArn(String sourceArn) {
        this.sourceArn = sourceArn;
        return this;
    }
    public String getSourceArn() {
        return this.sourceArn;
    }

    public CreateTriggerInput setTriggerConfig(String triggerConfig) {
        this.triggerConfig = triggerConfig;
        return this;
    }
    public String getTriggerConfig() {
        return this.triggerConfig;
    }

    public CreateTriggerInput setTriggerName(String triggerName) {
        this.triggerName = triggerName;
        return this;
    }
    public String getTriggerName() {
        return this.triggerName;
    }

    public CreateTriggerInput setTriggerType(String triggerType) {
        this.triggerType = triggerType;
        return this;
    }
    public String getTriggerType() {
        return this.triggerType;
    }

}
