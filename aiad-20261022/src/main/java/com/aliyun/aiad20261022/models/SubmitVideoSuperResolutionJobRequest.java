// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aiad20261022.models;

import com.aliyun.tea.*;

public class SubmitVideoSuperResolutionJobRequest extends TeaModel {
    /**
     * <p>The algorithm tier. This parameter is case-sensitive. If this parameter is not specified or is set to null, the default value is standard. Valid values: standard and pro.</p>
     * 
     * <strong>example:</strong>
     * <p>pro</p>
     */
    @NameInMap("AlgoType")
    public String algoType;

    /**
     * <p>The idempotence token. The token can be up to 128 characters in length and cannot contain control characters. Reuse the original value for retries. Even if other parameters change, the same token returns the task ID of the first submission. Use a new value when creating a new task.</p>
     * 
     * <strong>example:</strong>
     * <p>0ea79ae9-c1fd-4a98-b051-e254e7a3b427</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>The media asset ID of the source video. The video must be accessible to the current caller and in the Normal state. The file size must be greater than 0 and not exceed the current media asset size limit of 5 GiB. URLs are not accepted. The value cannot be empty or contain control characters. The length must be 1 to 128 characters.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>29fe30a0efa971f1ae2a7937aca6df02</p>
     */
    @NameInMap("MediaId")
    public String mediaId;

    /**
     * <p>The enhancement strength. This parameter applies only when AlgoType is set to pro. If this parameter is omitted or set to null, the default value is mid. If AlgoType is set to standard, you must omit this parameter or set it to null. Valid values: low, mid, and high.</p>
     * 
     * <strong>example:</strong>
     * <p>mid</p>
     */
    @NameInMap("Strength")
    public String strength;

    /**
     * <p>The pixel count for the short side of the output video. The long side is scaled proportionally. If this parameter is not specified or is set to null, the default value is 1080. Valid values: 720, 1080, and 1440.</p>
     * 
     * <strong>example:</strong>
     * <p>1080</p>
     */
    @NameInMap("TargetResolution")
    public Integer targetResolution;

    /**
     * <p>The custom data. Serialize a JSON object into a string with a maximum length of 8,192 characters. You can retrieve this value when querying the task. This operation does not support callbacks. Omit NotifyAddress.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;campaign&quot;:&quot;spring-demo&quot;}</p>
     */
    @NameInMap("UserData")
    public String userData;

    public static SubmitVideoSuperResolutionJobRequest build(java.util.Map<String, ?> map) throws Exception {
        SubmitVideoSuperResolutionJobRequest self = new SubmitVideoSuperResolutionJobRequest();
        return TeaModel.build(map, self);
    }

    public SubmitVideoSuperResolutionJobRequest setAlgoType(String algoType) {
        this.algoType = algoType;
        return this;
    }
    public String getAlgoType() {
        return this.algoType;
    }

    public SubmitVideoSuperResolutionJobRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public SubmitVideoSuperResolutionJobRequest setMediaId(String mediaId) {
        this.mediaId = mediaId;
        return this;
    }
    public String getMediaId() {
        return this.mediaId;
    }

    public SubmitVideoSuperResolutionJobRequest setStrength(String strength) {
        this.strength = strength;
        return this;
    }
    public String getStrength() {
        return this.strength;
    }

    public SubmitVideoSuperResolutionJobRequest setTargetResolution(Integer targetResolution) {
        this.targetResolution = targetResolution;
        return this;
    }
    public Integer getTargetResolution() {
        return this.targetResolution;
    }

    public SubmitVideoSuperResolutionJobRequest setUserData(String userData) {
        this.userData = userData;
        return this;
    }
    public String getUserData() {
        return this.userData;
    }

}
