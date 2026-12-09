// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.airticketopen20230117.models;

import com.aliyun.tea.*;

public class TicketQueryPriceStockRequest extends TeaModel {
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
     * <p>The end date of the query. Format: yyyy-MM-dd.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-10-30</p>
     */
    @NameInMap("EndDate")
    public String endDate;

    /**
     * <p>The product ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>123456</p>
     */
    @NameInMap("ProductId")
    public String productId;

    /**
     * <p>The start date of the query. Format: yyyy-MM-dd.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-10-01</p>
     */
    @NameInMap("StartDate")
    public String startDate;

    public static TicketQueryPriceStockRequest build(java.util.Map<String, ?> map) throws Exception {
        TicketQueryPriceStockRequest self = new TicketQueryPriceStockRequest();
        return TeaModel.build(map, self);
    }

    public TicketQueryPriceStockRequest setAccountNo(Long accountNo) {
        this.accountNo = accountNo;
        return this;
    }
    public Long getAccountNo() {
        return this.accountNo;
    }

    public TicketQueryPriceStockRequest setEndDate(String endDate) {
        this.endDate = endDate;
        return this;
    }
    public String getEndDate() {
        return this.endDate;
    }

    public TicketQueryPriceStockRequest setProductId(String productId) {
        this.productId = productId;
        return this;
    }
    public String getProductId() {
        return this.productId;
    }

    public TicketQueryPriceStockRequest setStartDate(String startDate) {
        this.startDate = startDate;
        return this;
    }
    public String getStartDate() {
        return this.startDate;
    }

}
