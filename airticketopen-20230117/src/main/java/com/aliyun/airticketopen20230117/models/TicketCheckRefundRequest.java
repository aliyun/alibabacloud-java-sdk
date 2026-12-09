// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.airticketopen20230117.models;

import com.aliyun.tea.*;

public class TicketCheckRefundRequest extends TeaModel {
    /**
     * <p>The distributor account number.</p>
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
     * <p>The reason for the refund.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Change of plans</p>
     */
    @NameInMap("RefundReason")
    public String refundReason;

    /**
     * <p>The remarks for the refund.</p>
     * 
     * <strong>example:</strong>
     * <p>Schedule conflict</p>
     */
    @NameInMap("RefundRemark")
    public String refundRemark;

    public static TicketCheckRefundRequest build(java.util.Map<String, ?> map) throws Exception {
        TicketCheckRefundRequest self = new TicketCheckRefundRequest();
        return TeaModel.build(map, self);
    }

    public TicketCheckRefundRequest setAccountNo(Long accountNo) {
        this.accountNo = accountNo;
        return this;
    }
    public Long getAccountNo() {
        return this.accountNo;
    }

    public TicketCheckRefundRequest setDistributorOrderId(String distributorOrderId) {
        this.distributorOrderId = distributorOrderId;
        return this;
    }
    public String getDistributorOrderId() {
        return this.distributorOrderId;
    }

    public TicketCheckRefundRequest setRefundReason(String refundReason) {
        this.refundReason = refundReason;
        return this;
    }
    public String getRefundReason() {
        return this.refundReason;
    }

    public TicketCheckRefundRequest setRefundRemark(String refundRemark) {
        this.refundRemark = refundRemark;
        return this;
    }
    public String getRefundRemark() {
        return this.refundRemark;
    }

}
