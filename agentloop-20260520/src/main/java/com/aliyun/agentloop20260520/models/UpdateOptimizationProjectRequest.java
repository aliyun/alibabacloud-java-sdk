// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class UpdateOptimizationProjectRequest extends TeaModel {
    /**
     * <p>The project configuration. trajectoryFilter is the trajectory filtering object, and the automation switch takes effect independently.</p>
     */
    @NameInMap("config")
    public java.util.Map<String, ?> config;

    /**
     * <p>The description can be up to 256 characters in length and cannot contain NUL characters. Pass an empty string to clear the description.</p>
     * 
     * <strong>example:</strong>
     * <p>Improve issue troubleshooting and answer accuracy</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>The display name must be 1 to 128 single-line characters in length after leading and trailing whitespaces are removed.</p>
     * 
     * <strong>example:</strong>
     * <p>DingTalk Q&amp;A optimization</p>
     */
    @NameInMap("displayName")
    public String displayName;

    /**
     * <p>Specifies the idempotency token used for request retries. The maximum length is 256 UTF-8 bytes after leading and trailing whitespaces are removed. The gateway also accepts values passed in the JSON request body by legacy clients. If the value is passed in both places, the values must be identical.</p>
     * 
     * <strong>example:</strong>
     * <p>a1b2c3d4-1234-5678-90ab-cdef12345678</p>
     */
    @NameInMap("clientToken")
    public String clientToken;

    public static UpdateOptimizationProjectRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateOptimizationProjectRequest self = new UpdateOptimizationProjectRequest();
        return TeaModel.build(map, self);
    }

    public UpdateOptimizationProjectRequest setConfig(java.util.Map<String, ?> config) {
        this.config = config;
        return this;
    }
    public java.util.Map<String, ?> getConfig() {
        return this.config;
    }

    public UpdateOptimizationProjectRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public UpdateOptimizationProjectRequest setDisplayName(String displayName) {
        this.displayName = displayName;
        return this;
    }
    public String getDisplayName() {
        return this.displayName;
    }

    public UpdateOptimizationProjectRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

}
