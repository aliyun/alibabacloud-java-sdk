// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ims20190815.models;

import com.aliyun.tea.*;

public class UpdatePasskeyRequest extends TeaModel {
    /**
     * <p>The ID of the passkey.</p>
     * <p>This parameter is required. If you do not specify this parameter, the call fails and returns the error code <code>MissingPasskeyId</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>PASSKEY-CuZjEHhWcr7GIQOMGvkS</p>
     */
    @NameInMap("PasskeyId")
    public String passkeyId;

    /**
     * <p>The name of the passkey.</p>
     * 
     * <strong>example:</strong>
     * <p>device1</p>
     */
    @NameInMap("PasskeyName")
    public String passkeyName;

    /**
     * <p>The logon name of the Resource Access Management (RAM) user.</p>
     * <p>This parameter is required. If you do not specify this parameter, the invoke operation failed and a 400 fault is returned.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="mailto:test@example.onaliyun.com">test@example.onaliyun.com</a></p>
     */
    @NameInMap("UserPrincipalName")
    public String userPrincipalName;

    public static UpdatePasskeyRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdatePasskeyRequest self = new UpdatePasskeyRequest();
        return TeaModel.build(map, self);
    }

    public UpdatePasskeyRequest setPasskeyId(String passkeyId) {
        this.passkeyId = passkeyId;
        return this;
    }
    public String getPasskeyId() {
        return this.passkeyId;
    }

    public UpdatePasskeyRequest setPasskeyName(String passkeyName) {
        this.passkeyName = passkeyName;
        return this;
    }
    public String getPasskeyName() {
        return this.passkeyName;
    }

    public UpdatePasskeyRequest setUserPrincipalName(String userPrincipalName) {
        this.userPrincipalName = userPrincipalName;
        return this;
    }
    public String getUserPrincipalName() {
        return this.userPrincipalName;
    }

}
