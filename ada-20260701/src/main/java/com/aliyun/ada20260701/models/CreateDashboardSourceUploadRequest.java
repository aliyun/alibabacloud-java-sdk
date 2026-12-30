// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class CreateDashboardSourceUploadRequest extends TeaModel {
    /**
     * <p>The type of the Object Storage Service (OSS) upload endpoint. Valid values:</p>
     * <ul>
     * <li>PUBLIC: the public endpoint. This is the default value.</li>
     * <li>VPC: the VPC endpoint on the Alibaba Cloud internal network.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>PUBLIC</p>
     */
    @NameInMap("Endpoint")
    public String endpoint;

    /**
     * <p>The purpose of the uploaded file. Valid values:</p>
     * <ul>
     * <li>SOURCE: the authoring source JSON file. This is the default value. The maximum size is 2 MiB. The file name is source.json and the media type is application/json.</li>
     * <li>THUMBNAIL: the WebP thumbnail of the dashboard. The maximum size is 512 KiB. The file name is thumbnail.webp and the media type is image/webp.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>SOURCE</p>
     */
    @NameInMap("Purpose")
    public String purpose;

    /**
     * <p>The exact size in bytes of the envelope JSON file to be uploaded. Valid values: 1 to 2097152 (2 MiB). The actual size of the uploaded file must strictly match this value.</p>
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

    public CreateDashboardSourceUploadRequest setPurpose(String purpose) {
        this.purpose = purpose;
        return this;
    }
    public String getPurpose() {
        return this.purpose;
    }

    public CreateDashboardSourceUploadRequest setSizeBytes(Integer sizeBytes) {
        this.sizeBytes = sizeBytes;
        return this;
    }
    public Integer getSizeBytes() {
        return this.sizeBytes;
    }

}
