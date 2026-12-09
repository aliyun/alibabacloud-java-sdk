// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mse20190531.models;

import com.aliyun.tea.*;

public class UploadNacosSkillViaOssResponseBody extends TeaModel {
    /**
     * <p>The name of the skill that is successfully uploaded to the destination Nacos instance and namespace.</p>
     * 
     * <strong>example:</strong>
     * <p>customer-service-skill</p>
     */
    @NameInMap("Data")
    public String data;

    /**
     * <p>The unique identifier of the request, which is used for troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>01A21B08-0DD9-56B1-8946-3A0BB16A113E</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static UploadNacosSkillViaOssResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UploadNacosSkillViaOssResponseBody self = new UploadNacosSkillViaOssResponseBody();
        return TeaModel.build(map, self);
    }

    public UploadNacosSkillViaOssResponseBody setData(String data) {
        this.data = data;
        return this;
    }
    public String getData() {
        return this.data;
    }

    public UploadNacosSkillViaOssResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
