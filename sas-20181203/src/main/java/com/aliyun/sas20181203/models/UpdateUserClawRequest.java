// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class UpdateUserClawRequest extends TeaModel {
    /**
     * <p>The new API key for the model service. This parameter is optional. If this parameter is not empty, the API key is updated, encrypted, and stored, and then pushed to running instances to take effect. If this parameter is empty or not specified, the original value is retained.</p>
     * 
     * <strong>example:</strong>
     * <p>sk-demo****</p>
     */
    @NameInMap("ApiKey")
    public String apiKey;

    /**
     * <p>The unique ID of the SasClaw instance to be updated. The ID is a 32-character hexadecimal string without hyphens, formatted as a UUID. This parameter is required. If this parameter is empty, a PARAM_ERROR error is returned. If the instance does not exist or does not belong to the current account, a NOT_FOUND error is returned. If the instance is not in the RUNNING state, an INVALID_STATUS error is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>b7e2f9a4c1d84e6f9a0b3c5d7e8f1a2b</p>
     */
    @NameInMap("ClawId")
    public String clawId;

    /**
     * <p>The new description or remark for the instance. This parameter is optional. If this parameter is specified, the description is updated. The default value upon creation is a hyphen (-). If this parameter is not specified, the original value is retained.</p>
     * 
     * <strong>example:</strong>
     * <p>demo-description</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The new model name. This parameter is optional. If this parameter is not empty, the model name is updated and pushed to running instances along with the API key to take effect. If this parameter is empty or not specified, the original value is retained.</p>
     * 
     * <strong>example:</strong>
     * <p>qwen-plus</p>
     */
    @NameInMap("Model")
    public String model;

    /**
     * <p>The new source CIDR block for the security group whitelist, which is used to allow access to the instance from source IP addresses. This parameter is optional. If this parameter is specified, the CIDR block is updated and the security group whitelist rules of the instance are synchronously updated. If this parameter is not specified, the original value is retained.</p>
     * 
     * <strong>example:</strong>
     * <p>1.2.XX.XX</p>
     */
    @NameInMap("WhiteIp")
    public String whiteIp;

    public static UpdateUserClawRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateUserClawRequest self = new UpdateUserClawRequest();
        return TeaModel.build(map, self);
    }

    public UpdateUserClawRequest setApiKey(String apiKey) {
        this.apiKey = apiKey;
        return this;
    }
    public String getApiKey() {
        return this.apiKey;
    }

    public UpdateUserClawRequest setClawId(String clawId) {
        this.clawId = clawId;
        return this;
    }
    public String getClawId() {
        return this.clawId;
    }

    public UpdateUserClawRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public UpdateUserClawRequest setModel(String model) {
        this.model = model;
        return this;
    }
    public String getModel() {
        return this.model;
    }

    public UpdateUserClawRequest setWhiteIp(String whiteIp) {
        this.whiteIp = whiteIp;
        return this;
    }
    public String getWhiteIp() {
        return this.whiteIp;
    }

}
