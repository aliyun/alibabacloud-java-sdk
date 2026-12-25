// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dyplsapi20170525.models;

import com.aliyun.tea.*;

public class GetSecretAsrDetailRequest extends TeaModel {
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
     * <p>225625****</p>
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
     * <p>The <strong>CallTime</strong> parameter does not support timestamps.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>2019-03-05 12:00:00</p>
     */
    @NameInMap("CallTime")
    public String callTime;

    /**
     * <p>The key of the number pool.</p>
     * <p>You can obtain the key on the <a href="https://dyplsnext.console.aliyun.com/number-pool">Number Pool Management</a> page in the Phone Number Privacy Protection console.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>FC2267****</p>
     */
    @NameInMap("PoolKey")
    public String poolKey;

    public static GetSecretAsrDetailRequest build(java.util.Map<String, ?> map) throws Exception {
        GetSecretAsrDetailRequest self = new GetSecretAsrDetailRequest();
        return TeaModel.build(map, self);
    }

    public GetSecretAsrDetailRequest setCallId(String callId) {
        this.callId = callId;
        return this;
    }
    public String getCallId() {
        return this.callId;
    }

    public GetSecretAsrDetailRequest setCallTime(String callTime) {
        this.callTime = callTime;
        return this;
    }
    public String getCallTime() {
        return this.callTime;
    }

    public GetSecretAsrDetailRequest setPoolKey(String poolKey) {
        this.poolKey = poolKey;
        return this;
    }
    public String getPoolKey() {
        return this.poolKey;
    }

}
