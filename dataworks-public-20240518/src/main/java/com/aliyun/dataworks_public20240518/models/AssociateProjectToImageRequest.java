// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class AssociateProjectToImageRequest extends TeaModel {
    /**
     * <p>The ID of the image to associate with the workspace. Only custom images of the current tenant are supported. You can call the <a href="https://api.aliyun.com/document/dataworks-public/2024-05-18/ListImages">ListImages</a> operation, select the target image where <code>Official=false</code> in <code>PagingInfo.ImageList[]</code>, and use the <code>Id</code> from the same record.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Custom_image_xxxx_xxxx</p>
     */
    @NameInMap("Id")
    public String id;

    /**
     * <p>The project ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>100000001</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    public static AssociateProjectToImageRequest build(java.util.Map<String, ?> map) throws Exception {
        AssociateProjectToImageRequest self = new AssociateProjectToImageRequest();
        return TeaModel.build(map, self);
    }

    public AssociateProjectToImageRequest setId(String id) {
        this.id = id;
        return this;
    }
    public String getId() {
        return this.id;
    }

    public AssociateProjectToImageRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

}
