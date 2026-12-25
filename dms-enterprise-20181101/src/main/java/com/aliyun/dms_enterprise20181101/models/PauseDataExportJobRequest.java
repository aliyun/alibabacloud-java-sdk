// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class PauseDataExportJobRequest extends TeaModel {
    /**
     * <p>The ID of the SQL task. You can call the <a href="https://help.aliyun.com/document_detail/465911.html">GetDataExportOrderDetail</a> operation to obtain the value of the JobId field. If the field value is null, no export task has been generated.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1276****</p>
     */
    @NameInMap("JobId")
    public Long jobId;

    /**
     * <p>The ID of the ticket. You can call the <a href="https://help.aliyun.com/document_detail/144643.html">ListOrders</a> operation to obtain the value of this parameter.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>546****</p>
     */
    @NameInMap("OrderId")
    public Long orderId;

    /**
     * <p>The ID of the tenant. &gt; You can obtain the tenant ID by moving the pointer over the profile picture in the upper-right corner of the console. For more information, see <a href="https://help.aliyun.com/document_detail/181330.html">View tenant information</a>.</p>
     * 
     * <strong>example:</strong>
     * <p>3***</p>
     */
    @NameInMap("Tid")
    public Long tid;

    public static PauseDataExportJobRequest build(java.util.Map<String, ?> map) throws Exception {
        PauseDataExportJobRequest self = new PauseDataExportJobRequest();
        return TeaModel.build(map, self);
    }

    public PauseDataExportJobRequest setJobId(Long jobId) {
        this.jobId = jobId;
        return this;
    }
    public Long getJobId() {
        return this.jobId;
    }

    public PauseDataExportJobRequest setOrderId(Long orderId) {
        this.orderId = orderId;
        return this;
    }
    public Long getOrderId() {
        return this.orderId;
    }

    public PauseDataExportJobRequest setTid(Long tid) {
        this.tid = tid;
        return this;
    }
    public Long getTid() {
        return this.tid;
    }

}
