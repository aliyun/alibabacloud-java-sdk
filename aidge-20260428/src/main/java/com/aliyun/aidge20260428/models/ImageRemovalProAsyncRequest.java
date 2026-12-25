// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aidge20260428.models;

import com.aliyun.tea.*;

public class ImageRemovalProAsyncRequest extends TeaModel {
    /**
     * <p>The business order ID of the caller. It is recorded upon acceptance and returned as is when querying the asynchronous task result.</p>
     * 
     * <strong>example:</strong>
     * <p>order-20260928-001</p>
     */
    @NameInMap("BizId")
    public String bizId;

    /**
     * <p>The URL of the original image. The image must be in JPG, JPEG, PNG, BMP, or WEBP format. The resolution must be between 256×256 and 3000×3000 pixels, and the file size must be less than or equal to 10 MB.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://ae01.alicdn.com/kf/S342f0070dc9f4be09a6cbed34e90dc8fs.jpg">https://ae01.alicdn.com/kf/S342f0070dc9f4be09a6cbed34e90dc8fs.jpg</a></p>
     */
    @NameInMap("ImageUrl")
    public String imageUrl;

    /**
     * <p>The erasure mode. Valid values: lite and plus. The lite value uses the original intelligent erasure pipeline, and the plus value uses Vidu 2.5. If this parameter is not passed, is null, or is an empty string, the default value is lite.</p>
     * 
     * <strong>example:</strong>
     * <p>lite</p>
     */
    @NameInMap("Mode")
    public String mode;

    /**
     * <p>The content in the image that needs to be protected. The maximum length is 200 characters. This parameter takes effect only in plus mode. You do not need to enter a complete erasure prompt. If this parameter is not passed, is null, or is an empty string, no user protection requirements are added.</p>
     * 
     * <strong>example:</strong>
     * <p>Protect the size ruler and size code, and protect all non-brand logo text on the product</p>
     */
    @NameInMap("Prompt")
    public String prompt;

    public static ImageRemovalProAsyncRequest build(java.util.Map<String, ?> map) throws Exception {
        ImageRemovalProAsyncRequest self = new ImageRemovalProAsyncRequest();
        return TeaModel.build(map, self);
    }

    public ImageRemovalProAsyncRequest setBizId(String bizId) {
        this.bizId = bizId;
        return this;
    }
    public String getBizId() {
        return this.bizId;
    }

    public ImageRemovalProAsyncRequest setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
        return this;
    }
    public String getImageUrl() {
        return this.imageUrl;
    }

    public ImageRemovalProAsyncRequest setMode(String mode) {
        this.mode = mode;
        return this;
    }
    public String getMode() {
        return this.mode;
    }

    public ImageRemovalProAsyncRequest setPrompt(String prompt) {
        this.prompt = prompt;
        return this;
    }
    public String getPrompt() {
        return this.prompt;
    }

}
