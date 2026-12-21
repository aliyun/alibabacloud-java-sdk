// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aideepsign20260511.models;

import com.aliyun.tea.*;

public class CreateWatermarkEmbedTaskRequest extends TeaModel {
    /**
     * <p>The reserved idempotency field. This field is not supported yet. Passing this field does not cause an error, but it does not produce an idempotency effect.</p>
     * 
     * <strong>example:</strong>
     * <p>5A2CFF0E-5718-45B5-9D4D-70B3FF3898</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>The file type. Valid values: image, video, and audio. The value must match the actual file type. When the input is audio, the output is always in WAV format.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>video</p>
     */
    @NameInMap("FileType")
    public String fileType;

    /**
     * <p>The URL must be publicly accessible. <strong>Provide a presigned URL of an Alibaba Cloud OSS object in the same region as the called site (Hangzhou site -&gt; regions in the Chinese mainland, Singapore site -&gt; ap-southeast-1).</strong> For more information, see the request description.</p>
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
     * <p>The extended parameters in the &quot;key:value&quot; string format.
     * Supported keys:</p>
     * <ul>
     * <li>embed_frame_step (integer ≥ 1): the frame sampling interval. A value of N indicates that a watermark is embedded in one out of every N frames. The default value is 1, which means watermarks are embedded in all frames.</li>
     * </ul>
     * <p>Precautions:</p>
     * <ol>
     * <li>embed_frame_step is valid only for videos. If this key is passed for non-video files, an InvalidParam error is reported.</li>
     * <li>Unknown keys are ignored. If the key-value format is invalid, an InvalidParam error is reported. This parameter is not required for extraction.</li>
     * </ol>
     * 
     * <strong>example:</strong>
     * <p>&quot;embed_frame_step:2&quot;</p>
     */
    @NameInMap("Reserved")
    public String reserved;

    /**
     * <p>The watermark content. The embedded output can be used by the extraction operation to restore this text.</p>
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
