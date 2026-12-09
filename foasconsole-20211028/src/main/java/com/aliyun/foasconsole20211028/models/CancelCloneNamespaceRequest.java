// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.foasconsole20211028.models;

import com.aliyun.tea.*;

public class CancelCloneNamespaceRequest extends TeaModel {
    /**
     * <p>The ID of the source workspace. Set this parameter to the SourceInstanceId value specified when the cloning task was initiated.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>f-cn-wwo36qj****</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The name of the source project workspace. Set this parameter to the SourceNamespace value specified when the cloning task was initiated.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>di-59084344584****</p>
     */
    @NameInMap("Namespace")
    public String namespace;

    /**
     * <p>The region ID of the cloning task.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("Region")
    public String region;

    public static CancelCloneNamespaceRequest build(java.util.Map<String, ?> map) throws Exception {
        CancelCloneNamespaceRequest self = new CancelCloneNamespaceRequest();
        return TeaModel.build(map, self);
    }

    public CancelCloneNamespaceRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public CancelCloneNamespaceRequest setNamespace(String namespace) {
        this.namespace = namespace;
        return this;
    }
    public String getNamespace() {
        return this.namespace;
    }

    public CancelCloneNamespaceRequest setRegion(String region) {
        this.region = region;
        return this;
    }
    public String getRegion() {
        return this.region;
    }

}
