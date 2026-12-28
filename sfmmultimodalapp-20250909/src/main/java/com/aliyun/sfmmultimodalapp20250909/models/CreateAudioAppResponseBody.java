// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sfmmultimodalapp20250909.models;

import com.aliyun.tea.*;

public class CreateAudioAppResponseBody extends TeaModel {
    @NameInMap("AppId")
    public String appId;

    @NameInMap("RequestId")
    public String requestId;

    public static CreateAudioAppResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateAudioAppResponseBody self = new CreateAudioAppResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateAudioAppResponseBody setAppId(String appId) {
        this.appId = appId;
        return this;
    }
    public String getAppId() {
        return this.appId;
    }

    public CreateAudioAppResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
