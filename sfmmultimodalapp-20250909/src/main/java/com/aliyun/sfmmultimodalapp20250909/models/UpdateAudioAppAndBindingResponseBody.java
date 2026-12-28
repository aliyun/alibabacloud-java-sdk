// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sfmmultimodalapp20250909.models;

import com.aliyun.tea.*;

public class UpdateAudioAppAndBindingResponseBody extends TeaModel {
    @NameInMap("RequestId")
    public String requestId;

    @NameInMap("Success")
    public Boolean success;

    public static UpdateAudioAppAndBindingResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateAudioAppAndBindingResponseBody self = new UpdateAudioAppAndBindingResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateAudioAppAndBindingResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public UpdateAudioAppAndBindingResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

}
