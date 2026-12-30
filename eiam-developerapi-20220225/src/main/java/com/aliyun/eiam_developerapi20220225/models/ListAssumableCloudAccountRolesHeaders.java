// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eiam_developerapi20220225.models;

import com.aliyun.tea.*;

public class ListAssumableCloudAccountRolesHeaders extends TeaModel {
    @NameInMap("commonHeaders")
    public java.util.Map<String, String> commonHeaders;

    /**
     * <p>The OAuth 2.0 access token issued by IDaaS. Use Bearer authentication and keep a space between Bearer and the token.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Bearer xxxxxx</p>
     */
    @NameInMap("Authorization")
    public String authorization;

    public static ListAssumableCloudAccountRolesHeaders build(java.util.Map<String, ?> map) throws Exception {
        ListAssumableCloudAccountRolesHeaders self = new ListAssumableCloudAccountRolesHeaders();
        return TeaModel.build(map, self);
    }

    public ListAssumableCloudAccountRolesHeaders setCommonHeaders(java.util.Map<String, String> commonHeaders) {
        this.commonHeaders = commonHeaders;
        return this;
    }
    public java.util.Map<String, String> getCommonHeaders() {
        return this.commonHeaders;
    }

    public ListAssumableCloudAccountRolesHeaders setAuthorization(String authorization) {
        this.authorization = authorization;
        return this;
    }
    public String getAuthorization() {
        return this.authorization;
    }

}
