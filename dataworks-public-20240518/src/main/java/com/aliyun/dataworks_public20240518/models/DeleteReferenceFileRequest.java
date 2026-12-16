// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class DeleteReferenceFileRequest extends TeaModel {
    /**
     * <p>The name of the resource file in the object, excluding the directory.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>knowledge.md</p>
     */
    @NameInMap("FileName")
    public String fileName;

    /**
     * <p>The ID of the associated node or workflow.</p>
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

    public static DeleteReferenceFileRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteReferenceFileRequest self = new DeleteReferenceFileRequest();
        return TeaModel.build(map, self);
    }

    public DeleteReferenceFileRequest setFileName(String fileName) {
        this.fileName = fileName;
        return this;
    }
    public String getFileName() {
        return this.fileName;
    }

    public DeleteReferenceFileRequest setObjectId(String objectId) {
        this.objectId = objectId;
        return this;
    }
    public String getObjectId() {
        return this.objectId;
    }

    public DeleteReferenceFileRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

}
