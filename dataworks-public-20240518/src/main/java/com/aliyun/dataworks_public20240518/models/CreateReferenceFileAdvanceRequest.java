// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class CreateReferenceFileAdvanceRequest extends TeaModel {
    /**
     * <p>The client request identifier.</p>
     * 
     * <strong>example:</strong>
     * <p>550e8400-e29b-41d4-a716-446655440000</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>The name of the reference file in the object, excluding the directory.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>knowledge.md</p>
     */
    @NameInMap("FileName")
    public String fileName;

    /**
     * <p>The ID of the node or workflow.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>node-id</p>
     */
    @NameInMap("ObjectId")
    public String objectId;

    /**
     * <p>The ID of the workspace.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>23620</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    /**
     * <p>The reference file. The file is uploaded by using POP file transfer. The maximum size is 10 MiB.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://example.com/knowledge.md">https://example.com/knowledge.md</a></p>
     */
    @NameInMap("ResourceFile")
    public java.io.InputStream resourceFileObject;

    public static CreateReferenceFileAdvanceRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateReferenceFileAdvanceRequest self = new CreateReferenceFileAdvanceRequest();
        return TeaModel.build(map, self);
    }

    public CreateReferenceFileAdvanceRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public CreateReferenceFileAdvanceRequest setFileName(String fileName) {
        this.fileName = fileName;
        return this;
    }
    public String getFileName() {
        return this.fileName;
    }

    public CreateReferenceFileAdvanceRequest setObjectId(String objectId) {
        this.objectId = objectId;
        return this;
    }
    public String getObjectId() {
        return this.objectId;
    }

    public CreateReferenceFileAdvanceRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

    public CreateReferenceFileAdvanceRequest setResourceFileObject(java.io.InputStream resourceFileObject) {
        this.resourceFileObject = resourceFileObject;
        return this;
    }
    public java.io.InputStream getResourceFileObject() {
        return this.resourceFileObject;
    }

}
