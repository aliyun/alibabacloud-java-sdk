// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class GetFileStorageCredentialWithEnvRequest extends TeaModel {
    /**
     * <p>The environment identifier. Valid values: DEV and PROD. If this parameter is not specified, the default environment logic of the project is used.</p>
     * 
     * <strong>example:</strong>
     * <p>DEV</p>
     */
    @NameInMap("Env")
    public String env;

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
     * <p>The project ID. This parameter is required when the temporary authorization is used to create a resource file.</p>
     * 
     * <strong>example:</strong>
     * <p>1030131021</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    /**
     * <p>The purpose of the authorization. Valid values: RESOURCE (used to create a resource file), COMPUTE_SOURCE_SETTING (used to store compute source configurations), and NONE (no specific purpose). Default value: NONE.</p>
     * 
     * <strong>example:</strong>
     * <p>RESOURCE</p>
     */
    @NameInMap("Purpose")
    public String purpose;

    /**
     * <p>Specifies whether to use the internal endpoint. Default value: false.</p>
     */
    @NameInMap("UseVpcEndpoint")
    public Boolean useVpcEndpoint;

    public static GetFileStorageCredentialWithEnvRequest build(java.util.Map<String, ?> map) throws Exception {
        GetFileStorageCredentialWithEnvRequest self = new GetFileStorageCredentialWithEnvRequest();
        return TeaModel.build(map, self);
    }

    public GetFileStorageCredentialWithEnvRequest setEnv(String env) {
        this.env = env;
        return this;
    }
    public String getEnv() {
        return this.env;
    }

    public GetFileStorageCredentialWithEnvRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public GetFileStorageCredentialWithEnvRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public GetFileStorageCredentialWithEnvRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

    public GetFileStorageCredentialWithEnvRequest setPurpose(String purpose) {
        this.purpose = purpose;
        return this;
    }
    public String getPurpose() {
        return this.purpose;
    }

    public GetFileStorageCredentialWithEnvRequest setUseVpcEndpoint(Boolean useVpcEndpoint) {
        this.useVpcEndpoint = useVpcEndpoint;
        return this;
    }
    public Boolean getUseVpcEndpoint() {
        return this.useVpcEndpoint;
    }

}
