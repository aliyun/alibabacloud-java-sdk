// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class CreateOptimizationProjectRequest extends TeaModel {
    /**
     * <p>The project configuration. trajectoryFilter is the trajectory filter object, and automation switches take effect independently.</p>
     */
    @NameInMap("config")
    public java.util.Map<String, ?> config;

    /**
     * <p>The description of the optimization project. The maximum length is 256 characters. NUL characters are not allowed.</p>
     * 
     * <strong>example:</strong>
     * <p>Improve issue troubleshooting and response accuracy</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>The display name of the optimization project. The length is 1 to 128 single-line characters after leading and trailing whitespaces are removed.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>DingTalk Q&amp;A optimization</p>
     */
    @NameInMap("displayName")
    public String displayName;

    /**
     * <p>The name of the optimization project. The length is 3 to 28 characters after leading and trailing whitespaces are removed. It can contain lowercase letters, digits, hyphens, and underscores, and must start and end with a lowercase letter or a digit.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>dingtalk-qa</p>
     */
    @NameInMap("projectName")
    public String projectName;

    /**
     * <p>The idempotency token. Use the same value for retries of the same request. The maximum length is 256 UTF-8 bytes after leading and trailing whitespaces are removed. The gateway also accepts values passed in the JSON request body by legacy clients. If the value is passed in both places, the values must be identical.</p>
     * 
     * <strong>example:</strong>
     * <p>a1b2c3d4-1234-5678-90ab-cdef12345678</p>
     */
    @NameInMap("clientToken")
    public String clientToken;

    public static CreateOptimizationProjectRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateOptimizationProjectRequest self = new CreateOptimizationProjectRequest();
        return TeaModel.build(map, self);
    }

    public CreateOptimizationProjectRequest setConfig(java.util.Map<String, ?> config) {
        this.config = config;
        return this;
    }
    public java.util.Map<String, ?> getConfig() {
        return this.config;
    }

    public CreateOptimizationProjectRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public CreateOptimizationProjectRequest setDisplayName(String displayName) {
        this.displayName = displayName;
        return this;
    }
    public String getDisplayName() {
        return this.displayName;
    }

    public CreateOptimizationProjectRequest setProjectName(String projectName) {
        this.projectName = projectName;
        return this;
    }
    public String getProjectName() {
        return this.projectName;
    }

    public CreateOptimizationProjectRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

}
