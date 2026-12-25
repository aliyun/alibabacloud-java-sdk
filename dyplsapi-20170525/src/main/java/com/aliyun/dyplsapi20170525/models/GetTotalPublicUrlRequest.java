// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dyplsapi20170525.models;

import com.aliyun.tea.*;

public class GetTotalPublicUrlRequest extends TeaModel {
    /**
     * <p>The ID of the call record, which is used to identify a call record.</p>
     * <p>You can obtain the ID by using one of the following methods:</p>
     * <ul>
     * <li>Go to the <a href="https://dyplsnext.console.aliyun.com/call">Call Record Query</a> page in the console to query and obtain the <strong>call record ID</strong>.</li>
     * <li>View the <strong>call_id</strong> field in the <strong>recording status report</strong> receipt message.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>2568900****</p>
     */
    @NameInMap("CallId")
    public String callId;

    /**
     * <p>The time when the call was initiated in the call record.</p>
     * <p>You can obtain the time by using one of the following methods:</p>
     * <ul>
     * <li>Go to the <a href="https://dyplsnext.console.aliyun.com/call">Call Record Query</a> page in the console to query and obtain the <strong>call initiation</strong> time in the <strong>Call Time</strong> column.</li>
     * <li>View the <strong>call_time</strong> field in the <strong>recording status report</strong> receipt message.</li>
     * </ul>
     * <blockquote>
     * <p><strong>CallTime</strong> does not support parameters in the timestamp format.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>2019-03-05 12:00:00</p>
     */
    @NameInMap("CallTime")
    public String callTime;

    /**
     * <p>Specifies whether to verify the binding relationship. Valid values:</p>
     * <p><strong>true</strong>: The binding relationship is verified.</p>
     * <p><strong>false</strong>: The binding relationship is not verified.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("CheckSubs")
    public Boolean checkSubs;

    @NameInMap("OwnerId")
    public Long ownerId;

    /**
     * <p>The key of the number pool.</p>
     * <p>You can obtain the <strong>number pool key</strong> on the <a href="https://dyplsnext.console.aliyun.com/number-pool">Number Pool Management</a> page in the Phone Number Privacy Protection console.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>FC12256****</p>
     */
    @NameInMap("PartnerKey")
    public String partnerKey;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    public static GetTotalPublicUrlRequest build(java.util.Map<String, ?> map) throws Exception {
        GetTotalPublicUrlRequest self = new GetTotalPublicUrlRequest();
        return TeaModel.build(map, self);
    }

    public GetTotalPublicUrlRequest setCallId(String callId) {
        this.callId = callId;
        return this;
    }
    public String getCallId() {
        return this.callId;
    }

    public GetTotalPublicUrlRequest setCallTime(String callTime) {
        this.callTime = callTime;
        return this;
    }
    public String getCallTime() {
        return this.callTime;
    }

    public GetTotalPublicUrlRequest setCheckSubs(Boolean checkSubs) {
        this.checkSubs = checkSubs;
        return this;
    }
    public Boolean getCheckSubs() {
        return this.checkSubs;
    }

    public GetTotalPublicUrlRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public GetTotalPublicUrlRequest setPartnerKey(String partnerKey) {
        this.partnerKey = partnerKey;
        return this;
    }
    public String getPartnerKey() {
        return this.partnerKey;
    }

    public GetTotalPublicUrlRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public GetTotalPublicUrlRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

}
