// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.airticketopen20230117.models;

import com.aliyun.tea.*;

public class TicketCreateOrderShrinkRequest extends TeaModel {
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
     * <p>The contact person.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Contact")
    public String contactShrink;

    /**
     * <p>The distributor order ID. This value must be unique.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>123456</p>
     */
    @NameInMap("DistributorOrderId")
    public String distributorOrderId;

    /**
     * <p>The ticket product.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("OrderProduct")
    public String orderProductShrink;

    /**
     * <p>The purchase quantity.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("Quantity")
    public Integer quantity;

    /**
     * <p>The total distribution price of the order.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("TotalDistributionPrice")
    public String totalDistributionPriceShrink;

    /**
     * <p>The list of travelers.</p>
     */
    @NameInMap("Travelers")
    public String travelersShrink;

    public static TicketCreateOrderShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        TicketCreateOrderShrinkRequest self = new TicketCreateOrderShrinkRequest();
        return TeaModel.build(map, self);
    }

    public TicketCreateOrderShrinkRequest setAccountNo(Long accountNo) {
        this.accountNo = accountNo;
        return this;
    }
    public Long getAccountNo() {
        return this.accountNo;
    }

    public TicketCreateOrderShrinkRequest setContactShrink(String contactShrink) {
        this.contactShrink = contactShrink;
        return this;
    }
    public String getContactShrink() {
        return this.contactShrink;
    }

    public TicketCreateOrderShrinkRequest setDistributorOrderId(String distributorOrderId) {
        this.distributorOrderId = distributorOrderId;
        return this;
    }
    public String getDistributorOrderId() {
        return this.distributorOrderId;
    }

    public TicketCreateOrderShrinkRequest setOrderProductShrink(String orderProductShrink) {
        this.orderProductShrink = orderProductShrink;
        return this;
    }
    public String getOrderProductShrink() {
        return this.orderProductShrink;
    }

    public TicketCreateOrderShrinkRequest setQuantity(Integer quantity) {
        this.quantity = quantity;
        return this;
    }
    public Integer getQuantity() {
        return this.quantity;
    }

    public TicketCreateOrderShrinkRequest setTotalDistributionPriceShrink(String totalDistributionPriceShrink) {
        this.totalDistributionPriceShrink = totalDistributionPriceShrink;
        return this;
    }
    public String getTotalDistributionPriceShrink() {
        return this.totalDistributionPriceShrink;
    }

    public TicketCreateOrderShrinkRequest setTravelersShrink(String travelersShrink) {
        this.travelersShrink = travelersShrink;
        return this;
    }
    public String getTravelersShrink() {
        return this.travelersShrink;
    }

}
