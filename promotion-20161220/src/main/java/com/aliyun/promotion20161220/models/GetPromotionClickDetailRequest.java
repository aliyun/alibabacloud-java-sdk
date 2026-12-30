// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.promotion20161220.models;

import com.aliyun.tea.*;

public class GetPromotionClickDetailRequest extends TeaModel {
    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("channel")
    public String channel;

    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("needToDecrypt")
    public String needToDecrypt;

    public static GetPromotionClickDetailRequest build(java.util.Map<String, ?> map) throws Exception {
        GetPromotionClickDetailRequest self = new GetPromotionClickDetailRequest();
        return TeaModel.build(map, self);
    }

    public GetPromotionClickDetailRequest setChannel(String channel) {
        this.channel = channel;
        return this;
    }
    public String getChannel() {
        return this.channel;
    }

    public GetPromotionClickDetailRequest setNeedToDecrypt(String needToDecrypt) {
        this.needToDecrypt = needToDecrypt;
        return this;
    }
    public String getNeedToDecrypt() {
        return this.needToDecrypt;
    }

}
