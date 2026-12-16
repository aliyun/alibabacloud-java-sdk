// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class CreateUserClawRequest extends TeaModel {
    /**
     * <p>The API key for the model service. Optional. If this parameter is empty, the server default value is used. If the default value is also empty, a PARAM_ERROR error is returned. The API key is encrypted before storage.</p>
     * 
     * <strong>example:</strong>
     * <p>sk-demo****</p>
     */
    @NameInMap("ApiKey")
    public String apiKey;

    /**
     * <p>The name of the model. Optional. If this parameter is empty, the server default model is used. If the default model is also empty, a PARAM_ERROR error is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>qwen-plus</p>
     */
    @NameInMap("Model")
    public String model;

    /**
     * <p>The source CIDR block for the security group whitelist, which allows source IP addresses to access the instance. Optional. Default value: an empty string.</p>
     * 
     * <strong>example:</strong>
     * <p>1.2.XX.XX</p>
     */
    @NameInMap("WhiteIp")
    public String whiteIp;

    public static CreateUserClawRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateUserClawRequest self = new CreateUserClawRequest();
        return TeaModel.build(map, self);
    }

    public CreateUserClawRequest setApiKey(String apiKey) {
        this.apiKey = apiKey;
        return this;
    }
    public String getApiKey() {
        return this.apiKey;
    }

    public CreateUserClawRequest setModel(String model) {
        this.model = model;
        return this;
    }
    public String getModel() {
        return this.model;
    }

    public CreateUserClawRequest setWhiteIp(String whiteIp) {
        this.whiteIp = whiteIp;
        return this;
    }
    public String getWhiteIp() {
        return this.whiteIp;
    }

}
