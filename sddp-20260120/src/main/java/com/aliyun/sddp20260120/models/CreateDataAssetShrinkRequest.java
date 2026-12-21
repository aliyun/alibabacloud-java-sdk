// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sddp20260120.models;

import com.aliyun.tea.*;

public class CreateDataAssetShrinkRequest extends TeaModel {
    /**
     * <p>The list of data assets to be authorized. The list must contain at least one item. Each item must provide <code>InstanceId</code> and specify the asset type by using <code>ProductCode</code> or <code>ProductId</code>.</p>
     */
    @NameInMap("DataAssetList")
    public String dataAssetListShrink;

    /**
     * <p>The language code used in the request. Example for Simplified Chinese: <code>zh_cn</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>zh_cn</p>
     */
    @NameInMap("Lang")
    public String lang;

    public static CreateDataAssetShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateDataAssetShrinkRequest self = new CreateDataAssetShrinkRequest();
        return TeaModel.build(map, self);
    }

    public CreateDataAssetShrinkRequest setDataAssetListShrink(String dataAssetListShrink) {
        this.dataAssetListShrink = dataAssetListShrink;
        return this;
    }
    public String getDataAssetListShrink() {
        return this.dataAssetListShrink;
    }

    public CreateDataAssetShrinkRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

}
