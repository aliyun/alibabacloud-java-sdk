// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloudauth_intl20220809.models;

import com.aliyun.tea.*;

public class CheckResultRequest extends TeaModel {
    /**
     * <p>The additional information to return.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;extInfo&quot;:&quot;****&quot;}</p>
     */
    @NameInMap("ExtraImageControlList")
    public String extraImageControlList;

    /**
     * <p>Specifies whether to return images. Valid values:</p>
     * <ul>
     * <li>Y: Returns images.</li>
     * <li>N: Does not return images.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>N</p>
     */
    @NameInMap("IsReturnImage")
    public String isReturnImage;

    /**
     * <p>The custom unique business identifier on the merchant side, which is used for subsequent troubleshooting. It supports a combination of letters and digits, with a maximum length of 32 characters. Make sure that the value is unique.</p>
     * 
     * <strong>example:</strong>
     * <p>djs20d***9-dsskc</p>
     */
    @NameInMap("MerchantBizId")
    public String merchantBizId;

    /**
     * <p>Specifies whether to return the anti-spoofing detection results.</p>
     * 
     * <strong>example:</strong>
     * <p>Y</p>
     */
    @NameInMap("ReturnFiveCategorySpoofResult")
    public String returnFiveCategorySpoofResult;

    /**
     * <p>The authentication ID.</p>
     * 
     * <strong>example:</strong>
     * <p>4ab0b***cbde97</p>
     */
    @NameInMap("TransactionId")
    public String transactionId;

    public static CheckResultRequest build(java.util.Map<String, ?> map) throws Exception {
        CheckResultRequest self = new CheckResultRequest();
        return TeaModel.build(map, self);
    }

    public CheckResultRequest setExtraImageControlList(String extraImageControlList) {
        this.extraImageControlList = extraImageControlList;
        return this;
    }
    public String getExtraImageControlList() {
        return this.extraImageControlList;
    }

    public CheckResultRequest setIsReturnImage(String isReturnImage) {
        this.isReturnImage = isReturnImage;
        return this;
    }
    public String getIsReturnImage() {
        return this.isReturnImage;
    }

    public CheckResultRequest setMerchantBizId(String merchantBizId) {
        this.merchantBizId = merchantBizId;
        return this;
    }
    public String getMerchantBizId() {
        return this.merchantBizId;
    }

    public CheckResultRequest setReturnFiveCategorySpoofResult(String returnFiveCategorySpoofResult) {
        this.returnFiveCategorySpoofResult = returnFiveCategorySpoofResult;
        return this;
    }
    public String getReturnFiveCategorySpoofResult() {
        return this.returnFiveCategorySpoofResult;
    }

    public CheckResultRequest setTransactionId(String transactionId) {
        this.transactionId = transactionId;
        return this;
    }
    public String getTransactionId() {
        return this.transactionId;
    }

}
