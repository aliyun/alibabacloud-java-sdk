// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.vod20170321.models;

import com.aliyun.tea.*;

public class DeleteMediaConvertTemplateGroupResponseBody extends TeaModel {
    /**
     * <p>The list of transcoding template IDs in the request that do not belong to the transcoding template group. This parameter is returned only when templates are deleted one by one (ForceDelGroup=false) and invalid template IDs exist.</p>
     */
    @NameInMap("NonExistTranscodeTemplateIds")
    public java.util.List<String> nonExistTranscodeTemplateIds;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>25818875-5F78-4AF6-D7393642CA58****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DeleteMediaConvertTemplateGroupResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DeleteMediaConvertTemplateGroupResponseBody self = new DeleteMediaConvertTemplateGroupResponseBody();
        return TeaModel.build(map, self);
    }

    public DeleteMediaConvertTemplateGroupResponseBody setNonExistTranscodeTemplateIds(java.util.List<String> nonExistTranscodeTemplateIds) {
        this.nonExistTranscodeTemplateIds = nonExistTranscodeTemplateIds;
        return this;
    }
    public java.util.List<String> getNonExistTranscodeTemplateIds() {
        return this.nonExistTranscodeTemplateIds;
    }

    public DeleteMediaConvertTemplateGroupResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
