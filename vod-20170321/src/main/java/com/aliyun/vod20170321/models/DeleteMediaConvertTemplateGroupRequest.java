// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.vod20170321.models;

import com.aliyun.tea.*;

public class DeleteMediaConvertTemplateGroupRequest extends TeaModel {
    /**
     * <p>Specifies whether to delete the entire transcoding template group. Valid values: <strong>true</strong>: deletes the entire transcoding template group. This is the default value. <strong>false</strong>: deletes only the transcoding templates specified in <strong>TranscodeTemplateIdList</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("ForceDelGroup")
    public String forceDelGroup;

    /**
     * <p>The ID of the transcoding template group. Only letters, digits, underscores (_), and hyphens (-) are supported.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>4c71a339fe52b4fa6f4527****</p>
     */
    @NameInMap("TranscodeTemplateGroupId")
    public String transcodeTemplateGroupId;

    /**
     * <p>The list of IDs of the transcoding templates to be deleted. Separate multiple IDs with commas (,). A maximum of 20 IDs are supported. This parameter is required when <strong>ForceDelGroup</strong> is set to <strong>false</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>e0d1a64b2e5f3c8a9b0c1d2e3f4051****,4c71a339fe52b4fa6f4527****</p>
     */
    @NameInMap("TranscodeTemplateIdList")
    public String transcodeTemplateIdList;

    public static DeleteMediaConvertTemplateGroupRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteMediaConvertTemplateGroupRequest self = new DeleteMediaConvertTemplateGroupRequest();
        return TeaModel.build(map, self);
    }

    public DeleteMediaConvertTemplateGroupRequest setForceDelGroup(String forceDelGroup) {
        this.forceDelGroup = forceDelGroup;
        return this;
    }
    public String getForceDelGroup() {
        return this.forceDelGroup;
    }

    public DeleteMediaConvertTemplateGroupRequest setTranscodeTemplateGroupId(String transcodeTemplateGroupId) {
        this.transcodeTemplateGroupId = transcodeTemplateGroupId;
        return this;
    }
    public String getTranscodeTemplateGroupId() {
        return this.transcodeTemplateGroupId;
    }

    public DeleteMediaConvertTemplateGroupRequest setTranscodeTemplateIdList(String transcodeTemplateIdList) {
        this.transcodeTemplateIdList = transcodeTemplateIdList;
        return this;
    }
    public String getTranscodeTemplateIdList() {
        return this.transcodeTemplateIdList;
    }

}
