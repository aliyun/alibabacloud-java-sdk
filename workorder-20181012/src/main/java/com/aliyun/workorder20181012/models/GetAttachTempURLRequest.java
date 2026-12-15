// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.workorder20181012.models;

import com.aliyun.tea.*;

public class GetAttachTempURLRequest extends TeaModel {
    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("AttachId")
    public String attachId;

    public static GetAttachTempURLRequest build(java.util.Map<String, ?> map) throws Exception {
        GetAttachTempURLRequest self = new GetAttachTempURLRequest();
        return TeaModel.build(map, self);
    }

    public GetAttachTempURLRequest setAttachId(String attachId) {
        this.attachId = attachId;
        return this;
    }
    public String getAttachId() {
        return this.attachId;
    }

}
