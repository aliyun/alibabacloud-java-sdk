// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ims20190815.models;

import com.aliyun.tea.*;

public class UpdateServiceCredentialRequest extends TeaModel {
    /**
     * <p>The service credential ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>SC****************</p>
     */
    @NameInMap("ServiceCredentialId")
    public String serviceCredentialId;

    /**
     * <p>The name of the service credential. The name must be 1 to 128 characters in length and can contain letters, digits, periods (.), hyphens (-), and underscores (_). You must specify at least one of Status and ServiceCredentialName.</p>
     * 
     * <strong>example:</strong>
     * <p>yourServiceCredentialName</p>
     */
    @NameInMap("ServiceCredentialName")
    public String serviceCredentialName;

    /**
     * <p>The status of the service credential. Valid values: Active and Inactive. You must specify at least one of Status and ServiceCredentialName.</p>
     * 
     * <strong>example:</strong>
     * <p>Active</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <p>The logon name of the RAM user. If you do not specify this parameter, the service credential of the current identity used to invoke the API is modified.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="mailto:test@example.onaliyun.com">test@example.onaliyun.com</a></p>
     */
    @NameInMap("UserPrincipalName")
    public String userPrincipalName;

    public static UpdateServiceCredentialRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateServiceCredentialRequest self = new UpdateServiceCredentialRequest();
        return TeaModel.build(map, self);
    }

    public UpdateServiceCredentialRequest setServiceCredentialId(String serviceCredentialId) {
        this.serviceCredentialId = serviceCredentialId;
        return this;
    }
    public String getServiceCredentialId() {
        return this.serviceCredentialId;
    }

    public UpdateServiceCredentialRequest setServiceCredentialName(String serviceCredentialName) {
        this.serviceCredentialName = serviceCredentialName;
        return this;
    }
    public String getServiceCredentialName() {
        return this.serviceCredentialName;
    }

    public UpdateServiceCredentialRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public UpdateServiceCredentialRequest setUserPrincipalName(String userPrincipalName) {
        this.userPrincipalName = userPrincipalName;
        return this;
    }
    public String getUserPrincipalName() {
        return this.userPrincipalName;
    }

}
