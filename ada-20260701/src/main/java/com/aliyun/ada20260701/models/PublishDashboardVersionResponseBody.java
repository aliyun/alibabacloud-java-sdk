// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class PublishDashboardVersionResponseBody extends TeaModel {
    /**
     * <p>The unique identity of the request. This ID is used for Tracing Analysis and troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>0A1B2C3D-4E5F-6789-ABCD-EF0123456789</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The incremented Revision of the dashboard after a successful publish. Pass this value as ExpectedRevision in subsequent write operations.</p>
     * 
     * <strong>example:</strong>
     * <p>dash_0123456789abcdef0123456789abcdef.3</p>
     */
    @NameInMap("Revision")
    public String revision;

    public static PublishDashboardVersionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        PublishDashboardVersionResponseBody self = new PublishDashboardVersionResponseBody();
        return TeaModel.build(map, self);
    }

    public PublishDashboardVersionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public PublishDashboardVersionResponseBody setRevision(String revision) {
        this.revision = revision;
        return this;
    }
    public String getRevision() {
        return this.revision;
    }

}
