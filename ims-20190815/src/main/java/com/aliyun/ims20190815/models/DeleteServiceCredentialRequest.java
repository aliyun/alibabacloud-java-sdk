// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ims20190815.models;

import com.aliyun.tea.*;

public class DeleteServiceCredentialRequest extends TeaModel {
    /**
     * <p>The ID of the service credential.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>SC****************</p>
     */
    @NameInMap("ServiceCredentialId")
    public String serviceCredentialId;

    /**
     * <p>The logon name of the Resource Access Management (RAM) user. If you do not specify this parameter, the service credential under the identity used to invoke the operation is deleted.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="mailto:test@example.onaliyun.com">test@example.onaliyun.com</a></p>
     * 
     * <strong>if can be null:</strong>
     * <p>false</p>
     */
    @NameInMap("UserPrincipalName")
    public String userPrincipalName;

    public static DeleteServiceCredentialRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteServiceCredentialRequest self = new DeleteServiceCredentialRequest();
        return TeaModel.build(map, self);
    }

    public DeleteServiceCredentialRequest setServiceCredentialId(String serviceCredentialId) {
        this.serviceCredentialId = serviceCredentialId;
        return this;
    }
    public String getServiceCredentialId() {
        return this.serviceCredentialId;
    }

    public DeleteServiceCredentialRequest setUserPrincipalName(String userPrincipalName) {
        this.userPrincipalName = userPrincipalName;
        return this;
    }
    public String getUserPrincipalName() {
        return this.userPrincipalName;
    }

}
