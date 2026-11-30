// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class NodeExecutionStatusDTO extends TeaModel {
    /**
     * <p>The ID of the execution instance for the workflow node.</p>
     * 
     * <strong>example:</strong>
     * <p>00112233-4455-4677-8899-aabbccddeeff</p>
     */
    @NameInMap("executionId")
    public String executionId;

    /**
     * <p>The name of the project workspace.</p>
     * 
     * <strong>example:</strong>
     * <p>test-flink-bigdata-default</p>
     */
    @NameInMap("namespace")
    public String namespace;

    /**
     * <p>The ID of the resource associated with the workflow node.</p>
     * 
     * <strong>example:</strong>
     * <p>5a27a3aa-c5b9-4dc1-8c86-be57d2d6****</p>
     */
    @NameInMap("resourceId")
    public String resourceId;

    /**
     * <p>The execution status of the workflow node.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("status")
    public String status;

    /**
     * <p>The type of the workflow node.</p>
     * 
     * <strong>example:</strong>
     * <p>MATERIALIZED_TABLE</p>
     */
    @NameInMap("type")
    public String type;

    /**
     * <p>The workspace ID.</p>
     * 
     * <strong>example:</strong>
     * <p>710d6a64d8****</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static NodeExecutionStatusDTO build(java.util.Map<String, ?> map) throws Exception {
        NodeExecutionStatusDTO self = new NodeExecutionStatusDTO();
        return TeaModel.build(map, self);
    }

    public NodeExecutionStatusDTO setExecutionId(String executionId) {
        this.executionId = executionId;
        return this;
    }
    public String getExecutionId() {
        return this.executionId;
    }

    public NodeExecutionStatusDTO setNamespace(String namespace) {
        this.namespace = namespace;
        return this;
    }
    public String getNamespace() {
        return this.namespace;
    }

    public NodeExecutionStatusDTO setResourceId(String resourceId) {
        this.resourceId = resourceId;
        return this;
    }
    public String getResourceId() {
        return this.resourceId;
    }

    public NodeExecutionStatusDTO setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public NodeExecutionStatusDTO setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

    public NodeExecutionStatusDTO setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}
