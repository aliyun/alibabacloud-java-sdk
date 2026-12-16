// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class UpdateUserClawRequest extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>sk-demo****</p>
     */
    @NameInMap("ApiKey")
    public String apiKey;

    /**
     * <strong>example:</strong>
     * <p>b7e2f9a4c1d84e6f9a0b3c5d7e8f1a2b</p>
     */
    @NameInMap("ClawId")
    public String clawId;

    /**
     * <strong>example:</strong>
     * <p>demo-description</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <strong>example:</strong>
     * <p>qwen-plus</p>
     */
    @NameInMap("Model")
    public String model;

    /**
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
