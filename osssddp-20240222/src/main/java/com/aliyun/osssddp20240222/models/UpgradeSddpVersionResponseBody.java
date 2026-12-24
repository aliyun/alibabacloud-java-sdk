// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.osssddp20240222.models;

import com.aliyun.tea.*;

public class UpgradeSddpVersionResponseBody extends TeaModel {
    /**
     * <p>The Sensitive Data Discovery and Protection version number.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("Content")
    public String content;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>A0173970-0B6E-5C21-82B3-EBDFEA9E2946</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static UpgradeSddpVersionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpgradeSddpVersionResponseBody self = new UpgradeSddpVersionResponseBody();
        return TeaModel.build(map, self);
    }

    public UpgradeSddpVersionResponseBody setContent(String content) {
        this.content = content;
        return this;
    }
    public String getContent() {
        return this.content;
    }

    public UpgradeSddpVersionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
