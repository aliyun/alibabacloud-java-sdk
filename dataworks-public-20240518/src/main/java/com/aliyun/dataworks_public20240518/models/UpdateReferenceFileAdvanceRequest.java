// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class UpdateReferenceFileAdvanceRequest extends TeaModel {
    /**
     * <p>The name of the resource file in the object, excluding the directory path.</p>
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
     * <p>The resource file. The file is uploaded by using POP file transfer. The maximum size is 10 MiB.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://example.com/knowledge.md">https://example.com/knowledge.md</a></p>
     */
    @NameInMap("ResourceFile")
    public java.io.InputStream resourceFileObject;

    public static UpdateReferenceFileAdvanceRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateReferenceFileAdvanceRequest self = new UpdateReferenceFileAdvanceRequest();
        return TeaModel.build(map, self);
    }

    public UpdateReferenceFileAdvanceRequest setFileName(String fileName) {
        this.fileName = fileName;
        return this;
    }
    public String getFileName() {
        return this.fileName;
    }

    public UpdateReferenceFileAdvanceRequest setObjectId(String objectId) {
        this.objectId = objectId;
        return this;
    }
    public String getObjectId() {
        return this.objectId;
    }

    public UpdateReferenceFileAdvanceRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

    public UpdateReferenceFileAdvanceRequest setResourceFileObject(java.io.InputStream resourceFileObject) {
        this.resourceFileObject = resourceFileObject;
        return this;
    }
    public java.io.InputStream getResourceFileObject() {
        return this.resourceFileObject;
    }

}
