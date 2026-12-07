// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class DeleteInvitationCodeRequest extends TeaModel {
    /**
     * <p>The desktop client management invitation code to delete.</p>
     * 
     * <strong>example:</strong>
     * <p>000000</p>
     */
    @NameInMap("InvitationCode")
    public String invitationCode;

    public static DeleteInvitationCodeRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteInvitationCodeRequest self = new DeleteInvitationCodeRequest();
        return TeaModel.build(map, self);
    }

    public DeleteInvitationCodeRequest setInvitationCode(String invitationCode) {
        this.invitationCode = invitationCode;
        return this;
    }
    public String getInvitationCode() {
        return this.invitationCode;
    }

}
