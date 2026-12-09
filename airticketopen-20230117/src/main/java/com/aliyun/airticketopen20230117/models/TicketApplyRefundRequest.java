// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.airticketopen20230117.models;

import com.aliyun.tea.*;

public class TicketApplyRefundRequest extends TeaModel {
    /**
     * <p>The distributor account.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>123456</p>
     */
    @NameInMap("AccountNo")
    public Long accountNo;

    /**
     * <p>The distributor order ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>123456</p>
     */
    @NameInMap("DistributorOrderId")
    public String distributorOrderId;

    /**
     * <p>The refund reason.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Change of plans</p>
     */
    @NameInMap("RefundReason")
    public String refundReason;

    /**
     * <p>The refund remark.</p>
     * 
     * <strong>example:</strong>
     * <p>Schedule conflict</p>
     */
    @NameInMap("RefundRemark")
    public String refundRemark;

    public static TicketApplyRefundRequest build(java.util.Map<String, ?> map) throws Exception {
        TicketApplyRefundRequest self = new TicketApplyRefundRequest();
        return TeaModel.build(map, self);
    }

    public TicketApplyRefundRequest setAccountNo(Long accountNo) {
        this.accountNo = accountNo;
        return this;
    }
    public Long getAccountNo() {
        return this.accountNo;
    }

    public TicketApplyRefundRequest setDistributorOrderId(String distributorOrderId) {
        this.distributorOrderId = distributorOrderId;
        return this;
    }
    public String getDistributorOrderId() {
        return this.distributorOrderId;
    }

    public TicketApplyRefundRequest setRefundReason(String refundReason) {
        this.refundReason = refundReason;
        return this;
    }
    public String getRefundReason() {
        return this.refundReason;
    }

    public TicketApplyRefundRequest setRefundRemark(String refundRemark) {
        this.refundRemark = refundRemark;
        return this;
    }
    public String getRefundRemark() {
        return this.refundRemark;
    }

}
