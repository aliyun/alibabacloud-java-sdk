// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dyplsapi20170525.models;

import com.aliyun.tea.*;

public class CreateSecretTransferRecordRequest extends TeaModel {
    /**
     * <p>The key of the new number pool after migration.</p>
     * 
     * <strong>example:</strong>
     * <p>FC111111</p>
     */
    @NameInMap("LastPartnerKey")
    public String lastPartnerKey;

    /**
     * <p>The numbers to migrate. You can specify a single number or multiple numbers. A maximum of 500 numbers can be migrated at a time. Separate multiple numbers with line breaks.</p>
     * 
     * <strong>example:</strong>
     * <p>198xxxxxxxx
     * 138xxxxxxx</p>
     */
    @NameInMap("NumberList")
    public String numberList;

    /**
     * <p>The key of the original number pool to be migrated.</p>
     * 
     * <strong>example:</strong>
     * <p>FC123456</p>
     */
    @NameInMap("OriginPartnerKey")
    public String originPartnerKey;

    public static CreateSecretTransferRecordRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateSecretTransferRecordRequest self = new CreateSecretTransferRecordRequest();
        return TeaModel.build(map, self);
    }

    public CreateSecretTransferRecordRequest setLastPartnerKey(String lastPartnerKey) {
        this.lastPartnerKey = lastPartnerKey;
        return this;
    }
    public String getLastPartnerKey() {
        return this.lastPartnerKey;
    }

    public CreateSecretTransferRecordRequest setNumberList(String numberList) {
        this.numberList = numberList;
        return this;
    }
    public String getNumberList() {
        return this.numberList;
    }

    public CreateSecretTransferRecordRequest setOriginPartnerKey(String originPartnerKey) {
        this.originPartnerKey = originPartnerKey;
        return this;
    }
    public String getOriginPartnerKey() {
        return this.originPartnerKey;
    }

}
