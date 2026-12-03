// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.iacservice20210806.models;

import com.aliyun.tea.*;

public class DetectTerraformStateRequest extends TeaModel {
    /**
     * <p>The idempotency token. Format: [0-9a-zA-Z-]{1,64}. A UUID is recommended.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>a65451293e64979ba7a4b573950217fe</p>
     */
    @NameInMap("clientToken")
    public String clientToken;

    /**
     * <p>The task identifier. For a Stack task, the value is &lt;$stackId&gt;:&lt;$deploymentName&gt;. For a Task task, the value is &lt;$TaskId&gt;.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>stack-as11xxxxxxxxx:developmentA</p>
     */
    @NameInMap("identifier")
    public String identifier;

    /**
     * <p>The task type. Valid values:</p>
     * <ul>
     * <li>Stack</li>
     * <li>Task</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Stack</p>
     */
    @NameInMap("type")
    public String type;

    public static DetectTerraformStateRequest build(java.util.Map<String, ?> map) throws Exception {
        DetectTerraformStateRequest self = new DetectTerraformStateRequest();
        return TeaModel.build(map, self);
    }

    public DetectTerraformStateRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public DetectTerraformStateRequest setIdentifier(String identifier) {
        this.identifier = identifier;
        return this;
    }
    public String getIdentifier() {
        return this.identifier;
    }

    public DetectTerraformStateRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

}
