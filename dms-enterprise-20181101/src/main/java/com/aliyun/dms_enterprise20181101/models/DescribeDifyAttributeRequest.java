// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class DescribeDifyAttributeRequest extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>abc1-def2-ghi3-jkl4</p>
     */
    @NameInMap("AppUuid")
    public String appUuid;

    /**
     * <strong>example:</strong>
     * <p>abc</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <strong>example:</strong>
     * <p>cn-beijing</p>
     */
    @NameInMap("DataRegion")
    public String dataRegion;

    /**
     * <strong>example:</strong>
     * <p>12345678</p>
     */
    @NameInMap("WorkspaceId")
    public String workspaceId;

    public static DescribeDifyAttributeRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeDifyAttributeRequest self = new DescribeDifyAttributeRequest();
        return TeaModel.build(map, self);
    }

    public DescribeDifyAttributeRequest setAppUuid(String appUuid) {
        this.appUuid = appUuid;
        return this;
    }
    public String getAppUuid() {
        return this.appUuid;
    }

    public DescribeDifyAttributeRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public DescribeDifyAttributeRequest setDataRegion(String dataRegion) {
        this.dataRegion = dataRegion;
        return this;
    }
    public String getDataRegion() {
        return this.dataRegion;
    }

    public DescribeDifyAttributeRequest setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

}
