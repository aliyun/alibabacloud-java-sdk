// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class GetBizConditionVersionRequest extends TeaModel {
    /**
     * <p>For dual-environment projects, pass DEV to query the development environment and PROD to query the production environment. For basic projects, only use PROD. If omitted, the default value is PROD.</p>
     * 
     * <strong>example:</strong>
     * <p>DEV</p>
     */
    @NameInMap("Env")
    public String env;

    /**
     * <p>Required. You can obtain this value from the Data.Data[].Id parameter returned by ListBizCondition. You can also use the Data[].ModelId parameter returned by GetObjectVersions. Do not pass the Id of the version record.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>223535</p>
     */
    @NameInMap("Id")
    public Long id;

    /**
     * <p>Required. First, call GetObjectVersions, select Data[].Version for the same object and environment, and pass it as a string exactly as returned. Do not pass the Id of the version record.</p>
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
     * <p>The operator user ID.</p>
     * 
     * <strong>example:</strong>
     * <p>30001011</p>
     */
    @NameInMap("OpUserId")
    public String opUserId;

    /**
     * <p>Required. Specify the ID of the project to which the target object belongs. Keep the project and environment consistent with those used when obtaining the object.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>7308813864180736</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    public static GetBizConditionVersionRequest build(java.util.Map<String, ?> map) throws Exception {
        GetBizConditionVersionRequest self = new GetBizConditionVersionRequest();
        return TeaModel.build(map, self);
    }

    public GetBizConditionVersionRequest setEnv(String env) {
        this.env = env;
        return this;
    }
    public String getEnv() {
        return this.env;
    }

    public GetBizConditionVersionRequest setId(Long id) {
        this.id = id;
        return this;
    }
    public Long getId() {
        return this.id;
    }

    public GetBizConditionVersionRequest setModelVersion(String modelVersion) {
        this.modelVersion = modelVersion;
        return this;
    }
    public String getModelVersion() {
        return this.modelVersion;
    }

    public GetBizConditionVersionRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public GetBizConditionVersionRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public GetBizConditionVersionRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

}
