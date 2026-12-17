// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aiad20261022.models;

import com.aliyun.tea.*;

public class SubmitVideoAutoFlipJobRequest extends TeaModel {
    /**
     * <p>The client token for idempotent submission. Keep the same value for retries of the same logical request, and use a new value for a new request. Maximum of 128 characters.</p>
     * 
     * <strong>example:</strong>
     * <p>be732f4a-e217-4d88-a8b2-7c235e56168c</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>The media asset ID of the source video. The video must be accessible to the current caller and in the Normal state. The file size must be greater than 0 and not exceed the current media asset size limit of 5 GiB. URLs are not accepted. The value cannot be blank or contain control characters. The length is 1 to 128 characters.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>29fe30a0efa971f1ae2a7937aca6df02</p>
     */
    @NameInMap("MediaId")
    public String mediaId;

    /**
     * <p>The height of the output video in pixels. This parameter is required and must be a positive integer. No default value. This parameter is not limited to portrait orientation or a 9:16 aspect ratio. Minimum value: 1.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1920</p>
     */
    @NameInMap("OutputHeight")
    public Integer outputHeight;

    /**
     * <p>The width of the output video in pixels. This parameter is required and must be a positive integer. No default value. Minimum value: 1.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1080</p>
     */
    @NameInMap("OutputWidth")
    public Integer outputWidth;

    /**
     * <p>The custom data in the JSON object string format, which can be retrieved when you query the job. Omit NotifyAddress or leave it empty. Maximum of 8,192 characters.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;campaign&quot;:&quot;spring-demo&quot;}</p>
     */
    @NameInMap("UserData")
    public String userData;

    public static SubmitVideoAutoFlipJobRequest build(java.util.Map<String, ?> map) throws Exception {
        SubmitVideoAutoFlipJobRequest self = new SubmitVideoAutoFlipJobRequest();
        return TeaModel.build(map, self);
    }

    public SubmitVideoAutoFlipJobRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public SubmitVideoAutoFlipJobRequest setMediaId(String mediaId) {
        this.mediaId = mediaId;
        return this;
    }
    public String getMediaId() {
        return this.mediaId;
    }

    public SubmitVideoAutoFlipJobRequest setOutputHeight(Integer outputHeight) {
        this.outputHeight = outputHeight;
        return this;
    }
    public Integer getOutputHeight() {
        return this.outputHeight;
    }

    public SubmitVideoAutoFlipJobRequest setOutputWidth(Integer outputWidth) {
        this.outputWidth = outputWidth;
        return this;
    }
    public Integer getOutputWidth() {
        return this.outputWidth;
    }

    public SubmitVideoAutoFlipJobRequest setUserData(String userData) {
        this.userData = userData;
        return this;
    }
    public String getUserData() {
        return this.userData;
    }

}
