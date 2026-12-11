// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class UpdateGymRequest extends TeaModel {
    /**
     * <p>The type-specific extended configuration. The configuration is merged by explicit subfields.</p>
     * 
     * <strong>example:</strong>
     * <p>{}</p>
     */
    @NameInMap("config")
    public java.util.Map<String, ?> config;

    /**
     * <p>The description of the gym. The description can be up to 512 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>Linux gym for the Q&amp;A bot</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>The desired O&amp;M state. Valid values: active, draining, and disabled.</p>
     * 
     * <strong>example:</strong>
     * <p>draining</p>
     */
    @NameInMap("desiredState")
    public String desiredState;

    /**
     * <p>The display name of the gym. The name must be 1 to 128 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>Q&amp;A bot gym</p>
     */
    @NameInMap("displayName")
    public String displayName;

    /**
     * <p>The optional idempotency token. The token can contain up to 64 ASCII characters.</p>
     * 
     * <strong>example:</strong>
     * <p>gym-request-001</p>
     */
    @NameInMap("clientToken")
    public String clientToken;

    public static UpdateGymRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateGymRequest self = new UpdateGymRequest();
        return TeaModel.build(map, self);
    }

    public UpdateGymRequest setConfig(java.util.Map<String, ?> config) {
        this.config = config;
        return this;
    }
    public java.util.Map<String, ?> getConfig() {
        return this.config;
    }

    public UpdateGymRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public UpdateGymRequest setDesiredState(String desiredState) {
        this.desiredState = desiredState;
        return this;
    }
    public String getDesiredState() {
        return this.desiredState;
    }

    public UpdateGymRequest setDisplayName(String displayName) {
        this.displayName = displayName;
        return this;
    }
    public String getDisplayName() {
        return this.displayName;
    }

    public UpdateGymRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

}
