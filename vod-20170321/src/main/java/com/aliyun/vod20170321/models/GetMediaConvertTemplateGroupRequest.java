// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.vod20170321.models;

import com.aliyun.tea.*;

public class GetMediaConvertTemplateGroupRequest extends TeaModel {
    /**
     * <p>The ID of the transcoding template group. You can only query MC transcoding template groups created by calling AddMediaConvertTemplateGroup.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>4c71a339fe52b4fa6f4527****</p>
     */
    @NameInMap("TranscodeTemplateGroupId")
    public String transcodeTemplateGroupId;

    public static GetMediaConvertTemplateGroupRequest build(java.util.Map<String, ?> map) throws Exception {
        GetMediaConvertTemplateGroupRequest self = new GetMediaConvertTemplateGroupRequest();
        return TeaModel.build(map, self);
    }

    public GetMediaConvertTemplateGroupRequest setTranscodeTemplateGroupId(String transcodeTemplateGroupId) {
        this.transcodeTemplateGroupId = transcodeTemplateGroupId;
        return this;
    }
    public String getTranscodeTemplateGroupId() {
        return this.transcodeTemplateGroupId;
    }

}
