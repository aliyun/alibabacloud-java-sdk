// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class CreateDashboardSourceUploadRequest extends TeaModel {
    /**
     * <p>The Object Storage Service (OSS) upload endpoint type. Valid values: <code>PUBLIC</code> (Internet endpoint, default) and <code>VPC</code> (Alibaba Cloud internal VPC endpoint).</p>
     * 
     * <strong>example:</strong>
     * <p>PUBLIC</p>
     */
    @NameInMap("Endpoint")
    public String endpoint;

    /**
     * <p>The exact byte size of the envelope JSON file to be uploaded, in bytes. Valid values: 1 to 2097152 (2 MiB). The actual size of the uploaded file must strictly match this value.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>2048</p>
     */
    @NameInMap("SizeBytes")
    public Integer sizeBytes;

    public static CreateDashboardSourceUploadRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateDashboardSourceUploadRequest self = new CreateDashboardSourceUploadRequest();
        return TeaModel.build(map, self);
    }

    public CreateDashboardSourceUploadRequest setEndpoint(String endpoint) {
        this.endpoint = endpoint;
        return this;
    }
    public String getEndpoint() {
        return this.endpoint;
    }

    public CreateDashboardSourceUploadRequest setSizeBytes(Integer sizeBytes) {
        this.sizeBytes = sizeBytes;
        return this;
    }
    public Integer getSizeBytes() {
        return this.sizeBytes;
    }

}
