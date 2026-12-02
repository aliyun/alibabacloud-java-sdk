// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20170525.models;

import com.aliyun.tea.*;

public class DeleteRCSAssetRequest extends TeaModel {
    /**
     * <p>The asset code. This parameter is required and can be up to 64 characters in length. The asset code is returned when you call the CreateRCSAsset operation to create an asset.</p>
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
     * <p>Alibaba Cloud</p>
     */
    @NameInMap("SignName")
    public String signName;

    public static DeleteRCSAssetRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteRCSAssetRequest self = new DeleteRCSAssetRequest();
        return TeaModel.build(map, self);
    }

    public DeleteRCSAssetRequest setAssetCode(String assetCode) {
        this.assetCode = assetCode;
        return this;
    }
    public String getAssetCode() {
        return this.assetCode;
    }

    public DeleteRCSAssetRequest setSignName(String signName) {
        this.signName = signName;
        return this;
    }
    public String getSignName() {
        return this.signName;
    }

}
