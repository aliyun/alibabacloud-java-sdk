// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class CheckSasePermissionResponseBody extends TeaModel {
    /**
     * <p>Indicates whether SASE service authorization has been granted.</p>
     */
    @NameInMap("Authorize")
    public Boolean authorize;

    /**
     * <p>The unique ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>1CBAFFAB-B697-4049-A9B1-67E1FC5F****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static CheckSasePermissionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CheckSasePermissionResponseBody self = new CheckSasePermissionResponseBody();
        return TeaModel.build(map, self);
    }

    public CheckSasePermissionResponseBody setAuthorize(Boolean authorize) {
        this.authorize = authorize;
        return this;
    }
    public Boolean getAuthorize() {
        return this.authorize;
    }

    public CheckSasePermissionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
