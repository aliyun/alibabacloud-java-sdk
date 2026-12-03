// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cams20200606.models;

import com.aliyun.tea.*;

public class GetInstagramUserInfoRequest extends TeaModel {
    /**
     * <p>The SpaceId of the ISV sub-customer.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cams-xd***</p>
     */
    @NameInMap("CustSpaceId")
    public String custSpaceId;

    /**
     * <p>The query ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>989978****</p>
     */
    @NameInMap("QueryId")
    public String queryId;

    public static GetInstagramUserInfoRequest build(java.util.Map<String, ?> map) throws Exception {
        GetInstagramUserInfoRequest self = new GetInstagramUserInfoRequest();
        return TeaModel.build(map, self);
    }

    public GetInstagramUserInfoRequest setCustSpaceId(String custSpaceId) {
        this.custSpaceId = custSpaceId;
        return this;
    }
    public String getCustSpaceId() {
        return this.custSpaceId;
    }

    public GetInstagramUserInfoRequest setQueryId(String queryId) {
        this.queryId = queryId;
        return this;
    }
    public String getQueryId() {
        return this.queryId;
    }

}
