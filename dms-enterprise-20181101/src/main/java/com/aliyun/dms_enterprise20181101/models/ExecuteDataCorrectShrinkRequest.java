// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class ExecuteDataCorrectShrinkRequest extends TeaModel {
    /**
     * <p>Parameters for executing the data change:</p>
     * <pre><code>json
     * &quot;actionDetail&quot; : {
     *     &quot;grayType&quot;: &quot;FIRST&quot;, // Grayscale type. Valid values: &quot;NONE&quot;, &quot;FIRST&quot;, and &quot;EACH&quot;. NONE means no grayscale. FIRST means pause after the first SQL statement runs successfully. EACH means pause after each SQL statement runs successfully.
     *     &quot;startTime&quot; :&quot;2021-07-01 00:00:00&quot;, // Start time for scheduled execution. Omit this parameter if you run immediately.
     *     &quot;endTime&quot; : &quot;2021-07-01 01:00:00&quot;, // End time for scheduled execution. Omit this parameter if you run immediately.
     *     &quot;transaction&quot; : false,  // Run in transaction mode.
     *     &quot;backupData&quot; : true, // Back up data.
     *     &quot;readOnlyCheckEnable&quot;: true // Enable primary/secondary check. Set to true to enable or false to disable.
     *   }
     * </code></pre>
     * 
     * <strong>example:</strong>
     * <p>{ &quot;grayType&quot;: &quot;FIRST&quot;,&quot;startTime&quot; : &quot;2021-07-01 00:00:00&quot;, &quot;endTime&quot; : &quot;2021-07-01 01:00:00&quot;, &quot;transaction&quot; : false, &quot;backupData&quot; : true,
     * &quot;readOnlyCheckEnable&quot;: true }</p>
     */
    @NameInMap("ActionDetail")
    public String actionDetailShrink;

    /**
     * <p>Ticket ID. Call <a href="https://help.aliyun.com/document_detail/144643.html">ListOrders</a> to get this value.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>406****</p>
     */
    @NameInMap("OrderId")
    public Long orderId;

    /**
     * <p>Alibaba Cloud account UID of the user who calls the API.</p>
     * 
     * <strong>example:</strong>
     * <p>21400447956867****</p>
     */
    @NameInMap("RealLoginUserUid")
    public String realLoginUserUid;

    /**
     * <p>Tenant ID. Call <a href="https://help.aliyun.com/document_detail/198073.html">GetUserActiveTenant</a> to get this value.</p>
     * 
     * <strong>example:</strong>
     * <p>3***</p>
     */
    @NameInMap("Tid")
    public String tid;

    public static ExecuteDataCorrectShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        ExecuteDataCorrectShrinkRequest self = new ExecuteDataCorrectShrinkRequest();
        return TeaModel.build(map, self);
    }

    public ExecuteDataCorrectShrinkRequest setActionDetailShrink(String actionDetailShrink) {
        this.actionDetailShrink = actionDetailShrink;
        return this;
    }
    public String getActionDetailShrink() {
        return this.actionDetailShrink;
    }

    public ExecuteDataCorrectShrinkRequest setOrderId(Long orderId) {
        this.orderId = orderId;
        return this;
    }
    public Long getOrderId() {
        return this.orderId;
    }

    public ExecuteDataCorrectShrinkRequest setRealLoginUserUid(String realLoginUserUid) {
        this.realLoginUserUid = realLoginUserUid;
        return this;
    }
    public String getRealLoginUserUid() {
        return this.realLoginUserUid;
    }

    public ExecuteDataCorrectShrinkRequest setTid(String tid) {
        this.tid = tid;
        return this;
    }
    public String getTid() {
        return this.tid;
    }

}
