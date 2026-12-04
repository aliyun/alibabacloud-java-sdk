// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.voicenavigator20180612.models;

import com.aliyun.tea.*;

public class CreateInstanceRequest extends TeaModel {
    /**
     * <p>The maximum number of concurrent sessions. The value must be a non-negative integer and cannot exceed the current available concurrency quota.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("Concurrency")
    public Long concurrency;

    /**
     * <p>The description of the scenario. The description can be up to 100 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>This is a test scenario</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The name of the scenario.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Test scenario</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The parameter settings of the natural language understanding (NLU) service, represented as a JSON character string. The parameters correspond to the type of NLU service used.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;agentKey&quot;:&quot;20791f5f886b4826b3d9b676a029c33d&quot;,&quot;agentId&quot;:&quot;1340201&quot;,&quot;isCCCAgent&quot;:false,&quot;agentName&quot;:&quot;Cloud Chatbot Business Workspace 1&quot;,&quot;agentLlm&quot;:true}</p>
     */
    @NameInMap("NluServiceParamsJson")
    public String nluServiceParamsJson;

    /**
     * <p>The instance ID of the integration source. When <code>UnionSource</code> is set to <code>CCC</code>, specify the ID of the Cloud Call Center instance to be associated.</p>
     * 
     * <strong>example:</strong>
     * <p>demo-lctms</p>
     */
    @NameInMap("UnionInstanceId")
    public String unionInstanceId;

    /**
     * <p>The integration source of the intelligent navigation. When you integrate with Cloud Call Center, set the value to <code>CCC</code> and specify the associated Cloud Call Center instance by using <code>UnionInstanceId</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>CCC</p>
     */
    @NameInMap("UnionSource")
    public String unionSource;

    public static CreateInstanceRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateInstanceRequest self = new CreateInstanceRequest();
        return TeaModel.build(map, self);
    }

    public CreateInstanceRequest setConcurrency(Long concurrency) {
        this.concurrency = concurrency;
        return this;
    }
    public Long getConcurrency() {
        return this.concurrency;
    }

    public CreateInstanceRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public CreateInstanceRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public CreateInstanceRequest setNluServiceParamsJson(String nluServiceParamsJson) {
        this.nluServiceParamsJson = nluServiceParamsJson;
        return this;
    }
    public String getNluServiceParamsJson() {
        return this.nluServiceParamsJson;
    }

    public CreateInstanceRequest setUnionInstanceId(String unionInstanceId) {
        this.unionInstanceId = unionInstanceId;
        return this;
    }
    public String getUnionInstanceId() {
        return this.unionInstanceId;
    }

    public CreateInstanceRequest setUnionSource(String unionSource) {
        this.unionSource = unionSource;
        return this;
    }
    public String getUnionSource() {
        return this.unionSource;
    }

}
