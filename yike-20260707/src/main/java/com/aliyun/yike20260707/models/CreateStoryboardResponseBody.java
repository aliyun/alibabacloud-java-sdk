// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.yike20260707.models;

import com.aliyun.tea.*;

public class CreateStoryboardResponseBody extends TeaModel {
    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p><strong><strong><strong>11-DB8D-4A9A-875B-275798</strong></strong></strong></p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The storyboard ID.</p>
     * 
     * <strong>example:</strong>
     * <p>xxx134xxx</p>
     */
    @NameInMap("StoryboardId")
    public String storyboardId;

    public static CreateStoryboardResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateStoryboardResponseBody self = new CreateStoryboardResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateStoryboardResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CreateStoryboardResponseBody setStoryboardId(String storyboardId) {
        this.storyboardId = storyboardId;
        return this;
    }
    public String getStoryboardId() {
        return this.storyboardId;
    }

}
