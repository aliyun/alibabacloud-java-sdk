// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ims20190815.models;

import com.aliyun.tea.*;

public class DeletePasskeyRequest extends TeaModel {
    /**
     * <p>The ID of the passkey.</p>
     * <p>This parameter is required. If you do not specify this parameter, the call fails and the <code>MissingPasskeyId</code> error code is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>PASSKEY-CuZjEHhWcr7GIQOMGvkS</p>
     */
    @NameInMap("PasskeyId")
    public String passkeyId;

    /**
     * <p>The logon name of the Resource Access Management (RAM) user.</p>
     * <p>This parameter is required. If you do not specify this parameter, the call fails and the <code>MissingUserIdOrUserPrincipalName</code> error code is returned.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="mailto:test@example.onaliyun.com">test@example.onaliyun.com</a></p>
     */
    @NameInMap("UserPrincipalName")
    public String userPrincipalName;

    public static DeletePasskeyRequest build(java.util.Map<String, ?> map) throws Exception {
        DeletePasskeyRequest self = new DeletePasskeyRequest();
        return TeaModel.build(map, self);
    }

    public DeletePasskeyRequest setPasskeyId(String passkeyId) {
        this.passkeyId = passkeyId;
        return this;
    }
    public String getPasskeyId() {
        return this.passkeyId;
    }

    public DeletePasskeyRequest setUserPrincipalName(String userPrincipalName) {
        this.userPrincipalName = userPrincipalName;
        return this;
    }
    public String getUserPrincipalName() {
        return this.userPrincipalName;
    }

}
