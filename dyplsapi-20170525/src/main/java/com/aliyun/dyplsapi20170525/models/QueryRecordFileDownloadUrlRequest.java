// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dyplsapi20170525.models;

import com.aliyun.tea.*;

public class QueryRecordFileDownloadUrlRequest extends TeaModel {
    /**
     * <p>The call record ID, which is used to identify a call record.</p>
     * <p>You can obtain the call record ID by using one of the following methods:</p>
     * <ul>
     * <li>Query call records on the <a href="https://dyplsnext.console.aliyun.com/call">Call Record Query</a> page in the console to obtain the <strong>call record ID</strong>.</li>
     * <li>View the <strong>call_id</strong> field in the <strong>Recording Status Report</strong> receipt message.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>416*********bd50</p>
     */
    @NameInMap("CallId")
    public String callId;

    /**
     * <p>The call start time in the call record.</p>
     * <p>You can obtain the call start time by using one of the following methods:</p>
     * <ul>
     * <li>Query call records on the <a href="https://dyplsnext.console.aliyun.com/call">Call Record Query</a> page in the console to obtain the <strong>call start</strong> time in the <strong>Call Time</strong> column.</li>
     * <li>View the <strong>call_time</strong> field in the <strong>Recording Status Report</strong> receipt message.</li>
     * </ul>
     * <blockquote>
     * <p><strong>CallTime</strong> does not support parameters in the timestamp format.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>2019-03-05 12:00:00</p>
     */
    @NameInMap("CallTime")
    public String callTime;

    @NameInMap("OwnerId")
    public Long ownerId;

    /**
     * <p>The number pool key.</p>
     * <p>You can obtain the <strong>number pool key</strong> on the <a href="https://dyplsnext.console.aliyun.com/number-pool">Number Pool Management</a> page in the Phone Number Privacy Protection console.</p>
     * <blockquote>
     * <p>Required when <strong>ProductType</strong> is empty.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>FC10000012345****</p>
     */
    @NameInMap("PoolKey")
    public String poolKey;

    /**
     * <p>The product type. Valid values:</p>
     * <ul>
     * <li><strong>AXB_170</strong></li>
     * <li><strong>AXN_170</strong></li>
     * <li><strong>AXN_95</strong></li>
     * <li><strong>AXN_EXTENSION_REUSE</strong></li>
     * </ul>
     * <blockquote>
     * <ul>
     * <li>This parameter applies to former Alidayu customers and can be ignored by Alibaba Cloud users.</li>
     * <li>Required when <strong>PoolKey</strong> is empty.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>AXB_170</p>
     */
    @NameInMap("ProductType")
    public String productType;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    public static QueryRecordFileDownloadUrlRequest build(java.util.Map<String, ?> map) throws Exception {
        QueryRecordFileDownloadUrlRequest self = new QueryRecordFileDownloadUrlRequest();
        return TeaModel.build(map, self);
    }

    public QueryRecordFileDownloadUrlRequest setCallId(String callId) {
        this.callId = callId;
        return this;
    }
    public String getCallId() {
        return this.callId;
    }

    public QueryRecordFileDownloadUrlRequest setCallTime(String callTime) {
        this.callTime = callTime;
        return this;
    }
    public String getCallTime() {
        return this.callTime;
    }

    public QueryRecordFileDownloadUrlRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public QueryRecordFileDownloadUrlRequest setPoolKey(String poolKey) {
        this.poolKey = poolKey;
        return this;
    }
    public String getPoolKey() {
        return this.poolKey;
    }

    public QueryRecordFileDownloadUrlRequest setProductType(String productType) {
        this.productType = productType;
        return this;
    }
    public String getProductType() {
        return this.productType;
    }

    public QueryRecordFileDownloadUrlRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public QueryRecordFileDownloadUrlRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

}
