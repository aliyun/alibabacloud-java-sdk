// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sgw20180511.models;

import com.aliyun.tea.*;

public class CreateGatewayLoggingRequest extends TeaModel {
    /**
     * <p>The gateway ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>gw-000eg44nmxbsfw****</p>
     */
    @NameInMap("GatewayId")
    public String gatewayId;

    @NameInMap("SecurityToken")
    public String securityToken;

    /**
     * <p>The Simple Log Service (SLS) Logstore.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>logs****</p>
     */
    @NameInMap("SlsLogstore")
    public String slsLogstore;

    /**
     * <p>The Simple Log Service (SLS) project.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>alex****</p>
     */
    @NameInMap("SlsProject")
    public String slsProject;

    public static CreateGatewayLoggingRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateGatewayLoggingRequest self = new CreateGatewayLoggingRequest();
        return TeaModel.build(map, self);
    }

    public CreateGatewayLoggingRequest setGatewayId(String gatewayId) {
        this.gatewayId = gatewayId;
        return this;
    }
    public String getGatewayId() {
        return this.gatewayId;
    }

    public CreateGatewayLoggingRequest setSecurityToken(String securityToken) {
        this.securityToken = securityToken;
        return this;
    }
    public String getSecurityToken() {
        return this.securityToken;
    }

    public CreateGatewayLoggingRequest setSlsLogstore(String slsLogstore) {
        this.slsLogstore = slsLogstore;
        return this;
    }
    public String getSlsLogstore() {
        return this.slsLogstore;
    }

    public CreateGatewayLoggingRequest setSlsProject(String slsProject) {
        this.slsProject = slsProject;
        return this;
    }
    public String getSlsProject() {
        return this.slsProject;
    }

}
