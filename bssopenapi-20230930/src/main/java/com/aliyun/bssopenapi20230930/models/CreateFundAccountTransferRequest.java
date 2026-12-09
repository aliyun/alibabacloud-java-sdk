// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bssopenapi20230930.models;

import com.aliyun.tea.*;

public class CreateFundAccountTransferRequest extends TeaModel {
    /**
     * <p>The transfer amount. The value must be greater than 0.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("Amount")
    public String amount;

    /**
     * <p>The currency.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>CNY</p>
     */
    @NameInMap("Currency")
    public String currency;

    /**
     * <p>The asset type. Currently, only cash is supported. Valid values:</p>
     * <ul>
     * <li>cash: Cash.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cash</p>
     */
    @NameInMap("FinanceType")
    public String financeType;

    /**
     * <p>The ID of the source account.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>123212323</p>
     */
    @NameInMap("FromFundAccountId")
    public Long fromFundAccountId;

    /**
     * <p>The remarks.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Remarks for the transfer</p>
     */
    @NameInMap("Remark")
    public String remark;

    /**
     * <p>The ID of the destination account.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>11112231</p>
     */
    @NameInMap("ToFundAccountId")
    public Long toFundAccountId;

    /**
     * <p>The transfer type. Valid values:</p>
     * <ul>
     * <li>grant: Allocation.</li>
     * <li>recycle: Revocation.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>grant</p>
     */
    @NameInMap("TransferType")
    public String transferType;

    public static CreateFundAccountTransferRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateFundAccountTransferRequest self = new CreateFundAccountTransferRequest();
        return TeaModel.build(map, self);
    }

    public CreateFundAccountTransferRequest setAmount(String amount) {
        this.amount = amount;
        return this;
    }
    public String getAmount() {
        return this.amount;
    }

    public CreateFundAccountTransferRequest setCurrency(String currency) {
        this.currency = currency;
        return this;
    }
    public String getCurrency() {
        return this.currency;
    }

    public CreateFundAccountTransferRequest setFinanceType(String financeType) {
        this.financeType = financeType;
        return this;
    }
    public String getFinanceType() {
        return this.financeType;
    }

    public CreateFundAccountTransferRequest setFromFundAccountId(Long fromFundAccountId) {
        this.fromFundAccountId = fromFundAccountId;
        return this;
    }
    public Long getFromFundAccountId() {
        return this.fromFundAccountId;
    }

    public CreateFundAccountTransferRequest setRemark(String remark) {
        this.remark = remark;
        return this;
    }
    public String getRemark() {
        return this.remark;
    }

    public CreateFundAccountTransferRequest setToFundAccountId(Long toFundAccountId) {
        this.toFundAccountId = toFundAccountId;
        return this;
    }
    public Long getToFundAccountId() {
        return this.toFundAccountId;
    }

    public CreateFundAccountTransferRequest setTransferType(String transferType) {
        this.transferType = transferType;
        return this;
    }
    public String getTransferType() {
        return this.transferType;
    }

}
