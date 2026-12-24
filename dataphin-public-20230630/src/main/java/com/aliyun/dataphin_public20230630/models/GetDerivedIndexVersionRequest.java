// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class GetDerivedIndexVersionRequest extends TeaModel {
    /**
     * <p>For dual-environment projects, set this parameter to DEV to query the development environment or PROD to query the production environment. For basic projects, set this parameter only to PROD. Default value: PROD.</p>
     * 
     * <strong>example:</strong>
     * <p>DEV</p>
     */
    @NameInMap("Env")
    public String env;

    /**
     * <p>Required. The value can be obtained from the Data.Data[].Id field returned by ListDerivedIndex. Alternatively, you can use the Data[].ModelId field returned by GetObjectVersions. Do not pass the Id of the version record.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>223556</p>
     */
    @NameInMap("Id")
    public Long id;

    /**
     * <p>Required. First, call GetObjectVersions and select the Data[].Version field for the same object and environment. Pass the value exactly as a string. Do not pass the Id of the version record.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("ModelVersion")
    public String modelVersion;

    /**
     * <p>The tenant ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>30001011</p>
     */
    @NameInMap("OpTenantId")
    public Long opTenantId;

    /**
     * <p>The ID of the operator.</p>
     * 
     * <strong>example:</strong>
     * <p>30001011</p>
     */
    @NameInMap("OpUserId")
    public String opUserId;

    /**
     * <p>Required. The ID of the project to which the target object belongs. This must be consistent with the project and environment used when retrieving the object.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>7308813864180736</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    public static GetDerivedIndexVersionRequest build(java.util.Map<String, ?> map) throws Exception {
        GetDerivedIndexVersionRequest self = new GetDerivedIndexVersionRequest();
        return TeaModel.build(map, self);
    }

    public GetDerivedIndexVersionRequest setEnv(String env) {
        this.env = env;
        return this;
    }
    public String getEnv() {
        return this.env;
    }

    public GetDerivedIndexVersionRequest setId(Long id) {
        this.id = id;
        return this;
    }
    public Long getId() {
        return this.id;
    }

    public GetDerivedIndexVersionRequest setModelVersion(String modelVersion) {
        this.modelVersion = modelVersion;
        return this;
    }
    public String getModelVersion() {
        return this.modelVersion;
    }

    public GetDerivedIndexVersionRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public GetDerivedIndexVersionRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public GetDerivedIndexVersionRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

}
