// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20170525.models;

import com.aliyun.tea.*;

public class QueryRCSAssetDetailRequest extends TeaModel {
    /**
     * <p>The asset code. This parameter is required and can be up to 64 characters in length. This code is returned when you create an asset by calling the CreateRCSAsset operation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ASSET_1721932656000a1b2c3</p>
     */
    @NameInMap("AssetCode")
    public String assetCode;

    /**
     * <p>The signature name. This parameter is required and can be up to 128 characters in length.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Chinese name example</p>
     */
    @NameInMap("SignName")
    public String signName;

    public static QueryRCSAssetDetailRequest build(java.util.Map<String, ?> map) throws Exception {
        QueryRCSAssetDetailRequest self = new QueryRCSAssetDetailRequest();
        return TeaModel.build(map, self);
    }

    public QueryRCSAssetDetailRequest setAssetCode(String assetCode) {
        this.assetCode = assetCode;
        return this;
    }
    public String getAssetCode() {
        return this.assetCode;
    }

    public QueryRCSAssetDetailRequest setSignName(String signName) {
        this.signName = signName;
        return this;
    }
    public String getSignName() {
        return this.signName;
    }

}
