// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.promotion20161220.models;

import com.aliyun.tea.*;

public class GetClickDetailRequest extends TeaModel {
    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("channel")
    public String channel;

    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("needToDecrypt")
    public Boolean needToDecrypt;

    public static GetClickDetailRequest build(java.util.Map<String, ?> map) throws Exception {
        GetClickDetailRequest self = new GetClickDetailRequest();
        return TeaModel.build(map, self);
    }

    public GetClickDetailRequest setChannel(String channel) {
        this.channel = channel;
        return this;
    }
    public String getChannel() {
        return this.channel;
    }

    public GetClickDetailRequest setNeedToDecrypt(Boolean needToDecrypt) {
        this.needToDecrypt = needToDecrypt;
        return this;
    }
    public Boolean getNeedToDecrypt() {
        return this.needToDecrypt;
    }

}
