// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.green20220302.models;

import com.aliyun.tea.*;

public class MultiModalAsyncCancelRequest extends TeaModel {
    /**
     * <p>The type of the moderation service. Valid values:
     * audio_stream_security_check</p>
     * 
     * <strong>example:</strong>
     * <p>audio_stream_security_check</p>
     */
    @NameInMap("Service")
    public String service;

    /**
     * <p>The set of parameters required by the moderation service, in JSON string format.</p>
     * <p>taskId: required. The task ID.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;taskId&quot;:&quot;au_s_xxx&quot;}</p>
     */
    @NameInMap("ServiceParameters")
    public String serviceParameters;

    public static MultiModalAsyncCancelRequest build(java.util.Map<String, ?> map) throws Exception {
        MultiModalAsyncCancelRequest self = new MultiModalAsyncCancelRequest();
        return TeaModel.build(map, self);
    }

    public MultiModalAsyncCancelRequest setService(String service) {
        this.service = service;
        return this;
    }
    public String getService() {
        return this.service;
    }

    public MultiModalAsyncCancelRequest setServiceParameters(String serviceParameters) {
        this.serviceParameters = serviceParameters;
        return this;
    }
    public String getServiceParameters() {
        return this.serviceParameters;
    }

}
