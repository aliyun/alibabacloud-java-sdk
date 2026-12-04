// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.voicenavigator20180612.models;

import com.aliyun.tea.*;

public class AssociateChatbotInstanceRequest extends TeaModel {
    /**
     * <p>The ID of the chatbot.</p>
     * 
     * <strong>example:</strong>
     * <p>chatbot-720edd02b66a</p>
     */
    @NameInMap("ChatbotInstanceId")
    public String chatbotInstanceId;

    /**
     * <p>The name of the chatbot.</p>
     * 
     * <strong>example:</strong>
     * <p>Customer service chatbot</p>
     */
    @NameInMap("ChatbotName")
    public String chatbotName;

    /**
     * <p>The navigation instance ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>af81a389-91f0-4157-8d82-720edd02b66a</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The natural language understanding (NLU) service parameters, represented as a JSON object string. The specific content varies based on the service type used.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;isCCCAgent&quot;:false,&quot;agentId&quot;:&quot;2983269&quot;,&quot;agentKey&quot;:&quot;02c067813310259ba3e143c5c41a3d58&quot;,&quot;agentLlm&quot;:&quot;true&quot;}</p>
     */
    @NameInMap("NluServiceParamsJson")
    public String nluServiceParamsJson;

    /**
     * <p>The natural language understanding (NLU) service type.</p>
     * 
     * <strong>example:</strong>
     * <p>CCC_AUTHORIZED</p>
     */
    @NameInMap("NluServiceType")
    public String nluServiceType;

    /**
     * <p>The integration source of the associated instance. Set the value to CCC when integrating with Cloud Call Center.</p>
     * 
     * <strong>example:</strong>
     * <p>CCC</p>
     */
    @NameInMap("UnionSource")
    public String unionSource;

    public static AssociateChatbotInstanceRequest build(java.util.Map<String, ?> map) throws Exception {
        AssociateChatbotInstanceRequest self = new AssociateChatbotInstanceRequest();
        return TeaModel.build(map, self);
    }

    public AssociateChatbotInstanceRequest setChatbotInstanceId(String chatbotInstanceId) {
        this.chatbotInstanceId = chatbotInstanceId;
        return this;
    }
    public String getChatbotInstanceId() {
        return this.chatbotInstanceId;
    }

    public AssociateChatbotInstanceRequest setChatbotName(String chatbotName) {
        this.chatbotName = chatbotName;
        return this;
    }
    public String getChatbotName() {
        return this.chatbotName;
    }

    public AssociateChatbotInstanceRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public AssociateChatbotInstanceRequest setNluServiceParamsJson(String nluServiceParamsJson) {
        this.nluServiceParamsJson = nluServiceParamsJson;
        return this;
    }
    public String getNluServiceParamsJson() {
        return this.nluServiceParamsJson;
    }

    public AssociateChatbotInstanceRequest setNluServiceType(String nluServiceType) {
        this.nluServiceType = nluServiceType;
        return this;
    }
    public String getNluServiceType() {
        return this.nluServiceType;
    }

    public AssociateChatbotInstanceRequest setUnionSource(String unionSource) {
        this.unionSource = unionSource;
        return this;
    }
    public String getUnionSource() {
        return this.unionSource;
    }

}
