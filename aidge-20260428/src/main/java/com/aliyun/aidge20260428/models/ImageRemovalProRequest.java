// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aidge20260428.models;

import com.aliyun.tea.*;

public class ImageRemovalProRequest extends TeaModel {
    /**
     * <p>This parameter is only available for the synchronous API. Specifies whether to invoke the API asynchronously. If this parameter is not specified or is set to false, a synchronous call is made. If this parameter is set to true, an asynchronous call is made.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("Async")
    public Boolean async;

    /**
     * <p>The URL of the original image. The image must be in JPG, JPEG, PNG, BMP, or WEBP format.   </p>
     * <ul>
     * <li>Synchronous mode: The resolution ranges from 256×256 to 3000×3000 pixels, and the file size is up to 10 MB.   </li>
     * <li>Asynchronous mode: The resolution is 256×256 pixels or larger, the long side is up to 1920 pixels, the short side is up to 1080 pixels, and the file size is up to 5 MB.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>&quot;<a href="https://ae01.alicdn.com/kf/S342f0070dc9f4be09a6cbed34e90dc8fs.jpg">https://ae01.alicdn.com/kf/S342f0070dc9f4be09a6cbed34e90dc8fs.jpg</a>&quot;</p>
     */
    @NameInMap("ImageUrl")
    public String imageUrl;

    /**
     * <p>Valid values: lite and plus. Default value: lite. In lite mode, elements in the image are directly removed without user specification. The Prompt parameter is only used in plus mode, where users can specify the image content to protect.</p>
     * 
     * <strong>example:</strong>
     * <p>plus</p>
     */
    @NameInMap("Mode")
    public String mode;

    /**
     * <p>In plus mode, this parameter specifies the image content to protect. Example: &quot;Protect the size ruler and size codes, and protect all non-brand logo text on the product.&quot;</p>
     * 
     * <strong>example:</strong>
     * <p>This is a prompt</p>
     */
    @NameInMap("Prompt")
    public String prompt;

    public static ImageRemovalProRequest build(java.util.Map<String, ?> map) throws Exception {
        ImageRemovalProRequest self = new ImageRemovalProRequest();
        return TeaModel.build(map, self);
    }

    public ImageRemovalProRequest setAsync(Boolean async) {
        this.async = async;
        return this;
    }
    public Boolean getAsync() {
        return this.async;
    }

    public ImageRemovalProRequest setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
        return this;
    }
    public String getImageUrl() {
        return this.imageUrl;
    }

    public ImageRemovalProRequest setMode(String mode) {
        this.mode = mode;
        return this;
    }
    public String getMode() {
        return this.mode;
    }

    public ImageRemovalProRequest setPrompt(String prompt) {
        this.prompt = prompt;
        return this;
    }
    public String getPrompt() {
        return this.prompt;
    }

}
