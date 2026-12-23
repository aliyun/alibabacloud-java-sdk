// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.green20220302.models;

import com.aliyun.tea.*;

public class ImageModerationRequest extends TeaModel {
    /**
     * <p>The detection types supported by Enhanced Image Moderation. Valid values:</p>
     * <ul>
     * <li>postImageCheckByVL: image moderation service integrating large and small models</li>
     * <li>postImageCheckByVL_cb: image moderation service integrating large and small models (Global Edition)</li>
     * <li>adCheckByVL: ad traffic diversion detection service based on large models</li>
     * <li>baselineCheckByVL: general-purpose image moderation large model service</li>
     * <li>aigcDetectorFull: AI-generated image detection with implicit identifiers</li>
     * <li>aigcDetector_ultra: AI-generated image detection (Ultimate Edition)</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>baselineCheck</p>
     */
    @NameInMap("Service")
    public String service;

    /**
     * <p>The parameter set for the content moderation object. The value is a JSON string.</p>
     * <ul>
     * <li>imageUrl: the URL of the object to be moderated. This parameter is required.</li>
     * <li>dataId: the data ID of the object to be moderated. This parameter is optional.</li>
     * <li>referer: the Referer request header, which is used in scenarios such as hotlink protection. This parameter is optional.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>{&quot;imageUrl&quot;:&quot;<a href="https://img.alicdn.com/tfs/TB1U4r9AeH2gK0jSZJnXXaT1FXa-2880-480.png%22,%22dataId%22:%22img1234567%22%7D">https://img.alicdn.com/tfs/TB1U4r9AeH2gK0jSZJnXXaT1FXa-2880-480.png&quot;,&quot;dataId&quot;:&quot;img1234567&quot;}</a></p>
     */
    @NameInMap("ServiceParameters")
    public String serviceParameters;

    public static ImageModerationRequest build(java.util.Map<String, ?> map) throws Exception {
        ImageModerationRequest self = new ImageModerationRequest();
        return TeaModel.build(map, self);
    }

    public ImageModerationRequest setService(String service) {
        this.service = service;
        return this;
    }
    public String getService() {
        return this.service;
    }

    public ImageModerationRequest setServiceParameters(String serviceParameters) {
        this.serviceParameters = serviceParameters;
        return this;
    }
    public String getServiceParameters() {
        return this.serviceParameters;
    }

}
