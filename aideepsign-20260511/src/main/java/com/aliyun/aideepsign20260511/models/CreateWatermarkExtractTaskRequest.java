// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aideepsign20260511.models;

import com.aliyun.tea.*;

public class CreateWatermarkExtractTaskRequest extends TeaModel {
    /**
     * <p>The reserved idempotency field. This field is not supported. Passing this field does not cause an error, but it does not produce an idempotency effect.</p>
     * 
     * <strong>example:</strong>
     * <p>5A2CFF0E-5718-45B5-9D4D-70B3FF3898</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>The file type. Valid values: <code>image</code>, <code>video</code>, and <code>audio</code>. The value must be the same as the <code>FileType</code> used when the watermark was embedded.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>video</p>
     */
    @NameInMap("FileType")
    public String fileType;

    /**
     * <p>The URL of the file from which the watermark is to be extracted. Images, videos, and audio files are supported. Only HTTP and HTTPS protocols are supported. The maximum file size is 150 MB. <strong>The URL must be publicly accessible. Provide a presigned URL of an Alibaba Cloud OSS object in the same region as the site you are calling (Hangzhou site -&gt; regions in the Chinese mainland, Singapore site -&gt; ap-southeast-1).</strong></p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://example.com/demo.mp4">https://example.com/demo.mp4</a></p>
     */
    @NameInMap("FileUrl")
    public String fileUrl;

    /**
     * <p>The reserved field. No valid values are available. Do not pass this field when you call the operation.</p>
     * 
     * <strong>example:</strong>
     * <p>&quot;&quot;</p>
     */
    @NameInMap("Reserved")
    @Deprecated
    public String reserved;

    public static CreateWatermarkExtractTaskRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateWatermarkExtractTaskRequest self = new CreateWatermarkExtractTaskRequest();
        return TeaModel.build(map, self);
    }

    public CreateWatermarkExtractTaskRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public CreateWatermarkExtractTaskRequest setFileType(String fileType) {
        this.fileType = fileType;
        return this;
    }
    public String getFileType() {
        return this.fileType;
    }

    public CreateWatermarkExtractTaskRequest setFileUrl(String fileUrl) {
        this.fileUrl = fileUrl;
        return this;
    }
    public String getFileUrl() {
        return this.fileUrl;
    }

    @Deprecated
    public CreateWatermarkExtractTaskRequest setReserved(String reserved) {
        this.reserved = reserved;
        return this;
    }
    public String getReserved() {
        return this.reserved;
    }

}
