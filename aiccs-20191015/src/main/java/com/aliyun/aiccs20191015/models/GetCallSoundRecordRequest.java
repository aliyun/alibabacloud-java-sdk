// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aiccs20191015.models;

import com.aliyun.tea.*;

public class GetCallSoundRecordRequest extends TeaModel {
    /**
     * <p>The unique ID of the call.</p>
     * <p>You can call the <a href="https://help.aliyun.com/document_detail/2717996.html">RobotCall</a> operation and view the <strong>Data</strong> response parameter to obtain this value.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>125165515022^11195613****</p>
     */
    @NameInMap("CallId")
    public String callId;

    /**
     * <p>The call creation time. Format: YYYY-MM-DD hh:mm:ss.</p>
     * <p>You can call the <a href="https://help.aliyun.com/document_detail/2717996.html">RobotCall</a> operation and view the <strong>date</strong> parameter in the <strong>Response Header</strong> to obtain this value.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>2021-10-15 08:56:23</p>
     */
    @NameInMap("CreateTime")
    public String createTime;

    @NameInMap("OwnerId")
    public Long ownerId;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    public static GetCallSoundRecordRequest build(java.util.Map<String, ?> map) throws Exception {
        GetCallSoundRecordRequest self = new GetCallSoundRecordRequest();
        return TeaModel.build(map, self);
    }

    public GetCallSoundRecordRequest setCallId(String callId) {
        this.callId = callId;
        return this;
    }
    public String getCallId() {
        return this.callId;
    }

    public GetCallSoundRecordRequest setCreateTime(String createTime) {
        this.createTime = createTime;
        return this;
    }
    public String getCreateTime() {
        return this.createTime;
    }

    public GetCallSoundRecordRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public GetCallSoundRecordRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public GetCallSoundRecordRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

}
