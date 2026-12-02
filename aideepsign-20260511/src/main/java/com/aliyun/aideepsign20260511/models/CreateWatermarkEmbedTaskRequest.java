// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aideepsign20260511.models;

import com.aliyun.tea.*;

public class CreateWatermarkEmbedTaskRequest extends TeaModel {
    /**
     * <p>The reserved idempotency field, which is currently not supported. Passing this field does not cause an error, but it does not take effect for idempotency.</p>
     * 
     * <strong>example:</strong>
     * <p>5A2CFF0E-5718-45B5-9D4D-70B3FF3898</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>The file type. Valid values: image, video, and audio. The value must match the actual file type. When the input is an audio file, the output is always in WAV format.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>video</p>
     */
    @NameInMap("FileType")
    public String fileType;

    /**
     * <p>The URL of the file to be processed. The URL must be publicly accessible. Provide a presigned URL of an Alibaba Cloud OSS object in the same region as the called site (Hangzhou site -&gt; regions in the Chinese mainland, Singapore site -&gt; ap-southeast-1). For more information, see the request description.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://example.com/demo.mp4">https://example.com/demo.mp4</a></p>
     */
    @NameInMap("FileUrl")
    public String fileUrl;

    /**
     * <p>The embedding strength. Valid values: integers from 0 to 3. A higher strength indicates better robustness but lower visual quality.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>&quot;1&quot;</p>
     */
    @NameInMap("Level")
    public String level;

    /**
     * <p>The reserved field, which currently has no valid values. Do not pass this field when calling the operation.</p>
     * 
     * <strong>example:</strong>
     * <p>&quot;&quot;</p>
     */
    @NameInMap("Reserved")
    @Deprecated
    public String reserved;

    /**
     * <p>The content of the watermark. This text can be restored from the embedded output by calling the extraction operation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>wm-e2e-85970647</p>
     */
    @NameInMap("WatermarkContent")
    public String watermarkContent;

    public static CreateWatermarkEmbedTaskRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateWatermarkEmbedTaskRequest self = new CreateWatermarkEmbedTaskRequest();
        return TeaModel.build(map, self);
    }

    public CreateWatermarkEmbedTaskRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public CreateWatermarkEmbedTaskRequest setFileType(String fileType) {
        this.fileType = fileType;
        return this;
    }
    public String getFileType() {
        return this.fileType;
    }

    public CreateWatermarkEmbedTaskRequest setFileUrl(String fileUrl) {
        this.fileUrl = fileUrl;
        return this;
    }
    public String getFileUrl() {
        return this.fileUrl;
    }

    public CreateWatermarkEmbedTaskRequest setLevel(String level) {
        this.level = level;
        return this;
    }
    public String getLevel() {
        return this.level;
    }

    @Deprecated
    public CreateWatermarkEmbedTaskRequest setReserved(String reserved) {
        this.reserved = reserved;
        return this;
    }
    public String getReserved() {
        return this.reserved;
    }

    public CreateWatermarkEmbedTaskRequest setWatermarkContent(String watermarkContent) {
        this.watermarkContent = watermarkContent;
        return this;
    }
    public String getWatermarkContent() {
        return this.watermarkContent;
    }

}
