// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.yike20260707.models;

import com.aliyun.tea.*;

public class GetStoryboardResponseBody extends TeaModel {
    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p><strong><strong><strong>11-DB8D-4A9A-875B-275798</strong></strong></strong></p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The complete JSON of the storyboard.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;xxx&quot;:&quot;xxx&quot;}</p>
     */
    @NameInMap("Storyboard")
    public String storyboard;

    public static GetStoryboardResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetStoryboardResponseBody self = new GetStoryboardResponseBody();
        return TeaModel.build(map, self);
    }

    public GetStoryboardResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetStoryboardResponseBody setStoryboard(String storyboard) {
        this.storyboard = storyboard;
        return this;
    }
    public String getStoryboard() {
        return this.storyboard;
    }

}
